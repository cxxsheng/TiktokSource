package com.ss.android.ugc.aweme.search.ai.commonbiz.component.error;

import X.C1208610hRo;
import X.C1208660hRt;
import X.C1208670hRu;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.error.presenter.AiErrorRetryPresenter;
import com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentConfigModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiErrorComponentModule<S> extends BaseAiComponentConfigModule<S, C1208610hRo, C1208660hRt> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiErrorComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentModule
    public final QGroupPresenter2 LJIJ() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new AiErrorRetryPresenter(LJIJJLI()));
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentModule
    public final int LJIIZILJ(Object obj) {
        C1208610hRo c1208610hRo = (C1208610hRo) obj;
        C1208660hRt c1208660hRt = (C1208660hRt) this.c;
        if (c1208660hRt.c && c1208610hRo != null) {
            if (c1208610hRo.LIZLLL.needShow()) {
                return 0;
            }
            return 8;
        }
        if (c1208660hRt.b) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), ((C1208660hRt) this.c).a, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiErrorComponentModule(C1208670hRu bizProcessor, C1208660hRt config, int i) {
        super(bizProcessor, config, i);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
        Intrinsics.checkNotNullParameter(config, "config");
    }
}
