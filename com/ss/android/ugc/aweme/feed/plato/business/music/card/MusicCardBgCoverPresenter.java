package com.ss.android.ugc.aweme.feed.plato.business.music.card;

import X.C818150VwQ;
import android.view.View;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

/* loaded from: classes28.dex */
public final class MusicCardBgCoverPresenter extends C818150VwQ {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(384));

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        SimpleDraweeView simpleDraweeView;
        View view = getView();
        if ((view instanceof SmartImageView) && (simpleDraweeView = (SimpleDraweeView) view) != null) {
            simpleDraweeView.setImageRequest(null);
        }
        super.unBindSafe();
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        SimpleDraweeView simpleDraweeView;
        super.onBindSafe(qModel);
        UrlModel cover = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null) {
            View view = getView();
            if ((view instanceof SmartImageView) && (simpleDraweeView = (SimpleDraweeView) view) != null) {
                Video video = aweme.getVideo();
                if (video != null) {
                    cover = video.getCover();
                }
                FrescoHelper.LIZLLL(simpleDraweeView, cover, -1, -1, (BasePostprocessor) this.a.getValue());
                return;
            }
            EnsureManager.ensureNotReachHere("Get music bg card view cover failed");
            return;
        }
        EnsureManager.ensureNotReachHere("Get aweme failed");
    }
}
