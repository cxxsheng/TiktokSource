package com.bytedance.android.livesdk.user;

import java.util.HashMap;
import kotlin.jvm.JvmStatic;

/* loaded from: classes25.dex */
public final class LiveFollowExtraInfoHelper {
    public static final LiveFollowExtraInfoHelper LIZ = new LiveFollowExtraInfoHelper();

    @JvmStatic
    public static final HashMap<String, String> getFollowExtraParamsMap(int i) {
        for (LiveFollowScene liveFollowScene : LiveFollowScene.values()) {
            if (liveFollowScene.getIdentity() == i) {
                return getFollowExtraParamsMap(liveFollowScene);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f A[PHI: r7
      0x003f: PHI (r7v4 java.lang.String) = (r7v0 java.lang.String), (r7v6 java.lang.String) binds: [B:12:0x003d, B:10:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0049 A[PHI: r7
      0x0049: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:12:0x003d, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c A[PHI: r6 r7
      0x004c: PHI (r6v0 java.lang.String) = (r6v2 java.lang.String), (r6v4 java.lang.String) binds: [B:16:0x004a, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x004c: PHI (r7v1 java.lang.String) = (r7v3 java.lang.String), (r7v4 java.lang.String) binds: [B:16:0x004a, B:14:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.HashMap<java.lang.String, java.lang.String> getFollowExtraParamsMap(com.bytedance.android.livesdk.user.LiveFollowScene r10) {
        /*
            java.lang.String r0 = "followScene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = 3
            kotlin.Pair[] r3 = new kotlin.Pair[r0]
            com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper r0 = com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper.LIZ
            r0.getClass()
            int[] r1 = X.C1485370oeC.LIZ
            int r0 = r10.ordinal()
            r0 = r1[r0]
            r9 = 0
            switch(r0) {
                case 1: goto L9c;
                case 2: goto L9c;
                case 3: goto L9c;
                case 4: goto L9c;
                case 5: goto L9c;
                case 6: goto L9c;
                case 7: goto L9c;
                case 8: goto L9c;
                case 9: goto L9c;
                default: goto L19;
            }
        L19:
            X.0oeW r0 = com.bytedance.android.livesdk.user.ReportFromPreEnum.Companion
            r0.getClass()
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r1 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            com.bytedance.android.livesdk.log.filter.ILiveLogFilter r0 = r1.getFilter(r0)
            if (r0 == 0) goto L9a
            java.util.Map r1 = r0.getMap()
        L2e:
            java.lang.String r8 = ""
            if (r1 == 0) goto L3c
            java.lang.String r0 = "enter_from_merge"
            java.lang.Object r7 = r1.get(r0)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L3f
        L3c:
            r7 = r8
            if (r1 == 0) goto L49
        L3f:
            java.lang.String r0 = "enter_method"
            java.lang.Object r6 = r1.get(r0)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 != 0) goto L4c
        L49:
            r6 = r8
            if (r1 == 0) goto L57
        L4c:
            java.lang.String r0 = "action_type"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L57
            r8 = r0
        L57:
            com.bytedance.android.livesdk.user.ReportFromPreEnum[] r5 = com.bytedance.android.livesdk.user.ReportFromPreEnum.values()
            int r4 = r5.length
            r2 = 0
        L5d:
            if (r2 >= r4) goto L95
            r1 = r5[r2]
            boolean r0 = r1.match(r10, r7, r6, r8)
            if (r0 == 0) goto L92
            java.lang.String r1 = r1.getReportFromPre(r10)
        L6b:
            java.lang.String r0 = "report_from_pre"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r3[r9] = r0
            java.lang.String r1 = "report_from_label"
            java.lang.String r0 = r10.getReportFromLabel()
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 1
            r3[r0] = r1
            java.lang.String r1 = "report_from_action"
            java.lang.String r0 = r10.getReportFromAction()
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 2
            r3[r0] = r1
            java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r3)
            return r0
        L92:
            int r2 = r2 + 1
            goto L5d
        L95:
            java.lang.String r1 = r10.getReportFromPre()
            goto L6b
        L9a:
            r1 = 0
            goto L2e
        L9c:
            java.lang.String r1 = r10.getReportFromPre()
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper.getFollowExtraParamsMap(com.bytedance.android.livesdk.user.LiveFollowScene):java.util.HashMap");
    }
}
