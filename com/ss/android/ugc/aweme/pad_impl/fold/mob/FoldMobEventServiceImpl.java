package com.ss.android.ugc.aweme.pad_impl.fold.mob;

import com.ss.android.ugc.aweme.pad_api.fold.mob.IFoldMobEventService;

/* loaded from: classes40.dex */
public final class FoldMobEventServiceImpl implements IFoldMobEventService {
    public static volatile FoldMobEventServiceImpl LIZ;

    public static FoldMobEventServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (FoldMobEventServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FoldMobEventServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069 A[Catch: JSONException -> 0x00aa, TryCatch #0 {JSONException -> 0x00aa, blocks: (B:2:0x0000, B:4:0x000b, B:10:0x0015, B:11:0x002a, B:20:0x0049, B:22:0x0069, B:23:0x006d, B:25:0x007d, B:26:0x0081, B:27:0x0089, B:32:0x00a0), top: B:37:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007d A[Catch: JSONException -> 0x00aa, TryCatch #0 {JSONException -> 0x00aa, blocks: (B:2:0x0000, B:4:0x000b, B:10:0x0015, B:11:0x002a, B:20:0x0049, B:22:0x0069, B:23:0x006d, B:25:0x007d, B:26:0x0081, B:27:0x0089, B:32:0x00a0), top: B:37:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    @Override // com.ss.android.ugc.aweme.pad_api.fold.mob.IFoldMobEventService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(java.lang.String r6, org.json.JSONObject r7) throws org.json.JSONException {
        /*
            r5 = this;
            com.bytedance.dux.window.DuxWindowAdaptManager r0 = com.bytedance.dux.window.DuxWindowAdaptManager.INSTANCE     // Catch: org.json.JSONException -> Laa
            r0 = 0
            com.bytedance.dux.window.bean.AvailableWindowSize r0 = com.bytedance.dux.window.DuxWindowAdaptManager.LJI(r0)     // Catch: org.json.JSONException -> Laa
            int r4 = r0.LIZLLL     // Catch: org.json.JSONException -> Laa
            if (r4 <= 0) goto L12
            int r0 = r0.LIZJ     // Catch: org.json.JSONException -> Laa
            if (r0 <= 0) goto L12
            if (r7 == 0) goto L89
            goto L15
        L12:
            if (r7 == 0) goto L89
            goto L2a
        L15:
            java.lang.String r3 = "app_window_ratio"
            float r2 = (float) r0     // Catch: org.json.JSONException -> Laa
            r1 = 1120403456(0x42c80000, float:100.0)
            float r2 = r2 * r1
            float r0 = (float) r4     // Catch: org.json.JSONException -> Laa
            float r2 = r2 / r0
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r2)     // Catch: org.json.JSONException -> Laa
            float r0 = (float) r0     // Catch: org.json.JSONException -> Laa
            float r0 = r0 / r1
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch: org.json.JSONException -> Laa
            r7.put(r3, r0)     // Catch: org.json.JSONException -> Laa
        L2a:
            int r2 = com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils.LIZ()     // Catch: org.json.JSONException -> Laa
            java.lang.String r1 = "fold_status"
            java.lang.String r0 = java.lang.String.valueOf(r2)     // Catch: org.json.JSONException -> Laa
            r7.put(r1, r0)     // Catch: org.json.JSONException -> Laa
            java.lang.String r1 = "screen_mode"
            r4 = 1
            r3 = 0
            r0 = 2
            if (r2 == r4) goto L49
            if (r2 == r0) goto L48
            r0 = 3
            if (r2 == r0) goto L48
            r0 = 4
            if (r2 == r0) goto L48
            r0 = 0
            goto L49
        L48:
            r0 = 1
        L49:
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: org.json.JSONException -> Laa
            r7.put(r1, r0)     // Catch: org.json.JSONException -> Laa
            java.lang.String r1 = "fold_type"
            int r0 = com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils.LIZLLL()     // Catch: org.json.JSONException -> Laa
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: org.json.JSONException -> Laa
            r7.put(r1, r0)     // Catch: org.json.JSONException -> Laa
            int[] r2 = com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils.LJ()     // Catch: org.json.JSONException -> Laa
            java.lang.String r1 = "outside_screen_width"
            java.lang.Integer r0 = kotlin.collections.ArraysKt.getOrNull(r2, r3)     // Catch: org.json.JSONException -> Laa
            if (r0 == 0) goto L9c
            int r0 = r0.intValue()     // Catch: org.json.JSONException -> Laa
        L6d:
            float r0 = (float) r0     // Catch: org.json.JSONException -> Laa
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch: org.json.JSONException -> Laa
            r7.put(r1, r0)     // Catch: org.json.JSONException -> Laa
            java.lang.String r1 = "outside_screen_height"
            java.lang.Integer r0 = kotlin.collections.ArraysKt.getOrNull(r2, r4)     // Catch: org.json.JSONException -> Laa
            if (r0 == 0) goto L81
            int r3 = r0.intValue()     // Catch: org.json.JSONException -> Laa
        L81:
            float r0 = (float) r3     // Catch: org.json.JSONException -> Laa
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch: org.json.JSONException -> Laa
            r7.put(r1, r0)     // Catch: org.json.JSONException -> Laa
        L89:
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()     // Catch: org.json.JSONException -> Laa
            java.lang.Class<com.ss.android.ugc.aweme.local_test.LocalTestApi> r0 = com.ss.android.ugc.aweme.local_test.LocalTestApi.class
            java.lang.Object r2 = r1.getService(r0)     // Catch: org.json.JSONException -> Laa
            com.ss.android.ugc.aweme.local_test.LocalTestApi r2 = (com.ss.android.ugc.aweme.local_test.LocalTestApi) r2     // Catch: org.json.JSONException -> Laa
            boolean r0 = r2.enablePpe()     // Catch: org.json.JSONException -> Laa
            if (r0 == 0) goto Lc5
            goto L9e
        L9c:
            r0 = 0
            goto L6d
        L9e:
            if (r7 == 0) goto Lc5
            java.lang.String r1 = "ppe_env"
            java.lang.String r0 = r2.getPpeLane()     // Catch: org.json.JSONException -> Laa
            r7.put(r1, r0)     // Catch: org.json.JSONException -> Laa
            return
        Laa:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pad.fol1.mob.fol72"
            java.lang.String r2 = "oe"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "put common event error: "
            java.lang.String r0 = r4.getMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            java.lang.String r0 = "FoldMobEventServiceImpl"
            X.C109X.LIZIZ(r0, r1)
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.fold.mob.FoldMobEventServiceImpl.onEvent(java.lang.String, org.json.JSONObject):void");
    }
}
