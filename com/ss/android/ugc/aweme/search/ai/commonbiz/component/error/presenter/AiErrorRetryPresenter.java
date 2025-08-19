package com.ss.android.ugc.aweme.search.ai.commonbiz.component.error.presenter;

import X.C1184790gpO;
import X.C1208560hRj;
import X.C1208610hRo;
import X.C1208890hSG;
import X.InterfaceC1208750hS2;
import Y.ACListenerS33S0200000_20;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiErrorRetryPresenter<S> extends BaseAiComponentPresenter<S, C1208610hRo> {
    public final C1208890hSG e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    @Override // com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1184790gpO<Boolean> c1184790gpO;
        super.onUnBind();
        C1208560hRj c1208560hRj = (C1208560hRj) this.h.getValue();
        if (c1208560hRj != null && (c1184790gpO = c1208560hRj.a) != null) {
            c1184790gpO.removeObserver(this.e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiErrorRetryPresenter(InterfaceC1208750hS2<S, C1208610hRo> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.e = new C1208890hSG(this);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiErrorRetryPresenter) this, 472));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiErrorRetryPresenter) this, 473));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiErrorRetryPresenter) this, 474));
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter
    public final void U(C1208610hRo c1208610hRo) {
        C1184790gpO<Boolean> c1184790gpO;
        C1208610hRo moduleModel = c1208610hRo;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        C1208560hRj c1208560hRj = (C1208560hRj) this.h.getValue();
        if (c1208560hRj != null) {
            c1208560hRj.a.setValue(Boolean.valueOf(moduleModel.LIZLLL.LIZ()));
        }
        C1208560hRj c1208560hRj2 = (C1208560hRj) this.h.getValue();
        if (c1208560hRj2 != null && (c1184790gpO = c1208560hRj2.a) != null) {
            c1184790gpO.observe(getQContext().lifecycleOwner(), this.e, true);
        }
        TextView textView = (TextView) this.g.getValue();
        if (textView != null) {
            textView.setText(moduleModel.LIZIZ);
        }
        View view = (View) this.f.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS33S0200000_20(moduleModel, this, 77));
        }
    }
}
