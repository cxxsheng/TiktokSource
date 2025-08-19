package com.ss.android.ugc.aweme.mix.recommend.viewholder;

import X.C1671410tUG;
import android.content.Context;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.mix.recommend.quick.vh.module.CompilationRecSlidesRootModule;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class CompilationRecommendPhotosVH extends CompilationRecommendVideoVH {
    public QUIManager l4;

    @Override // com.ss.android.ugc.aweme.feed.adapter.specialviewholder.SimpleFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJLIL() throws JSONException {
        super.LJLIL();
        QUIManager qUIManager = this.l4;
        if (qUIManager != null) {
            qUIManager.unbind(CompilationRecSlidesRootModule.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.specialviewholder.SimpleFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void LJJIZ() {
        super.LJJIZ();
        if (this.l4 == null) {
            this.l4 = new QUIManager();
        }
        QUIManager qUIManager = this.l4;
        if (qUIManager != null) {
            FrameLayout mRootView = this.C;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            CompilationRecSlidesRootModule compilationRecSlidesRootModule = new CompilationRecSlidesRootModule(mRootView);
            Context mContext = this.I;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            qUIManager.init(compilationRecSlidesRootModule, mContext);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.specialviewholder.SimpleFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
    public final void bindView() {
        QUIManager qUIManager;
        super.bindView();
        Aweme aweme = getVideoItemParams().getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        if (C1671410tUG.LIZLLL(aweme) && (qUIManager = this.l4) != null) {
            qUIManager.bind(CompilationRecSlidesRootModule.class, this.H2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationRecommendPhotosVH(VideoViewHolderProducerParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
