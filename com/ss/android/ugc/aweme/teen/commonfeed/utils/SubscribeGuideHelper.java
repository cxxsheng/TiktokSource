package com.ss.android.ugc.aweme.teen.commonfeed.utils;

import X.C1305620jyH;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchUtilsKt;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class SubscribeGuideHelper {
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static String LIZIZ;
    public static boolean LIZJ;

    public static void LIZIZ() {
        if (!C1305620jyH.LIZIZ.hasLogin()) {
            LIZJ = false;
        } else {
            TeenLaunchUtilsKt.LIZ(AFLambdaS326S0000000_28.get$arr$(565));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r15) throws java.text.ParseException {
        /*
            java.util.ArrayList<java.lang.String> r2 = com.ss.android.ugc.aweme.teen.commonfeed.utils.SubscribeGuideHelper.LIZ
            r1 = 0
            if (r15 == 0) goto Lf
            com.ss.android.ugc.aweme.profile.model.User r0 = r15.getAuthor()
            if (r0 == 0) goto Lf
            java.lang.String r1 = r0.getUid()
        Lf:
            boolean r0 = r2.contains(r1)
            r7 = 0
            if (r0 != 0) goto Lcc
            X.0jyH r0 = X.C1305620jyH.LIZIZ
            com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf r0 = r0.getTeenUserCopy()
            if (r0 == 0) goto L26
            int r1 = r0.getMinorSubscribingCount()
            r0 = 20
            if (r1 >= r0) goto Lcc
        L26:
            if (r15 == 0) goto L2c
            com.ss.android.ugc.aweme.teen.TeenBottomBar r0 = r15.teenBottomBar
            if (r0 != 0) goto Lcc
        L2c:
            java.lang.String r15 = "teen_subscribe_guide_repo"
            com.bytedance.keva.Keva r2 = com.bytedance.keva.Keva.getRepo(r15)
            r0 = 0
            java.lang.String r9 = "teen_subscribe_guide_date"
            long r13 = r2.getLong(r9, r0)
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.String r11 = "parse(...)"
            java.lang.String r12 = "format(...)"
            java.lang.String r0 = "yyyy-MM-dd HH:mm:ss"
            r8 = 1
            java.util.Calendar r5 = java.util.Calendar.getInstance()     // Catch: java.lang.Exception -> La1
            java.util.Calendar r2 = java.util.Calendar.getInstance()     // Catch: java.lang.Exception -> La1
            java.text.SimpleDateFormat r10 = new java.text.SimpleDateFormat     // Catch: java.lang.Exception -> La1
            r10.<init>(r0)     // Catch: java.lang.Exception -> La1
            java.text.SimpleDateFormat r6 = new java.text.SimpleDateFormat     // Catch: java.lang.Exception -> La1
            r6.<init>(r0)     // Catch: java.lang.Exception -> La1
            java.lang.Long r0 = java.lang.Long.valueOf(r13)     // Catch: java.lang.Exception -> La1
            java.lang.String r1 = r10.format(r0)     // Catch: java.lang.Exception -> La1
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r12)     // Catch: java.lang.Exception -> La1
            java.lang.Long r0 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Exception -> La1
            java.lang.String r0 = r6.format(r0)     // Catch: java.lang.Exception -> La1
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r12)     // Catch: java.lang.Exception -> La1
            java.util.Date r1 = r10.parse(r1)     // Catch: java.lang.Exception -> La1
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r11)     // Catch: java.lang.Exception -> La1
            java.util.Date r0 = r6.parse(r0)     // Catch: java.lang.Exception -> La1
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r11)     // Catch: java.lang.Exception -> La1
            r5.setTime(r1)     // Catch: java.lang.Exception -> La1
            r2.setTime(r0)     // Catch: java.lang.Exception -> La1
            int r1 = r5.get(r7)     // Catch: java.lang.Exception -> La1
            int r0 = r2.get(r7)     // Catch: java.lang.Exception -> La1
            if (r1 != r0) goto Lb0
            int r1 = r5.get(r8)     // Catch: java.lang.Exception -> La1
            int r0 = r2.get(r8)     // Catch: java.lang.Exception -> La1
            if (r1 != r0) goto Lb0
            r0 = 6
            int r1 = r5.get(r0)     // Catch: java.lang.Exception -> La1
            int r0 = r2.get(r0)     // Catch: java.lang.Exception -> La1
            if (r1 != r0) goto Lb0
            goto Lb2
        La1:
            r6 = move-exception
            java.lang.String r5 = "c.s.a.u.aw.te.ba.ut.dat42"
            java.lang.String r2 = "issamda"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r6)
        Lb0:
            r0 = 0
            goto Lb3
        Lb2:
            r0 = 1
        Lb3:
            java.lang.String r2 = "teen_subscribe_guide_count"
            if (r0 == 0) goto Lcd
            com.bytedance.keva.Keva r0 = com.bytedance.keva.Keva.getRepo(r15)
            int r0 = r0.getInt(r2, r7)
            int r1 = r0 + 1
            r0 = 3
            if (r1 > r0) goto Lcc
            com.bytedance.keva.Keva r0 = com.bytedance.keva.Keva.getRepo(r15)
            r0.storeInt(r2, r1)
        Lcb:
            r7 = 1
        Lcc:
            return r7
        Lcd:
            com.bytedance.keva.Keva r0 = com.bytedance.keva.Keva.getRepo(r15)
            r0.storeLong(r9, r3)
            com.bytedance.keva.Keva r0 = com.bytedance.keva.Keva.getRepo(r15)
            r0.storeInt(r2, r8)
            goto Lcb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.utils.SubscribeGuideHelper.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
