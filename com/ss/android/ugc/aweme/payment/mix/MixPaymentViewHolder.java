package com.ss.android.ugc.aweme.payment.mix;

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
public final class MixPaymentViewHolder extends HunterCardViewHolder {
    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder
    public final FrameLayout LJLJI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.gqs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f A[PHI: r5
      0x002f: PHI (r5v1 com.ss.android.ugc.aweme.feed.model.Aweme) = 
      (r5v0 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r5v0 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r5v5 com.ss.android.ugc.aweme.feed.model.Aweme)
     binds: [B:3:0x0007, B:13:0x0027, B:15:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031 A[PHI: r5
      0x0031: PHI (r5v3 com.ss.android.ugc.aweme.feed.model.Aweme) = (r5v1 com.ss.android.ugc.aweme.feed.model.Aweme), (r5v0 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:16:0x002f, B:6:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            r4 = this;
            java.lang.String r0 = r4.eventType
            boolean r0 = X.C09EF.LIZIZ(r0)
            r3 = 0
            if (r0 == 0) goto L2f
            if (r5 == 0) goto L3b
            boolean r1 = r5.isForwardAweme()
            r0 = 1
            if (r1 != r0) goto L31
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r0 = r4.U
            r2 = 0
            if (r0 == 0) goto L41
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJ()
            if (r0 == 0) goto L41
            java.lang.String r1 = r0.getOperatorClzName()
        L21:
            java.lang.String r0 = "ExtDetailChatOperator"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2f
            if (r5 == 0) goto L3f
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r5.getForwardItem()
        L2f:
            if (r5 == 0) goto L3b
        L31:
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r5.getVideoControl()
            if (r0 == 0) goto L3b
            r0.showProgressBar = r3
            r0.draftProgressBar = r3
        L3b:
            super.bind(r5)
            return
        L3f:
            r5 = r2
            goto L3b
        L41:
            r1 = r2
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.mix.MixPaymentViewHolder.bind(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder
    public final QUIModule LJLJL(FeedPlayerModule playerModule, FeedCoverModule coverModule) {
        Intrinsics.checkNotNullParameter(playerModule, "playerModule");
        Intrinsics.checkNotNullParameter(coverModule, "coverModule");
        View mQuickRoot = this.F;
        Intrinsics.checkNotNullExpressionValue(mQuickRoot, "mQuickRoot");
        String eventType = this.eventType;
        Intrinsics.checkNotNullExpressionValue(eventType, "eventType");
        return new MixPaymentUiModule(mQuickRoot, eventType, playerModule, coverModule);
    }
}
