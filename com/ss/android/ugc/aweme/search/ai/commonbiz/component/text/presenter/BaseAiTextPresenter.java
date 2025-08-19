package com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter;

import X.C1184790gpO;
import X.C1208270hRG;
import X.C1209290hSu;
import X.C1209340hSz;
import X.InterfaceC1208750hS2;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.viewmodel.AiTextRenderState;
import com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class BaseAiTextPresenter<S> extends BaseAiComponentPresenter<S, C1209290hSu> {
    public final C1209340hSz e;
    public final Lazy f;
    public final Lazy g;

    public void Y(AiTextRenderState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String V() {
        C1209290hSu c1209290hSu = (C1209290hSu) this.b;
        if (c1209290hSu != null) {
            return c1209290hSu.a;
        }
        return null;
    }

    public final C1208270hRG W() {
        return (C1208270hRG) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        C1184790gpO<AiTextRenderState> c1184790gpO;
        super.onUnBind();
        C1208270hRG c1208270hRGW = W();
        if (c1208270hRGW != null && (c1184790gpO = c1208270hRGW.b) != null) {
            c1184790gpO.removeObserver(this.e);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public void U(C1209290hSu moduleModel) {
        C1184790gpO<AiTextRenderState> c1184790gpO;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        C1208270hRG c1208270hRGW = W();
        if (c1208270hRGW != null && (c1184790gpO = c1208270hRGW.b) != null) {
            c1184790gpO.observe(getQContext().lifecycleOwner(), this.e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAiTextPresenter(InterfaceC1208750hS2<S, C1209290hSu> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.e = new C1209340hSz(this);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((BaseAiTextPresenter) this, 501));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((BaseAiTextPresenter) this, LivePhotoEditExperiments.DEFAULT));
    }
}
