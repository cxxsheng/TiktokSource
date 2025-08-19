package com.ss.android.ugc.aweme.discover.mixfeed.components.header.feedback;

import X.C864390Xoo;
import X.C864400Xop;
import X.C864500Xoz;
import X.C864510Xp0;
import X.C938603ev;
import X.InterfaceC864540Xp3;
import X.InterfaceC864550Xp4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.settings.SearchFeedbackTips;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class FeedbackComponentModule extends BaseSearchComponentModule<SearchCardParams, C864390Xoo> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedbackComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule
    public final InterfaceC864550Xp4<SearchCardParams, C864390Xoo> LJJII() {
        final InterfaceC864540Xp3<S, T> interfaceC864540Xp3 = this.i;
        return new C864510Xp0<SearchCardParams, C864390Xoo>(interfaceC864540Xp3) { // from class: X.0Xok
            public Aweme LIZLLL;

            @Override // X.C864510Xp0
            public final boolean LIZJ(SearchCardParams searchCardParams, SearchCardParams searchCardParams2) {
                SearchCardParams newModel = searchCardParams2;
                Intrinsics.checkNotNullParameter(newModel, "newModel");
                return Intrinsics.areEqual(this.LIZLLL, newModel.f8617m);
            }

            @Override // X.C864510Xp0
            public final void LIZLLL(SearchCardParams searchCardParams, C864390Xoo c864390Xoo) {
                Aweme aweme;
                SearchCardParams searchCardParams2 = searchCardParams;
                if (searchCardParams2 != null) {
                    aweme = searchCardParams2.f8617m;
                } else {
                    aweme = null;
                }
                this.LIZLLL = aweme;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        InterfaceC864550Xp4<SearchCardParams, C864390Xoo> interfaceC864550Xp4LJJIII = LJJIII();
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C864400Xop(interfaceC864550Xp4LJJIII));
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackComponentModule(C864500Xoz bizProcessor) {
        super(bizProcessor, null, 0, null, 60);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule
    public final int LJJIFFI(C864390Xoo c864390Xoo) {
        String str;
        C864390Xoo c864390Xoo2 = c864390Xoo;
        if (SearchFeedbackTips.LIZ() && c864390Xoo2 != null && c864390Xoo2.b && (str = c864390Xoo2.a) != null && str.length() > 0) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f82);
        ViewGroup.LayoutParams layoutParams = viewLJIIZILJ.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(layoutParams);
        layoutParams2.weight = 0.0f;
        layoutParams2.topMargin = (int) C938603ev.LIZIZ(6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ, layoutParams2);
        return viewLJIIZILJ;
    }
}
