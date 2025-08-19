package com.ss.android.ugc.aweme.hotspot.discuss.view;

import X.C787702vg;
import X.C938403et;
import X.InterfaceC1653590t1W;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.customview.CustomViewFeedConfigExt;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.customview.CustomViewVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.hotspot.discuss.view.HotSpotDiscussView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HotSpotDiscussViewHolderFactory implements CustomViewFeedConfigExt {
    public static HotSpotDiscussViewHolderFactory LJJIIJZLJL() {
        return new HotSpotDiscussViewHolderFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.customview.CustomViewFeedConfigExt
    public final int getAwemeType() {
        return 106;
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

    public final InterfaceC1653590t1W LJJIIJ(VideoViewHolderProducerParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Context contextP = it.LIZLLL.getContextP();
        Intrinsics.checkNotNull(contextP);
        final HotSpotDiscussView hotSpotDiscussView = new HotSpotDiscussView(contextP, it.LJ);
        return new InterfaceC1653590t1W(hotSpotDiscussView) { // from class: X.03Cn
            public final /* synthetic */ HotSpotDiscussView a;
            public final ViewGroup b;

            @Override // X.InterfaceC1653590t1W
            public final void LIZ(InterfaceC1659530tB6 context) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a.LIZ(context);
            }

            @Override // X.InterfaceC1653590t1W
            public final void LIZIZ(InterfaceC1659530tB6 context) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a.LIZIZ(context);
            }

            @Override // X.InterfaceC1653590t1W
            public final void LIZJ(InterfaceC1659530tB6 feedContext, Aweme aweme, VideoItemParams itemParams) {
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(itemParams, "itemParams");
                this.a.LIZJ(feedContext, aweme, itemParams);
            }

            @Override // X.InterfaceC1653590t1W
            public final void LIZLLL(InterfaceC1659530tB6 context, C1690660tzJ c1690660tzJ) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a.LIZLLL(context, c1690660tzJ);
            }

            @Override // X.InterfaceC1653590t1W
            public final void LJ(InterfaceC1659530tB6 context, C1690660tzJ c1690660tzJ) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a.LJ(context, c1690660tzJ);
            }

            @Override // X.InterfaceC1653590t1W
            public final View getView() {
                HotSpotDiscussView hotSpotDiscussView2 = this.a;
                hotSpotDiscussView2.getView();
                return hotSpotDiscussView2;
            }

            @Override // X.InterfaceC1653590t1W
            public final void onDestroyView() {
                this.a.getClass();
            }

            @Override // X.InterfaceC1653590t1W
            public final void unBind() {
                this.a.getClass();
            }

            {
                Intrinsics.checkNotNullParameter(hotSpotDiscussView, "itemView");
                this.a = hotSpotDiscussView;
                this.b = hotSpotDiscussView;
            }
        };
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

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt
    public final boolean LJII(TypeParams typeParams, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        if (aweme.getAwemeType() == 106) {
            return true;
        }
        return false;
    }
}
