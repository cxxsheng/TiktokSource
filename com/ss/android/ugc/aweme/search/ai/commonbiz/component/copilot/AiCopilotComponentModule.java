package com.ss.android.ugc.aweme.search.ai.commonbiz.component.copilot;

import X.C1208630hRq;
import X.C1208670hRu;
import X.C1208910hSI;
import X.InterfaceC1208750hS2;
import X.InterfaceC1209210hSm;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.copilot.presenter.AiCopilotDisplayPresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.copilot.presenter.BaseAiCopilotPresenter;
import com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentConfigModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiCopilotComponentModule<S> extends BaseAiComponentConfigModule<S, C1208910hSI, C1208630hRq> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiCopilotComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentModule
    public final QGroupPresenter2 LJIJ() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        final InterfaceC1208750hS2<S, C1208910hSI> interfaceC1208750hS2LJIJJLI = LJIJJLI();
        qGroupPresenter2.add(new AiCopilotDisplayPresenter(interfaceC1208750hS2LJIJJLI));
        qGroupPresenter2.add(new BaseAiCopilotPresenter<S>(interfaceC1208750hS2LJIJJLI) { // from class: X.0hSJ
            @Override // com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter
            public final void U(C1208910hSI moduleModel) {
                Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC1208750hS2LJIJJLI);
                Intrinsics.checkNotNullParameter(interfaceC1208750hS2LJIJJLI, "modelProvider");
            }
        });
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentModule
    public final int LJIIZILJ(Object obj) {
        InterfaceC1209210hSm interfaceC1209210hSm;
        C1208910hSI c1208910hSI = (C1208910hSI) obj;
        if (c1208910hSI != null && (interfaceC1209210hSm = c1208910hSI.b) != null && interfaceC1209210hSm.LIZIZ()) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), ((C1208630hRq) this.c).a, viewGroup, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundResource(((C1208630hRq) this.c).c);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiCopilotComponentModule(C1208630hRq config, C1208670hRu bizProcessor, int i) {
        super(bizProcessor, config, i);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }
}
