package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module;

import X.C1080410e72;
import X.C1225190hsY;
import X.C1349370l6q;
import X.C16ZJ;
import X.C1700380uEz;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DPPPoiAnchorModule extends DetailPagePanelAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DPPPoiAnchorModule";
    }

    public DPPPoiAnchorModule() {
        super(R.id.tsq);
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1225190hsY() { // from class: X.0Vro
            @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJJL(QModel qModel) {
                super.LJJJJJL(qModel);
                if (C21620319cc.LIZIZ.LIZIZ() != FeedFontMode.SCALE_100) {
                    ViewExKt.LIZJ(0, getView());
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsJVMKt.listOf(C1349370l6q.LIZLLL().LJFF());
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule
    public final int LJIIZILJ(DetailPagePanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C1080410e72.LIZ(params.getAweme()) && !C1700380uEz.LIZ(params.getAweme()) && params.a.getContext() != null && C16ZJ.LIZLLL(params.getAweme())) {
            return 0;
        }
        return 8;
    }
}
