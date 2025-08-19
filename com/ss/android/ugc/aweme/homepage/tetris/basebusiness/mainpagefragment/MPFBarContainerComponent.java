package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C039G;
import X.C0O4K;
import X.C0XU1;
import X.C14HC;
import X.C14HE;
import X.C19WO;
import X.C2207811BMi;
import X.C788130Up6;
import X.C920003bv;
import X.InterfaceC1671650tUe;
import Y.AObjectS170S0100000_33;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledView;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFBarContainerComponent;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.HomePageUIService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MPFBarContainerComponent extends BaseComponent<ViewModel> implements InterfaceC1671650tUe {
    public static final /* synthetic */ Collection b;
    public VisibilityControlledView a;

    static {
        ArrayList arrayList = new ArrayList(4);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFBarContainerComponent";
    }

    @Override // X.InterfaceC1671650tUe
    public final void Q8() {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.Q8();
        }
    }

    @Override // X.InterfaceC1671650tUe
    public final void hJ0(int i) {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.UC0(i);
        }
    }

    @Override // X.InterfaceC1671650tUe
    public final void mN0(float f) {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.GY(f);
        }
    }

    @Override // X.InterfaceC1671650tUe
    public final void yo0(float f) {
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.gb(f, "PureCardControllerComponent_setTabAlpha");
        }
        VisibilityControlledView visibilityControlledView = this.a;
        if (visibilityControlledView != null) {
            visibilityControlledView.setAlpha(f);
        }
    }

    @Override // X.InterfaceC1671650tUe
    public final void yv0(String caller, boolean z) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MPFBarContainerComponent caller:");
        sb.append(caller);
        sb.append(" setTabBackground withColor: ");
        sb.append(z);
        c2207811BMi.LIZLLL("HsBottomTabVisibility", StringBuilderCache.release(sb));
        VisibilityControlledView visibilityControlledView = this.a;
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        int i2 = 0;
        if (C14HE.LJIILIIL) {
            if (z) {
                i2 = 8;
            }
            ViewUtils.LJIILIIL(visibilityControlledView, i2);
        } else if (visibilityControlledView != null) {
            if (z) {
                i2 = 4;
            }
            visibilityControlledView.setVisibility(i2);
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C19WO c19wo = (C19WO) C788130Up6.LJFF(C19WO.class, activity);
        if (c19wo != null) {
            c19wo.Vo();
        }
    }

    @Override // X.InterfaceC1671650tUe
    public final void wy(int i, int i2, String caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.J21(i, i2, caller, false);
        }
        VisibilityControlledView visibilityControlledView = this.a;
        if (visibilityControlledView != null) {
            visibilityControlledView.LIZ(i, i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        VisibilityControlledView visibilityControlledView;
        View view;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC1671650tUe.class, this, activity);
            return;
        }
        String str = null;
        if (i == 102) {
            Fragment fragment = getFragment();
            if (fragment != null && (view = fragment.getView()) != null) {
                visibilityControlledView = (VisibilityControlledView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, HomePageUIService.INSTANCE.getBottomTabDividerResId());
            } else {
                visibilityControlledView = null;
            }
            this.a = visibilityControlledView;
            Fragment fragment2 = getFragment();
            if (fragment2 != null) {
                C788130Up6.LIZ.getClass();
                C788130Up6.LIZ(InterfaceC1671650tUe.class, this, fragment2);
            }
            C14HE.LJIJJ = new C14HC() { // from class: X.1BSc
                @Override // X.C14HC
                public final void LIZ(int i2) {
                    if (i2 == 0) {
                        MPFBarContainerComponent mPFBarContainerComponent = this.LIZ;
                        mPFBarContainerComponent.getClass();
                        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MPFBarContainerComponent caller:");
                        sb.append("setOnGetDesiredBottomSpaceHeightListener");
                        sb.append(", updateTabDividerVisibility, visibility: ");
                        sb.append(0);
                        c2207811BMi.LIZLLL("HsBottomTabVisibility", StringBuilderCache.release(sb));
                        UIUtils.setViewVisibility(mPFBarContainerComponent.a, 0);
                    }
                }
            };
            Fragment fragment3 = getFragment();
            if (fragment3 != null) {
                str = C0XU1.LIZ(fragment3).b;
            }
            CleanModeServiceImpl.LJJIIJ().observeNonHolderClean(getFragment(), str, new AObjectS170S0100000_33(this, ReportExperiment.MASK_REPORT));
            return;
        }
        if (i == 103) {
            C14HE.LJIJJ = null;
        } else if (i == 104) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC1671650tUe.class, this);
        }
    }
}
