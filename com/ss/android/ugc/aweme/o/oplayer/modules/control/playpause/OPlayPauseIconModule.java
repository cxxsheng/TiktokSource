package com.ss.android.ugc.aweme.o.oplayer.modules.control.playpause;

import X.C2292708rq;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class OPlayPauseIconModule extends QUIModule {
    public final C2292708rq a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "OPlayPauseIconModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new OPlayPauseIconPresenter(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OPlayPauseIconModule(C2292708rq config) {
        super(config.LIZIZ, config.LIZJ);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        duxImageView.setId(R.id.sm3);
        SceneContextHookUtil.setViewInvokePoint(duxImageView, "com.ss.android.ugc.aweme.o.oplayer.modules.control.playpause.OPlayPauseIconModule.onCreateView()");
        return duxImageView;
    }
}
