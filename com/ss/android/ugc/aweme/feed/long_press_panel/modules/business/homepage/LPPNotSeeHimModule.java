package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.InterfaceC841560Wt5;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPConfigSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPNotSeeHimModule extends LongPressPanelAbsModule {
    public final LPPConfigSpace g = LPPConfigSpace.PRIORITY_BLOCK_AUTHOR;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPNotSeeHimModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(params, "params");
        LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
        Aweme aweme = getAweme();
        VideoItemParams videoItemParamsLJII = params.LJII();
        if (videoItemParamsLJII != null) {
            feedParamLJJ = videoItemParamsLJII.LJJ();
        } else {
            feedParamLJJ = null;
        }
        String enterFrom = getEnterFrom();
        longPressPanelUtils.getClass();
        if (LongPressPanelUtils.LJJI(enterFrom, feedParamLJJ, aweme)) {
            return 0;
        }
        return 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJJIJ(android.content.Context r6, android.view.ViewGroup r7) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.Lazy<java.lang.Integer> r0 = com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView.q
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r5.LJIL()
            com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView r4 = X.C841600Wt9.LIZ(r6, r0)
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r5.LJIL()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            r3 = 0
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
            if (r0 == 0) goto L51
            int r0 = r0.userNotSee
            r2 = 1
            if (r0 != r2) goto L51
        L25:
            X.1164 r0 = X.AnonymousClass1164.LIZIZ
            X.10Wn r1 = r0.LJIJI()
            com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r0 = r5.LJIL()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
        L39:
            java.lang.String r0 = r1.LJFF(r0)
            r4.e2(r0)
            r0 = 2131242502(0x7f082e06, float:1.8101397E38)
            r4.T1(r0, r3)
            X.0eKR r0 = new X.0eKR
            r0.<init>()
            r4.a2(r2, r0)
            return r4
        L4f:
            r0 = 0
            goto L39
        L51:
            r2 = 0
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPNotSeeHimModule.LJJIJ(android.content.Context, android.view.ViewGroup):android.view.View");
    }
}
