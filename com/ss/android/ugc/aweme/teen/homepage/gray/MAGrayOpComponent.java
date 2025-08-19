package com.ss.android.ugc.aweme.teen.homepage.gray;

import X.C1300200jpX;
import X.C858803Hb;
import X.InterfaceC1303640jv5;
import Y.AObjectS165S0100000_28;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS404S0000000_45;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MAGrayOpComponent {
    public static void LIZ(final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1300200jpX.LIZ(activity).Yk1(new InterfaceC1303640jv5() { // from class: X.19m1
            @Override // X.InterfaceC1303640jv5
            public final void K3(String str, String str2) {
                C2208601BPj c2208601BPj = C2208601BPj.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[MAGrayOpComponent]: teen onBottomTabChanged, toFragmentTag:");
                sb.append(str);
                c2208601BPj.LIZLLL("Gray", StringBuilderCache.release(sb));
                ((HomePageTabActivityVM) ViewModelProviders.of(activity).get(HomePageTabActivityVM.class)).getMainTabSelectedEvent().setValue(Boolean.valueOf(Intrinsics.areEqual(str, "TEEN_TAB_HOME")));
                if (Intrinsics.areEqual(str, "TEEN_TAB_HOME")) {
                    GlobalGrayManagerOp.INSTANCE.getClass();
                    AbstractC21678119lw abstractC21678119lwLJI = GlobalGrayManagerOp.LJI();
                    abstractC21678119lwLJI.getClass();
                    if (GlobalGrayManagerOp.LJII() && Intrinsics.areEqual(GlobalGrayManagerOp.LJ().LIZIZ(), "home") && !abstractC21678119lwLJI.LIZLLL) {
                        GlobalGrayManagerOp.LIZ.log("enterMainTab, applyToMainActivity", null);
                        abstractC21678119lwLJI.LIZ();
                    }
                    if (abstractC21678119lwLJI.LIZIZ()) {
                        GlobalGrayDepend globalGrayDepend = GlobalGrayManagerOp.LIZ;
                        if (globalGrayDepend.LJ()) {
                            globalGrayDepend.log("enterMainTab and current is in recommend, applyToMainActivity", null);
                            abstractC21678119lwLJI.LIZ();
                            return;
                        }
                        return;
                    }
                    return;
                }
                GlobalGrayManagerOp.INSTANCE.getClass();
                AbstractC21678119lw abstractC21678119lwLJI2 = GlobalGrayManagerOp.LJI();
                if (!abstractC21678119lwLJI2.LIZJ) {
                    return;
                }
                GlobalGrayManagerOp.LIZ.log("exitMainTab, resetMainActivity", null);
                abstractC21678119lwLJI2.LJ();
            }
        });
        ((HomePageTabActivityVM) ViewModelProviders.of(activity).get(HomePageTabActivityVM.class)).getRecommendTabSelectedEvent().observe(activity, new C858803Hb(AFLambdaS404S0000000_45.get$arr$(6)));
        ScrollSwitchViewModel scrollSwitchViewModel = ScrollSwitchViewModel.Companion.get(activity);
        AObjectS165S0100000_28 aObjectS165S0100000_28 = new AObjectS165S0100000_28(scrollSwitchViewModel, 181);
        scrollSwitchViewModel.getClass();
        scrollSwitchViewModel.a.observe(activity, aObjectS165S0100000_28);
        MainPageDataViewModel.Companion.get(activity).getFeedConsumeContent().observe(activity, new C858803Hb(AFLambdaS353S0000000_1.get$arr$(430)));
    }
}
