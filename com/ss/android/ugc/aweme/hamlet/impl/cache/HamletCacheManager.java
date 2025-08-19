package com.ss.android.ugc.aweme.hamlet.impl.cache;

import X.AbstractC19801112So;
import X.C0HPZ;
import X.C12QW;
import X.C12SW;
import X.C12TM;
import X.C19800512Si;
import X.C19801312Sq;
import X.C19801512Ss;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class HamletCacheManager {
    public static final Map<ResType, AbstractC19801112So> LIZ;
    public static volatile boolean LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ResType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ResType[] $VALUES;
        public static final C12SW Companion;
        public static final ResType MEDIA;
        public static final ResType SAR;
        public static final ResType SC_APK_INSTALL;
        public static final ResType UNITY_AVATAR;
        public static final ResType UNITY_OTHER;
        public static final ResType UNITY_SANDBOX;
        public static final ResType UNITY_WORLD;
        public final String value;

        public static EnumEntries<ResType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ResType[] values() {
            return (ResType[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v10, types: [X.12SW] */
        static {
            ResType resType = new ResType("SAR", 0, "sar");
            SAR = resType;
            ResType resType2 = new ResType("UNITY_WORLD", 1, "unity_world");
            UNITY_WORLD = resType2;
            ResType resType3 = new ResType("MEDIA", 2, "media");
            MEDIA = resType3;
            ResType resType4 = new ResType("SC_APK_INSTALL", 3, "sc_apk_install");
            SC_APK_INSTALL = resType4;
            ResType resType5 = new ResType("UNITY_SANDBOX", 4, "unity_sandbox");
            UNITY_SANDBOX = resType5;
            ResType resType6 = new ResType("UNITY_AVATAR", 5, "unity_avatar");
            UNITY_AVATAR = resType6;
            ResType resType7 = new ResType("UNITY_OTHER", 6, "unity_other");
            UNITY_OTHER = resType7;
            ResType[] resTypeArr = {resType, resType2, resType3, resType4, resType5, resType6, resType7};
            $VALUES = resTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(resTypeArr);
            Companion = new Object() { // from class: X.12SW
            };
        }

        public static ResType valueOf(String str) {
            return (ResType) Enum.valueOf(ResType.class, str);
        }

        public ResType(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static void LIZIZ() {
        LJI();
        Iterator it = ((LinkedHashMap) LIZ).entrySet().iterator();
        while (it.hasNext()) {
            ((AbstractC19801112So) ((Map.Entry) it.next()).getValue()).LIZIZ();
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(ResType.MEDIA, new AbstractC19801112So() { // from class: X.12Su
            @Override // X.AbstractC19801112So
            public final String LJFF() {
                return "key_res_cache_data_media";
            }

            @Override // X.AbstractC19801112So
            public final long LJIIJ() {
                return 0L;
            }

            @Override // X.AbstractC19801112So
            public final String LJI() {
                return HamletCacheManager.ResType.MEDIA.getValue();
            }

            @Override // X.AbstractC19801112So
            public final File LIZJ() {
                return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C1223300hpV.LIZ()), "hamlet/media_cache");
            }

            @Override // X.AbstractC19801112So
            public final long LJIIJJI() {
                return this.LIZ * C12T3.LIZ().LJ();
            }
        });
        linkedHashMap.put(ResType.SAR, new AbstractC19801112So() { // from class: X.12Sv
            @Override // X.AbstractC19801112So
            public final String LJFF() {
                return "key_res_cache_data_sar";
            }

            @Override // X.AbstractC19801112So
            public final String LJI() {
                return HamletCacheManager.ResType.SAR.getValue();
            }

            @Override // X.AbstractC19801112So
            public final File LIZJ() {
                return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C1223300hpV.LIZ()), "hamlet/sar_res_cache");
            }

            @Override // X.AbstractC19801112So
            public final long LJIIJ() {
                return 1000 * C12T3.LIZ().LJI();
            }

            @Override // X.AbstractC19801112So
            public final long LJIIJJI() {
                return this.LIZ * C12T3.LIZ().LJFF();
            }
        });
        linkedHashMap.put(ResType.UNITY_OTHER, new AbstractC19801112So() { // from class: X.12Sz
            @Override // X.AbstractC19801112So
            public final String LJFF() {
                return "key_res_cache_data_unity_other";
            }

            @Override // X.AbstractC19801112So
            public final String LJI() {
                return HamletCacheManager.ResType.UNITY_OTHER.getValue();
            }

            @Override // X.AbstractC19801112So
            public final File LIZJ() {
                return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C1223300hpV.LIZ()), "hamlet/unity_other_cache");
            }

            @Override // X.AbstractC19801112So
            public final long LJIIJ() {
                return 1000 * C12T3.LIZ().LJIIJ();
            }

            @Override // X.AbstractC19801112So
            public final long LJIIJJI() {
                return this.LIZ * C12T3.LIZ().LJIIIZ();
            }
        });
        linkedHashMap.put(ResType.UNITY_AVATAR, new AbstractC19801112So() { // from class: X.12Sy
            @Override // X.AbstractC19801112So
            public final String LJFF() {
                return "key_res_cache_data_unity_avatar";
            }

            @Override // X.AbstractC19801112So
            public final String LJI() {
                return HamletCacheManager.ResType.UNITY_AVATAR.getValue();
            }

            @Override // X.AbstractC19801112So
            public final File LIZJ() {
                return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C1223300hpV.LIZ()), "hamlet/unity_avatar_cache");
            }

            @Override // X.AbstractC19801112So
            public final long LJIIJ() {
                return 1000 * C12T3.LIZ().LJIIIIZZ();
            }

            @Override // X.AbstractC19801112So
            public final long LJIIJJI() {
                return this.LIZ * C12T3.LIZ().LJII();
            }
        });
        linkedHashMap.put(ResType.UNITY_WORLD, new AbstractC19801112So() { // from class: X.12T0
            @Override // X.AbstractC19801112So
            public final String LJFF() {
                return "key_res_cache_data_unity_world";
            }

            @Override // X.AbstractC19801112So
            public final String LJI() {
                return HamletCacheManager.ResType.UNITY_WORLD.getValue();
            }

            @Override // X.AbstractC19801112So
            public final File LIZJ() {
                return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C1223300hpV.LIZ()), "hamlet/unity_world_cache");
            }

            @Override // X.AbstractC19801112So
            public final long LJIIJ() {
                return 1000 * C12T3.LIZ().LJIIL();
            }

            @Override // X.AbstractC19801112So
            public final long LJIIJJI() {
                return this.LIZ * C12T3.LIZ().LJIIJJI();
            }
        });
        linkedHashMap.put(ResType.UNITY_SANDBOX, new AbstractC19801112So() { // from class: X.12Sr
            @Override // X.AbstractC19801112So
            public final String LJFF() {
                return "key_sc_sandbox";
            }

            @Override // X.AbstractC19801112So
            public final String LJI() {
                return HamletCacheManager.ResType.UNITY_SANDBOX.getValue();
            }

            @Override // X.AbstractC19801112So
            public final void LIZIZ() {
                super.LIZIZ();
                HamletCacheManager.LJI();
                HamletPool.LIZ(new RunnableC19794812Qd(null, null));
            }

            @Override // X.AbstractC19801112So
            public final File LIZJ() {
                return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1223300hpV.LIZ()), "hamlet/sc_data");
            }

            @Override // X.AbstractC19801112So
            public final long LJIIJ() {
                return 1000 * C12T3.LIZ().LIZLLL();
            }

            @Override // X.AbstractC19801112So
            public final long LJIIJJI() {
                return this.LIZ * C12T3.LIZ().LIZJ();
            }

            @Override // X.AbstractC19801112So
            public final void LIZ(boolean z) {
                if (!z) {
                    super.LIZ(false);
                }
            }
        });
        linkedHashMap.put(ResType.SC_APK_INSTALL, new AbstractC19801112So() { // from class: X.12St
            @Override // X.AbstractC19801112So
            public final String LJFF() {
                return "key_apk_install";
            }

            @Override // X.AbstractC19801112So
            public final String LJI() {
                return HamletCacheManager.ResType.SC_APK_INSTALL.getValue();
            }

            @Override // X.AbstractC19801112So
            public final void LJIIL() {
                C12QW.LIZ("sc_apk_info");
            }

            @Override // X.AbstractC19801112So
            public final File LIZJ() {
                return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1223300hpV.LIZ()), "hamlet/sc_apk");
            }

            @Override // X.AbstractC19801112So
            public final long LJIIJ() {
                return 1000 * C12T3.LIZ().LIZIZ();
            }

            @Override // X.AbstractC19801112So
            public final long LJIIJJI() {
                return this.LIZ * C12T3.LIZ().LIZ();
            }

            @Override // X.AbstractC19801112So
            public final void LIZ(boolean z) {
                if (!z) {
                    super.LIZ(false);
                    C12QW.LIZ("sc_apk_info");
                }
            }
        });
        LIZ = linkedHashMap;
    }

    public static long LIZLLL() {
        LJI();
        Iterator it = ((LinkedHashMap) LIZ).entrySet().iterator();
        long jLJIIIIZZ = 0;
        while (it.hasNext()) {
            jLJIIIIZZ += ((AbstractC19801112So) ((Map.Entry) it.next()).getValue()).LJIIIIZZ();
        }
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getAllResSizeFromDir] ");
        sb.append(jLJIIIIZZ / 1048576);
        sb.append("MB");
        LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb));
        return jLJIIIIZZ;
    }

    public static void LJI() {
        if (!LIZIZ) {
            LogUtil.LIZ("HamletCacheManager", "initIfNeed");
            Iterator it = ((LinkedHashMap) LIZ).entrySet().iterator();
            while (it.hasNext()) {
                try {
                    ((AbstractC19801112So) ((Map.Entry) it.next()).getValue()).LJIIIZ();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.ca.HamletCacheManager", "lo", "java/lang/Throwable", ProfileManager.VERSION);
                    LogUtil.LIZJ("HamletCacheManager", "load failed", th);
                }
            }
        }
        LIZIZ = true;
    }

    public static void LIZJ() {
        LJI();
        Iterator it = ((LinkedHashMap) LIZ).entrySet().iterator();
        while (it.hasNext()) {
            AbstractC19801112So abstractC19801112So = (AbstractC19801112So) ((Map.Entry) it.next()).getValue();
            abstractC19801112So.getClass();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C19801312Sq c19801312Sq = abstractC19801112So.LIZIZ;
                if (c19801312Sq == null) {
                    continue;
                } else if (!c19801312Sq.LIZ().isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList.addAll(c19801312Sq.LIZ());
                    Lazy lazy = LogUtil.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(abstractC19801112So.LJI());
                    sb.append("@[clearCacheLFU] maxLiveTimeMs:");
                    sb.append(abstractC19801112So.LJIIJ());
                    sb.append("ms");
                    LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb));
                    Iterator it2 = arrayList.iterator();
                    long jLIZIZ = 0;
                    while (it2.hasNext()) {
                        C19801512Ss c19801512Ss = (C19801512Ss) it2.next();
                        File fileLIZLLL = abstractC19801112So.LIZLLL(c19801512Ss.LIZ());
                        if (fileLIZLLL.exists() && System.currentTimeMillis() - c19801512Ss.LIZJ() > abstractC19801112So.LJIIJ()) {
                            synchronized (c19801312Sq) {
                                c19801312Sq.LIZ().remove(c19801512Ss);
                                c19801312Sq.LJII(c19801312Sq.LIZLLL() - c19801512Ss.LIZIZ());
                            }
                            C0HPZ.LIZJ(fileLIZLLL);
                            arrayList2.add(c19801512Ss);
                            jLIZIZ += c19801512Ss.LIZIZ();
                            C19801312Sq c19801312Sq2 = abstractC19801112So.LIZIZ;
                            if (c19801312Sq2 != null) {
                                c19801312Sq2.LJFF(System.currentTimeMillis());
                            }
                            Lazy lazy2 = LogUtil.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(abstractC19801112So.LJI());
                            sb2.append("@[clearCacheLFU] delete cache:");
                            sb2.append(c19801512Ss.LIZ());
                            sb2.append(",size: ");
                            sb2.append(c19801512Ss.LIZIZ());
                            sb2.append(",lastTime:");
                            sb2.append(c19801512Ss.LIZJ());
                            LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb2));
                        }
                    }
                    abstractC19801112So.LJIILIIL();
                    C12TM.LIZ("clearCacheLFU", abstractC19801112So.LJI(), C19800512Si.LIZLLL(arrayList2));
                    Lazy lazy3 = LogUtil.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(abstractC19801112So.LJI());
                    sb3.append("@[clearCacheLFU] delete Size:");
                    sb3.append(jLIZIZ);
                    sb3.append(",cost:");
                    sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb3.append("ms");
                    LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(abstractC19801112So.LJI());
                    sb4.append("@clearCacheLFU:");
                    sb4.append(arrayList2.size());
                    LogUtil.LIZ("storage", StringBuilderCache.release(sb4));
                } else if (System.currentTimeMillis() - c19801312Sq.LIZIZ() > abstractC19801112So.LJIIJ()) {
                    File fileLJII = abstractC19801112So.LJII();
                    if (fileLJII.exists()) {
                        C0HPZ.LIZIZ(fileLJII);
                    }
                    C12QW.LIZ(abstractC19801112So.LJFF());
                    abstractC19801112So.LJIIL();
                    abstractC19801112So.LIZIZ = new C19801312Sq(1, 0L, 0L, 0L, new ArrayList(), 0L);
                    Lazy lazy4 = LogUtil.LIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(abstractC19801112So.LJI());
                    sb5.append("@[clearCacheLFU] delete all cache");
                    LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb5));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.ca.met3.CacheMeta", "clearCacheLFU", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy5 = LogUtil.LIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(abstractC19801112So.LJI());
                sb6.append("@[clearCacheLFU] error:");
                sb6.append(th.getMessage());
                LogUtil.LIZIZ("HamletCacheManager", StringBuilderCache.release(sb6));
                WorldTechMonitor.monitorException("CacheMeta_clearCacheLFU", th.getMessage());
            }
        }
    }

    public static File LJFF(ResType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LJI();
        Object obj = ((LinkedHashMap) LIZ).get(type);
        Intrinsics.checkNotNull(obj);
        return ((AbstractC19801112So) obj).LJII();
    }

    public static void LIZ(boolean z) {
        LJI();
        Iterator it = ((LinkedHashMap) LIZ).entrySet().iterator();
        while (it.hasNext()) {
            ((AbstractC19801112So) ((Map.Entry) it.next()).getValue()).LIZ(z);
        }
    }

    public static void LJIIIIZZ(ResType type) {
        C19801312Sq c19801312Sq;
        Intrinsics.checkNotNullParameter(type, "type");
        LJI();
        AbstractC19801112So abstractC19801112So = (AbstractC19801112So) ((LinkedHashMap) LIZ).get(type);
        if (abstractC19801112So != null && (c19801312Sq = abstractC19801112So.LIZIZ) != null) {
            c19801312Sq.LJI(System.currentTimeMillis());
            abstractC19801112So.LJIILIIL();
        }
    }

    public static void LJII(String filePath, ResType type) {
        List<C19801512Ss> listLIZ;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(type, "type");
        LJI();
        AbstractC19801112So abstractC19801112So = (AbstractC19801112So) ((LinkedHashMap) LIZ).get(type);
        if (abstractC19801112So != null) {
            try {
                Object obj = null;
                String strSubstringAfterLast$default = StringsKt__StringsKt.substringAfterLast$default(filePath, "/", (String) null, 2, (Object) null);
                C19801312Sq c19801312Sq = abstractC19801112So.LIZIZ;
                if (c19801312Sq != null && (listLIZ = c19801312Sq.LIZ()) != null) {
                    Iterator<T> it = listLIZ.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((C19801512Ss) next).LIZ(), strSubstringAfterLast$default)) {
                            obj = next;
                            break;
                        }
                    }
                    C19801512Ss c19801512Ss = (C19801512Ss) obj;
                    if (c19801512Ss != null) {
                        C19801312Sq c19801312Sq2 = abstractC19801112So.LIZIZ;
                        if (c19801312Sq2 != null) {
                            synchronized (c19801312Sq2) {
                                c19801312Sq2.LIZ().remove(c19801512Ss);
                                c19801312Sq2.LJII(c19801312Sq2.LIZLLL() - abstractC19801112So.LIZLLL(strSubstringAfterLast$default).length());
                            }
                            C0HPZ.LIZJ(new File(filePath));
                        }
                        abstractC19801112So.LJIILIIL();
                        Lazy lazy = LogUtil.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(abstractC19801112So.LJI());
                        sb.append("@[removeCache] ");
                        sb.append(filePath);
                        LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.ca.met3.CacheMeta", "remca", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy2 = LogUtil.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(abstractC19801112So.LJI());
                sb2.append("@[removeCache] error:");
                sb2.append(th.getMessage());
                LogUtil.LIZIZ("HamletCacheManager", StringBuilderCache.release(sb2));
                WorldTechMonitor.monitorException("CacheMeta_removeCache", th.getMessage());
            }
        }
    }

    public static void LJIIIZ(String str, String filePath, ResType type) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(type, "type");
        LJI();
        AbstractC19801112So abstractC19801112So = (AbstractC19801112So) ((LinkedHashMap) LIZ).get(type);
        if (abstractC19801112So != null) {
            abstractC19801112So.LJIILJJIL(StringsKt__StringsKt.substringAfterLast$default(filePath, "/", (String) null, 2, (Object) null), str);
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(abstractC19801112So.LJI());
            sb.append("@[useCache] ");
            sb.append(filePath);
            LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb));
        }
    }

    public static File LJ(String url, String str, String str2, ResType type) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        LJI();
        Object obj = ((LinkedHashMap) LIZ).get(type);
        Intrinsics.checkNotNull(obj);
        AbstractC19801112So abstractC19801112So = (AbstractC19801112So) obj;
        abstractC19801112So.getClass();
        return new File(abstractC19801112So.LJII(), AbstractC19801112So.LJ(url, str, str2));
    }

    public static void LJIIJ(String str, String url, String str2, String str3, ResType type) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        LJI();
        Object obj = ((LinkedHashMap) LIZ).get(type);
        Intrinsics.checkNotNull(obj);
        AbstractC19801112So abstractC19801112So = (AbstractC19801112So) obj;
        abstractC19801112So.getClass();
        abstractC19801112So.LJIILJJIL(AbstractC19801112So.LJ(url, str2, str3), str);
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(abstractC19801112So.LJI());
        sb.append("@[useCache] ");
        sb.append(str3);
        sb.append(": ");
        sb.append(url);
        LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb));
    }
}
