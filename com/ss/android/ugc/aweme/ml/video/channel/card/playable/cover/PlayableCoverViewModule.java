package com.ss.android.ugc.aweme.ml.video.channel.card.playable.cover;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.ml.video.ui.MLCoverLoadWithColorImageView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PlayableCoverViewModule extends QUIModule {
    public final boolean a;
    public final boolean b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PlayableCoverViewModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new PlayableCoverViewPresenter(this.a, this.b);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        MLCoverLoadWithColorImageView mLCoverLoadWithColorImageView = new MLCoverLoadWithColorImageView(context, null);
        mLCoverLoadWithColorImageView.setId(R.id.smw);
        SceneContextHookUtil.setViewInvokePoint(mLCoverLoadWithColorImageView, "com.ss.android.ugc.aweme.ml.video.channel.card.playable.cover.PlayableCoverViewModule.onCreateView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mLCoverLoadWithColorImageView, new ViewGroup.LayoutParams(-1, -1));
        mLCoverLoadWithColorImageView.setVisibility(8);
        return mLCoverLoadWithColorImageView;
    }

    public PlayableCoverViewModule(int i, boolean z, boolean z2) {
        super(i);
        this.a = z;
        this.b = z2;
    }
}
