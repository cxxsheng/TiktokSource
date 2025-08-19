package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2;

import X.C2294708sA;
import X.C2296808sV;
import X.C793202wZ;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutStrategyExp;
import com.ss.android.ugc.aweme.longervideo.landscape.view.SortedRoundLinearLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class MorePanelCommonItemModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MorePanelCommonItemModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    public MorePanelCommonItemModule() {
        super(R.id.rkc);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DisLikeModule2(0));
        arrayList.add(new ReportModule2(0));
        if (C2296808sV.LIZ) {
            arrayList.add(new AddWatchLaterModule2(0));
        }
        if (C793202wZ.LIZ) {
            arrayList.add(new LandscapeCacheVideoModule2(0));
        }
        Lazy lazy = LandscapeLayoutStrategyExp.LIZIZ;
        if (((C2294708sA) lazy.getValue()).LIZ()) {
            arrayList.add(new CastVideoModule2(0));
        }
        arrayList.add(new LandscapePcResumeModule2(0));
        if (((C2294708sA) lazy.getValue()).LIZIZ()) {
            arrayList.add(new MorePanelFeedShareBtnModule(0));
        }
        arrayList.add(new LandscapeTimingCloseModule2(0));
        arrayList.add(new PlaybackModeModule2(0));
        arrayList.add(new DanmakuSettingsModule2(0));
        if (BgAudioPlaybackModeConfig.LIZLLL()) {
            arrayList.add(new LandscapeBgPlaySettingModule(0));
        } else {
            arrayList.add(new KeepBgPlayModule2(0));
            arrayList.add(new LandscapePiPModule2(0));
        }
        arrayList.add(new LandscapeAutoRotateModule2(0));
        arrayList.add(new LandscapeSubtitleSettingModule2(0));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        SortedRoundLinearLayout sortedRoundLinearLayout = new SortedRoundLinearLayout(context, null);
        sortedRoundLinearLayout.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        sortedRoundLinearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(sortedRoundLinearLayout, new FrameLayout.LayoutParams(-1, -2));
        return sortedRoundLinearLayout;
    }
}
