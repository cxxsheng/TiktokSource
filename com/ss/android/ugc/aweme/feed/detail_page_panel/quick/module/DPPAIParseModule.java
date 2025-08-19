package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module;

import X.C1225100hsP;
import X.C1225110hsQ;
import X.C1693080u3D;
import X.C21629519e6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.DPPAIParseChapterPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.DPPAIParseContentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DPPAIParseModule extends DetailPagePanelAbsModule {
    public final int b;
    public C1225100hsP c;
    public DPPAIParseChapterPresenter d;
    public DPPAIParseContentPresenter e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DPPAIParseModule";
    }

    public DPPAIParseModule() {
        super(R.id.gf1);
        this.b = R.id.gf1;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        C1225100hsP c1225100hsP = new C1225100hsP();
        this.c = c1225100hsP;
        qGroupPresenter2.add(c1225100hsP);
        DppAIPanelExp.Config config = DppAIPanelExp.LIZ;
        if (DppAIPanelExp.LIZJ) {
            qGroupPresenter2.add(new C1225110hsQ(new DPPAIParseModule$presenter$groupPresenter$1$2(this)));
            DPPAIParseChapterPresenter dPPAIParseChapterPresenter = new DPPAIParseChapterPresenter();
            this.d = dPPAIParseChapterPresenter;
            qGroupPresenter2.add(dPPAIParseChapterPresenter);
            DPPAIParseContentPresenter dPPAIParseContentPresenter = new DPPAIParseContentPresenter();
            this.e = dPPAIParseContentPresenter;
            qGroupPresenter2.add(dPPAIParseContentPresenter);
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule
    public final int LJIIZILJ(DetailPagePanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!DetailPagePanelConfig.LIZIZ()) {
            return 8;
        }
        DppAIPanelExp.Config config = DppAIPanelExp.LIZ;
        if ((!DppAIPanelExp.LIZIZ(params.getEventType()) && !DppAIPanelExp.LIZJ(params.getEventType())) || !C21629519e6.LJJIIJZLJL(params.getAweme()) || C1693080u3D.LJIIZILJ(params.getAweme())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        ViewStub viewStub;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.b);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewStub) && (viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d0857);
            return viewStub;
        }
        return new View(context);
    }
}
