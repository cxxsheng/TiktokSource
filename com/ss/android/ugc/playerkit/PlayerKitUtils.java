package com.ss.android.ugc.playerkit;

import X.C20050013Qh;
import X.C20059413Tx;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.playerkit.cache.DefaultVideoCacheConfig;
import com.ss.android.ugc.playerkit.cache.IVideoCacheConfig;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.model.ExCacheDir;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoFrameOffset;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PlayerKitUtils {
    public static final Map<String, Float> LIZIZ;
    public static final Map<String, Integer> LIZLLL;
    public static final Map<String, Double> LJ;
    public static final Map<String, Float> LIZ = Collections.synchronizedMap(new WeakHashMap());
    public static int LIZJ = 0;

    static {
        int i = 10;
        LIZIZ = Collections.synchronizedMap(new LinkedHashMap(i) { // from class: com.ss.android.ugc.playerkit.PlayerKitUtils.1
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry entry) {
                if (size() > 10) {
                    return true;
                }
                return false;
            }
        });
        LIZLLL = Collections.synchronizedMap(new LinkedHashMap(i) { // from class: com.ss.android.ugc.playerkit.PlayerKitUtils.2
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry entry) {
                if (size() > 10) {
                    return true;
                }
                return false;
            }
        });
        LJ = Collections.synchronizedMap(new LinkedHashMap(i) { // from class: com.ss.android.ugc.playerkit.PlayerKitUtils.3
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry entry) {
                if (size() > 10) {
                    return true;
                }
                return false;
            }
        });
    }

    public static boolean LIZLLL() {
        IVideoCacheConfig iVideoCacheConfig;
        synchronized (C20050013Qh.class) {
            if (C20050013Qh.LIZ == null) {
                IVideoCacheConfig iVideoCacheConfig2 = (IVideoCacheConfig) InjectedConfigManager.getConfig(IVideoCacheConfig.class);
                C20050013Qh.LIZ = iVideoCacheConfig2;
                if (iVideoCacheConfig2 == null) {
                    C20050013Qh.LIZ = new DefaultVideoCacheConfig();
                }
            }
            if (C20050013Qh.LIZ == null) {
                if (!C20059413Tx.LIZIZ().isDebug()) {
                    C20059413Tx.LJII().ensureNotReachHere(new Exception(), "IVideoCacheConfig getInstance NULL.");
                } else {
                    throw new RuntimeException("IVideoCacheConfig getInstance NULL.");
                }
            }
            iVideoCacheConfig = C20050013Qh.LIZ;
        }
        return iVideoCacheConfig.isDeepCleanDowngrade();
    }

    public static boolean LIZ(PlayerConfig.Type type) {
        if (!Config.getInstance().isEnableBytevc1()) {
            return false;
        }
        if (!PlayerConfig.Type.TT.equals(type) && !PlayerConfig.Type.TT_HARDWARE.equals(type)) {
            return false;
        }
        return true;
    }

    public static ExCacheDir LIZJ(String str) {
        Map<String, String> config;
        if (!TextUtils.isEmpty(str) && (config = PlayerSettingCenter.INSTANCE.getCustomCacheDirConfigExp().getConfig()) != null && config.containsKey(str)) {
            String str2 = config.get(str);
            if (!TextUtils.isEmpty(str2)) {
                for (ExCacheDir exCacheDir : ExCacheDir.values()) {
                    if (str2.equals(exCacheDir.getCacheDir())) {
                        return exCacheDir;
                    }
                }
            }
        }
        return null;
    }

    public static boolean LIZIZ(SimUrlModel simUrlModel) {
        List<String> urlList;
        if (simUrlModel == null || (urlList = simUrlModel.getUrlList()) == null || urlList.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : urlList) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        simUrlModel.setUrlList(arrayList);
        if (urlList.isEmpty() || TextUtils.isEmpty(simUrlModel.getUri())) {
            return false;
        }
        return true;
    }

    public static double LJFF(SimVideoUrlModel simVideoUrlModel) throws NumberFormatException {
        Double d;
        double d2 = -1.0d;
        if (simVideoUrlModel == null) {
            return -1.0d;
        }
        String sourceId = simVideoUrlModel.getSourceId();
        if (!TextUtils.isEmpty(sourceId) && (d = LJ.get(sourceId)) != null) {
            return d.doubleValue();
        }
        if (!TextUtils.isEmpty(simVideoUrlModel.getMeta())) {
            try {
                String strOptString = MetaInfo.from(simVideoUrlModel.getMeta()).getJson().optString("qprf", GeckoXAdapter.INVALID_BUCKET_ID);
                if (!TextUtils.isEmpty(strOptString)) {
                    d2 = Double.parseDouble(strOptString);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.pla54", "parseQualityPreference", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (!TextUtils.isEmpty(sourceId)) {
            LJ.put(sourceId, Double.valueOf(d2));
        }
        return d2;
    }

    public static int LJI(SimVideoUrlModel simVideoUrlModel) {
        Integer num;
        int iOptInt = -1;
        if (simVideoUrlModel == null) {
            return -1;
        }
        String sourceId = simVideoUrlModel.getSourceId();
        if (!TextUtils.isEmpty(sourceId) && (num = LIZLLL.get(sourceId)) != null) {
            return num.intValue();
        }
        if (!TextUtils.isEmpty(simVideoUrlModel.getMeta())) {
            try {
                JSONObject json = MetaInfo.from(simVideoUrlModel.getMeta()).getJson();
                if (json != null) {
                    iOptInt = json.optInt("video_quality", -1);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.pla54", "parseVideoQuality", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (!TextUtils.isEmpty(sourceId)) {
            LIZLLL.put(sourceId, Integer.valueOf(iOptInt));
        }
        return iOptInt;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static float LJII(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r6) throws java.lang.NumberFormatException {
        /*
            r4 = 0
            if (r6 != 0) goto L4
            return r4
        L4:
            java.lang.String r5 = r6.getSourceId()
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L1d
            java.util.Map<java.lang.String, java.lang.Float> r0 = com.ss.android.ugc.playerkit.PlayerKitUtils.LIZ
            java.lang.Object r0 = r0.get(r5)
            java.lang.Float r0 = (java.lang.Float) r0
            if (r0 == 0) goto L1d
            float r0 = r0.floatValue()
            return r0
        L1d:
            java.lang.String r0 = r6.getMeta()
            com.ss.android.ugc.playerkit.model.MetaInfo r0 = com.ss.android.ugc.playerkit.model.MetaInfo.from(r0)
            org.json.JSONObject r1 = r0.getJson()
            java.lang.String r3 = "v1.0"
            if (r1 == 0) goto L74
            java.lang.String r0 = "sr_potential"
            java.lang.String r2 = r1.optString(r0)     // Catch: java.lang.Exception -> L68
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L68
            if (r0 != 0) goto L74
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L68
            r1.<init>(r2)     // Catch: java.lang.Exception -> L68
            boolean r0 = r1.has(r3)     // Catch: java.lang.Exception -> L68
            if (r0 == 0) goto L74
            java.lang.String r2 = r1.optString(r3)     // Catch: java.lang.Exception -> L68
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L68
            if (r0 != 0) goto L74
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L68
            r1.<init>(r2)     // Catch: java.lang.Exception -> L68
            java.lang.String r0 = "score"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Exception -> L68
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L68
            if (r0 != 0) goto L74
            float r2 = java.lang.Float.parseFloat(r1)     // Catch: java.lang.Exception -> L68
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto La3
            goto L75
        L68:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.pla3.pla54"
            java.lang.String r2 = "pavisrpot"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L74:
            r2 = 0
        L75:
            X.07ou r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.getFallbackSRPotentialConfig()
            int r0 = r0.LIZIZ()
            if (r0 <= 0) goto La3
            int r1 = r6.getScCategory()
            r0 = 1
            if (r1 != r0) goto Lb3
            X.07ou r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.getFallbackSRPotentialConfig()
            float r2 = r0.LIZ()
        L8e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "server no sr potential, use fallback value "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "parseVideoSRPotential"
            X.C20101313eC.LIZ(r0, r1)
        La3:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto Lb2
            java.util.Map<java.lang.String, java.lang.Float> r1 = com.ss.android.ugc.playerkit.PlayerKitUtils.LIZ
            java.lang.Float r0 = java.lang.Float.valueOf(r2)
            r1.put(r5, r0)
        Lb2:
            return r2
        Lb3:
            X.07ou r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.getFallbackSRPotentialConfig()
            float r2 = r0.LIZLLL()
            goto L8e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.playerkit.PlayerKitUtils.LJII(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel):float");
    }

    public static int LJ(SimVideoFrameOffset[] simVideoFrameOffsetArr, int i, int i2) {
        int time;
        int frame;
        if (simVideoFrameOffsetArr == null || simVideoFrameOffsetArr.length < 1 || i < 1 || i2 < 1) {
            return -1;
        }
        int i3 = 0;
        int i4 = UserPublishActiveness.INVALID_VALUE;
        if (i == 1) {
            if (simVideoFrameOffsetArr.length < 1) {
                return -1;
            }
            int i5 = -1;
            while (true) {
                if (i3 < simVideoFrameOffsetArr.length) {
                    SimVideoFrameOffset simVideoFrameOffset = simVideoFrameOffsetArr[i3];
                    if (simVideoFrameOffset != null && (frame = simVideoFrameOffset.getFrame()) != 0) {
                        int i6 = frame - i2;
                        if (i6 == 0) {
                            break;
                        }
                        if (i6 > 0 && i6 < i4) {
                            i5 = i3;
                            i4 = i6;
                        }
                    }
                    i3++;
                } else {
                    i3 = i5;
                    break;
                }
            }
            if (i3 == -1 || i3 >= simVideoFrameOffsetArr.length) {
                return -1;
            }
            return simVideoFrameOffsetArr[i3].getOffset();
        }
        if (i != 2 || simVideoFrameOffsetArr.length < 1) {
            return -1;
        }
        int i7 = -1;
        while (true) {
            if (i3 < simVideoFrameOffsetArr.length) {
                SimVideoFrameOffset simVideoFrameOffset2 = simVideoFrameOffsetArr[i3];
                if (simVideoFrameOffset2 != null && (time = simVideoFrameOffset2.getTime()) != 0) {
                    int i8 = time - i2;
                    if (i8 == 0) {
                        break;
                    }
                    if (i8 > 0 && i8 < i4) {
                        i7 = i3;
                        i4 = i8;
                    }
                }
                i3++;
            } else {
                i3 = i7;
                break;
            }
        }
        if (i3 == -1 || i3 >= simVideoFrameOffsetArr.length) {
            return -1;
        }
        return simVideoFrameOffsetArr[i3].getOffset();
    }
}
