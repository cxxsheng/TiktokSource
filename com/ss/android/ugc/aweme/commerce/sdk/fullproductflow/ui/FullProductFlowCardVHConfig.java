package com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.ui;

import X.C787702vg;
import X.C938403et;
import X.InterfaceC1653590t1W;
import android.view.View;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.customview.CustomViewFeedConfigExt;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.customview.CustomViewVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FullProductFlowCardVHConfig implements CustomViewFeedConfigExt {
    public static FullProductFlowCardVHConfig LJJIIJZLJL() {
        return new FullProductFlowCardVHConfig();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.customview.CustomViewFeedConfigExt
    public final int getAwemeType() {
        return 157;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final int getFeedType() {
        return 99;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final Function1<C938403et, View> LJI() {
        return FeedTypeConfigKt.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final void LJIL(FeedRootModuleConfig feedConfig) {
        Intrinsics.checkNotNullParameter(feedConfig, "feedConfig");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final IFeedViewHolder createViewHolder(VideoViewHolderProducerParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CustomViewVideoViewHolder customViewVideoViewHolder = new CustomViewVideoViewHolder(it);
        InterfaceC1653590t1W view = LJJIIJ(it);
        Intrinsics.checkNotNullParameter(view, "view");
        customViewVideoViewHolder.p4 = view;
        return customViewVideoViewHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1653590t1W LJJIIJ(com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams r4) {
        /*
            r3 = this;
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.widget.FrameLayout r2 = new android.widget.FrameLayout
            X.0tB6 r0 = r4.LIZLLL
            android.content.Context r0 = r0.getContextP()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r2.<init>(r0)
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r0 = -1
            r1.<init>(r0, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, r1)
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.innerflow.di.IECInnerFlowService> r0 = com.bytedance.android.ec.innerflow.di.IECInnerFlowService.class
            java.lang.Object r1 = r1.getService(r0)
            com.bytedance.android.ec.innerflow.di.IECInnerFlowService r1 = (com.bytedance.android.ec.innerflow.di.IECInnerFlowService) r1
            if (r1 == 0) goto L44
            X.0tB6 r0 = r4.LIZLLL
            android.content.Context r0 = r0.getContextP()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.android.ec.innerflow.fullproduct.IECInflowFullProductCard r0 = r1.getECInflowFullProductCard(r0)
            if (r0 == 0) goto L44
            android.view.ViewGroup r1 = r0.getProductCard()
        L3b:
            com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.ui.FullProductFlowCardViewHolder r0 = new com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.ui.FullProductFlowCardViewHolder
            if (r1 == 0) goto L40
            r2 = r1
        L40:
            r0.<init>(r2)
            return r0
        L44:
            r1 = 0
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.ui.FullProductFlowCardVHConfig.LJJIIJ(com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams):X.0t1W");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final boolean LJII(TypeParams typeParams, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        if (aweme.getAwemeType() == 157) {
            return true;
        }
        return false;
    }
}
