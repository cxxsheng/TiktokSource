package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module;

import X.C1225260hsf;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelJingXuanAnchorExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DPPJXAnchorModule extends DetailPagePanelAbsModule {
    public final int b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean asyncUIOperated() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DPPJXAnchorModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1225260hsf();
    }

    public DPPJXAnchorModule() {
        super(R.id.oa5);
        this.b = R.id.oa5;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule
    public final int LJIIZILJ(DetailPagePanelParams params) {
        String eventType;
        Intrinsics.checkNotNullParameter(params, "params");
        FeedParam feedParamLJJ = params.LJJ();
        if (feedParamLJJ != null) {
            eventType = feedParamLJJ.getEventType();
        } else {
            eventType = null;
        }
        if (!Intrinsics.areEqual("homepage_mediumvideo", eventType) || params.b.getAweme().getShowCommonAnchorType() != 13051) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelAbsModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!((Boolean) DetailPagePanelJingXuanAnchorExp.LIZIZ.getValue()).booleanValue()) {
            return new View(context);
        }
        if (viewGroup != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, this.b)) != null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            int iIntValue = ((Number) DetailPagePanelJingXuanAnchorExp.LIZ.getValue()).intValue();
            if (iIntValue != 1 && iIntValue == 2) {
                i = R.layout.__res_0x7f0d082c;
            } else {
                i = R.layout.__res_0x7f0d082b;
            }
            viewGroup2.addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, viewGroup2, false));
            return viewGroup2;
        }
        return new View(context);
    }
}
