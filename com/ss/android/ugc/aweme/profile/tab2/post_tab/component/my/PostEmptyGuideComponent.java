package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my;

import O.O;
import X.C10UV;
import X.C10XG;
import X.C10XJ;
import X.C1DZD;
import X.C216200lh;
import X.C865003Jl;
import X.InterfaceC19307810Yv;
import X.InterfaceC19509311Ei;
import X.InterfaceC2262671DaY;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.ProfileMixListViewModel;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.util.PostTabEmptyTaskGuide;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class PostEmptyGuideComponent extends AbsTabComponent implements C10XG, InterfaceC19509311Ei {
    public final List<C10XJ> e;
    public C10XJ f;
    public final String g;

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostEmptyGuideComponent";
    }

    @Override // X.InterfaceC19509311Ei
    public final FragmentManager LIZ() {
        Fragment fragment = this.b;
        if (fragment != null) {
            return fragment.getChildFragmentManager();
        }
        return null;
    }

    @Override // X.InterfaceC19509311Ei
    public final PostTabFragment2 LIZIZ() {
        Fragment fragment = this.b;
        if (fragment instanceof PostTabFragment2) {
            return (PostTabFragment2) fragment;
        }
        return null;
    }

    @Override // X.C10XG
    public final void d51() {
        C10XJ c10xj = this.f;
        if (c10xj != null) {
            c10xj.LIZIZ();
        }
        this.f = null;
    }

    @Override // X.InterfaceC19509311Ei
    public final Context getContext() {
        Fragment fragment = this.b;
        if (fragment != null) {
            return fragment.getContext();
        }
        return null;
    }

    @Override // X.C10XG
    public final int getScrollHeight() {
        C10XJ c10xj = this.f;
        if (c10xj != null) {
            return c10xj.LIZLLL();
        }
        return DuxUnitExtensionKt.dp2px(180);
    }

    public PostEmptyGuideComponent() {
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.g = "PostEmptyGuideComponent";
        arrayList.add(new PostTabEmptyTaskGuide(this));
    }

    @Override // X.InterfaceC19509311Ei
    public final C10UV LLLI() {
        C1DZD c1dzdPy;
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null) {
            return c1dzdPy.LLLI();
        }
        return null;
    }

    @Override // X.InterfaceC19509311Ei
    public final ViewGroup getRootView() {
        C1DZD c1dzdPy;
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null) {
            return c1dzdPy.rd();
        }
        return null;
    }

    public final void LJIIIZ() {
        MutableLiveData<Integer> mutableLiveDataYk1;
        Integer value;
        View viewLIZJ;
        View viewLIZJ2;
        FragmentActivity fragmentActivityLIZLLL = LIZLLL();
        if (fragmentActivityLIZLLL != null && C216200lh.LIZ) {
            ProfileMixListViewModel.Companion.getClass();
            ProfileMixListViewModel profileMixListViewModelLIZ = ProfileMixListViewModel.Companion.LIZ(fragmentActivityLIZLLL);
            if (profileMixListViewModelLIZ != null && (mutableLiveDataYk1 = profileMixListViewModelLIZ.Yk1()) != null && (value = mutableLiveDataYk1.getValue()) != null) {
                int iIntValue = value.intValue();
                if (iIntValue <= 0 && ProfileLargeFontRefineExp.LIZ()) {
                    C10XJ c10xj = this.f;
                    if (c10xj != null && (viewLIZJ2 = c10xj.LIZJ()) != null) {
                        LayoutParamExtensionsKt.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewLIZJ2);
                        return;
                    }
                    return;
                }
                C10XJ c10xj2 = this.f;
                if (c10xj2 == null || (viewLIZJ = c10xj2.LIZJ()) == null) {
                    return;
                }
                LayoutParamExtensionsKt.LJII(iIntValue, viewLIZJ);
            }
        }
    }

    @Override // X.C10XG
    public final void ui0() {
        PandaLog.LIZLLL(this.g, "showEmptyGuide");
        try {
            Iterator it = ((ArrayList) this.e).iterator();
            while (it.hasNext()) {
                C10XJ c10xj = (C10XJ) it.next();
                if (c10xj.LIZ()) {
                    c10xj.LJFF();
                    String str = this.g;
                    new StringBuilder();
                    c10xj.LJ();
                    PandaLog.LIZLLL(str, O.C("PostTabEmptyTaskGuide", " show"));
                    this.f = c10xj;
                    LJIIIZ();
                }
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.com3.my.pos25", "sempgu", "java/lang/IllegalStateException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            d51();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    public final void LJI(Fragment fragment, Fragment root, InterfaceC2262671DaY interfaceC2262671DaY) {
        MutableLiveData<Integer> mutableLiveDataYk1;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        super.LJI(fragment, root, interfaceC2262671DaY);
        FragmentActivity fragmentActivityLIZLLL = LIZLLL();
        if (fragmentActivityLIZLLL != null && C216200lh.LIZ) {
            ProfileMixListViewModel.Companion.getClass();
            ProfileMixListViewModel profileMixListViewModelLIZ = ProfileMixListViewModel.Companion.LIZ(fragmentActivityLIZLLL);
            if (profileMixListViewModelLIZ != null && (mutableLiveDataYk1 = profileMixListViewModelLIZ.Yk1()) != null) {
                mutableLiveDataYk1.observe(fragmentActivityLIZLLL, new C865003Jl(new ALambdaS922S0100000_38(this, 746)));
            }
        }
    }
}
