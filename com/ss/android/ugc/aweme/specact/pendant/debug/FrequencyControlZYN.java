package com.ss.android.ugc.aweme.specact.pendant.debug;

import X.C19920412q7;
import X.C2310591FPq;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FrequencyControlZYN implements UgDebugTextButtonViewProvider {
    public static volatile FrequencyControlZYN LIZ;

    public static FrequencyControlZYN LIZIZ() {
        if (LIZ == null) {
            synchronized (FrequencyControlZYN.class) {
                if (LIZ == null) {
                    LIZ = new FrequencyControlZYN();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String btnText() {
        return "重置频控";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String debugTitle() {
        return "挂件频控: z天内关闭过y次则n天内不展示";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String entry() {
        return "universal_pendant";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final Function0<Unit> btnClickAction() {
        return new ALambdaS881S0100000_50(this, 274);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088 A[PHI: r2
      0x0088: PHI (r2v3 int) = (r2v2 int), (r2v8 int), (r2v8 int), (r2v8 int), (r2v8 int) binds: [B:50:0x0085, B:22:0x0037, B:24:0x003d, B:26:0x0043, B:28:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008e  */
    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String infoText() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.specact.pendant.IRecommendFeedComponentService r0 = com.ss.android.ugc.aweme.feed.service.RecommendFeedComponentServiceImpl.LIZIZ()
            r1 = 0
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.feed.panel.FeedFragmentPanelServiceImpl r0 = r0.LIZ()
            if (r0 == 0) goto L8c
            X.1FQA r2 = r0.getLastFissionFeedPendantManager()
        L11:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager
            if (r0 == 0) goto L18
            r1 = r2
            com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager r1 = (com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager) r1
        L18:
            r4 = 0
            if (r1 == 0) goto L84
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting r0 = r1.c
            if (r0 == 0) goto L84
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgNewFeedPendant r0 = r0.getNewFeedPendant()
            if (r0 == 0) goto L84
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgFrequentLimit r0 = r0.getFrequentLimit()
            if (r0 == 0) goto L84
            java.lang.Integer r0 = r0.getDaysWindow()
            if (r0 == 0) goto L84
            int r2 = r0.intValue()
        L35:
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting r0 = r1.c
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgNewFeedPendant r0 = r0.getNewFeedPendant()
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgFrequentLimit r0 = r0.getFrequentLimit()
            if (r0 == 0) goto L88
            java.lang.Integer r0 = r0.getMaxClose()
            if (r0 == 0) goto L88
            int r3 = r0.intValue()
        L4f:
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting r0 = r1.c
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgNewFeedPendant r0 = r0.getNewFeedPendant()
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgFrequentLimit r0 = r0.getFrequentLimit()
            if (r0 == 0) goto L69
            java.lang.Integer r0 = r0.getDaysNoShow()
            if (r0 == 0) goto L69
            int r4 = r0.intValue()
        L69:
            if (r1 == 0) goto L75
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting r0 = r1.c
            if (r0 == 0) goto L75
            java.lang.String r5 = r0.getActivityId()
            if (r5 != 0) goto L77
        L75:
            java.lang.String r5 = ""
        L77:
            X.1FPq r1 = X.C19920412q7.LIZ
            java.lang.String r6 = ""
            boolean r0 = r1.LIZLLL(r2, r3, r4, r5, r6)
            if (r0 == 0) goto L8e
            java.lang.String r0 = "未被频控"
            return r0
        L84:
            r2 = 0
            if (r1 == 0) goto L88
            goto L35
        L88:
            r3 = 0
            if (r1 == 0) goto L69
            goto L4f
        L8c:
            r2 = r1
            goto L11
        L8e:
            com.bytedance.keva.Keva r3 = r1.LJIILIIL(r5)
            java.lang.String r2 = "not_show_before_stamp"
            r0 = -1
            long r2 = r3.getLong(r2, r0)
            java.text.SimpleDateFormat r4 = new java.text.SimpleDateFormat
            java.lang.String r0 = "yyyy-MM-dd HH:mm:ss"
            r4.<init>(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "被频控，在"
            r1.append(r0)
            java.util.Date r0 = new java.util.Date
            r0.<init>(r2)
            java.lang.String r0 = r4.format(r0)
            r1.append(r0)
            java.lang.String r0 = "前不显示挂件"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.pendant.debug.FrequencyControlZYN.infoText():java.lang.String");
    }

    public static void LIZ(String frequentLimitKey) {
        Intrinsics.checkNotNullParameter(frequentLimitKey, "frequentLimitKey");
        C2310591FPq c2310591FPq = C19920412q7.LIZ;
        Keva kevaLJIILIIL = c2310591FPq.LJIILIIL(frequentLimitKey);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("not_show_before_stamp");
        sb.append("_1");
        kevaLJIILIIL.storeLong(StringBuilderCache.release(sb), -1L);
        Keva kevaLJIILIIL2 = c2310591FPq.LJIILIIL(frequentLimitKey);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("not_show_before_stamp");
        sb2.append("_2");
        kevaLJIILIIL2.storeLong(StringBuilderCache.release(sb2), -1L);
        Keva kevaLJIILIIL3 = c2310591FPq.LJIILIIL(frequentLimitKey);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("not_show_before_stamp");
        sb3.append("_3");
        kevaLJIILIIL3.storeLong(StringBuilderCache.release(sb3), -1L);
        Keva kevaLJIILIIL4 = c2310591FPq.LJIILIIL(frequentLimitKey);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("not_show_before_stamp");
        sb4.append("_4");
        kevaLJIILIIL4.storeLong(StringBuilderCache.release(sb4), -1L);
        Keva kevaLJIILIIL5 = c2310591FPq.LJIILIIL(frequentLimitKey);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("close_limit_deadline");
        sb5.append("_1");
        kevaLJIILIIL5.storeLong(StringBuilderCache.release(sb5), -1L);
        Keva kevaLJIILIIL6 = c2310591FPq.LJIILIIL(frequentLimitKey);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("close_limit_deadline");
        sb6.append("_2");
        kevaLJIILIIL6.storeLong(StringBuilderCache.release(sb6), -1L);
        Keva kevaLJIILIIL7 = c2310591FPq.LJIILIIL(frequentLimitKey);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("close_limit_deadline");
        sb7.append("_3");
        kevaLJIILIIL7.storeLong(StringBuilderCache.release(sb7), -1L);
        Keva kevaLJIILIIL8 = c2310591FPq.LJIILIIL(frequentLimitKey);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("close_limit_deadline");
        sb8.append("_4");
        kevaLJIILIIL8.storeLong(StringBuilderCache.release(sb8), -1L);
    }
}
