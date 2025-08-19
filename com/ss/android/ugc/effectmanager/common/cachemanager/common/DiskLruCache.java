package com.ss.android.ugc.effectmanager.common.cachemanager.common;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.logger.EPLog;
import com.ss.android.ugc.effectmanager.common.utils.FileUtils;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;

/* loaded from: classes41.dex */
public final class DiskLruCache implements Closeable {
    public static final Pattern LEGAL_KEY_PATTERN = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[a-z0-9_-]{1,120}");
    public static final OutputStream NULL_OUTPUT_STREAM = new OutputStream() { // from class: com.ss.android.ugc.effectmanager.common.cachemanager.common.DiskLruCache.2
        @Override // java.io.OutputStream
        public void write(int i) {
        }
    };
    public final int appVersion;
    public final File directory;
    public final File journalFile;
    public final File journalFileBackup;
    public final File journalFileTmp;
    public Writer journalWriter;
    public IAllowListRule mAllowKeyRule;
    public long maxSize;
    public int redundantOpCount;
    public long size;
    public final int valueCount;
    public final LinkedHashMap<String, Entry> lruEntries = new LinkedHashMap<>(0, 0.75f, true);
    public long nextSequenceNumber = 0;
    public final ExecutorService executorService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public final Callable<Void> cleanupCallable = new Callable<Void>() { // from class: com.ss.android.ugc.effectmanager.common.cachemanager.common.DiskLruCache.1
        @Override // java.util.concurrent.Callable
        public Void call() {
            synchronized (DiskLruCache.this) {
                DiskLruCache diskLruCache = DiskLruCache.this;
                if (diskLruCache.journalWriter == null) {
                    return null;
                }
                diskLruCache.trimToSize();
                if (DiskLruCache.this.journalRebuildRequired()) {
                    DiskLruCache.this.rebuildJournal();
                    DiskLruCache.this.redundantOpCount = 0;
                }
                return null;
            }
        }
    };

    public File getDirectory() {
        return this.directory;
    }

    public final class Editor {
        public boolean committed;
        public final Entry entry;
        public boolean hasErrors;
        public final boolean[] written;

        public void abort() {
            DiskLruCache.this.completeEdit(this, false);
        }

        /* loaded from: classes21.dex */
        public class FaultHidingOutputStream extends FilterOutputStream {
            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.cac3.com.dis19", "clo", "java/io/IOException", ProfileManager.VERSION);
                    Editor.this.hasErrors = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.cac3.com.dis19", "flu", "java/io/IOException", ProfileManager.VERSION);
                    Editor.this.hasErrors = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.cac3.com.dis19", "wr", "java/io/IOException", ProfileManager.VERSION);
                    Editor.this.hasErrors = true;
                }
            }

