package com.bytedance.crash.monitor;

import X.C0HKA;
import X.C1263980it7;
import X.C1264990iuk;
import X.C1265480ivX;
import X.C1266670ixS;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.monitor.CacheManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FilenameFilter;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes21.dex */
public final class CacheManager {
    public final File LIZ;
    public CachedString LIZIZ;
    public CachedString LIZJ;
    public CachedString LIZLLL;
    public CachedString LJ;
    public CachedVersion LJFF;

    public final String LIZIZ(long j) {
        return LIZJ(".aid").getBefore(this.LIZ, ".aid", j);
    }

    public final String LJ(long j) {
        return LIZJ(".did").getBefore(this.LIZ, ".did", j);
    }

    public final void LJII(String str) {
        LIZJ(".aid").update(this.LIZ, ".aid", str);
    }

    public static class CachedVersion implements Serializable {
        public static final long serialVersionUID = 1;
        public long mCreateTime;
        public long mManifestCode;
        public String mName;
        public long mUpdateVersionCode;
        public long mVersionCode;

        public static CachedVersion getCurrent(File file) {
            CachedVersion cachedVersion = (CachedVersion) C0HKA.LIZ(new File(file, "current.ver"));
            if (cachedVersion == null) {
                return new CachedVersion();
            }
            return cachedVersion;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public X.C1266670ixS getAfter(java.io.File r19, long r20) {
            /*
                r18 = this;
                r3 = r18
                long r1 = r3.mCreateTime
                r8 = 0
                int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
                r10 = 0
                if (r0 == 0) goto L10
                int r0 = (r20 > r1 ? 1 : (r20 == r1 ? 0 : -1))
                if (r0 <= 0) goto L10
                return r10
            L10:
                long r11 = r3.mVersionCode
                int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
                if (r0 == 0) goto L26
                java.lang.String r2 = r3.mName
                if (r2 == 0) goto L26
                X.0ixS r10 = new X.0ixS
                long r13 = r3.mUpdateVersionCode
                long r0 = r3.mManifestCode
                r15 = r0
                r17 = r2
                r10.<init>(r11, r13, r15, r17)
            L26:
                java.lang.String r6 = ".ver"
                r0 = r19
                java.io.File[] r5 = com.bytedance.crash.monitor.CacheManager.LJFF(r0, r6)
                if (r5 == 0) goto L63
                int r4 = r5.length
                r3 = 0
            L32:
                if (r3 >= r4) goto L63
                r7 = r5[r3]
                long r1 = com.bytedance.crash.monitor.CacheManager.LIZLLL(r7, r6)
                int r0 = (r20 > r1 ? 1 : (r20 == r1 ? 0 : -1))
                if (r0 >= 0) goto L5c
                java.lang.Object r1 = X.C0HKA.LIZ(r7)
                com.bytedance.crash.monitor.CacheManager$CachedVersion r1 = (com.bytedance.crash.monitor.CacheManager.CachedVersion) r1
                if (r1 == 0) goto L5f
                java.lang.String r2 = r1.mName
                if (r2 == 0) goto L5f
                long r11 = r1.mVersionCode
                int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
                if (r0 == 0) goto L5f
                X.0ixS r10 = new X.0ixS
                long r13 = r1.mUpdateVersionCode
                long r0 = r1.mManifestCode
                r15 = r0
                r17 = r2
                r10.<init>(r11, r13, r15, r17)
            L5c:
                int r3 = r3 + 1
                goto L32
            L5f:
                com.bytedance.crash.util.FileUtils.deleteFile(r7)
                goto L5c
            L63:
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.crash.monitor.CacheManager.CachedVersion.getAfter(java.io.File, long):X.0ixS");
        }

        public C1266670ixS getBefore(File file, long j) {
            String str;
            if (j != 0) {
                long j2 = this.mCreateTime;
                if (j2 == 0 || j <= j2) {
                    File[] fileArrLJFF = CacheManager.LJFF(file, ".ver");
                    if (fileArrLJFF != null) {
                        for (File file2 : fileArrLJFF) {
                            if (j > CacheManager.LIZLLL(file2, ".ver")) {
                                CachedVersion cachedVersion = (CachedVersion) C0HKA.LIZ(file2);
                                if (cachedVersion != null && (str = cachedVersion.mName) != null) {
                                    long j3 = cachedVersion.mVersionCode;
                                    if (j3 != 0) {
                                        long j4 = cachedVersion.mUpdateVersionCode;
                                        if (j4 != 0) {
                                            return new C1266670ixS(j3, j4, cachedVersion.mManifestCode, str);
                                        }
                                    }
                                }
                                FileUtils.deleteFile(file2);
                            }
                        }
                        return null;
                    }
                    return null;
                }
            }
            return new C1266670ixS(this.mVersionCode, this.mUpdateVersionCode, this.mManifestCode, this.mName);
        }

        public void update(File file, long j, long j2, long j3, String str) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str2 = this.mName;
            if (str2 != null && this.mVersionCode != 0) {
                if (str2.equals(str) && this.mVersionCode == j && j3 == this.mManifestCode && this.mUpdateVersionCode == j2) {
                    return;
                }
                C1264990iuk.LIZ().getClass();
                CacheManager.LIZ(file, ".ver");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.mCreateTime);
                sb.append(".ver");
                C0HKA.LIZIZ(new File(file, StringBuilderCache.release(sb)), this);
            } else {
                C1264990iuk.LIZ().getClass();
            }
            this.mName = str;
            this.mVersionCode = j;
            this.mUpdateVersionCode = j2;
            this.mCreateTime = jCurrentTimeMillis;
            this.mManifestCode = j3;
            C0HKA.LIZIZ(new File(file, "current.ver"), this);
        }
    }

    public CacheManager(File file) {
        this.LIZ = C1265480ivX.LIZIZ(file, "params");
    }

    public final long LJI(long j) {
        String before = LIZJ(".uid").getBefore(this.LIZ, ".uid", j);
        if (before != null) {
            try {
                return Long.decode(before).longValue();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.mon.cac15", "gusid", "java/lang/Throwable", ProfileManager.VERSION);
                C1263980it7.LIZLLL(th);
                return 0L;
            }
        }
        return 0L;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final CachedString LIZJ(String str) {
        switch (str.hashCode()) {
            case 1466958:
                if (str.equals(".aid")) {
                    if (this.LIZLLL == null) {
                        this.LIZLLL = CachedString.getCurrent(this.LIZ, str);
                    }
                    return this.LIZLLL;
                }
                break;
            case 1468859:
                if (str.equals(".chn")) {
                }
                break;
            case 1469841:
                if (str.equals(".did")) {
                    if (this.LIZIZ == null) {
                        this.LIZIZ = CachedString.getCurrent(this.LIZ, str);
                    }
                    return this.LIZIZ;
                }
                break;
            case 1486178:
                if (str.equals(".uid")) {
                    if (this.LJ == null) {
                        this.LJ = CachedString.getCurrent(this.LIZ, str);
                    }
                    return this.LJ;
                }
                break;
        }
        if (this.LIZJ == null) {
            this.LIZJ = CachedString.getCurrent(this.LIZ, ".chn");
        }
        return this.LIZJ;
    }

    public CacheManager(File file, String str) {
        this.LIZ = C1265480ivX.LIZIZ(C1265480ivX.LIZIZ(file, "params"), str);
    }

    public static File[] LJFF(File file, final String str) {
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: X.0ixE
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str2) {
                if (str2.endsWith(str) && !str2.startsWith("current")) {
                    return true;
                }
                return false;
            }
        });
        if (fileArrListFiles != null) {
            Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: X.0iwI
                @Override // java.util.Comparator
                public final int compare(File file2, File file3) {
                    return Long.compare(CacheManager.LIZLLL(file3, str), CacheManager.LIZLLL(file2, str));
                }
            });
        }
        return fileArrListFiles;
    }

    public static class CachedString implements Serializable {
        public static final long serialVersionUID = 1;
        public long mCreateTime;
        public String mValue;

        public static CachedString getCurrent(File file, String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current");
            sb.append(str);
            CachedString cachedString = (CachedString) C0HKA.LIZ(new File(file, StringBuilderCache.release(sb)));
            if (cachedString == null) {
                return new CachedString();
            }
            return cachedString;
        }

        public String getBefore(File file, String str, long j) {
            String str2;
            String str3;
            if (j != 0) {
                long j2 = this.mCreateTime;
                if (j2 == 0 || j <= j2) {
                    File[] fileArrLJFF = CacheManager.LJFF(file, str);
                    if (fileArrLJFF == null) {
                        return this.mValue;
                    }
                    for (File file2 : fileArrLJFF) {
                        if (j > CacheManager.LIZLLL(file2, str)) {
                            CachedString cachedString = (CachedString) C0HKA.LIZ(file2);
                            if (cachedString != null && (str3 = cachedString.mValue) != null) {
                                return str3;
                            }
                            FileUtils.deleteFile(file2);
                        }
                    }
                    for (int length = fileArrLJFF.length - 1; length >= 0; length--) {
                        CachedString cachedString2 = (CachedString) C0HKA.LIZ(fileArrLJFF[length]);
                        if (cachedString2 != null && (str2 = cachedString2.mValue) != null) {
                            return str2;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrLJFF[length]);
                    }
                    return this.mValue;
                }
            }
            return this.mValue;
        }

        public void update(File file, String str, String str2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str3 = this.mValue;
            if (str3 != null) {
                if (str3.equals(str2)) {
                    return;
                }
                CacheManager.LIZ(file, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.mCreateTime);
                sb.append(str);
                C0HKA.LIZIZ(new File(file, StringBuilderCache.release(sb)), this);
            }
            this.mValue = str2;
            this.mCreateTime = jCurrentTimeMillis;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("current");
            sb2.append(str);
            C0HKA.LIZIZ(new File(file, StringBuilderCache.release(sb2)), this);
        }
    }

    public static void LIZ(File file, String str) {
        File[] fileArrLJFF = LJFF(file, str);
        if (fileArrLJFF != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (File file2 : fileArrLJFF) {
                long jLIZLLL = LIZLLL(file2, str);
                if (jLIZLLL > jCurrentTimeMillis || jCurrentTimeMillis - jLIZLLL > 1209600000) {
                    FileUtils.deleteFile(file2);
                }
            }
        }
    }

    public static long LIZLLL(File file, String str) {
        try {
            String name = file.getName();
            return Long.parseLong(name.substring(0, name.length() - str.length()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.mon.cac15", "getCreateTime", "java/lang/Throwable", ProfileManager.VERSION);
            C1263980it7.LIZLLL(th);
            return -1L;
        }
    }

    public final void LJIIIIZZ(long j, long j2, long j3, String str) {
        if (this.LJFF == null) {
            this.LJFF = CachedVersion.getCurrent(this.LIZ);
        }
        this.LJFF.update(this.LIZ, j, j2, j3, str);
    }
}
