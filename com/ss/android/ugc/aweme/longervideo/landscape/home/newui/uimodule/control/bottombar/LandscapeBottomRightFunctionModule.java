package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar;

import X.C20123013hh;
import X.C2294708sA;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ResolutionSelectExperiment;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutStrategyExp;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.bottombar.PadZoomInIconModule;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeBottomRightFunctionModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeBottomRightFunctionModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    public LandscapeBottomRightFunctionModule() {
        super(R.id.p6l);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        Unit unit;
        FragmentActivity fragmentActivityRequireActivity;
        List<QUIModule> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new LandscapeSpeedIconModule(), new LandscapeResolutionIconModule(), new LandscapeEpisodeIconModule(), new LandscapeMixIconModule(), new LandscapeLVPlusIconModuleV2(), new PadZoomInIconModule());
        try {
            Fragment fragment = getUiManager().getFragment();
            if (fragment != null && (fragmentActivityRequireActivity = fragment.requireActivity()) != null) {
                C20123013hh c20123013hh = ResolutionSelectExperiment.LIZ;
                if (ResolutionSelectExperiment.LIZLLL(((LandscapeActivityVM) ViewModelProviders.of(fragmentActivityRequireActivity).get(LandscapeActivityVM.class)).g1)) {
                    listMutableListOf.add(new LandscapeSelectResolutionModule());
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.hom.new5.uim.con7.bo.lan51", "submod9", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (((C2294708sA) LandscapeLayoutStrategyExp.LIZIZ.getValue()).LIZLLL()) {
            listMutableListOf.add(new BottomLandscapeMoreIconModule());
        }
        return listMutableListOf;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d22fc, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
