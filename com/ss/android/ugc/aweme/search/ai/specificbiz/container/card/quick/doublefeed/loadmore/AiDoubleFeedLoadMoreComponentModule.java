package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore;

import X.C1208670hRu;
import X.C1208780hS5;
import X.C1209010hSS;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.AiDoubleFeedLoadMoreStatusPresenter;
import com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentConfigModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiDoubleFeedLoadMoreComponentModule<S> extends BaseAiComponentConfigModule<S, C1209010hSS, C1208780hS5> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiDoubleFeedLoadMoreComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.search.component.framework.BaseAiComponentModule
    public final QGroupPresenter2 LJIJ() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new AiDoubleFeedLoadMoreStatusPresenter(LJIJJLI()));
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiDoubleFeedLoadMoreComponentModule(C1208670hRu bizProcessor, C1208780hS5 config) {
        super(bizProcessor, config, -1);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), ((C1208780hS5) this.c).a, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
