package com.ss.android.ugc.aweme.o.pip.ui;

import X.C2156908Qi;
import X.C2292908rs;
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
public final class ORightIconModule extends QUIModule {
    public final C2292908rs a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ORightIconModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C2156908Qi(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ORightIconModule(C2292908rs config) {
        super(config.LIZ, config.LIZIZ);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        duxImageView.setId(R.id.smm);
        SceneContextHookUtil.setViewInvokePoint(duxImageView, "com.ss.android.ugc.aweme.o.pip.ui.ORightIconModule.onCreateView()");
        duxImageView.setImageResource(this.a.LIZJ);
        return duxImageView;
    }
}
