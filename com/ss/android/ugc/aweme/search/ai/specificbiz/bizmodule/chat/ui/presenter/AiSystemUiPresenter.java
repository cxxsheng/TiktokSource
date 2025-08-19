package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.presenter;

import X.C0Z8X;
import X.C1200530hEm;
import X.C1202560hI3;
import X.C1204110hKY;
import X.C846220X1l;
import X.C873403Mr;
import X.C942103fU;
import Y.AObjectS164S0100000_26;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.NavigationBarHelper;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiSystemUiPresenter extends QPresenter {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 592));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 591));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ImmersionBar.with(getQContext().activity()).destroy();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1202560hI3 c1202560hI3Yk1;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        EnterMobParams enterMobParams;
        MutableLiveData<Boolean> mutableLiveData;
        EnterMobParams enterMobParams2;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        C1200530hEm c1200530hEm = (C1200530hEm) this.b.getValue();
        String enterType = null;
        if (c1200530hEm != null) {
            c1202560hI3Yk1 = c1200530hEm.Yk1();
        } else {
            c1202560hI3Yk1 = null;
        }
        boolean z = true;
        if (C942103fU.LIZ) {
            if (c1202560hI3Yk1 != null && (enterMobParams2 = c1202560hI3Yk1.LIZ) != null) {
                enterType = enterMobParams2.getEnterType();
            }
            if (Intrinsics.areEqual(enterType, "seven_split_screen")) {
                C1204110hKY c1204110hKY = (C1204110hKY) this.a.getValue();
                if (c1204110hKY != null && (mutableLiveData = c1204110hKY.a) != null) {
                    mutableLiveData.observe(fragmentActivityActivity, new C873403Mr(new ALambdaS886S0100000_2(fragmentActivityActivity, 335)));
                }
            } else {
                StatusBarUtils.setTransparentSystemUI(fragmentActivityActivity);
                ImmersionBar immersionBarWith = ImmersionBar.with(fragmentActivityActivity);
                immersionBarWith.statusBarDarkFont(!C0Z8X.LIZ(fragmentActivityActivity));
                immersionBarWith.init();
            }
        } else {
            try {
                Window window = fragmentActivityActivity.getWindow();
                if (window != null) {
                    if (c1202560hI3Yk1 != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
                        enterType = enterMobParams.getEnterType();
                    }
                    if (Intrinsics.areEqual(enterType, "seven_split_screen")) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = 0;
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.__res_0x7f0617e2);
                    }
                    window.setStatusBarColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                }
                if (TiktokSkinHelper.isNightMode()) {
                    z = false;
                }
                StatusBarUtil.LJ(fragmentActivityActivity, z);
                Window window2 = fragmentActivityActivity.getWindow();
                if (window2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 67108864);
                }
                Window window3 = fragmentActivityActivity.getWindow();
                if (window3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window3, 2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.pre.AiSystemUiPresenter", "inthe", "java/lang/Exception", ProfileManager.VERSION);
                SearchTool.LJIIL("SearchCommonCustomCrash", e);
            }
        }
        NavigationBarHelper navigationBarHelperLIZ = C846220X1l.LIZ(fragmentActivityActivity);
        navigationBarHelperLIZ.Zk1(new NavigationBarHelper.ColorInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.__res_0x7f06013d)));
        navigationBarHelperLIZ.Yk1(fragmentActivityActivity, new AObjectS164S0100000_26(fragmentActivityActivity, 113));
    }
}
