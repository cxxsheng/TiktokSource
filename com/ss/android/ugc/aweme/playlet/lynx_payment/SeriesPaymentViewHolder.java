package com.ss.android.ugc.aweme.playlet.lynx_payment;

import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.hunter.HunterCardViewHolder;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCoverModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SeriesPaymentViewHolder extends HunterCardViewHolder {
    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder
    public final FrameLayout LJLJI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.gqs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            r3 = this;
            java.lang.String r0 = r3.eventType
            boolean r0 = X.C09EF.LIZIZ(r0)
            r2 = 0
            if (r0 == 0) goto L2c
            if (r4 == 0) goto L38
            boolean r1 = r4.isForwardAweme()
            r0 = 1
            if (r1 != r0) goto L2e
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r0 = r3.U
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJ()
            if (r0 == 0) goto L3c
            java.lang.String r1 = r0.getOperatorClzName()
        L20:
            java.lang.String r0 = "ExtDetailChatOperator"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2c
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r4.getForwardItem()
        L2c:
            if (r4 == 0) goto L38
        L2e:
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r4.getVideoControl()
            if (r0 == 0) goto L38
            r0.showProgressBar = r2
            r0.draftProgressBar = r2
        L38:
            super.bind(r4)
            return
        L3c:
            r1 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.lynx_payment.SeriesPaymentViewHolder.bind(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder
    public final QUIModule LJLJL(FeedPlayerModule playerModule, FeedCoverModule coverModule) {
        Intrinsics.checkNotNullParameter(playerModule, "playerModule");
        Intrinsics.checkNotNullParameter(coverModule, "coverModule");
        View mQuickRoot = this.F;
        Intrinsics.checkNotNullExpressionValue(mQuickRoot, "mQuickRoot");
        String eventType = this.eventType;
        Intrinsics.checkNotNullExpressionValue(eventType, "eventType");
        return new SeriesPaymentUiModule(mQuickRoot, eventType, playerModule, coverModule);
    }
}
