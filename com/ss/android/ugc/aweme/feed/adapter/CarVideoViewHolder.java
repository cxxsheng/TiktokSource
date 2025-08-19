package com.ss.android.ugc.aweme.feed.adapter;

import X.AnonymousClass0189;
import X.C0YA3;
import X.C1653020t0b;
import X.C1654600t39;
import X.C19Z1;
import X.InterfaceC20176913qO;
import X.InterfaceC685402fB;
import Y.ACListenerS34S0200000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomProgressModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedSimpleUIModule;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class CarVideoViewHolder extends VideoViewHolder {
    public ConstraintLayout k4;
    public final View l4;
    public QUIManager m4;
    public QUIManager n4;

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder
    public final InterfaceC20176913qO getSurfaceLifecycleListener() {
        C1653020t0b videoSurfaceLifecycleListener = this.o3;
        Intrinsics.checkNotNullExpressionValue(videoSurfaceLifecycleListener, "videoSurfaceLifecycleListener");
        return videoSurfaceLifecycleListener;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJLIL() throws JSONException {
        super.LJLIL();
        QUIManager qUIManager = this.m4;
        if (qUIManager != null) {
            qUIManager.unbind(FeedBottomProgressModule.class);
        }
        QUIManager qUIManager2 = this.n4;
        if (qUIManager2 != null) {
            qUIManager2.unbind(FeedSimpleUIModule.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void bindView() {
        super.bindView();
        QUIManager qUIManager = this.m4;
        if (qUIManager != null) {
            qUIManager.bind(FeedBottomProgressModule.class, this.H2);
        }
        QUIManager qUIManager2 = this.n4;
        if (qUIManager2 != null) {
            qUIManager2.bind(FeedSimpleUIModule.class, this.H2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIZ() {
        View viewRootView = null;
        if (!AggregatedPlayerRefactorExperiment.LJFF()) {
            C1654600t39 c1654600t39 = C1654600t39.LIZ;
            FrameLayout frameLayoutLJJJLZIJ = LJJJLZIJ();
            Intrinsics.checkNotNullExpressionValue(frameLayoutLJJJLZIJ, "getVideoContainer(...)");
            VideoViewHolderProducerParams mParams = this.H1;
            Intrinsics.checkNotNullExpressionValue(mParams, "mParams");
            C1653020t0b videoSurfaceLifecycleListener = this.o3;
            Intrinsics.checkNotNullExpressionValue(videoSurfaceLifecycleListener, "videoSurfaceLifecycleListener");
            c1654600t39.getClass();
            BaseFeedPlayerView baseFeedPlayerViewLIZ = C1654600t39.LIZ(frameLayoutLJJJLZIJ, this, mParams, videoSurfaceLifecycleListener);
            this.s.LJ(baseFeedPlayerViewLIZ);
            baseFeedPlayerViewLIZ.LIZ(this.o3);
            if (InterfaceC685402fB.LIZ > 0 && AnonymousClass0189.LIZ) {
                baseFeedPlayerViewLIZ.LIZ(this.V2);
            }
            this.k = baseFeedPlayerViewLIZ;
        } else {
            FrameLayout playViewContainer = getPlayViewContainer();
            Intrinsics.checkNotNullExpressionValue(playViewContainer, "getPlayViewContainer(...)");
            VideoItemParams mVideoItemParams = this.H2;
            Intrinsics.checkNotNullExpressionValue(mVideoItemParams, "mVideoItemParams");
            FrameLayout mRootView = this.C;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            LJJIFFI(null, playViewContainer, mVideoItemParams, mRootView);
            this.s.LJ(LJIL());
            LJIL().LIZ(this.o3);
            if (InterfaceC685402fB.LIZ > 0 && AnonymousClass0189.LIZ) {
                LJIL().LIZ(this.V2);
            }
        }
        View view = this.F;
        if (view != null) {
            FeedSimpleUIModule feedSimpleUIModule = new FeedSimpleUIModule(view);
            if (this.n4 == null) {
                this.n4 = new QUIManager();
            }
            QUIManager qUIManager = this.n4;
            if (qUIManager != null) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                qUIManager.init((QUIModule) feedSimpleUIModule, context, true);
            }
        }
        this.a.al1("feed_internal_event", this, false);
        this.b.setDataCenter(this.a);
        this.b.bind(R.id._4lb_res_0x7f0ac672, new C19Z1());
        if (this.m4 == null) {
            this.m4 = new QUIManager();
        }
        QUIManager qUIManager2 = this.m4;
        if (qUIManager2 != null) {
            QUIModule qUIModule = (QUIModule) NunkiKt.LJ(new FeedBottomProgressModule((Object) null), "FeedBottomProgressModule");
            Context context2 = this.I;
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            qUIManager2.init(qUIModule, context2);
        }
        FrameLayout frameLayout = this.y;
        QUIManager qUIManager3 = this.m4;
        if (qUIManager3 != null) {
            viewRootView = qUIManager3.rootView();
        }
        frameLayout.addView(viewRootView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id._4le_res_0x7f0ac675).setVisibility(8);
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id._4lb_res_0x7f0ac672).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIL(View view) {
        new CarVideoViewHolder_ViewBinding(this, view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarVideoViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.C, R.id._465_res_0x7f0ac9e4);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d08ca);
        this.l4 = viewStub.inflate();
        ConstraintLayout constraintLayout = this.k4;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        View view;
        super.bind(aweme);
        if (aweme != null && (view = this.l4) != null) {
            C0YA3 c0ya3 = new C0YA3(view);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0ya3.LIZ, R.id.gmj)).setText(aweme.getTitle());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0ya3.LIZ, new ACListenerS34S0200000_21(aweme, c0ya3, 41));
        }
    }
}
