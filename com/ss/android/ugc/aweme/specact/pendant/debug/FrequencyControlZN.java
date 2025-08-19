package com.ss.android.ugc.aweme.specact.pendant.debug;

import X.C19920412q7;
import X.C2310591FPq;
import com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public final class FrequencyControlZN implements UgDebugTextButtonViewProvider {
    public static volatile FrequencyControlZN LIZ;

    public static FrequencyControlZN LIZIZ() {
        if (LIZ == null) {
            synchronized (FrequencyControlZN.class) {
                if (LIZ == null) {
                    LIZ = new FrequencyControlZN();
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
        return "挂件频控: z天内连续展示不点击/关闭则n天内不展示";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final String entry() {
        return "universal_pendant";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    public final Function0<Unit> btnClickAction() {
        return new ALambdaS881S0100000_50(this, 273);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006f  */
    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextButtonViewProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String infoText() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.specact.pendant.IRecommendFeedComponentService r0 = com.ss.android.ugc.aweme.feed.service.RecommendFeedComponentServiceImpl.LIZIZ()
            r2 = 0
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.feed.panel.FeedFragmentPanelServiceImpl r0 = r0.LIZ()
            if (r0 == 0) goto L6d
            X.1FQA r1 = r0.getLastFissionFeedPendantManager()
        L11:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager
            if (r0 == 0) goto L18
            r2 = r1
            com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager r2 = (com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager) r2
        L18:
            r5 = 0
            if (r2 == 0) goto L69
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting r0 = r2.c
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgNewFeedPendant r0 = r0.getNewFeedPendant()
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.global.config.settings.pojo.UGFrequentLimitNoClick r0 = r0.getFrequentLimitNoClick()
            if (r0 == 0) goto L69
            java.lang.Integer r0 = r0.getDaysNoClick()
            if (r0 == 0) goto L69
            int r4 = r0.intValue()
        L35:
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting r0 = r2.c
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgNewFeedPendant r0 = r0.getNewFeedPendant()
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.global.config.settings.pojo.UGFrequentLimitNoClick r0 = r0.getFrequentLimitNoClick()
            if (r0 == 0) goto L4f
            java.lang.Integer r0 = r0.getDaysNoShow()
            if (r0 == 0) goto L4f
            int r5 = r0.intValue()
        L4f:
            java.lang.String r3 = ""
            if (r2 == 0) goto L5d
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting r0 = r2.c
            if (r0 == 0) goto L5d
            java.lang.String r2 = r0.getActivityId()
            if (r2 != 0) goto L5e
        L5d:
            r2 = r3
        L5e:
            X.1FPq r1 = X.C19920412q7.LIZ
            boolean r0 = r1.LJII(r4, r5, r2, r3)
            if (r0 == 0) goto L6f
            java.lang.String r0 = "未被频控"
            return r0
        L69:
            r4 = 0
            if (r2 == 0) goto L4f
            goto L35
        L6d:
            r1 = r2
            goto L11
        L6f:
            com.bytedance.keva.Keva r3 = r1.LJIILIIL(r2)
            java.lang.String r2 = "frequent_limit_no_click_stamp"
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.specact.pendant.debug.FrequencyControlZN.infoText():java.lang.String");
    }

    public static void LIZ(String str) {
        C2310591FPq c2310591FPq = C19920412q7.LIZ;
        c2310591FPq.LJIILIIL(str).storeLong("frequent_limit_no_click_stamp_1", -1L);
        c2310591FPq.LJIILIIL(str).storeLong("frequent_limit_no_click_stamp_2", -1L);
        c2310591FPq.LJIILIIL(str).storeLong("frequent_limit_no_click_stamp_3", -1L);
        c2310591FPq.LJIILIIL(str).storeLong("frequent_limit_no_click_stamp_4", -1L);
    }
}
