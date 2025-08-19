package com.ss.android.ugc.aweme.o.pip.ui;

import X.C2156808Qh;
import X.C2292608rp;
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
public final class OLeftIconModule extends QUIModule {
    public final C2292608rp a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "OLeftIconModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C2156808Qh(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLeftIconModule(C2292608rp config) {
        super(config.LIZ, config.LIZIZ);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        duxImageView.setId(R.id.smh);
        SceneContextHookUtil.setViewInvokePoint(duxImageView, "com.ss.android.ugc.aweme.o.pip.ui.OLeftIconModule.onCreateView()");
        duxImageView.setImageResource(this.a.LIZJ);
        return duxImageView;
    }
}
