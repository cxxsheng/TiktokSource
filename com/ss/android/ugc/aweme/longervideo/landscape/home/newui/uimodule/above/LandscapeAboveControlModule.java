package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.above;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.CopyRightLVideoMidAdsExperiment;
import com.ss.android.ugc.aweme.exp.LVideoPaySetting;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.uimodule.LandscapeCastCtrlModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeMultiSpeedSettings;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.above.guide.LandscapeGuideModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.DanmakuCountScrollingModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.LandscapeAdsPaymentTipModuleV2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.LandscapeLVideoAdsPaymentTipModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.LandscapeMLVideoMidAdsGroupModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.LandscapePayTipModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.LandscapePaymentTipModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar.TipsModule2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.lvideo.format.LandscapeFormatComponentModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.LandscapeFragmentPanelModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.physical.OPhysicalEventPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.VideoDiggModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity.physical.LandscapeBrightnessTipModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity.physical.LandscapeVolumeTipModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.mask.LandscapeEpisodePanelModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.mask.LandscapeInvalidFeedModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.mask.LandscapeLimitDeviceModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.mask.LandscapeMultiSpeedTipsModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.mask.LandscapeTryoutEndPageModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeAboveControlModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeAboveControlModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    public LandscapeAboveControlModule() {
        super(R.id.sm_);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        qGroupPresenter2.add(new OPhysicalEventPresenter(fragment));
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LandscapeThumbModule());
        arrayList.add(new TipsModule2());
        arrayList.add(new LandscapeChapterEntranceCleanModule());
        arrayList.add(new DanmakuCountScrollingModule());
        arrayList.add(new LandscapeMixIconPreviewModule());
        if (LVideoPaySetting.LIZ()) {
            arrayList.add(new LandscapePayTipModule());
        }
        arrayList.add(new LandscapePaymentTipModule());
        arrayList.add(new LandscapeAdsPaymentTipModuleV2());
        arrayList.add(new LandscapeLVideoAdsPaymentTipModule());
        if (CopyRightLVideoMidAdsExperiment.LIZ()) {
            arrayList.add(new LandscapeMLVideoMidAdsGroupModule());
        }
        arrayList.add(new LandscapeFormatComponentModule());
        arrayList.add(new LandscapeInvalidFeedModule());
        arrayList.add(new LandscapeGuideModule());
        arrayList.add(new LandscapeCastCtrlModule());
        if (!LandscapeMultiSpeedSettings.LIZ()) {
            arrayList.add(new LandscapeMultiSpeedTipsModule());
        }
        if (LVideoPaySetting.LIZ()) {
            arrayList.add(new LandscapeTryoutEndPageModule());
            arrayList.add(new LandscapeLimitDeviceModule());
        }
        arrayList.add(new VideoDiggModule());
        arrayList.add(new LandscapeFragmentPanelModule());
        arrayList.add(new LandscapeEpisodePanelModule());
        arrayList.add(new LandscapeBrightnessTipModule());
        arrayList.add(new LandscapeVolumeTipModule());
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
