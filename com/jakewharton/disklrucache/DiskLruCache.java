package com.jakewharton.disklrucache;

import X.C1295730jiK;
import X.C1295740jiL;
import X.C1295750jiM;
import X.C1295780jiP;
import Y.ACallableS414S0100000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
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
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes21.dex */
public final class DiskLruCache implements Closeable {
    public static final Pattern o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[a-z0-9_-]{1,64}");
    public static final C1295780jiP p = new OutputStream() { // from class: X.0jiP
        @Override // java.io.OutputStream
        public final void write(int i) {
        }
    };
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final int e;
    public final long f;
    public final int g;
    public long h;
    public Writer i;
    public int k;
    public final LinkedHashMap<String, C1295740jiL> j = new LinkedHashMap<>(0, 0.75f, true);
    public long l = 0;

    /* renamed from: m, reason: collision with root package name */
    public final TransmitThreadPoolExecutor f8215m = new TransmitThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    public final ACallableS414S0100000_27 n = new ACallableS414S0100000_27(this, 4);

    public File getDirectory() {
        return this.a;
    }

    public final class Editor {
        public final C1295740jiL LIZ;
        public final boolean[] LIZIZ;
        public boolean LIZJ;
        public boolean LIZLLL;

        public final void LIZ() {
            DiskLruCache.this.LIZ(this, false);
        }

        public void abortUnlessCommitted() {
            if (!this.LIZLLL) {
                try {
                    LIZ();
                } catch (IOException unused) {
                }
            }
        }

        public void commit() {
            if (this.LIZJ) {
                DiskLruCache.this.LIZ(this, false);
                DiskLruCache.this.remove(this.LIZ.LIZ);
            } else {
                DiskLruCache.this.LIZ(this, true);
            }
            this.LIZLLL = true;
        }

