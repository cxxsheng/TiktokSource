package com.ss.android.ugc.aweme.search.component.ui.input.module;

import X.C1207560hQ7;
import X.C1208680hRv;
import X.C559590LqM;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentConfigModule;
import com.ss.android.ugc.aweme.search.component.ui.input.alter.AiInputAlterAreaPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig;
import com.ss.android.ugc.aweme.search.component.ui.input.plus.AiInputPlusAreaPresenter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiInputRootModule extends BaseAiComponentConfigModule<C1207560hQ7, C1207560hQ7, BaseAiInputConfig> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchAiInputRootModule";
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.mutableListOf(new AiInputCoreModule((BaseAiInputConfig) this.c));
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentModule
    public final QGroupPresenter2 LJIJ() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        if (((BaseAiInputConfig) this.c).getShouldShowPlusArea()) {
            qGroupPresenter2.add(new AiInputPlusAreaPresenter((BaseAiInputConfig) this.c));
        }
        if (((BaseAiInputConfig) this.c).getShouldShowAlterArea()) {
            qGroupPresenter2.add(new AiInputAlterAreaPresenter());
        }
        if (((BaseAiInputConfig) this.c).getShouldShowClearContent()) {
            qGroupPresenter2.add(new C559590LqM());
        }
        if (((BaseAiInputConfig) this.c).getShouldShowTopArea()) {
            qGroupPresenter2.add(new BaseAiInputPresenter() { // from class: X.0Lqb
                public View i;

                @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
                public final void onBind(QModel qModel) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._e_res_0x7f0a0605);
                    this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    }
                }
            });
        }
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiInputRootModule(C1208680hRv bizProcessor, BaseAiInputConfig config) {
        super(bizProcessor, config, R.id.lwh);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), ((BaseAiInputConfig) this.c).getInputRootLayout(), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
