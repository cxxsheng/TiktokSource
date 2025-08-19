package com.ss.android.ugc.aweme.feed.search_article;

import X.C09EF;
import X.C1226560hul;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.search_article.uimodule.FeedLongArticleRootModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.android.HandlerDispatcherKt;
import org.json.JSONException;

/* loaded from: classes28.dex */
public class FeedLongArticleViewHolder extends VideoViewHolder {
    public QUIManager k4;
    public Aweme l4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getOriginalAweme() {
        return this.l4;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIJIL() {
        super.LJJIJIL();
        LJLJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIZ() {
        super.LJJIZ();
        LJLJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final FeedRootModuleConfig LJJJIL() {
        FeedRootModuleConfig feedRootModuleConfigLJJJIL = super.LJJJIL();
        feedRootModuleConfigLJJJIL.setShowVideoDescModule(false);
        return feedRootModuleConfigLJJJIL;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJLIL() throws JSONException {
        super.LJLIL();
        QUIManager qUIManager = this.k4;
        if (qUIManager != null) {
            qUIManager.unbind(FeedLongArticleRootModule.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void bindView() {
        super.bindView();
        QUIManager qUIManager = this.k4;
        if (qUIManager != null) {
            qUIManager.bind(FeedLongArticleRootModule.class, this.H2);
        }
    }

    public final void LJLJI() {
        if (this.k4 == null) {
            this.k4 = new QUIManager();
        }
        QUIManager qUIManager = this.k4;
        if (qUIManager != null) {
            FrameLayout mRootView = this.C;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            FeedLongArticleRootModule feedLongArticleRootModule = new FeedLongArticleRootModule(mRootView);
            Context mContext = this.I;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            qUIManager.init(feedLongArticleRootModule, mContext);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedLongArticleViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        String operatorClzName;
        VideoControl videoControl;
        this.l4 = aweme;
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null) {
            videoControl.showProgressBar = 0;
            videoControl.draftProgressBar = 0;
        }
        if (C09EF.LIZIZ(this.eventType) && aweme != null && aweme.isForwardAweme()) {
            FeedParam feedParamLJ = this.U.LJ();
            if (feedParamLJ != null) {
                operatorClzName = feedParamLJ.getOperatorClzName();
            } else {
                operatorClzName = null;
            }
            if (Intrinsics.areEqual(operatorClzName, "ExtDetailChatOperator")) {
                super.bind(aweme.getForwardItem());
                return;
            }
        }
        super.bind(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void setAweme(Aweme aweme) {
        FragmentActivity activity;
        super.setAweme(aweme);
        if (aweme != null && (activity = this.M.getActivity()) != null) {
            C1226560hul c1226560hul = (C1226560hul) ViewModelProviders.of(activity).get(C1226560hul.class);
            Context context = this.I;
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VideoItemParams videoItemParams = getVideoItemParams();
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "getVideoItemParams(...)");
            c1226560hul.getClass();
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(c1226560hul), HandlerDispatcherKt.from$default(QExecutor.INSTANCE.LIZIZ(), null, 1, null), null, new FeedLongArticleViewModel$preloadLynxModel$1(context, videoItemParams, c1226560hul, null), 2, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        VideoControl videoControl;
        this.l4 = aweme;
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null) {
            videoControl.showProgressBar = 0;
            videoControl.draftProgressBar = 0;
        }
        super.bind(aweme, i);
    }
}
