package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.uimodule.LVLandscapeCastCtrlModule;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.uimodule.SVLandscapeCastUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.above.DanmakuActivityLayerModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.loading.LandscapeNetLoadingModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.below.loading.LandscapePlayLoadingModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapeAdsPaymentBlockModuleV2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapeAdsPaymentNoPreviewModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapeLVideoAdsPaymentBlockModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapePayNoPreviewModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapePaymentBlockModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapePlayletLuckyTaskModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapeSelectMemberModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.mask.LandscapePaymentDeviceOverModule;
import com.ss.android.ugc.aweme.longervideo.landscape.lvplus.LVideoLandscapeWaterMarkModule;
import com.ss.android.ugc.aweme.longervideo.landscape.xigua.uimodule.XiGuaWaterMarkModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeBelowControlModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeBelowControlModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    public LandscapeBelowControlModule() {
        super(R.id.smq);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LVideoLandscapeWaterMarkModule());
        arrayList.add(new LVLandscapeCastCtrlModule());
        arrayList.add(new LandscapePlayLoadingModule());
        arrayList.add(new LandscapePayNoPreviewModule());
        arrayList.add(new LandscapeAdsPaymentNoPreviewModule());
        arrayList.add(new LandscapePaymentBlockModule());
        arrayList.add(new LandscapeAdsPaymentBlockModuleV2());
        arrayList.add(new LandscapeLVideoAdsPaymentBlockModule());
        arrayList.add(new LandscapeNetLoadingModule());
        arrayList.add(new DanmakuActivityLayerModule());
        arrayList.add(new XiGuaWaterMarkModule());
        arrayList.add(new SVLandscapeCastUIModule());
        arrayList.add(new LandscapeSelectMemberModule());
        arrayList.add(new LandscapePaymentDeviceOverModule());
        arrayList.add(new LandscapePlayletLuckyTaskModule());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }
}
