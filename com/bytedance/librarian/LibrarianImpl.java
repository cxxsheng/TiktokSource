package com.bytedance.librarian;

import O.O;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes3.dex */
public class LibrarianImpl {
    public static final LibrarianImpl LJIIL;
    public static final String[] LJIILIIL = {"log", "m", "stdc++", "dl", "c", "z", "android", "jnigraphics", "EGL", "GLESv1_CM", "GLESv2", "GLESv3", "OpenSLES", "OpenMAXAL"};
    public final File LIZ;
    public final LibrarianMonitor LIZIZ;
    public final Map<String, LibRecorder> LIZJ = new HashMap();
    public final File LIZLLL;
    public File LJ;
    public volatile boolean LJFF;
    public ZipFile[] LJI;
    public String LJII;
    public final ApplicationInfo LJIIIIZZ;
    public Map<String, String> LJIIIZ;
    public String[] LJIIJ;
    public String LJIIJJI;

    public static class LibRecorder {
        public boolean LIZ;

        public final String toString() {
            return Boolean.toString(this.LIZ);
        }
    }

    public class Locker {
        public RandomAccessFile LIZ;
        public FileLock LIZIZ;
        public FileChannel LIZJ;
        public final File LIZLLL;

        public final void LIZ() throws IOException {
            FileLock fileLock = this.LIZIZ;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.librarian.LibrarianImpl$Locker", "clo", "java/io/IOException", ProfileManager.VERSION);
                }
            }
            LibrarianMonitor librarianMonitor = LibrarianImpl.this.LIZIZ;
            this.LIZLLL.getPath();
            librarianMonitor.getClass();
            LibrarianImpl.this.LIZ(this.LIZJ);
            LibrarianImpl.this.LIZ(this.LIZ);
        }

        public final void LIZIZ() throws IOException {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.LIZLLL, "rw");
            this.LIZ = randomAccessFile;
            try {
                this.LIZJ = randomAccessFile.getChannel();
                try {
                    LibrarianMonitor librarianMonitor = LibrarianImpl.this.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("blocking on lock ");
                    sb.append(this.LIZLLL.getPath());
                    StringBuilderCache.release(sb);
                    librarianMonitor.getClass();
                    this.LIZIZ = this.LIZJ.lock();
                    LibrarianMonitor librarianMonitor2 = LibrarianImpl.this.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("acquired on lock ");
                    sb2.append(this.LIZLLL.getPath());
                    StringBuilderCache.release(sb2);
                    librarianMonitor2.getClass();
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.librarian.LibrarianImpl$Locker", "lock", "java/io/IOException", ProfileManager.VERSION);
                    LibrarianImpl.this.LIZ(this.LIZJ);
                    throw e;
                }
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.librarian.LibrarianImpl$Locker", "lock", "java/io/IOException", ProfileManager.VERSION);
                LibrarianImpl.this.LIZ(this.LIZ);
                throw e2;
            }
        }

        public Locker(File file) {
            this.LIZLLL = file;
        }
    }

    static {
        String str;
        Context context = Librarian.LIZ;
        Librarian.LIZ = null;
        if (context != null) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            File dir = context.getDir("librarian", 0);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            if (Librarian.LIZIZ != null) {
                str = Librarian.LIZIZ;
            } else {
                str = "default.version";
            }
            File file = new File(applicationInfo.sourceDir);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(".");
            sb.append(file.lastModified() >> 8);
            File file2 = new File(dir, StringBuilderCache.release(sb));
            File[] fileArrListFiles = dir.listFiles();
            if (fileArrListFiles != null) {
                for (File file3 : fileArrListFiles) {
                    if (!file2.getName().equals(file3.getName())) {
                        File[] fileArrListFiles2 = file3.listFiles();
                        if (fileArrListFiles2 != null) {
                            for (File file4 : fileArrListFiles2) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4);
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                    }
                }
            }
            file2.mkdirs();
            if (file2.exists()) {
                LibrarianMonitor librarianMonitor = Librarian.LIZJ;
                if (librarianMonitor == null) {
                    librarianMonitor = new LibrarianMonitor();
                }
                LJIIL = new LibrarianImpl(applicationInfo, file2, librarianMonitor);
                return;
            }
            LJIIL = null;
            return;
        }
        throw new LibrarianUnsatisfiedLinkError("you should call init first or use loadLibraryForModule.");
    }

    public final void LIZ(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.librarian.LibrarianImpl", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
            this.LIZIZ.getClass();
        }
    }

    public final boolean LJII(String str) {
        try {
            this.LIZIZ.LIZIZ(str);
            this.LIZIZ.getClass();
            return true;
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.librarian.LibrarianImpl", "loadOriginLib", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            this.LIZIZ.getClass();
            return false;
        }
    }

    public final boolean LIZIZ(File file) throws IOException {
        LIZJ(file.getName());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lib/");
        sb.append(this.LJIIJJI);
        sb.append("/");
        sb.append(file.getName());
        String strRelease = StringBuilderCache.release(sb);
        for (ZipFile zipFile : this.LJI) {
            ZipEntry entry = zipFile.getEntry(strRelease);
            if (entry != null) {
                InputStream inputStream = zipFile.getInputStream(entry);
                try {
                    LJIIIIZZ(file, inputStream);
                    LibrarianMonitor librarianMonitor = this.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get lib file ");
                    sb2.append(file.getPath());
                    sb2.append(" from ");
                    sb2.append(strRelease);
                    sb2.append(" of ");
                    sb2.append(zipFile.getName());
                    StringBuilderCache.release(sb2);
                    librarianMonitor.getClass();
                    LIZ(inputStream);
                    return true;
                } catch (Throwable th) {
                    LIZ(inputStream);
                    throw th;
                }
            }
        }
        return false;
    }

    public final void LIZLLL(File file) {
        String name = file.getName();
        synchronized (this) {
            Locker locker = new Locker(this.LIZLLL);
            try {
                try {
                    locker.LIZIZ();
                    if (!LIZIZ(file)) {
                        throw new LibrarianUnsatisfiedLinkError(O.C("fail to extract ", name));
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.librarian.LibrarianImpl", "extractLibFromZip", "java/io/IOException", ProfileManager.VERSION);
                    throw new LibrarianUnsatisfiedLinkError(O.C("fail to extract ", name), e);
                }
            } finally {
                locker.LIZ();
            }
        }
    }

    public final void LJFF(String str) {
        synchronized (this.LIZJ) {
            LibRecorder libRecorder = (LibRecorder) ((HashMap) this.LIZJ).get(str);
            if (libRecorder != null) {
                if (libRecorder.LIZ) {
                    return;
                }
            } else {
                libRecorder = new LibRecorder();
                ((HashMap) this.LIZJ).put(str, libRecorder);
            }
            synchronized (libRecorder) {
                if (libRecorder.LIZ) {
                    LibrarianMonitor librarianMonitor = this.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lib was already loaded before: ");
                    sb.append(str);
                    StringBuilderCache.release(sb);
                    librarianMonitor.getClass();
                    return;
                }
                LJI(str);
                libRecorder.LIZ = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r11) {
        /*
            r10 = this;
            java.lang.String r0 = r10.LJIIJJI
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.String[] r8 = r10.LJIIJ
            int r6 = r8.length
            r7 = 0
            r5 = 0
        La:
            if (r5 >= r6) goto L6a
            r4 = r8[r5]
            java.lang.String r0 = r10.LJII
            if (r0 == 0) goto L28
            java.util.Map<java.lang.String, java.lang.String> r0 = r10.LJIIIZ
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r1 = r0.get(r4)
            java.lang.String r0 = r10.LJII
            if (r1 != 0) goto L1f
            r1 = r4
        L1f:
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L28
        L25:
            int r5 = r5 + 1
            goto La
        L28:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "lib/"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = "/"
            r1.append(r0)
            r1.append(r11)
            java.lang.String r9 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.util.zip.ZipFile[] r3 = r10.LJI
            int r2 = r3.length
            r1 = 0
        L44:
            if (r1 >= r2) goto L25
            r0 = r3[r1]
            if (r0 == 0) goto L67
            java.util.zip.ZipEntry r0 = r0.getEntry(r9)
            if (r0 == 0) goto L67
            r10.LJIIJJI = r4
            com.bytedance.librarian.LibrarianMonitor r2 = r10.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ensure that abi is "
            r1.append(r0)
            r1.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.getClass()
            return
        L67:
            int r1 = r1 + 1
            goto L44
        L6a:
            com.bytedance.librarian.LibrarianUnsatisfiedLinkError r4 = new com.bytedance.librarian.LibrarianUnsatisfiedLinkError
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "can not ensure abi for "
            r5.append(r0)
            r5.append(r11)
            java.lang.String r0 = ", check "
            r5.append(r0)
            java.lang.String r0 = r10.LJII
            r5.append(r0)
            java.lang.String r0 = ", apks "
            r5.append(r0)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "["
            r6.<init>(r0)
            java.util.zip.ZipFile[] r8 = r10.LJI
            int r3 = r8.length
        L91:
            if (r7 >= r3) goto Lc4
            r2 = r8[r7]
            if (r2 == 0) goto Lc1
            java.lang.String r0 = r2.getName()
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            r6.append(r0)
            java.lang.String r0 = "#"
            r6.append(r0)
            int r0 = r2.size()
            r6.append(r0)
            java.lang.String r0 = ":"
            r6.append(r0)
            long r0 = r1.length()
            r6.append(r0)
            java.lang.String r0 = "|"
            r6.append(r0)
        Lc1:
            int r7 = r7 + 1
            goto L91
        Lc4:
            java.lang.String r0 = "]"
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            r5.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.librarian.LibrarianImpl.LIZJ(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x028a A[Catch: IOException -> 0x02cc, TryCatch #9 {IOException -> 0x02cc, blocks: (B:70:0x027d, B:71:0x0284, B:73:0x028a, B:75:0x02a0, B:77:0x02a8, B:78:0x02ab, B:90:0x02c8, B:91:0x02cb), top: B:106:0x0271 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(java.lang.String r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 747
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.librarian.LibrarianImpl.LJI(java.lang.String):void");
    }

    public final boolean LJ(File file, boolean z) {
        try {
            this.LIZIZ.LIZ(file.getPath());
            return true;
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.librarian.LibrarianImpl", "loadExtractedLib", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            if (!z) {
                file.getName();
                return false;
            }
            throw new LibrarianUnsatisfiedLinkError(O.C("finally fail to load ", file.getPath()), e);
        }
    }

    public final void LJIIIIZZ(File file, InputStream inputStream) throws IOException {
        File fileCreateTempFile = File.createTempFile("tmp-", file.getName(), file.getParentFile());
        LibrarianMonitor librarianMonitor = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("extracting ");
        sb.append(fileCreateTempFile.getPath());
        StringBuilderCache.release(sb);
        librarianMonitor.getClass();
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        try {
            byte[] bArr = new byte[8192];
            int i = inputStream.read(bArr);
            while (i != -1) {
                fileOutputStream.write(bArr, 0, i);
                i = inputStream.read(bArr);
            }
            if (fileCreateTempFile.setReadOnly()) {
                LibrarianMonitor librarianMonitor2 = this.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("renaming to ");
                sb2.append(file.getPath());
                StringBuilderCache.release(sb2);
                librarianMonitor2.getClass();
                if (fileCreateTempFile.renameTo(file)) {
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("failed to rename \"");
                sb3.append(fileCreateTempFile.getAbsolutePath());
                sb3.append("\" to \"");
                sb3.append(file.getAbsolutePath());
                sb3.append("\"");
                throw new IOException(StringBuilderCache.release(sb3));
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("failed to mark readonly \"");
            sb4.append(fileCreateTempFile.getAbsolutePath());
            sb4.append("\" (tmp of \"");
            sb4.append(file.getAbsolutePath());
            sb4.append("\")");
            throw new IOException(StringBuilderCache.release(sb4));
        } finally {
            LIZ(fileOutputStream);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileCreateTempFile);
        }
    }

    public LibrarianImpl(ApplicationInfo applicationInfo, File file, LibrarianMonitor librarianMonitor) {
        this.LIZ = file;
        this.LIZIZ = librarianMonitor;
        this.LJIIIIZZ = applicationInfo;
        this.LIZLLL = new File(file, "process.lock");
    }
}
