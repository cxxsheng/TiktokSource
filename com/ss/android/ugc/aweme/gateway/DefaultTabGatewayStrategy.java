package com.ss.android.ugc.aweme.gateway;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import java.util.LinkedHashMap;

/* loaded from: classes42.dex */
public final class DefaultTabGatewayStrategy implements ITabGatewayStrategy {
    public static volatile DefaultTabGatewayStrategy LIZ;

    public static DefaultTabGatewayStrategy LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultTabGatewayStrategy.class) {
                if (LIZ == null) {
                    LIZ = new DefaultTabGatewayStrategy();
                }
            }
        }
        return LIZ;
    }

    public static Object LIZLLL(Object obj) {
        if (obj == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (obj instanceof IPushParamsManager.Params) {
            IPushParamsManager.Params params = (IPushParamsManager.Params) obj;
            linkedHashMap.put("gdLabel", params.getGdLabel());
            linkedHashMap.put("originUri", params.getOriginUri());
            linkedHashMap.put("isFromPush", Boolean.valueOf(params.isFromPush()));
            linkedHashMap.put("isFromMultiAccountPush", Boolean.valueOf(params.isFromMultiAccountPush()));
            linkedHashMap.put("pushType", params.getPushType());
            linkedHashMap.put(Scene.SCENE_SERVICE, params.getScene());
        }
        if (!linkedHashMap.isEmpty()) {
            return linkedHashMap;
        }
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0008 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(java.util.Map r9, java.util.Map r10) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.gateway.DefaultTabGatewayStrategy.LIZJ(java.util.Map, java.util.Map):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ef A[PHI: r1
      0x00ef: PHI (r1v27 java.lang.String) = (r1v7 java.lang.String), (r1v28 java.lang.String) binds: [B:35:0x00ed, B:33:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f5 A[PHI: r1
      0x00f5: PHI (r1v26 java.lang.String) = (r1v7 java.lang.String), (r1v27 java.lang.String) binds: [B:35:0x00ed, B:37:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0149 A[Catch: all -> 0x018c, TryCatch #2 {all -> 0x018c, blocks: (B:53:0x0134, B:54:0x0143, B:56:0x0149, B:58:0x0159, B:66:0x0188, B:61:0x015f, B:62:0x016f, B:64:0x0175, B:65:0x0184), top: B:88:0x0134 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01de  */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.HashMap, java.util.LinkedHashMap] */
    @Override // com.ss.android.ugc.aweme.gateway.ITabGatewayStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.gateway.TabRouteConfig r21, java.lang.String r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.gateway.DefaultTabGatewayStrategy.LIZ(com.ss.android.ugc.aweme.gateway.TabRouteConfig, java.lang.String, boolean):boolean");
    }
}