        public OutputStream newOutputStream(int i) {
            final FileOutputStream fileOutputStream;
            FilterOutputStream filterOutputStream;
            synchronized (DiskLruCache.this) {
                C1295740jiL c1295740jiL = this.LIZ;
                if (c1295740jiL.LIZLLL == this) {
                    if (!c1295740jiL.LIZJ) {
                        this.LIZIZ[i] = true;
                    }
                    File fileLIZIZ = c1295740jiL.LIZIZ(i);
                    try {
                        fileOutputStream = new FileOutputStream(fileLIZIZ);
                    } catch (FileNotFoundException unused) {
                        DiskLruCache.this.a.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileLIZIZ);
                        } catch (FileNotFoundException unused2) {
                            return DiskLruCache.p;
                        }
                    }
                    filterOutputStream = new FilterOutputStream(fileOutputStream) { // from class: X.0jiO
                        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                        public final void close() throws IOException {
                            try {
                                ((FilterOutputStream) this).out.close();
                            } catch (IOException unused3) {
                                this.a.LIZJ = true;
                            }
                        }

                        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
                        public final void flush() throws IOException {
                            try {
                                ((FilterOutputStream) this).out.flush();
                            } catch (IOException unused3) {
                                this.a.LIZJ = true;
                            }
                        }

                        @Override // java.io.FilterOutputStream, java.io.OutputStream
                        public final void write(int i2) throws IOException {
                            try {
                                ((FilterOutputStream) this).out.write(i2);
                            } catch (IOException unused3) {
                                this.a.LIZJ = true;
                            }
                        }

                        @Override // java.io.FilterOutputStream, java.io.OutputStream
                        public final void write(byte[] bArr, int i2, int i3) throws IOException {
                            try {
                                ((FilterOutputStream) this).out.write(bArr, i2, i3);
                            } catch (IOException unused3) {
                                this.a.LIZJ = true;
                            }
                        }
                    };
                } else {
                    throw new IllegalStateException();
                }
            }
            return filterOutputStream;
        }

        public Editor(C1295740jiL c1295740jiL) {
            boolean[] zArr;
            this.LIZ = c1295740jiL;
            if (c1295740jiL.LIZJ) {
                zArr = null;
            } else {
                zArr = new boolean[DiskLruCache.this.g];
            }
            this.LIZIZ = zArr;
        }

        public void set(int i, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter;
            OutputStreamWriter outputStreamWriter2 = null;
            try {
                outputStreamWriter = new OutputStreamWriter(newOutputStream(i), C1295730jiK.LIZIZ);
            } catch (Throwable th) {
                th = th;
            }
            try {
                outputStreamWriter.write(str);
                C1295730jiK.LIZ(outputStreamWriter);
            } catch (Throwable th2) {
                th = th2;
                outputStreamWriter2 = outputStreamWriter;
                C1295730jiK.LIZ(outputStreamWriter2);
                throw th;
            }
        }
    }

    public final class Snapshot implements Closeable {
        public final InputStream[] a;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            for (InputStream inputStream : this.a) {
                C1295730jiK.LIZ(inputStream);
            }
        }

        public Snapshot(InputStream[] inputStreamArr) {
            this.a = inputStreamArr;
        }

        public InputStream getInputStream(int i) {
            return this.a[i];
        }

        public String getString(int i) throws IOException {
            InputStream inputStream = getInputStream(i);
            Pattern pattern = DiskLruCache.o;
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, C1295730jiK.LIZIZ);
            try {
                StringWriter stringWriter = new StringWriter();
                char[] cArr = new char[1024];
                while (true) {
                    int i2 = inputStreamReader.read(cArr);
                    if (i2 != -1) {
                        stringWriter.write(cArr, 0, i2);
                    } else {
                        return stringWriter.toString();
                    }
                }
            } finally {
                inputStreamReader.close();
            }
        }
    }

    public void delete() throws IOException {
        close();
        C1295730jiK.LIZIZ(this.a);
    }

    public final boolean LIZJ() {
        int i = this.k;
        if (i >= 2000 && i >= this.j.size()) {
            return true;
        }
        return false;
    }

    public final void LJIIL() {
        while (this.h > this.f) {
            remove(this.j.entrySet().iterator().next().getKey());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.i == null) {
            return;
        }
        Iterator it = new ArrayList(this.j.values()).iterator();
        while (it.hasNext()) {
            Editor editor = ((C1295740jiL) it.next()).LIZLLL;
            if (editor != null) {
                editor.LIZ();
            }
        }
        LJIIL();
        this.i.close();
        this.i = null;
    }

    public final void LIZLLL() throws IOException {
        LIZIZ(this.c);
        Iterator<C1295740jiL> it = this.j.values().iterator();
        while (it.hasNext()) {
            C1295740jiL next = it.next();
            int i = 0;
            if (next.LIZLLL != null) {
                next.LIZLLL = null;
                while (i < this.g) {
                    LIZIZ(next.LIZ(i));
                    LIZIZ(next.LIZIZ(i));
                    i++;
                }
                it.remove();
            } else {
                while (i < this.g) {
                    this.h += next.LIZIZ[i];
                    i++;
                }
            }
        }
    }

    public final void LJ() throws IOException {
        C1295750jiM c1295750jiM = new C1295750jiM(new FileInputStream(this.b), C1295730jiK.LIZ);
        try {
            String strLIZ = c1295750jiM.LIZ();
            String strLIZ2 = c1295750jiM.LIZ();
            String strLIZ3 = c1295750jiM.LIZ();
            String strLIZ4 = c1295750jiM.LIZ();
            String strLIZ5 = c1295750jiM.LIZ();
            if ("libcore.io.DiskLruCache".equals(strLIZ) && ProfileManager.VERSION.equals(strLIZ2) && Integer.toString(this.e).equals(strLIZ3) && Integer.toString(this.g).equals(strLIZ4) && "".equals(strLIZ5)) {
                int i = 0;
                while (true) {
                    try {
                        LJFF(c1295750jiM.LIZ());
                        i++;
                    } catch (EOFException unused) {
                        this.k = i - this.j.size();
                        C1295730jiK.LIZ(c1295750jiM);
                        return;
                    }
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected journal header: [");
                sb.append(strLIZ);
                sb.append(", ");
                sb.append(strLIZ2);
                sb.append(", ");
                sb.append(strLIZ4);
                sb.append(", ");
                sb.append(strLIZ5);
                sb.append("]");
                throw new IOException(StringBuilderCache.release(sb));
            }
        } catch (Throwable th) {
            C1295730jiK.LIZ(c1295750jiM);
            throw th;
        }
    }

    public final synchronized void LJI() {
        Writer writer = this.i;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), C1295730jiK.LIZ));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write(ProfileManager.VERSION);
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.e));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.g));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (C1295740jiL c1295740jiL : this.j.values()) {
                if (c1295740jiL.LIZLLL != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DIRTY ");
                    sb.append(c1295740jiL.LIZ);
                    sb.append('\n');
                    bufferedWriter.write(StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("CLEAN ");
                    sb2.append(c1295740jiL.LIZ);
                    sb2.append(c1295740jiL.LIZJ());
                    sb2.append('\n');
                    bufferedWriter.write(StringBuilderCache.release(sb2));
                }
            }
            bufferedWriter.close();
            if (this.b.exists()) {
                LJIIJ(this.b, this.d, true);
            }
            LJIIJ(this.c, this.b, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.d);
            this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), C1295730jiK.LIZ));
        } catch (Throwable th) {
            bufferedWriter.close();
            throw th;
        }
    }

    public static void LIZIZ(File file) throws IOException {
        if (file.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            throw new IOException();
        }
    }

    public static void LJIILIIL(String str) {
        if (o.matcher(str).matches()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keys must match regex [a-z0-9_-]{1,64}: \"");
        sb.append(str);
        sb.append("\"");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public Editor edit(String str) {
        synchronized (this) {
            if (this.i != null) {
                LJIILIIL(str);
                C1295740jiL c1295740jiL = this.j.get(str);
                if (c1295740jiL == null) {
                    c1295740jiL = new C1295740jiL(this, str);
                    this.j.put(str, c1295740jiL);
                } else if (c1295740jiL.LIZLLL != null) {
                    return null;
                }
                Editor editor = new Editor(c1295740jiL);
                c1295740jiL.LIZLLL = editor;
                Writer writer = this.i;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DIRTY ");
                sb.append(str);
                sb.append('\n');
                writer.write(StringBuilderCache.release(sb));
                this.i.flush();
                return editor;
            }
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.String r8) throws java.io.IOException {
        /*
            r7 = this;
            r1 = 32
            int r2 = r8.indexOf(r1)
            java.lang.String r3 = "unexpected journal line: "
            r5 = -1
            if (r2 == r5) goto Ldd
            int r0 = r2 + 1
            int r4 = r8.indexOf(r1, r0)
            if (r4 != r5) goto L28
            java.lang.String r1 = r8.substring(r0)
            r0 = 6
            if (r2 != r0) goto L2c
            java.lang.String r0 = "REMOVE"
            boolean r0 = r8.startsWith(r0)
            if (r0 == 0) goto L2c
            java.util.LinkedHashMap<java.lang.String, X.0jiL> r0 = r7.j
            r0.remove(r1)
            return
        L28:
            java.lang.String r1 = r8.substring(r0, r4)
        L2c:
            java.util.LinkedHashMap<java.lang.String, X.0jiL> r0 = r7.j
            java.lang.Object r6 = r0.get(r1)
            X.0jiL r6 = (X.C1295740jiL) r6
            if (r6 != 0) goto L40
            X.0jiL r6 = new X.0jiL
            r6.<init>(r7, r1)
            java.util.LinkedHashMap<java.lang.String, X.0jiL> r0 = r7.j
            r0.put(r1, r6)
        L40:
            r1 = 5
            if (r4 == r5) goto La7
            if (r2 != r1) goto Lb9
            java.lang.String r0 = "CLEAN"
            boolean r0 = r8.startsWith(r0)
            if (r0 == 0) goto Lb9
            r2 = 1
            int r0 = r4 + 1
            java.lang.String r1 = r8.substring(r0)
            java.lang.String r0 = " "
            java.lang.String[] r5 = r1.split(r0)
            r6.LIZJ = r2
            r0 = 0
            r6.LIZLLL = r0
            int r1 = r5.length
            com.jakewharton.disklrucache.DiskLruCache r0 = r6.LJ
            int r0 = r0.g
            if (r1 != r0) goto L8f
            r4 = 0
        L67:
            int r0 = r5.length     // Catch: java.lang.NumberFormatException -> L77
            if (r4 >= r0) goto Lc8
            long[] r2 = r6.LIZIZ     // Catch: java.lang.NumberFormatException -> L77
            r0 = r5[r4]     // Catch: java.lang.NumberFormatException -> L77
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L77
            r2[r4] = r0     // Catch: java.lang.NumberFormatException -> L77
            int r4 = r4 + 1
            goto L67
        L77:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = java.util.Arrays.toString(r5)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L8f:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = java.util.Arrays.toString(r5)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        La7:
            if (r2 != r1) goto Lbd
            java.lang.String r0 = "DIRTY"
            boolean r0 = r8.startsWith(r0)
            if (r0 == 0) goto Lc9
            com.jakewharton.disklrucache.DiskLruCache$Editor r0 = new com.jakewharton.disklrucache.DiskLruCache$Editor
            r0.<init>(r6)
            r6.LIZLLL = r0
            return
        Lb9:
            if (r4 == r5) goto La7
            if (r4 != r5) goto Lc9
        Lbd:
            r0 = 4
            if (r2 != r0) goto Lc9
            java.lang.String r0 = "READ"
            boolean r0 = r8.startsWith(r0)
            if (r0 == 0) goto Lc9
        Lc8:
            return
        Lc9:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.<init>(r0)
            throw r1
        Ldd:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jakewharton.disklrucache.DiskLruCache.LJFF(java.lang.String):void");
    }

    public synchronized Snapshot get(String str) {
        InputStream inputStream;
        if (this.i != null) {
            LJIILIIL(str);
            C1295740jiL c1295740jiL = this.j.get(str);
            if (c1295740jiL == null) {
                return null;
            }
            if (!c1295740jiL.LIZJ) {
                return null;
            }
            InputStream[] inputStreamArr = new InputStream[this.g];
            for (int i = 0; i < this.g; i++) {
                try {
                    inputStreamArr[i] = new FileInputStream(c1295740jiL.LIZ(i));
                } catch (FileNotFoundException unused) {
                    for (int i2 = 0; i2 < this.g && (inputStream = inputStreamArr[i2]) != null; i2++) {
                        C1295730jiK.LIZ(inputStream);
                    }
                    return null;
                }
            }
            this.k++;
            Writer writer = this.i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("READ ");
            sb.append(str);
            sb.append('\n');
            writer.append((CharSequence) StringBuilderCache.release(sb));
            if (LIZJ()) {
                this.f8215m.submit(this.n);
            }
            return new Snapshot(inputStreamArr);
        }
        throw new IllegalStateException("cache is closed");
    }

    public synchronized boolean remove(String str) {
        if (this.i != null) {
            LJIILIIL(str);
            C1295740jiL c1295740jiL = this.j.get(str);
            if (c1295740jiL != null && c1295740jiL.LIZLLL == null) {
                for (int i = 0; i < this.g; i++) {
                    File fileLIZ = c1295740jiL.LIZ(i);
                    if (fileLIZ.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("failed to delete ");
                        sb.append(fileLIZ);
                        throw new IOException(StringBuilderCache.release(sb));
                    }
                    long j = this.h;
                    long[] jArr = c1295740jiL.LIZIZ;
                    this.h = j - jArr[i];
                    jArr[i] = 0;
                }
                this.k++;
                Writer writer = this.i;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("REMOVE ");
                sb2.append(str);
                sb2.append('\n');
                writer.append((CharSequence) StringBuilderCache.release(sb2));
                this.j.remove(str);
                if (LIZJ()) {
                    this.f8215m.submit(this.n);
                }
                return true;
            }
            return false;
        }
        throw new IllegalStateException("cache is closed");
    }

    public final synchronized void LIZ(Editor editor, boolean z) {
        C1295740jiL c1295740jiL = editor.LIZ;
        if (c1295740jiL.LIZLLL == editor) {
            if (z && !c1295740jiL.LIZJ) {
                for (int i = 0; i < this.g; i++) {
                    if (editor.LIZIZ[i]) {
                        if (!c1295740jiL.LIZIZ(i).exists()) {
                            editor.LIZ();
                            return;
                        }
                    } else {
                        editor.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Newly created entry didn't create value for index ");
                        sb.append(i);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                }
            }
            for (int i2 = 0; i2 < this.g; i2++) {
                File fileLIZIZ = c1295740jiL.LIZIZ(i2);
                if (z) {
                    if (fileLIZIZ.exists()) {
                        File fileLIZ = c1295740jiL.LIZ(i2);
                        fileLIZIZ.renameTo(fileLIZ);
                        long j = c1295740jiL.LIZIZ[i2];
                        long length = fileLIZ.length();
                        c1295740jiL.LIZIZ[i2] = length;
                        this.h = (this.h - j) + length;
                    }
                } else {
                    LIZIZ(fileLIZIZ);
                }
            }
            this.k++;
            c1295740jiL.LIZLLL = null;
            if (c1295740jiL.LIZJ | z) {
                c1295740jiL.LIZJ = true;
                Writer writer = this.i;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CLEAN ");
                sb2.append(c1295740jiL.LIZ);
                sb2.append(c1295740jiL.LIZJ());
                sb2.append('\n');
                writer.write(StringBuilderCache.release(sb2));
                if (z) {
                    this.l++;
                    c1295740jiL.getClass();
                }
            } else {
                this.j.remove(c1295740jiL.LIZ);
                Writer writer2 = this.i;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("REMOVE ");
                sb3.append(c1295740jiL.LIZ);
                sb3.append('\n');
                writer2.write(StringBuilderCache.release(sb3));
            }
            this.i.flush();
            if (this.h > this.f || LIZJ()) {
                this.f8215m.submit(this.n);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public static void LJIIJ(File file, File file2, boolean z) throws IOException {
        if (z) {
            LIZIZ(file2);
        }
        if (file.renameTo(file2)) {
        } else {
            throw new IOException();
        }
    }

    public DiskLruCache(File file, int i, int i2, long j) {
        this.a = file;
        this.e = i;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.g = i2;
        this.f = j;
    }

    public static DiskLruCache open(File file, int i, int i2, long j) throws IOException {
        if (j > 0) {
            if (i2 > 0) {
                File file2 = new File(file, "journal.bkp");
                if (file2.exists()) {
                    File file3 = new File(file, "journal");
                    if (file3.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    } else {
                        LJIIJ(file2, file3, false);
                    }
                }
                DiskLruCache diskLruCache = new DiskLruCache(file, i, i2, j);
                if (diskLruCache.b.exists()) {
                    try {
                        diskLruCache.LJ();
                        diskLruCache.LIZLLL();
                        diskLruCache.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(diskLruCache.b, true), C1295730jiK.LIZ));
                        return diskLruCache;
                    } catch (IOException e) {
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
                diskLruCache2.LJI();
                return diskLruCache2;
            }
            throw new IllegalArgumentException("valueCount <= 0");
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }
}
