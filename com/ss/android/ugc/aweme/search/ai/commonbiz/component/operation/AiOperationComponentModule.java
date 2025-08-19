package com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation;

import X.C1208670hRu;
import X.C1208690hRw;
import X.C1208870hSE;
import X.InterfaceC1208750hS2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.presenter.AiOperationHandlePresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.presenter.AiOperationMobPresenter;
import com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentConfigModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiOperationComponentModule<S> extends BaseAiComponentConfigModule<S, C1208870hSE, C1208690hRw> {
    public AiOperationComponentModule() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiOperationComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentModule
    public final QGroupPresenter2 LJIJ() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        InterfaceC1208750hS2<S, C1208870hSE> interfaceC1208750hS2LJIJJLI = LJIJJLI();
        qGroupPresenter2.add(new AiOperationHandlePresenter(interfaceC1208750hS2LJIJJLI, (C1208690hRw) this.c));
        qGroupPresenter2.add(new AiOperationMobPresenter(interfaceC1208750hS2LJIJJLI, (C1208690hRw) this.c));
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentModule
    public final int LJIIZILJ(Object obj) {
        C1208870hSE c1208870hSE = (C1208870hSE) obj;
        if (c1208870hSE != null && c1208870hSE.d) {
            return 0;
        }
        return 8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiOperationComponentModule(C1208670hRu bizProcessor, C1208690hRw config) {
        super(bizProcessor, config, -1);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), ((C1208690hRw) this.c).a, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
