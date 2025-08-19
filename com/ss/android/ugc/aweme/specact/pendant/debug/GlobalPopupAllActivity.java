package com.ss.android.ugc.aweme.specact.pendant.debug;

import com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider;

/* loaded from: classes37.dex */
public final class GlobalPopupAllActivity implements UgDebugTextInfoViewProvider {
    public static volatile GlobalPopupAllActivity LIZ;

    public static GlobalPopupAllActivity LIZ() {
        if (LIZ == null) {
            synchronized (GlobalPopupAllActivity.class) {
                if (LIZ == null) {
                    LIZ = new GlobalPopupAllActivity();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String debugTitle() {
        return "当前下发的活动列表";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String entry() {
        return "global_popup";
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055 A[PHI: r11
      0x0055: PHI (r11v2 java.lang.String) = (r11v0 java.lang.String), (r11v3 java.lang.String) binds: [B:20:0x0053, B:18:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String infoText() {
        /*
            r14 = this;
            java.lang.String r0 = "douyin_global_popup"
            java.util.ArrayList r1 = com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK.getEntranceAllData(r0)
            java.text.SimpleDateFormat r7 = new java.text.SimpleDateFormat
            java.lang.String r0 = "yyyy-MM-dd HH:mm:ss"
            r7.<init>(r0)
            if (r1 == 0) goto Lb5
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r1.iterator()
        L18:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2f
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean r0 = (com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean) r0
            if (r0 == 0) goto L18
            boolean r0 = r0.LJIIIZ
            if (r0 != 0) goto L18
            r3.add(r1)
            goto L18
        L2f:
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r0)
            r6.<init>(r0)
            java.util.Iterator r13 = r3.iterator()
        L3e:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto Laf
            java.lang.Object r12 = r13.next()
            com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean r12 = (com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean) r12
            java.lang.String r10 = ""
            if (r12 == 0) goto L52
            java.lang.String r11 = r12.LIZIZ
            if (r11 != 0) goto L55
        L52:
            r11 = r10
            if (r12 == 0) goto L5a
        L55:
            java.lang.String r0 = r12.LIZJ
            if (r0 == 0) goto L5a
            r10 = r0
        L5a:
            java.util.Date r3 = new java.util.Date
            r4 = 0
            if (r12 == 0) goto Lac
            long r8 = r12.LIZLLL
        L62:
            r0 = 1000(0x3e8, float:1.401E-42)
            long r1 = (long) r0
            long r8 = r8 * r1
            r3.<init>(r8)
            java.lang.String r3 = r7.format(r3)
            java.util.Date r0 = new java.util.Date
            if (r12 == 0) goto L73
            long r4 = r12.LJ
        L73:
            long r4 = r4 * r1
            r0.<init>(r4)
            java.lang.String r2 = r7.format(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "\n活动id="
            r1.append(r0)
            r1.append(r11)
            r0 = 45
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = ", 时间范围=["
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", "
            r1.append(r0)
            r1.append(r2)
            r0 = 93
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.add(r0)
            goto L3e
        Lac:
            r8 = 0
            goto L62
        Laf:
            java.lang.String r0 = r6.toString()
            if (r0 != 0) goto Lb7
        Lb5:
            java.lang.String r0 = "动态setting中没有活动"
        Lb7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.pendant.debug.GlobalPopupAllActivity.infoText():java.lang.String");
    }
}
