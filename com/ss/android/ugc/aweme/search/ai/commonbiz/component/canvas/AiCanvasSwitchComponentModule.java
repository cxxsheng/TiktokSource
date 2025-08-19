package com.ss.android.ugc.aweme.search.ai.commonbiz.component.canvas;

import X.C1208520hRf;
import X.C1208650hRs;
import X.C1208670hRu;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.canvas.presenter.AiCanvasSwitchPresenter;
import com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentConfigModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiCanvasSwitchComponentModule<S> extends BaseAiComponentConfigModule<S, C1208520hRf, C1208650hRs> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiCanvasSwitchComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentModule
    public final QGroupPresenter2 LJIJ() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new AiCanvasSwitchPresenter(LJIJJLI()));
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentModule
    public final /* bridge */ /* synthetic */ int LJIIZILJ(Object obj) {
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiCanvasSwitchComponentModule(C1208650hRs config, C1208670hRu bizProcessor) {
        super(bizProcessor, config, -1);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d01f7, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