            public FaultHidingOutputStream(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.cac3.com.dis19", "wr", "java/io/IOException", ProfileManager.VERSION);
                    Editor.this.hasErrors = true;
                }
            }
        }

        public void abortUnlessCommitted() {
            if (!this.committed) {
                try {
                    abort();
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.cac3.com.dis18", "abo1unl5com50", "java/io/IOException", ProfileManager.VERSION);
                }
            }
        }

        public void commit() {
            if (this.hasErrors) {
                DiskLruCache.this.completeEdit(this, false);
                DiskLruCache.this.remove(this.entry.key);
            } else {
                DiskLruCache.this.completeEdit(this, true);
            }
            this.committed = true;
        }

        public String getString(int i) {
            InputStream inputStreamNewInputStream = newInputStream(i);
            if (inputStreamNewInputStream != null) {
                return DiskLruCache.inputStreamToString(inputStreamNewInputStream);
            }
            return null;
        }

        public InputStream newInputStream(int i) {
            synchronized (DiskLruCache.this) {
                Entry entry = this.entry;
                if (entry.currentEditor == this) {
                    if (!entry.readable) {
                        return null;
                    }
                    try {
                        return new FileInputStream(this.entry.getCleanFile(i));
                    } catch (FileNotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.cac3.com.dis18", "neinpstr1", "java/io/FileNotFoundException", ProfileManager.VERSION);
                        return null;
                    }
                }
                throw new IllegalStateException();
            }
        }

        public OutputStream newOutputStream(int i) {
            FileOutputStream fileOutputStream;
            FaultHidingOutputStream faultHidingOutputStream;
            if (i >= 0) {
                DiskLruCache diskLruCache = DiskLruCache.this;
                if (i < diskLruCache.valueCount) {
                    synchronized (diskLruCache) {
                        Entry entry = this.entry;
                        if (entry.currentEditor == this) {
                            if (!entry.readable) {
                                this.written[i] = true;
                            }
                            File dirtyFile = entry.getDirtyFile(i);
                            try {
                                fileOutputStream = new FileOutputStream(dirtyFile);
                            } catch (FileNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.cac3.com.dis18", "neoutstr1", "java/io/FileNotFoundException", ProfileManager.VERSION);
                                DiskLruCache.this.directory.mkdirs();
                                try {
                                    fileOutputStream = new FileOutputStream(dirtyFile);
                                } catch (FileNotFoundException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.eff2.com.cac3.com.dis18", "neoutstr1", "java/io/FileNotFoundException", ProfileManager.VERSION);
                                    return DiskLruCache.NULL_OUTPUT_STREAM;
                                }
                            }
                            faultHidingOutputStream = new FaultHidingOutputStream(fileOutputStream);
                        } else {
                            throw new IllegalStateException();
                        }
                    }
                    return faultHidingOutputStream;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected index ");
            sb.append(i);
            sb.append(" to be greater than 0 and less than the maximum value count of ");
            sb.append(DiskLruCache.this.valueCount);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        public Editor(Entry entry) {
            boolean[] zArr;
            this.entry = entry;
            if (entry.readable) {
                zArr = null;
            } else {
                zArr = new boolean[DiskLruCache.this.valueCount];
            }
            this.written = zArr;
        }

        public void set(int i, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter;
            FileUtils fileUtils;
            OutputStreamWriter outputStreamWriter2 = null;
            try {
                OutputStream outputStreamNewOutputStream = newOutputStream(i);
                fileUtils = FileUtils.INSTANCE;
                outputStreamWriter = new OutputStreamWriter(outputStreamNewOutputStream, fileUtils.getUTF_8());
            } catch (Throwable th) {
                th = th;
            }
            try {
                outputStreamWriter.write(str);
                fileUtils.closeQuietly(outputStreamWriter);
            } catch (Throwable th2) {
                th = th2;
                outputStreamWriter2 = outputStreamWriter;
                FileUtils.INSTANCE.closeQuietly(outputStreamWriter2);
                throw th;
            }
        }
    }

    public synchronized long getMaxSize() {
        return this.maxSize;
    }

    public synchronized long size() {
        return this.size;
    }

    public final class Snapshot implements Closeable {
        public final File[] cleanFiles;
        public final InputStream[] ins;
        public final String key;
        public final long[] lengths;
        public final long sequenceNumber;

        public Editor edit() {
            return DiskLruCache.this.edit(this.key, this.sequenceNumber);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            for (InputStream inputStream : this.ins) {
                FileUtils.INSTANCE.closeQuietly(inputStream);
            }
        }

        public File getCleanFile(int i) {
            return this.cleanFiles[i];
        }

        public InputStream getInputStream(int i) {
            return this.ins[i];
        }

        public long getLength(int i) {
            return this.lengths[i];
        }

        public String getString(int i) {
            return DiskLruCache.inputStreamToString(getInputStream(i));
        }

        public Snapshot(String str, long j, File[] fileArr, InputStream[] inputStreamArr, long[] jArr) {
            this.key = str;
            this.sequenceNumber = j;
            this.cleanFiles = fileArr;
            this.ins = inputStreamArr;
            this.lengths = jArr;
        }
    }

    private void checkNotClosed() {
        if (this.journalWriter != null) {
        } else {
            throw new IllegalStateException("cache is closed");
        }
    }

    public synchronized boolean isClosed() {
        boolean z;
        if (this.journalWriter != null) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    public final class Entry {
        public Editor currentEditor;
        public final String key;
        public final long[] lengths;
        public boolean readable;
        public long sequenceNumber;

        public String getLengths() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.lengths) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        private IOException invalidLengths(String[] strArr) throws IOException {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unexpected journal line: ");
            sb.append(Arrays.toString(strArr));
            throw new IOException(StringBuilderCache.release(sb));
        }

        public File getCleanFile(int i) {
            if (i == 0) {
                return new File(DiskLruCache.this.directory, this.key);
            }
            File file = DiskLruCache.this.directory;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.key);
            sb.append(".");
            sb.append(i);
            return new File(file, StringBuilderCache.release(sb));
        }

        public File getDirtyFile(int i) {
            if (i == 0) {
                File file = DiskLruCache.this.directory;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.key);
                sb.append(".tmp");
                return new File(file, StringBuilderCache.release(sb));
            }
            File file2 = DiskLruCache.this.directory;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.key);
            sb2.append(".");
            sb2.append(i);
            sb2.append(".tmp");
            return new File(file2, StringBuilderCache.release(sb2));
        }

        public void setLengths(String[] strArr) throws IOException {
            if (strArr.length == DiskLruCache.this.valueCount) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.lengths[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.cac3.com.dis34", "selen2", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        throw invalidLengths(strArr);
                    }
                }
                return;
            }
            throw invalidLengths(strArr);
        }

        public Entry(String str) {
            this.key = str;
            this.lengths = new long[DiskLruCache.this.valueCount];
        }
    }

    public void delete() throws IOException {
        EPLog.INSTANCE.d("DiskLruCache", "delete");
        close();
        FileUtils.INSTANCE.deleteContents(this.directory);
    }

    public synchronized void flush() {
        EPLog.INSTANCE.d("DiskLruCache", "flush");
        checkNotClosed();
        trimToSize();
        this.journalWriter.flush();
    }

    public Set<String> getLruEntryKeys() {
        Set<String> setUnmodifiableSet;
        synchronized (this) {
            setUnmodifiableSet = Collections.unmodifiableSet(new LinkedHashSet(this.lruEntries.keySet()));
        }
        return setUnmodifiableSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isValid() {
        /*
            r1 = this;
            monitor-enter(r1)
            java.io.File r0 = r1.directory     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L15
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L15
            java.io.File r0 = r1.journalFile     // Catch: java.lang.Throwable -> L18
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            monitor-exit(r1)
            return r0
        L18:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.effectmanager.common.cachemanager.common.DiskLruCache.isValid():boolean");
    }

    public boolean journalRebuildRequired() {
        int i = this.redundantOpCount;
        if (i >= 2000 && i >= this.lruEntries.size()) {
            return true;
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.journalWriter == null) {
            return;
        }
        Iterator it = new ArrayList(this.lruEntries.values()).iterator();
        while (it.hasNext()) {
            Editor editor = ((Entry) it.next()).currentEditor;
            if (editor != null) {
                editor.abort();
            }
        }
        trimToSize();
        this.journalWriter.close();
        this.journalWriter = null;
    }

    private void processJournal() throws IOException {
        deleteIfExists(this.journalFileTmp);
        Iterator<Entry> it = this.lruEntries.values().iterator();
        while (it.hasNext()) {
            Entry next = it.next();
            int i = 0;
            if (next.currentEditor != null) {
                next.currentEditor = null;
                while (i < this.valueCount) {
                    deleteIfExists(next.getCleanFile(i));
                    deleteIfExists(next.getDirtyFile(i));
                    i++;
                }
                it.remove();
            } else {
                while (i < this.valueCount) {
                    this.size += next.lengths[i];
                    i++;
                }
            }
        }
    }

    private void readJournal() throws IOException {
        StrictLineReader strictLineReader = new StrictLineReader(new FileInputStream(this.journalFile), FileUtils.INSTANCE.getUS_ASCII());
        try {
            String line = strictLineReader.readLine();
            String line2 = strictLineReader.readLine();
            String line3 = strictLineReader.readLine();
            String line4 = strictLineReader.readLine();
            String line5 = strictLineReader.readLine();
            if ("libcore.io.DiskLruCache".equals(line) && ProfileManager.VERSION.equals(line2) && Integer.toString(this.appVersion).equals(line3) && Integer.toString(this.valueCount).equals(line4) && "".equals(line5)) {
                int i = 0;
                while (true) {
                    try {
                        readJournalLine(strictLineReader.readLine());
                        i++;
                    } catch (EOFException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.cac3.com.dis16", "reajou", "java/io/EOFException", ProfileManager.VERSION);
                        this.redundantOpCount = i - this.lruEntries.size();
                        if (strictLineReader.hasUnterminatedLine()) {
                            rebuildJournal();
                        } else {
                            this.journalWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.journalFile, true), FileUtils.INSTANCE.getUS_ASCII()));
                        }
                        FileUtils.INSTANCE.closeQuietly(strictLineReader);
                        return;
                    }
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected journal header: [");
                sb.append(line);
                sb.append(", ");
                sb.append(line2);
                sb.append(", ");
                sb.append(line4);
                sb.append(", ");
                sb.append(line5);
                sb.append("]");
                throw new IOException(StringBuilderCache.release(sb));
            }
        } catch (Throwable th) {
            FileUtils.INSTANCE.closeQuietly(strictLineReader);
            throw th;
        }
    }

    public synchronized void rebuildJournal() {
        Writer writer = this.journalWriter;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.journalFileTmp), FileUtils.INSTANCE.getUS_ASCII()));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write(ProfileManager.VERSION);
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.appVersion));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.valueCount));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (Entry entry : this.lruEntries.values()) {
                if (entry.currentEditor != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DIRTY ");
                    sb.append(entry.key);
                    sb.append('\n');
                    bufferedWriter.write(StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("CLEAN ");
                    sb2.append(entry.key);
                    sb2.append(entry.getLengths());
                    sb2.append('\n');
                    bufferedWriter.write(StringBuilderCache.release(sb2));
                }
            }
            bufferedWriter.close();
            if (this.journalFile.exists()) {
                renameTo(this.journalFile, this.journalFileBackup, true);
            }
            renameTo(this.journalFileTmp, this.journalFile, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.journalFileBackup);
            this.journalWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.journalFile, true), FileUtils.INSTANCE.getUS_ASCII()));
        } catch (Throwable th) {
            bufferedWriter.close();
            throw th;
        }
    }

    public synchronized void trimToSize() {
        EPLog ePLog = EPLog.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trimToSize size: ");
        sb.append(this.size);
        ePLog.d("DiskLruCache", StringBuilderCache.release(sb));
        while (this.size > this.maxSize) {
            int size = this.lruEntries.size();
            int i = 0;
            for (Map.Entry<String, Entry> entry : this.lruEntries.entrySet()) {
                EPLog ePLog2 = EPLog.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("trimToSize key:");
                sb2.append(entry.getKey());
                ePLog2.d("DiskLruCache", StringBuilderCache.release(sb2));
                IAllowListRule iAllowListRule = this.mAllowKeyRule;
                if (iAllowListRule != null && iAllowListRule.isAllowed(entry.getKey())) {
                    i++;
                } else {
                    ePLog2.d("DiskLruCache", "trimToSize exe");
                    if (size - i < 10) {
                        setMaxSize(getMaxSize() * 2);
                    }
                    remove(entry.getKey());
                }
            }
        }
    }

    public Editor edit(String str) {
        return edit(str, -1L);
    }

    public static String inputStreamToString(InputStream inputStream) {
        FileUtils fileUtils = FileUtils.INSTANCE;
        return fileUtils.readFully(new InputStreamReader(inputStream, fileUtils.getUTF_8()));
    }

    public synchronized void readKeyInMemory(String str) {
        checkNotClosed();
        this.lruEntries.get(str);
    }

    public synchronized void setMaxSize(long j) {
        this.maxSize = j;
        this.executorService.submit(this.cleanupCallable);
    }

    public static void deleteIfExists(File file) throws IOException {
        if (file.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            throw new IOException();
        }
    }

    public static String toDiskLruCacheKeyPattern(String str) {
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            if (charArray[i] == File.separatorChar) {
                charArray[i] = '_';
            }
        }
        return new String(charArray);
    }

    private boolean validateKey(String str) {
        try {
            return LEGAL_KEY_PATTERN.matcher(str).matches();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.cac3.com.dis16", "validateKey", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String toDiskLruCacheKey(java.lang.String r4) {
        /*
            char[] r4 = r4.toCharArray()
            r3 = 0
        L5:
            int r0 = r4.length
            if (r3 >= r0) goto L28
            char r2 = r4[r3]
            r1 = 95
            if (r2 == r1) goto L1c
            r0 = 45
            if (r2 == r0) goto L1c
            r0 = 97
            if (r2 < r0) goto L1f
            r0 = 122(0x7a, float:1.71E-43)
            if (r2 <= r0) goto L1c
        L1a:
            r4[r3] = r1
        L1c:
            int r3 = r3 + 1
            goto L5
        L1f:
            r0 = 48
            if (r2 < r0) goto L1a
            r0 = 57
            if (r2 <= r0) goto L1c
            goto L1a
        L28:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.effectmanager.common.cachemanager.common.DiskLruCache.toDiskLruCacheKey(java.lang.String):java.lang.String");
    }

    public synchronized boolean has(String str) {
        checkNotClosed();
        if (validateKey(str)) {
            Entry entry = this.lruEntries.get(str);
            if (entry == null) {
                return false;
            }
            if (!entry.readable) {
                return false;
            }
            try {
                this.redundantOpCount++;
                this.journalWriter.write("READ " + str + '\n');
                this.journalWriter.flush();
                if (journalRebuildRequired()) {
                    this.executorService.submit(this.cleanupCallable);
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.cac3.com.dis16", "has", "java/io/IOException", ProfileManager.VERSION);
            }
            return true;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void readJournalLine(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            r1 = 32
            int r6 = r9.indexOf(r1)
            java.lang.String r2 = "unexpected journal line: "
            r7 = -1
            if (r6 == r7) goto L99
            int r0 = r6 + 1
            int r5 = r9.indexOf(r1, r0)
            if (r5 != r7) goto L28
            java.lang.String r1 = r9.substring(r0)
            r0 = 6
            if (r6 != r0) goto L2c
            java.lang.String r0 = "REMOVE"
            boolean r0 = r9.startsWith(r0)
            if (r0 == 0) goto L2c
            java.util.LinkedHashMap<java.lang.String, com.ss.android.ugc.effectmanager.common.cachemanager.common.DiskLruCache$Entry> r0 = r8.lruEntries
            r0.remove(r1)
            return
        L28:
            java.lang.String r1 = r9.substring(r0, r5)
        L2c:
            java.util.LinkedHashMap<java.lang.String, com.ss.android.ugc.effectmanager.common.cachemanager.common.DiskLruCache$Entry> r0 = r8.lruEntries
            java.lang.Object r4 = r0.get(r1)
            com.ss.android.ugc.effectmanager.common.cachemanager.common.DiskLruCache$Entry r4 = (com.ss.android.ugc.effectmanager.common.cachemanager.common.DiskLruCache.Entry) r4
            r3 = 0
            if (r4 != 0) goto L41
            com.ss.android.ugc.effectmanager.common.cachemanager.common.DiskLruCache$Entry r4 = new com.ss.android.ugc.effectmanager.common.cachemanager.common.DiskLruCache$Entry
            r4.<init>(r1)
            java.util.LinkedHashMap<java.lang.String, com.ss.android.ugc.effectmanager.common.cachemanager.common.DiskLruCache$Entry> r0 = r8.lruEntries
            r0.put(r1, r4)
        L41:
            r1 = 5
            if (r5 == r7) goto L63
            if (r6 != r1) goto L75
            java.lang.String r0 = "CLEAN"
            boolean r0 = r9.startsWith(r0)
            if (r0 == 0) goto L75
            r2 = 1
            int r0 = r5 + 1
            java.lang.String r1 = r9.substring(r0)
            java.lang.String r0 = " "
            java.lang.String[] r0 = r1.split(r0)
            r4.readable = r2
            r4.currentEditor = r3
            r4.setLengths(r0)
            return
        L63:
            if (r6 != r1) goto L79
            java.lang.String r0 = "DIRTY"
            boolean r0 = r9.startsWith(r0)
            if (r0 == 0) goto L85
            com.ss.android.ugc.effectmanager.common.cachemanager.common.DiskLruCache$Editor r0 = new com.ss.android.ugc.effectmanager.common.cachemanager.common.DiskLruCache$Editor
            r0.<init>(r4)
            r4.currentEditor = r0
            return
        L75:
            if (r5 == r7) goto L63
            if (r5 != r7) goto L85
        L79:
            r0 = 4
            if (r6 != r0) goto L85
            java.lang.String r0 = "READ"
            boolean r0 = r9.startsWith(r0)
            if (r0 == 0) goto L85
            return
        L85:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.<init>(r0)
            throw r1
        L99:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.effectmanager.common.cachemanager.common.DiskLruCache.readJournalLine(java.lang.String):void");
    }

    public synchronized boolean addEntryToCache(String str) {
        EPLog ePLog = EPLog.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addEntryToCache:");
        sb.append(str);
        ePLog.d("DiskLruCache", StringBuilderCache.release(sb));
        checkNotClosed();
        if (validateKey(str)) {
            Entry entry = this.lruEntries.get(str);
            if (entry == null) {
                entry = new Entry(str);
                this.lruEntries.put(str, entry);
            } else if (entry.currentEditor != null) {
                return false;
            }
            File cleanFile = entry.getCleanFile(0);
            if (cleanFile.exists()) {
                long j = entry.lengths[0];
                long length = cleanFile.length();
                if (cleanFile.isDirectory()) {
                    length = FileUtils.INSTANCE.getFolderSize(cleanFile);
                }
                entry.lengths[0] = length;
                this.size = (this.size - j) + length;
                this.redundantOpCount++;
                entry.currentEditor = null;
                entry.readable = true;
                Writer writer = this.journalWriter;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CLEAN ");
                sb2.append(entry.key);
                sb2.append(entry.getLengths());
                sb2.append('\n');
                writer.write(StringBuilderCache.release(sb2));
                long j2 = this.nextSequenceNumber;
                this.nextSequenceNumber = 1 + j2;
                entry.sequenceNumber = j2;
                this.journalWriter.flush();
                if (this.size > this.maxSize || journalRebuildRequired()) {
                    this.executorService.submit(this.cleanupCallable);
                }
                return true;
            }
            this.lruEntries.remove(entry.key);
            Writer writer2 = this.journalWriter;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("REMOVE ");
            sb3.append(entry.key);
            sb3.append('\n');
            writer2.write(StringBuilderCache.release(sb3));
            return false;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("keys must match regex [a-z0-9_-]{1,120}: \"");
        sb4.append(str);
        sb4.append("\"");
        throw new IllegalArgumentException(StringBuilderCache.release(sb4));
    }

    public synchronized Snapshot get(String str) {
        InputStream inputStream;
        checkNotClosed();
        if (validateKey(str)) {
            Entry entry = this.lruEntries.get(str);
            if (entry == null) {
                return null;
            }
            if (!entry.readable) {
                return null;
            }
            int i = this.valueCount;
            InputStream[] inputStreamArr = new InputStream[i];
            File[] fileArr = new File[i];
            for (int i2 = 0; i2 < this.valueCount; i2++) {
                try {
                    fileArr[i2] = entry.getCleanFile(i2);
                    inputStreamArr[i2] = new FileInputStream(fileArr[i2]);
                } catch (FileNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.cac3.com.dis16", "g", "java/io/FileNotFoundException", ProfileManager.VERSION);
                    for (int i3 = 0; i3 < this.valueCount && (inputStream = inputStreamArr[i3]) != null; i3++) {
                        FileUtils.INSTANCE.closeQuietly(inputStream);
                    }
                    return null;
                }
            }
            this.redundantOpCount++;
            Writer writer = this.journalWriter;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("READ ");
            sb.append(str);
            sb.append('\n');
            writer.append((CharSequence) StringBuilderCache.release(sb));
            this.journalWriter.flush();
            if (journalRebuildRequired()) {
                this.executorService.submit(this.cleanupCallable);
            }
            return new Snapshot(str, entry.sequenceNumber, fileArr, inputStreamArr, entry.lengths);
        }
        remove(str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("keys must match regex [a-z0-9_-]{1,120}: \"");
        sb2.append(str);
        sb2.append("\"");
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public synchronized boolean remove(String str) {
        EPLog ePLog = EPLog.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove:");
        sb.append(str);
        ePLog.d("DiskLruCache", StringBuilderCache.release(sb));
        checkNotClosed();
        if (validateKey(str)) {
            Entry entry = this.lruEntries.get(str);
            boolean z = true;
            if (entry != null && entry.currentEditor == null) {
                this.redundantOpCount++;
                Writer writer = this.journalWriter;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("REMOVE ");
                sb2.append(str);
                sb2.append('\n');
                writer.append((CharSequence) StringBuilderCache.release(sb2));
                this.journalWriter.flush();
                this.lruEntries.remove(str);
                for (int i = 0; i < this.valueCount; i++) {
                    File cleanFile = entry.getCleanFile(i);
                    if (cleanFile.exists()) {
                        if (cleanFile.isFile() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(cleanFile)) {
                            EPLog ePLog2 = EPLog.INSTANCE;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("remove  err:");
                            sb3.append(str);
                            ePLog2.e("DiskLruCache", StringBuilderCache.release(sb3));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("failed to delete ");
                            sb4.append(cleanFile);
                            throw new IOException(StringBuilderCache.release(sb4));
                        }
                        if (cleanFile.isDirectory() && !FileUtils.INSTANCE.deleteDir(cleanFile)) {
                            EPLog ePLog3 = EPLog.INSTANCE;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("remove  err:");
                            sb5.append(str);
                            ePLog3.e("DiskLruCache", StringBuilderCache.release(sb5));
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("failed to delete ");
                            sb6.append(cleanFile);
                            throw new IOException(StringBuilderCache.release(sb6));
                        }
                    }
                    long j = this.size;
                    long[] jArr = entry.lengths;
                    this.size = j - jArr[i];
                    jArr[i] = 0;
                }
                if (journalRebuildRequired()) {
                    this.executorService.submit(this.cleanupCallable);
                }
                return true;
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("remove: can not:");
            if (entry != null) {
                z = false;
            }
            sb7.append(z);
            ePLog.e("DiskLruCache", StringBuilderCache.release(sb7));
            return false;
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("keys must match regex [a-z0-9_-]{1,120}: \"");
        sb8.append(str);
        sb8.append("\"");
        throw new IllegalArgumentException(StringBuilderCache.release(sb8));
    }

    public synchronized Editor edit(String str, long j) {
        checkNotClosed();
        if (validateKey(str)) {
            Entry entry = this.lruEntries.get(str);
            if (j != -1) {
                if (entry == null || entry.sequenceNumber != j) {
                    return null;
                }
            } else {
                if (entry == null) {
                    entry = new Entry(str);
                    this.lruEntries.put(str, entry);
                }
                Editor editor = new Editor(entry);
                entry.currentEditor = editor;
                Writer writer = this.journalWriter;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DIRTY ");
                sb.append(str);
                sb.append('\n');
                writer.write(StringBuilderCache.release(sb));
                this.journalWriter.flush();
                return editor;
            }
            if (entry.currentEditor != null) {
                return null;
            }
            Editor editor2 = new Editor(entry);
            entry.currentEditor = editor2;
            Writer writer2 = this.journalWriter;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("DIRTY ");
            sb2.append(str);
            sb2.append('\n');
            writer2.write(StringBuilderCache.release(sb2));
            this.journalWriter.flush();
            return editor2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("keys must match regex [a-z0-9_-]{1,120}: \"");
        sb3.append(str);
        sb3.append("\"");
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }

    public synchronized void completeEdit(Editor editor, boolean z) {
        String str;
        Entry entry = editor.entry;
        EPLog ePLog = EPLog.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("completeEdit start, key: ");
        if (entry != null) {
            str = entry.key;
        } else {
            str = "null";
        }
        sb.append(str);
        sb.append(", success: ");
        sb.append(z);
        ePLog.d("DiskLruCache", StringBuilderCache.release(sb));
        if (entry.currentEditor == editor) {
            if (z && !entry.readable) {
                for (int i = 0; i < this.valueCount; i++) {
                    if (editor.written[i]) {
                        if (!entry.getDirtyFile(i).exists()) {
                            editor.abort();
                            return;
                        }
                    } else {
                        editor.abort();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Newly created entry didn't create value for index ");
                        sb2.append(i);
                        throw new IllegalStateException(StringBuilderCache.release(sb2));
                    }
                }
            }
            for (int i2 = 0; i2 < this.valueCount; i2++) {
                File dirtyFile = entry.getDirtyFile(i2);
                if (z) {
                    if (dirtyFile.exists()) {
                        File cleanFile = entry.getCleanFile(i2);
                        dirtyFile.renameTo(cleanFile);
                        long j = entry.lengths[i2];
                        long length = cleanFile.length();
                        entry.lengths[i2] = length;
                        this.size = (this.size - j) + length;
                    }
                } else {
                    deleteIfExists(dirtyFile);
                }
            }
            this.redundantOpCount++;
            entry.currentEditor = null;
            if (entry.readable | z) {
                entry.readable = true;
                Writer writer = this.journalWriter;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("CLEAN ");
                sb3.append(entry.key);
                sb3.append(entry.getLengths());
                sb3.append('\n');
                writer.write(StringBuilderCache.release(sb3));
                if (z) {
                    long j2 = this.nextSequenceNumber;
                    this.nextSequenceNumber = 1 + j2;
                    entry.sequenceNumber = j2;
                }
            } else {
                this.lruEntries.remove(entry.key);
                Writer writer2 = this.journalWriter;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("REMOVE ");
                sb4.append(entry.key);
                sb4.append('\n');
                writer2.write(StringBuilderCache.release(sb4));
            }
            this.journalWriter.flush();
            if (this.size > this.maxSize || journalRebuildRequired()) {
                this.executorService.submit(this.cleanupCallable);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public static void renameTo(File file, File file2, boolean z) throws IOException {
        if (z) {
            deleteIfExists(file2);
        }
        if (file.renameTo(file2)) {
        } else {
            throw new IOException();
        }
    }

    public DiskLruCache(File file, int i, int i2, long j) {
        this.directory = file;
        this.appVersion = i;
        this.journalFile = new File(file, "journal");
        this.journalFileTmp = new File(file, "journal.tmp");
        this.journalFileBackup = new File(file, "journal.bkp");
        this.valueCount = i2;
        this.maxSize = j;
    }

    public static synchronized DiskLruCache open(File file, int i, int i2, long j, IAllowListRule iAllowListRule) {
        if (j > 0) {
            if (i2 > 0) {
                File file2 = new File(file, "journal.bkp");
                if (file2.exists()) {
                    File file3 = new File(file, "journal");
                    if (file3.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    } else {
                        renameTo(file2, file3, false);
                    }
                }
                DiskLruCache diskLruCache = new DiskLruCache(file, i, i2, j);
                if (diskLruCache.journalFile.exists()) {
                    try {
                        diskLruCache.readJournal();
                        diskLruCache.processJournal();
                        return diskLruCache;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.cac3.com.dis16", "op", "java/io/IOException", ProfileManager.VERSION);
                        PrintStream printStream = System.out;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("DiskLruCache ");
                        sb.append(file);
                        sb.append(" is corrupt: ");
                        sb.append(e.getMessage());
                        sb.append(", removing");
                        printStream.println(StringBuilderCache.release(sb));
                        diskLruCache.delete();
                    }
                }
                file.mkdirs();
                DiskLruCache diskLruCache2 = new DiskLruCache(file, i, i2, j);
                diskLruCache2.rebuildJournal();
                if (iAllowListRule != null) {
                    diskLruCache2.mAllowKeyRule = iAllowListRule;
                }
                return diskLruCache2;
            }
            throw new IllegalArgumentException("valueCount <= 0");
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }
}
