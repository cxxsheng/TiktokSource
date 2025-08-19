package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.related;

import X.C1225190hsY;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedChapterExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelJingXuanAnchorExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelJingXuanTagExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module.DPPAIParseModule;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module.DPPJXAnchorModule;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module.DPPJXTagModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DPPRelatedInfoRootModule extends DetailPagePanelAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DPPRelatedInfoRootModule";
    }

    public DPPRelatedInfoRootModule() {
        super(R.id.ggy);
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1225190hsY() { // from class: X.0hsd
            @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJJL(QModel qModel) {
                Aweme aweme;
                String eventType;
                Aweme aweme2;
                Aweme aweme3;
                super.LJJJJJL(qModel);
                if (((Boolean) DetailPagePanelC2FeedChapterExp.LIZ.getValue()).booleanValue()) {
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.gf__res_0x7f0a2dfa);
                    DetailPagePanelParams detailPagePanelParams = this.q;
                    String str = null;
                    if (detailPagePanelParams != null) {
                        aweme = detailPagePanelParams.getAweme();
                    } else {
                        aweme = null;
                    }
                    if (!DetailPagePanelProxy.LJIIJJI(aweme)) {
                        textView.setVisibility(8);
                        return;
                    }
                    DppAIPanelExp.Config config = DppAIPanelExp.LIZ;
                    DetailPagePanelParams detailPagePanelParams2 = this.q;
                    if (detailPagePanelParams2 != null) {
                        eventType = detailPagePanelParams2.getEventType();
                    } else {
                        eventType = null;
                    }
                    if (DppAIPanelExp.LIZJ(eventType)) {
                        DetailPagePanelParams detailPagePanelParams3 = this.q;
                        if (detailPagePanelParams3 != null) {
                            aweme2 = detailPagePanelParams3.getAweme();
                        } else {
                            aweme2 = null;
                        }
                        if (!C1700380uEz.LIZ(aweme2)) {
                            DetailPagePanelParams detailPagePanelParams4 = this.q;
                            if (detailPagePanelParams4 != null) {
                                aweme3 = detailPagePanelParams4.getAweme();
                            } else {
                                aweme3 = null;
                            }
                            if (!C1080410e72.LIZ(aweme3)) {
                                textView.setVisibility(8);
                                IMExtKt.LJI(LJJJJLI(R.id.fz7));
                                return;
                            }
                        }
                    }
                    if (textView != null) {
                        DetailPagePanelParams detailPagePanelParams5 = this.q;
                        if (detailPagePanelParams5 != null) {
                            str = detailPagePanelParams5.f9846t;
                        }
                        textView.setText(str);
                        textView.setVisibility(0);
                    }
                    IMExtKt.LJI(LJJJJLI(R.id.fz7));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        if (((Boolean) DetailPagePanelC2FeedChapterExp.LIZ.getValue()).booleanValue()) {
            arrayList.add(new DPPChapterInfoModule());
        }
        if (DppAIPanelExp.LIZLLL()) {
            arrayList.add(new DPPAIParseModule());
        }
        if (((Boolean) DetailPagePanelJingXuanAnchorExp.LIZIZ.getValue()).booleanValue()) {
            arrayList.add(new DPPJXAnchorModule());
        }
        if (((Boolean) DetailPagePanelJingXuanTagExp.LIZ.getValue()).booleanValue()) {
            arrayList.add(new DPPJXTagModule());
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule
    public final int LJIIZILJ(DetailPagePanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!((Boolean) DetailPagePanelC2FeedChapterExp.LIZ.getValue()).booleanValue() && !((Boolean) DetailPagePanelJingXuanAnchorExp.LIZIZ.getValue()).booleanValue() && !((Boolean) DetailPagePanelJingXuanTagExp.LIZ.getValue()).booleanValue()) {
            return 8;
        }
        return 0;
    }
}
