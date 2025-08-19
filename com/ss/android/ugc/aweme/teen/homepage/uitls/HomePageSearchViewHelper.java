package com.ss.android.ugc.aweme.teen.homepage.uitls;

import X.C0XUE;
import X.C1901760zTn;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomeSearchLottieGuideViewModel;
import com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment;
import com.ss.android.ugc.aweme.teen.search.services.SearchServiceImpl;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HomePageSearchViewHelper {
    public final TeenAmeBaseFragment LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public int LJ;

    public final LottieAnimationView LIZ() {
        return (LottieAnimationView) this.LIZLLL.getValue();
    }

    public final void LIZIZ() {
        MutableLiveData<Boolean> showSearchLottie;
        int statusBarHeight = StatusBarUtil.getStatusBarHeight();
        this.LJ = statusBarHeight;
        if (statusBarHeight == 0) {
            this.LJ = UnitUtils.dp2px(25);
        }
        LIZJ();
        LIZLLL(false);
        ComponentActivity componentActivity = (ComponentActivity) this.LIZJ.getValue();
        if (componentActivity != null) {
            HomeSearchLottieGuideViewModel homeSearchLottieGuideViewModel = (HomeSearchLottieGuideViewModel) this.LIZIZ.getValue();
            if (homeSearchLottieGuideViewModel != null) {
                showSearchLottie = homeSearchLottieGuideViewModel.getShowSearchLottie();
            } else {
                showSearchLottie = null;
            }
            C0XUE.LIZ(componentActivity, showSearchLottie, new ALambdaS912S0100000_28(this, 495));
        }
    }

    public final void LIZJ() {
        UiExtKt.LJ(LIZ(), new ALambdaS912S0100000_28(this, 494));
        LIZ().setAnimation("teen_homepage_voice_search_v1.json");
        LIZ().setImageAssetsFolder("images");
    }

    public HomePageSearchViewHelper(TeenHomePageFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = UiExtKt.LJJI(new ALambdaS858S0100000_27(this, 224));
        this.LIZJ = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 834));
        this.LIZLLL = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 835));
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            LIZJ();
            if (SearchServiceImpl.LIZ().isVoiceSearchEnabled()) {
                LIZ().cancelAnimation();
                LIZ().playAnimation();
                C1901760zTn.LIZ(LIZ(), new ALambdaS858S0100000_27(this, 223));
                return;
            }
            return;
        }
        LIZ().cancelAnimation();
        LIZ().setProgress(0.0f);
    }
}
