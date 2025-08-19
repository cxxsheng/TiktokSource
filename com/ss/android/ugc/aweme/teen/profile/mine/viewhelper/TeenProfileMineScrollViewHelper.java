package com.ss.android.ugc.aweme.teen.profile.mine.viewhelper;

import X.AbstractC1307870k1u;
import X.C14HE;
import X.C853520XTn;
import X.C920003bv;
import X.InterfaceC1323930kRo;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.teen.base.ui.DampScrollableLayout;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment;
import com.ss.android.ugc.aweme.teen.profile.mine.TeenProfileMineViewModel;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenProfileMineScrollViewHelper extends AbstractC1307870k1u implements InterfaceC1323930kRo {
    public int d;
    public int e;

    @Override // X.InterfaceC1323930kRo
    public final boolean onScrollEnd() {
        return false;
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScrolled(float f, float f2) {
    }

    @Override // X.AbstractC1307870k1u, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Boolean LJ() {
        View view;
        TeenAmeBaseFragment teenAmeBaseFragment;
        TeenAmeBaseFragment teenAmeBaseFragment2 = this.a;
        if (teenAmeBaseFragment2 != null) {
            view = teenAmeBaseFragment2.getView();
        } else {
            view = null;
        }
        boolean z = false;
        if (view != null && (teenAmeBaseFragment = this.a) != null && teenAmeBaseFragment.isViewValid()) {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (!boolValueOf.booleanValue()) {
            return null;
        }
        return boolValueOf;
    }

    public final void LJFF() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        Boolean boolLJ = LJ();
        if (boolLJ != null) {
            boolLJ.booleanValue();
            TeenAmeBaseFragment teenAmeBaseFragment = this.a;
            if (teenAmeBaseFragment != null && (view = teenAmeBaseFragment.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z5a);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            DampScrollableLayout dampScrollableLayout = (DampScrollableLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (dampScrollableLayout != null) {
                dampScrollableLayout.setMinY(UnitUtils.dp2px(-300));
            }
            LIZLLL();
        }
    }

    public final void LIZLLL() {
        TeenAwemeListFragment teenAwemeListFragmentYk1;
        Integer numCV;
        TeenAwemeListFragment teenAwemeListFragmentYk12;
        int height;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FragmentActivity activity;
        int iLJIIL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2;
        View view3;
        View view4;
        TeenAwemeListFragment teenAwemeListFragmentYk13;
        DmtStatusView statusView;
        int height2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        int tabsMarginTop;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ViewGroup.MarginLayoutParams marginLayoutParamsLJIIJJI;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Boolean boolLJ = LJ();
        if (boolLJ != null) {
            boolLJ.booleanValue();
            TeenAmeBaseFragment teenAmeBaseFragment = this.a;
            boolean z = false;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
            if (teenAmeBaseFragment != null) {
                View view5 = teenAmeBaseFragment.getView();
                if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.z4__res_0x7f0aaa02)) != null) {
                    height2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getHeight();
                } else {
                    height2 = 0;
                }
                View view6 = teenAmeBaseFragment.getView();
                if (view6 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.z5a);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                }
                DampScrollableLayout dampScrollableLayout = (DampScrollableLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                if (dampScrollableLayout != null) {
                    tabsMarginTop = dampScrollableLayout.getTabsMarginTop();
                } else {
                    tabsMarginTop = 0;
                }
                int i2 = height2 - tabsMarginTop;
                this.d = i2;
                View view7 = teenAmeBaseFragment.getView();
                if (view7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.z3__res_0x7f0aa9db)) != null && (marginLayoutParamsLJIIJJI = UiExtKt.LJIIJJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4)) != null) {
                    i = marginLayoutParamsLJIIJJI.topMargin;
                } else {
                    i = 0;
                }
                this.e = i2 - i;
            }
            TeenProfileMineViewModel teenProfileMineViewModel = this.c;
            if (teenProfileMineViewModel != null && (teenAwemeListFragmentYk1 = teenProfileMineViewModel.Yk1()) != null && (numCV = teenAwemeListFragmentYk1.CV()) != null) {
                int iIntValue = numCV.intValue();
                TeenProfileMineViewModel teenProfileMineViewModel2 = this.c;
                if (teenProfileMineViewModel2 != null && (teenAwemeListFragmentYk12 = teenProfileMineViewModel2.Yk1()) != null) {
                    if (UiExtKt.LJIIZILJ(teenAwemeListFragmentYk12.getStatusView()) && (statusView = teenAwemeListFragmentYk12.getStatusView()) != null) {
                        height = statusView.getHeight();
                    } else {
                        height = 0;
                    }
                    TeenAmeBaseFragment teenAmeBaseFragment2 = this.a;
                    if (teenAmeBaseFragment2 != null && (view = teenAmeBaseFragment2.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z4__res_0x7f0aaa02)) != null) {
                        int height3 = iIntValue + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight() + height;
                        int i3 = C14HE.LJIIL;
                        C14HE c14he = C920003bv.LIZ;
                        TeenProfileMineViewModel teenProfileMineViewModel3 = this.c;
                        if (teenProfileMineViewModel3 != null && (teenAwemeListFragmentYk13 = teenProfileMineViewModel3.Yk1()) != null) {
                            activity = teenAwemeListFragmentYk13.getActivity();
                        } else {
                            activity = null;
                        }
                        c14he.getClass();
                        int iLJ = height3 + C14HE.LJ(activity);
                        TeenAmeBaseFragment teenAmeBaseFragment3 = this.a;
                        if (teenAmeBaseFragment3 == null || (view4 = teenAmeBaseFragment3.getView()) == null || (iLJIIL = view4.getHeight()) <= 0) {
                            iLJIIL = UiExtKt.LJIIL();
                        }
                        int i4 = iLJ - iLJIIL;
                        TeenAmeBaseFragment teenAmeBaseFragment4 = this.a;
                        if (teenAmeBaseFragment4 != null && (view3 = teenAmeBaseFragment4.getView()) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.z5a);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                        }
                        DampScrollableLayout dampScrollableLayout2 = (DampScrollableLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        if (dampScrollableLayout2 != null) {
                            if (i4 > 0) {
                                z = true;
                            }
                            dampScrollableLayout2.setCanScrollUp(z);
                        }
                        TeenAmeBaseFragment teenAmeBaseFragment5 = this.a;
                        if (teenAmeBaseFragment5 != null && (view2 = teenAmeBaseFragment5.getView()) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z5a);
                        }
                        DampScrollableLayout dampScrollableLayout3 = (DampScrollableLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                        if (dampScrollableLayout3 != null) {
                            dampScrollableLayout3.setMaxScrollHeight(i4);
                        }
                    }
                }
            }
        }
    }

    @Override // X.AbstractC1307870k1u
    public final void LIZIZ(TeenProfileMineViewModel teenProfileMineViewModel) {
        Intrinsics.checkNotNullParameter(teenProfileMineViewModel, "<this>");
        LIZJ(teenProfileMineViewModel.e, new ALambdaS912S0100000_28(this, 533));
    }

    @Override // X.AbstractC1307870k1u
    public final void LIZ(TeenAmeBaseFragment teenAmeBaseFragment) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(teenAmeBaseFragment, "<this>");
        View view = teenAmeBaseFragment.getView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z5a);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        DampScrollableLayout dampScrollableLayout = (DampScrollableLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (dampScrollableLayout != null) {
            dampScrollableLayout.setOnScrollListener(this);
        }
        View view2 = teenAmeBaseFragment.getView();
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z5a);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        DampScrollableLayout dampScrollableLayout2 = (DampScrollableLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (dampScrollableLayout2 != null) {
            dampScrollableLayout2.setTabsMarginTop(C853520XTn.LIZJ() + UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070ab5) + UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070aa4));
        }
        View view3 = teenAmeBaseFragment.getView();
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.z5a);
        }
        DampScrollableLayout dampScrollableLayout3 = (DampScrollableLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (dampScrollableLayout3 != null) {
            dampScrollableLayout3.setCanScrollUp(false);
        }
        LJFF();
    }

    @Override // X.InterfaceC1323930kRo
    public final void onScroll(int i, int i2) {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Float> mutableLiveData2;
        LIZLLL();
        float fMin = Math.min(1.0f, Math.max(0.0f, (i - this.e) / (this.d - r1)));
        TeenProfileMineViewModel teenProfileMineViewModel = this.c;
        if (teenProfileMineViewModel != null && (mutableLiveData2 = teenProfileMineViewModel.a) != null) {
            mutableLiveData2.setValue(Float.valueOf(fMin));
        }
        TeenProfileMineViewModel teenProfileMineViewModel2 = this.c;
        if (teenProfileMineViewModel2 != null && (mutableLiveData = teenProfileMineViewModel2.b) != null) {
            mutableLiveData.setValue(Integer.valueOf(i));
        }
    }
}
