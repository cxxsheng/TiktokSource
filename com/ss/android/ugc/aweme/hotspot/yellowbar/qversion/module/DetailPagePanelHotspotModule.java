package com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module;

import X.C1221200hm7;
import X.C1320710kMc;
import X.C1679350th4;
import X.C21571619Nn;
import X.C2369521HiV;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DetailPagePanelHotspotModule extends FeedBottomHotListV2Module {
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "layer_mask_bar_group";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DetailPagePanelHotspotModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final QUIModuleBusinessScene LJIJ() {
        return QUIModuleBusinessScene.FEED_LAYER_MASK;
    }

    public DetailPagePanelHotspotModule() {
        super(null);
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedBottomHotListV2Module, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new C1320710kMc());
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedBottomHotListV2Module, com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int currentFontScale;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0912, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        C21571619Nn c21571619Nn = new C21571619Nn(context, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, BottomBarName.TRENDING_PAGE);
        if (c21571619Nn.LJFF.isLargeFontMode()) {
            currentFontScale = (int) (36 * c21571619Nn.LJFF.getCurrentFontScale());
        } else {
            currentFontScale = 36;
        }
        c21571619Nn.LIZLLL(currentFontScale, 16, 0, 0, 0);
        c21571619Nn.LJ(6.0f, C2369521HiV.LIZLLL.getBackgroundColor());
        c21571619Nn.LIZJ();
        return c21571619Nn.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.module.FeedBottomHotListV2Module, com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        DetailPagePanelParams detailPagePanelParams;
        C1221200hm7 c1221200hm7;
        FeedEntryModule feedEntryModule;
        View view;
        int i;
        FeedEntryModule feedEntryModule2;
        FeedEntryModule feedEntryModule3;
        View view2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        Class<?> cls = null;
        if (params instanceof DetailPagePanelParams) {
            detailPagePanelParams = (DetailPagePanelParams) params;
        } else {
            detailPagePanelParams = null;
        }
        Intrinsics.checkNotNullParameter(this, "module");
        if (detailPagePanelParams != null) {
            C1679350th4 c1679350th4 = (C1679350th4) detailPagePanelParams.w.getValue();
            if ((c1679350th4 != null && (feedEntryModule3 = c1679350th4.LIZIZ) != null && (view2 = feedEntryModule3.getView()) != null && view2.isShown()) || ((c1221200hm7 = (C1221200hm7) detailPagePanelParams.x.getValue()) != null && (feedEntryModule = c1221200hm7.LIZIZ) != null && (view = feedEntryModule.getView()) != null && view.isShown())) {
                C1679350th4 c1679350th42 = (C1679350th4) detailPagePanelParams.w.getValue();
                if (c1679350th42 != null) {
                    i = c1679350th42.LIZJ;
                } else {
                    i = -1;
                }
                C1679350th4 c1679350th43 = (C1679350th4) detailPagePanelParams.w.getValue();
                if (c1679350th43 != null && (feedEntryModule2 = c1679350th43.LIZIZ) != null) {
                    cls = feedEntryModule2.getClass();
                }
                if (i == priority() || (cls != null && cls.isAssignableFrom(DetailPagePanelHotspotModule.class))) {
                    return super.LJJIJIIJIL(aweme, params, eventType);
                }
                return 8;
            }
            return 8;
        }
        return 8;
    }
}
