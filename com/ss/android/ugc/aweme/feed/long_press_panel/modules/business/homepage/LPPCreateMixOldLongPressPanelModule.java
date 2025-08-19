package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.InterfaceC841560Wt5;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;

/* loaded from: classes18.dex */
public final class LPPCreateMixOldLongPressPanelModule extends LongPressPanelAbsModule {
    public final LPPFeedbackAndControlSpace g = LPPFeedbackAndControlSpace.PRIORITY_CREATE_MIX_OLD;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPCreateMixOldLongPressPanelModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3  */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJIII(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r7) {
        /*
            r6 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r6.getAweme()
            r5 = 8
            if (r4 != 0) goto Le
            return r5
        Le:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto Lca
            int r0 = r0.getMixCreatePermission()
        L1c:
            r3 = 1
            if (r0 != 0) goto Lc7
            r2 = 1
        L20:
            java.lang.String r1 = r7.h
            java.lang.String r0 = "from_profile_self"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L36
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r4.getMixInfo()
            if (r0 == 0) goto L37
            boolean r0 = X.C1694890u68.LIZJ(r0)
            if (r0 != r3) goto L37
        L36:
            return r5
        L37:
            int r1 = r4.getAwemeType()
            r0 = 13
            if (r1 == r0) goto L36
            boolean r0 = r4.isStory()
            if (r0 != 0) goto L36
            com.bytedance.ies.ugc.aweme.photos.service.PhotosService r0 = com.bytedance.ies.ugc.aweme.photos.service.PhotosService.LIZIZ
            com.bytedance.ies.ugc.aweme.photos.service.ISlidesService r0 = r0.LJJJ()
            boolean r0 = r0.isSlides(r4)
            if (r0 != 0) goto L36
            boolean r0 = r4.isMeteor()
            if (r0 != 0) goto L36
            boolean r0 = r4.isAwemeFromXiGua()
            if (r0 != 0) goto L36
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r4.getVideoControl()
            if (r0 == 0) goto L68
            int r0 = r0.timerStatus
            if (r0 != 0) goto L68
            return r5
        L68:
            boolean r0 = r4.isDelete()
            if (r0 != 0) goto L36
            boolean r0 = r4.isSelfSee()
            if (r0 != 0) goto L36
            boolean r0 = r4.isProhibited()
            if (r0 != 0) goto L36
            boolean r0 = r4.isInReviewing()
            if (r0 != 0) goto L36
            com.ss.ugc.aweme.SeriesStructV2 r0 = r4.seriesInfo
            if (r0 != 0) goto L36
            boolean r0 = X.C21629519e6.LJJJJLL(r4)
            if (r0 == 0) goto L36
            if (r2 != 0) goto L36
            boolean r0 = X.C21629519e6.LJJJIL(r4)
            if (r0 != 0) goto La0
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r1.LJFF(r4)
            if (r0 != 0) goto Lc1
            boolean r0 = r1.LJJJJLI(r4)
            if (r0 != 0) goto Lc1
        La0:
            boolean r0 = X.C21629519e6.LJJJIL(r4)
            if (r0 == 0) goto Lc5
            boolean r0 = X.C1086880eHT.LIZ
            if (r0 == 0) goto Lc5
            r2 = 1
        Lab:
            boolean r0 = X.C1086670eH8.LIZ
            if (r0 == 0) goto Lc3
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r1.LJFF(r4)
            if (r0 != 0) goto Lc3
            boolean r0 = r1.LJJJJLI(r4)
            if (r0 != 0) goto Lc3
        Lbd:
            if (r2 != 0) goto Lc1
            if (r3 == 0) goto L36
        Lc1:
            r5 = 0
            return r5
        Lc3:
            r3 = 0
            goto Lbd
        Lc5:
            r2 = 0
            goto Lab
        Lc7:
            r2 = 0
            goto L20
        Lca:
            r0 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPCreateMixOldLongPressPanelModule.LJJIII(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJJIJ(android.content.Context r12, android.view.ViewGroup r13) {
        /*
            r11 = this;
            java.lang.String r0 = "context"
            r7 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.Lazy<java.lang.Integer> r0 = com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView.q
            r9 = r11
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r9.LJIL()
            com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView r1 = X.C841600Wt9.LIZ(r7, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r9.getAweme()
            r2 = 0
            r8 = 0
            if (r3 == 0) goto L8e
            java.lang.String r0 = "long_press_panel"
            int r0 = X.C1090950eO2.LIZ(r3, r0, r2)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L23:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto L35
            int r0 = r0.getMixCount()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
        L35:
            boolean r0 = X.C1086670eH8.LIZ
            r4 = 1
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r3 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.getAweme()
            boolean r0 = r3.LJFF(r0)
            if (r0 != 0) goto L8c
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.getAweme()
            boolean r0 = r3.LJJJJLI(r0)
            if (r0 != 0) goto L8c
            r6 = 1
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.LongPressPanelCreateMixGrayFixSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L82
            r1.setGrayedMode(r4)
        L62:
            if (r5 == 0) goto L7e
            int r0 = r5.intValue()
        L68:
            r1.d2(r0)
            r0 = 2131242276(0x7f082d24, float:1.810094E38)
            r1.T1(r0, r2)
            r1.f2()
            kotlin.jvm.internal.ALambdaS35S0310000_42 r5 = new kotlin.jvm.internal.ALambdaS35S0310000_42
            r10 = 2
            r5.<init>(r6, r7, r8, r9, r10)
            r9.LJJIJL(r1, r5)
            return r1
        L7e:
            r0 = 2131827237(0x7f111a25, float:1.928738E38)
            goto L68
        L82:
            java.lang.String r0 = "#57161823"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r1.I1(r0)
            goto L62
        L8c:
            r6 = 0
            goto L62
        L8e:
            r5 = r8
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPCreateMixOldLongPressPanelModule.LJJIJ(android.content.Context, android.view.ViewGroup):android.view.View");
    }
}
