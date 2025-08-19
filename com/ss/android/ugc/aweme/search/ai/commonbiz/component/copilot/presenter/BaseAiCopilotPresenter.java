package com.ss.android.ugc.aweme.search.ai.commonbiz.component.copilot.presenter;

import X.C1208580hRl;
import X.C1208910hSI;
import X.InterfaceC1208750hS2;
import com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class BaseAiCopilotPresenter<S> extends BaseAiComponentPresenter<S, C1208910hSI> {
    public final Lazy e;

    public final C1208580hRl V() {
        return (C1208580hRl) this.e.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAiCopilotPresenter(InterfaceC1208750hS2<S, C1208910hSI> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((BaseAiCopilotPresenter) this, 471));
    }
}
