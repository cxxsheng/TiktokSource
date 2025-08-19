package com.ss.android.ugc.aweme.feed.plato.business.music.card.viewHolder;

import X.C09EF;
import X.C1013350cMs;
import X.C1318760kJT;
import X.InterfaceC1653540t1R;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.hunter.HunterCardViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.plato.business.music.card.MusicCardRootModule;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCoverModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MusicCardViewHolder extends HunterCardViewHolder implements InterfaceC1653540t1R {
    public Aweme s4;
    public Aweme t4;
    public WeakReference<MusicCardRootModule> u4;
    public WeakReference<C1013350cMs> v4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        return this.s4;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getOriginalAweme() {
        return this.t4;
    }

    @Override // X.InterfaceC1653540t1R
    public final View LIZIZ() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.rqc);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder
    public final FrameLayout LJLJI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id.rqj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIJIL() {
        super.LJJIJIL();
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.al1("to_profile", this, false);
            c1318760kJT.al1("feed_internal_event", this, false);
            c1318760kJT.al1("feed_focus_from_avatar", this, false);
            c1318760kJT.al1("VIDEO_CANCEL_REPORT_SKIP_BEHAVIOR", this, false);
            c1318760kJT.al1("update_diig_view", this, false);
            c1318760kJT.al1("video_digg", this, false);
            c1318760kJT.al1("video_share_click", this, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.hunter.HunterCardViewHolder, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoViewHolder
    public final BulletHolderContainerView LJLL() {
        MusicCardRootModule musicCardRootModule;
        Context context = this.I;
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1013350cMs c1013350cMs = new C1013350cMs(context);
        this.v4 = new WeakReference<>(c1013350cMs);
        WeakReference<MusicCardRootModule> weakReference = this.u4;
        if (weakReference != null && (musicCardRootModule = weakReference.get()) != null) {
            musicCardRootModule.g.l = new WeakReference<>(c1013350cMs);
        }
        return c1013350cMs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicCardViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        this.t4 = aweme;
        this.s4 = aweme;
        if (C09EF.LIZIZ(LJIILJJIL()) && aweme != null && aweme.isForwardAweme()) {
            this.s4 = aweme.getForwardItem();
        }
        super.bind(this.s4);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder
    public final QUIModule LJLJL(FeedPlayerModule playerModule, FeedCoverModule coverModule) {
        C1013350cMs c1013350cMs;
        Intrinsics.checkNotNullParameter(playerModule, "playerModule");
        Intrinsics.checkNotNullParameter(coverModule, "coverModule");
        View mQuickRoot = this.F;
        Intrinsics.checkNotNullExpressionValue(mQuickRoot, "mQuickRoot");
        LegacyParams mLegacyParams = this.mLegacyParams;
        Intrinsics.checkNotNullExpressionValue(mLegacyParams, "mLegacyParams");
        FeedRootModuleConfig feedRootModuleConfigLJJJIL = LJJJIL();
        Intrinsics.checkNotNullExpressionValue(feedRootModuleConfigLJJJIL, "buildFeedRootModuleConfig(...)");
        BaseFeedPageParams mBaseFeedPageParams = this.U;
        Intrinsics.checkNotNullExpressionValue(mBaseFeedPageParams, "mBaseFeedPageParams");
        MusicCardRootModule musicCardRootModule = new MusicCardRootModule(mQuickRoot, mLegacyParams, feedRootModuleConfigLJJJIL, mBaseFeedPageParams, this.H1.LJ);
        this.u4 = new WeakReference<>(musicCardRootModule);
        WeakReference<C1013350cMs> weakReference = this.v4;
        if (weakReference != null && (c1013350cMs = weakReference.get()) != null) {
            musicCardRootModule.g.l = new WeakReference<>(c1013350cMs);
        }
        return musicCardRootModule;
    }
}
