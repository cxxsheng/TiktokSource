package com.ss.android.ugc.aweme.closefriends.feed.viewholder;

import X.C09EF;
import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.feed.ui.CloseFriendsMomentPhotosRootModule;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class CloseFriendsMomentPhotosViewHolder extends VideoViewHolder {
    public Aweme k4;
    public QUIManager l4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onProgressBarStateChanged(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final boolean stopSamplePlayProgressWhenPlayCompleted() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJLIL() throws JSONException {
        super.LJLIL();
        QUIManager qUIManager = this.l4;
        if (qUIManager != null) {
            qUIManager.unbind(CloseFriendsMomentPhotosRootModule.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void bindView() {
        super.bindView();
        QUIManager qUIManager = this.l4;
        if (qUIManager != null) {
            qUIManager.bind(CloseFriendsMomentPhotosRootModule.class, this.H2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handlePageResume() {
        super.handlePageResume();
        this.H0.R.postValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getOriginalAweme() {
        Aweme aweme = this.k4;
        if (aweme != null && !Intrinsics.areEqual(aweme.getAid(), "0")) {
            return this.k4;
        }
        return this.mAweme;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIJIL() {
        super.LJJIJIL();
        CrashlyticsWrapper.log("Moment_ClosePhotosViewHolder", "bind clean mode widget");
        if (this.l4 == null) {
            this.l4 = new QUIManager();
        }
        QUIManager qUIManager = this.l4;
        if (qUIManager != null) {
            FrameLayout mRootView = this.C;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            CloseFriendsMomentPhotosRootModule closeFriendsMomentPhotosRootModule = new CloseFriendsMomentPhotosRootModule(mRootView);
            Context mContext = this.I;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            qUIManager.init(closeFriendsMomentPhotosRootModule, mContext);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIZ() {
        CrashlyticsWrapper.log("Moment_ClosePhotosViewHolder", "bind widget");
        super.LJJIZ();
        if (this.l4 == null) {
            this.l4 = new QUIManager();
        }
        QUIManager qUIManager = this.l4;
        if (qUIManager != null) {
            FrameLayout mRootView = this.C;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            CloseFriendsMomentPhotosRootModule closeFriendsMomentPhotosRootModule = new CloseFriendsMomentPhotosRootModule(mRootView);
            Context mContext = this.I;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            qUIManager.init(closeFriendsMomentPhotosRootModule, mContext);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIJL(Video video) {
        this.H2.mIsCoverEnabled = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloseFriendsMomentPhotosViewHolder(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        String operatorClzName;
        FeedParam feedParamLJ;
        if (aweme != null && aweme.getForwardItem() != null && C09EF.LIZIZ(this.eventType)) {
            BaseFeedPageParams baseFeedPageParams = this.U;
            if (baseFeedPageParams != null && (feedParamLJ = baseFeedPageParams.LJ()) != null) {
                operatorClzName = feedParamLJ.getOperatorClzName();
            } else {
                operatorClzName = null;
            }
            if (Intrinsics.areEqual(operatorClzName, "ExtDetailChatOperator")) {
                if (aweme != null) {
                    aweme = aweme.getForwardItem();
                } else {
                    aweme = null;
                }
            }
        }
        super.bind(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder, com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        this.k4 = aweme;
        super.bind(aweme, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observe onHandleResumeP here and fragment hash is ");
        sb.append(this.M.hashCode());
        CrashlyticsWrapper.log("Moment_CloseFriendsMomentPhotosViewHolder", StringBuilderCache.release(sb));
    }
}
