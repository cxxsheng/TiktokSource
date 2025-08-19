package com.facebook.cache.disk;

import X.C1888500z8P;
import X.C1894000zHH;
import X.C1894110zHS;
import X.C1894120zHT;
import X.C1894140zHV;
import X.C1894160zHX;
import X.C1894170zHY;
import X.C1894180zHZ;
import X.InterfaceC1893970zHE;
import X.InterfaceC1894030zHK;
import X.InterfaceC1894100zHR;
import X.InterfaceC1894190zHa;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.cache.common.CacheErrorLogger;
import com.facebook.cache.disk.DefaultDiskStorage;
import com.facebook.common.file.FileUtils;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.logging.FLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes32.dex */
public final class DefaultDiskStorage implements InterfaceC1894030zHK {
    public static final Class<?> LJIIIIZZ = DefaultDiskStorage.class;
    public static final long LJIIIZ = TimeUnit.MINUTES.toMillis(30);
    public final File LIZ;
    public final boolean LIZIZ;
    public final File LIZJ;
    public final File LIZLLL;
    public final File LJ;
    public final File LJFF;
    public final CacheErrorLogger LJI;
    public final C1894110zHS LJII;

    public enum FileCategory {
        IMAGE_CACHE_FILE,
        CONFIG_FILE
    }

    @Override // X.InterfaceC1894030zHK
    public final boolean isEnabled() {
        return true;
    }

