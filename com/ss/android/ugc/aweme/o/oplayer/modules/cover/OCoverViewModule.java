package com.ss.android.ugc.aweme.o.oplayer.modules.cover;

import X.C1683940toT;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class OCoverViewModule extends QUIModule {
    public final DClientConfig a;
    public final DPlayerScene b;
    public final C1683940toT c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "OCoverViewModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new OCoverViewPresenter(this.a, this.b, this.c);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.init(context);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        SmartImageView smartImageView = new SmartImageView(context);
        smartImageView.setId(R.id.smw);
        SceneContextHookUtil.setViewInvokePoint(smartImageView, "com.ss.android.ugc.aweme.o.oplayer.modules.cover.OCoverViewModule.onCreateView()");
        smartImageView.setActualImageScaleType(ScaleType.CENTER_CROP);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, this.c.LIZJ);
        smartImageView.setVisibility(8);
        return smartImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OCoverViewModule(DClientConfig config, DPlayerScene scene, C1683940toT coverParam) {
        super(coverParam.LIZIZ, coverParam.LIZJ);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(coverParam, "coverParam");
        this.a = config;
        this.b = scene;
        this.c = coverParam;
    }
}