    @Override // X.InterfaceC1894030zHK
    public final boolean isExternal() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1894030zHK
    public final void LIZ() {
        C1894180zHZ.LIZJ(this.LIZ, new InterfaceC1894190zHa() { // from class: X.0zHW
            public boolean LIZ;

            @Override // X.InterfaceC1894190zHa
            public final void LIZ(File file) {
                if (!this.LIZ && file.equals(this.LIZIZ.LIZJ)) {
                    this.LIZ = true;
                }
            }

            @Override // X.InterfaceC1894190zHa
            public final void LIZIZ(File file) {
                if (this.LIZ) {
                    C1894170zHY c1894170zHYLJIILL = this.LIZIZ.LJIILL(file);
                    boolean z = false;
                    if (c1894170zHYLJIILL != null) {
                        String str = c1894170zHYLJIILL.LIZ;
                        if (str == ".tmp") {
                            long jLastModified = file.lastModified();
                            this.LIZIZ.LJII.getClass();
                            if (jLastModified > System.currentTimeMillis() - DefaultDiskStorage.LJIIIZ) {
                                return;
                            }
                        } else {
                            if (str == ".cnt") {
                                z = true;
                            }
                            Preconditions.checkState(z);
                            return;
                        }
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }

            @Override // X.InterfaceC1894190zHa
            public final void LIZJ(File file) {
                if (!this.LIZIZ.LIZ.equals(file) && !this.LIZ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                if (this.LIZ && file.equals(this.LIZIZ.LIZJ)) {
                    this.LIZ = false;
                }
            }
        });
    }

    @Override // X.InterfaceC1894030zHK
    public final void clearAll() {
        C1894180zHZ.LIZ(this.LIZ);
        C1894180zHZ.LIZ(this.LJFF);
    }

    @Override // X.InterfaceC1894030zHK
    public final Collection LJFF() {
        C1894140zHV c1894140zHV = new C1894140zHV(this, FileCategory.CONFIG_FILE);
        C1894180zHZ.LIZJ(this.LIZLLL, c1894140zHV);
        return Collections.unmodifiableList(c1894140zHV.LIZ);
    }

    @Override // X.InterfaceC1894030zHK
    public final List<InterfaceC1893970zHE> LJII() {
        C1894140zHV c1894140zHV = new C1894140zHV(this, FileCategory.IMAGE_CACHE_FILE);
        C1894180zHZ.LIZJ(this.LIZJ, c1894140zHV);
        return Collections.unmodifiableList(c1894140zHV.LIZ);
    }

    @Override // X.InterfaceC1894030zHK
    public final Collection getEntries() {
        C1894160zHX c1894160zHX = new C1894160zHX(this);
        C1894180zHZ.LIZJ(this.LIZJ, c1894160zHX);
        return Collections.unmodifiableList(c1894160zHX.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e3  */
    @Override // X.InterfaceC1894030zHK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1352580lC1 getDumpInfo() throws java.lang.Throwable {
        /*
            r11 = this;
            X.0zHX r1 = new X.0zHX
            r1.<init>(r11)
            java.io.File r0 = r11.LIZJ
            X.C1894180zHZ.LIZJ(r0, r1)
            java.util.List<X.0zHE> r0 = r1.LIZ
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            X.0lC1 r2 = new X.0lC1
            r2.<init>()
            java.util.Iterator r10 = r0.iterator()
        L19:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Le6
            java.lang.Object r5 = r10.next()
            X.0zHE r5 = (X.InterfaceC1893970zHE) r5
            X.0zHH r5 = (X.C1894000zHH) r5
            com.facebook.binaryresource.FileBinaryResource r0 = r5.LIZIZ
            byte[] r3 = r0.read()
            int r0 = r3.length
            r9 = 0
            r8 = 1
            java.lang.String r7 = "undefined"
            r6 = 2
            if (r0 < r6) goto Le3
            r4 = r3[r9]
            r0 = -1
            if (r4 != r0) goto Lbb
            r1 = r3[r8]
            r0 = -40
            if (r1 != r0) goto Le3
            java.lang.String r4 = "jpg"
        L42:
            boolean r0 = r4.equals(r7)
            if (r0 == 0) goto L75
            int r1 = r3.length
            r0 = 4
            if (r1 < r0) goto L75
            java.lang.Object[] r7 = new java.lang.Object[r0]
            r0 = r3[r9]
            java.lang.Byte r0 = java.lang.Byte.valueOf(r0)
            r7[r9] = r0
            r0 = r3[r8]
            java.lang.Byte r0 = java.lang.Byte.valueOf(r0)
            r7[r8] = r0
            r0 = r3[r6]
            java.lang.Byte r0 = java.lang.Byte.valueOf(r0)
            r7[r6] = r0
            r1 = 3
            r0 = r3[r1]
            java.lang.Byte r0 = java.lang.Byte.valueOf(r0)
            r7[r1] = r0
            r1 = 0
            java.lang.String r0 = "0x%02X 0x%02X 0x%02X 0x%02X"
            java.lang.String.format(r1, r0, r7)
        L75:
            com.facebook.binaryresource.FileBinaryResource r0 = r5.LIZIZ
            java.io.File r0 = r0.getFile()
            r0.getPath()
            X.0zHQ r3 = new X.0zHQ
            r5.getSize()
            r3.<init>(r4)
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r2.LIZIZ
            java.util.HashMap r0 = (java.util.HashMap) r0
            boolean r0 = r0.containsKey(r4)
            if (r0 != 0) goto L9b
            java.util.Map<java.lang.String, java.lang.Integer> r1 = r2.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            java.util.HashMap r1 = (java.util.HashMap) r1
            r1.put(r4, r0)
        L9b:
            java.util.Map<java.lang.String, java.lang.Integer> r1 = r2.LIZIZ
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.Object r0 = r1.get(r4)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.put(r4, r0)
            java.util.List<X.0zHQ> r0 = r2.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r3)
            goto L19
        Lbb:
            r0 = -119(0xffffffffffffff89, float:NaN)
            if (r4 != r0) goto Lc9
            r1 = r3[r8]
            r0 = 80
            if (r1 != r0) goto Le3
            java.lang.String r4 = "png"
            goto L42
        Lc9:
            r0 = 82
            r1 = 73
            if (r4 != r0) goto Ld7
            r0 = r3[r8]
            if (r0 != r1) goto Le3
            java.lang.String r4 = "webp"
            goto L42
        Ld7:
            r0 = 71
            if (r4 != r0) goto Le3
            r0 = r3[r8]
            if (r0 != r1) goto Le3
            java.lang.String r4 = "gif"
            goto L42
        Le3:
            r4 = r7
            goto L42
        Le6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.cache.disk.DefaultDiskStorage.getDumpInfo():X.0lC1");
    }

    @Override // X.InterfaceC1894030zHK
    public final long LIZIZ(InterfaceC1893970zHE interfaceC1893970zHE) {
        return LJIIJ(((C1894000zHH) interfaceC1893970zHE).LIZIZ.getFile());
    }

    @Override // X.InterfaceC1894030zHK
    public final long remove(String str) {
        return LJIIJ(LJIILJJIL(str));
    }

    public static long LJIIJ(File file) {
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            return length;
        }
        return -1L;
    }

    public static String LJIIZILJ(int i) {
        return String.format(null, "%s.ols%d.%d", "v2", 100, Integer.valueOf(i));
    }

    public final C1894170zHY LJIILL(File file) {
        C1894170zHY c1894170zHYLIZ = C1894170zHY.LIZ(file);
        if (c1894170zHYLIZ == null || !new File(LJIILLIIL(c1894170zHYLIZ.LIZIZ)).equals(file.getParentFile())) {
            return null;
        }
        return c1894170zHYLIZ;
    }

    public final File LJIIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIILIIL(str));
        sb.append(File.separator);
        sb.append(str);
        sb.append(".cnt");
        return new File(StringBuilderCache.release(sb));
    }

    public final String LJIILIIL(String str) {
        String strValueOf = String.valueOf(Math.abs(str.hashCode() % 100));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append(File.separator);
        sb.append(strValueOf);
        return StringBuilderCache.release(sb);
    }

    public final File LJIILJJIL(String str) {
        String strLJIILLIIL = LJIILLIIL(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJIILLIIL);
        sb.append(File.separator);
        sb.append(str);
        sb.append(".cnt");
        return new File(StringBuilderCache.release(sb));
    }

    public final String LJIILLIIL(String str) {
        String strValueOf = String.valueOf(Math.abs(str.hashCode() % 100));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(File.separator);
        sb.append(strValueOf);
        return StringBuilderCache.release(sb);
    }

    public static Map LJIIJJI(File file) throws Throwable {
        BufferedReader bufferedReader;
        HashMap map = new HashMap();
        if (!file.exists()) {
            return map;
        }
        BufferedReader bufferedReader2 = null;
        try {
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader(file));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                int iLastIndexOf = line.lastIndexOf("=");
                                map.put(line.substring(0, iLastIndexOf), line.substring(iLastIndexOf + 1));
                            } else {
                                bufferedReader.close();
                                bufferedReader.close();
                                return map;
                            }
                        } catch (IOException unused) {
                            bufferedReader2 = bufferedReader;
                            FLog.w(LJIIIIZZ, "fileToMap: file not found");
                            if (bufferedReader2 != null) {
                                bufferedReader2.close();
                            }
                            return map;
                        } catch (Throwable th) {
                            th = th;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused2) {
                                }
                            }
                            throw th;
                        }
                    }
                } catch (IOException unused3) {
                    return map;
                }
            } catch (IOException unused4) {
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = bufferedReader2;
        }
    }

    @Override // X.InterfaceC1894030zHK
    public final long LJ(String str) {
        String strValueOf = String.valueOf(Math.abs(str.hashCode() % 100));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        String str2 = File.separator;
        sb.append(str2);
        sb.append(strValueOf);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(str2);
        sb2.append(str);
        sb2.append(".cnt");
        LJIIJ(new File(StringBuilderCache.release(sb2)));
        return LJIIJ(LJIIL(str));
    }

    @Override // X.InterfaceC1894030zHK
    public final boolean LIZLLL(Object obj, String str) {
        return LJIILJJIL(str).exists();
    }

    public static class IncompleteFileException extends IOException {
        public final long actual;
        public final long expected;

        /* JADX WARN: Illegal instructions before constructor call */
        public IncompleteFileException(long j, long j2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("File was not written completely. Expected: ");
            sb.append(j);
            sb.append(", found: ");
            sb.append(j2);
            super(StringBuilderCache.release(sb));
            this.expected = j;
            this.actual = j2;
        }
    }

    @Override // X.InterfaceC1894030zHK
    public final BinaryResource LIZJ(Object obj, String str) {
        File fileLJIILJJIL = LJIILJJIL(str);
        if (fileLJIILJJIL.exists()) {
            this.LJII.getClass();
            fileLJIILJJIL.setLastModified(System.currentTimeMillis());
            return FileBinaryResource.createOrNull(fileLJIILJJIL);
        }
        return null;
    }

    @Override // X.InterfaceC1894030zHK
    public final boolean LJI(Object obj, String str) {
        File fileLJIILJJIL = LJIILJJIL(str);
        boolean zExists = fileLJIILJJIL.exists();
        if (zExists) {
            this.LJII.getClass();
            fileLJIILJJIL.setLastModified(System.currentTimeMillis());
        }
        return zExists;
    }

    @Override // X.InterfaceC1894030zHK
    public final InterfaceC1894100zHR LJIIIZ(Object obj, String str) throws IOException {
        File file = new File(LJIILLIIL(str));
        if (!file.exists()) {
            try {
                FileUtils.LIZ(file);
            } catch (FileUtils.CreateDirectoryException e) {
                this.LJI.getClass();
                throw e;
            }
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(".");
            File fileCreateTempFile = File.createTempFile(StringBuilderCache.release(sb), ".tmp", file);
            LJIJ(obj, str);
            return new C1894120zHT(this, str, fileCreateTempFile);
        } catch (IOException e2) {
            this.LJI.getClass();
            throw e2;
        }
    }

    @Override // X.InterfaceC1894030zHK
    public final Map LJIIIIZZ(Object obj, String str) throws Throwable {
        String strValueOf = String.valueOf(Math.abs(str.hashCode() % 100));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        String str2 = File.separator;
        sb.append(str2);
        sb.append(strValueOf);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(str2);
        sb2.append(str);
        sb2.append(".cnt");
        Map mapLJIIJJI = LJIIJJI(new File(StringBuilderCache.release(sb2)));
        ((HashMap) mapLJIIJJI).putAll(LJIIJJI(LJIIL(str)));
        return mapLJIIJJI;
    }

    public final void LJIJ(Object obj, String str) throws IOException {
        Map<String, String> map;
        if ((obj instanceof C1888500z8P) && (map = ((C1888500z8P) obj).LIZIZ) != null && !map.isEmpty()) {
            File file = new File(LJIILIIL(str));
            if (!file.exists()) {
                try {
                    FileUtils.LIZ(file);
                } catch (FileUtils.CreateDirectoryException e) {
                    this.LJI.getClass();
                    throw e;
                }
            }
            File fileLJIIL = LJIIL(str);
            if (!fileLJIIL.exists()) {
                fileLJIIL.createNewFile();
            }
            StringBuilder sb = new StringBuilder();
            FileWriter fileWriter = new FileWriter(fileLJIIL, false);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                sb.append(key);
                sb.append("=");
                sb.append(value);
                sb.append(System.lineSeparator());
            }
            fileWriter.write(sb.toString());
            fileWriter.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DefaultDiskStorage(java.io.File r7, java.io.File r8, int r9, com.facebook.cache.common.CacheErrorLogger r10) throws java.io.IOException {
        /*
            r6 = this;
            r6.<init>()
            com.facebook.common.internal.Preconditions.checkNotNull(r7)
            r6.LIZ = r7
            r6.LJFF = r8
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory()     // Catch: java.lang.Exception -> L31
            if (r0 == 0) goto L34
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L31
            java.lang.String r2 = r7.getCanonicalPath()     // Catch: java.io.IOException -> L1d java.lang.Exception -> L31
            boolean r0 = r2.contains(r0)     // Catch: java.io.IOException -> L1e java.lang.Exception -> L31
            goto L35
        L1d:
            r2 = 0
        L1e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L31
            java.lang.String r0 = "failed to read folder to check if external: "
            r1.append(r0)     // Catch: java.lang.Exception -> L31
            r1.append(r2)     // Catch: java.lang.Exception -> L31
            com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L31
            r10.getClass()     // Catch: java.lang.Exception -> L31
            goto L34
        L31:
            r10.getClass()
        L34:
            r0 = 0
        L35:
            r6.LIZIZ = r0
            java.io.File r5 = new java.io.File
            java.io.File r1 = r6.LIZ
            java.lang.String r0 = LJIIZILJ(r9)
            r5.<init>(r1, r0)
            r6.LIZJ = r5
            java.io.File r3 = new java.io.File
            java.io.File r2 = r6.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = LJIIZILJ(r9)
            r1.append(r0)
            java.lang.String r4 = "-config"
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.<init>(r2, r0)
            r6.LJ = r3
            java.io.File r3 = new java.io.File
            java.io.File r2 = r6.LJFF
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = LJIIZILJ(r9)
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.<init>(r2, r0)
            r6.LIZLLL = r3
            r6.LJI = r10
            java.io.File r0 = r6.LIZ
            boolean r0 = r0.exists()
            if (r0 == 0) goto L91
            boolean r0 = r5.exists()
            if (r0 != 0) goto L97
            java.io.File r0 = r6.LIZ
            X.C1894180zHZ.LIZIZ(r0)
        L91:
            r0 = 1
        L92:
            java.lang.String r3 = "version directory could not be created: "
            if (r0 == 0) goto Lb1
            goto L99
        L97:
            r0 = 0
            goto L92
        L99:
            com.facebook.common.file.FileUtils.LIZ(r5)     // Catch: com.facebook.common.file.FileUtils.CreateDirectoryException -> L9d
            goto Lb1
        L9d:
            com.facebook.cache.common.CacheErrorLogger r2 = r6.LJI
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.io.File r0 = r6.LIZJ
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.getClass()
        Lb1:
            java.io.File r0 = r6.LIZ
            boolean r0 = r0.exists()
            if (r0 == 0) goto Lc6
            java.io.File r0 = r6.LIZJ
            boolean r0 = r0.exists()
            if (r0 != 0) goto Le0
            java.io.File r0 = r6.LIZ
            X.C1894180zHZ.LIZIZ(r0)
        Lc6:
            java.io.File r0 = r6.LIZJ     // Catch: com.facebook.common.file.FileUtils.CreateDirectoryException -> Lcc
            com.facebook.common.file.FileUtils.LIZ(r0)     // Catch: com.facebook.common.file.FileUtils.CreateDirectoryException -> Lcc
            goto Le0
        Lcc:
            com.facebook.cache.common.CacheErrorLogger r2 = r6.LJI
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.io.File r0 = r6.LIZJ
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.getClass()
        Le0:
            X.0zHS r0 = X.C1894110zHS.LIZ
            r6.LJII = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.cache.disk.DefaultDiskStorage.<init>(java.io.File, java.io.File, int, com.facebook.cache.common.CacheErrorLogger):void");
    }
}
