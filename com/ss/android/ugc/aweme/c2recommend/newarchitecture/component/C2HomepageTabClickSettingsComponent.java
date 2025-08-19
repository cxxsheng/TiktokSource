package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component;

import X.C0ME3;
import X.C0MEN;
import X.C1229680hzn;
import X.C1229730hzs;
import X.C1B8J;
import X.C2206481BHf;
import X.C2206531BHk;
import X.C383240Etb;
import X.C855740Xar;
import Y.ACListenerS33S0200000_20;
import android.app.Dialog;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HideButtonAndChangeAnimExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2OnlyHideSelectBtnSettings;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class C2HomepageTabClickSettingsComponent extends C1B8J {
    public View b;
    public View c;
    public View d;
    public View e;
    public Dialog f;
    public String g;
    public boolean h;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 274));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 113));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 114));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(171));

    @Override // X.C1B8J
    public final void LJJ() {
        LJJIIJZLJL();
    }

    public final void LJJIIJZLJL() {
        Dialog dialog;
        Dialog dialog2 = this.f;
        if (dialog2 != null && dialog2.isShowing() && (dialog = this.f) != null) {
            dialog.dismiss();
        }
        C855740Xar.LIZ.getClass();
        C855740Xar.LJFF();
    }

    @Override // X.C1B8J
    public final void setUserVisibleHint(boolean z) {
        if (!z) {
            LJJIIJZLJL();
        }
    }

    public final void LJJIJ(boolean z) {
        boolean z2;
        if (C2HideButtonAndChangeAnimExp.LIZIZ() && C2OnlyHideSelectBtnSettings.LIZ() && ((SelectedBtnComponent) LJIILIIL().N20(Reflection.getOrCreateKotlinClass(SelectedBtnComponent.class))).q) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z) {
            View view = this.b;
            if (view != null) {
                view.setVisibility(0);
            }
            this.h = true;
            LJJIIZI(z2, true);
            return;
        }
        View view2 = this.b;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.h = false;
        LJJIIZI(z2, false);
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Fragment fragment;
        LifecycleCoroutineScope lifecycleScope;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cy5);
        viewGroup.setVisibility(0);
        Intrinsics.checkNotNull(viewGroup);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d10fe, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 0);
        View view2 = this.b;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS33S0200000_20(this, view2, 31));
        }
        View view3 = this.b;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.v_h_res_0x7f0a91e1);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.czh);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cy__res_0x7f0a178a);
        LJJIIZI(true, true);
        this.h = true;
        C2ViewHelper c2ViewHelper = C2ViewHelper.LIZ;
        View view4 = this.c;
        c2ViewHelper.getClass();
        C2ViewHelper.LJI(view4, 2);
        if (C2HideButtonAndChangeAnimExp.LIZIZ() && C2OnlyHideSelectBtnSettings.LIZ()) {
            C0ME3 c0me3LJIILIIL = LJIILIIL();
            c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C2206481BHf.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 137));
        }
        LJJIJ(false);
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C1229730hzs.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 138));
        C2206531BHk c2206531BHk = (C2206531BHk) this.j.getValue();
        if (c2206531BHk != null && (mutableLiveData = c2206531BHk.b) != null) {
            mutableLiveData.observe(LJIILIIL().getFragment(), new C383240Etb(new ALambdaS930S0100000_46(this, 139)));
        }
        C0ME3 c0me3LJIILIIL3 = LJIILIIL();
        c0me3LJIILIIL3.WE0(Reflection.getOrCreateKotlinClass(C1229680hzn.class), c0me3LJIILIIL3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 140));
        C0MEN c0men = (C0MEN) this.k.getValue();
        if (c0men != null && (nextLiveData2 = c0men.d) != null) {
            nextLiveData2.observe(LJIILIIL().getFragment().getViewLifecycleOwner(), new C383240Etb(new ALambdaS930S0100000_46(this, 141)));
        }
        C0MEN c0men2 = (C0MEN) this.k.getValue();
        if (c0men2 != null && (nextLiveData = c0men2.c) != null) {
            nextLiveData.observe(LJIILIIL().getFragment().getViewLifecycleOwner(), new C383240Etb(new ALambdaS930S0100000_46(this, 142)));
        }
        if (C2FeedSwitchPreviewEntry.LIZIZ() && (fragment = LJIILIIL().getFragment()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragment)) != null) {
            lifecycleScope.launchWhenCreated(new C2HomepageTabClickSettingsComponent$observePreviewState$1(this, null));
        }
    }

    public final void LJJIIZI(boolean z, boolean z2) {
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        FrameLayout.LayoutParams layoutParams4;
        FrameLayout.LayoutParams layoutParams5;
        ViewGroup.LayoutParams layoutParams6 = null;
        if (z) {
            if (z2) {
                View view = this.c;
                if (view != null) {
                    layoutParams3 = view.getLayoutParams();
                } else {
                    layoutParams3 = null;
                }
                if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                    layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                } else {
                    layoutParams4 = null;
                }
                if (layoutParams4 != null) {
                    float f = 16;
                    layoutParams4.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams4.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams4.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams4.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                if (((Boolean) this.l.getValue()).booleanValue()) {
                    View view2 = this.c;
                    if (view2 != null) {
                        view2.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    View view3 = this.b;
                    if (view3 != null) {
                        view3.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                } else {
                    View view4 = this.c;
                    if (view4 != null) {
                        view4.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    View view5 = this.b;
                    if (view5 != null) {
                        view5.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                }
                View view6 = this.d;
                if (view6 != null) {
                    layoutParams6 = view6.getLayoutParams();
                }
                if ((layoutParams6 instanceof FrameLayout.LayoutParams) && (layoutParams5 = (FrameLayout.LayoutParams) layoutParams6) != null) {
                    float f2 = 16;
                    layoutParams5.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams5.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams5.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams5.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                View view7 = this.d;
                if (view7 != null) {
                    view7.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                View view8 = this.e;
                if (view8 != null) {
                    view8.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    return;
                }
                return;
            }
        } else {
            if (z2) {
                View view9 = this.c;
                if (view9 != null) {
                    layoutParams6 = view9.getLayoutParams();
                }
                if ((layoutParams6 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams6) != null) {
                    float f3 = 16;
                    layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                View view10 = this.c;
                if (view10 != null) {
                    view10.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                View view11 = this.b;
                if (view11 == null) {
                    return;
                }
                view11.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
            if (!z) {
                return;
            }
        }
        View view12 = this.d;
        if (view12 != null) {
            layoutParams6 = view12.getLayoutParams();
        }
        if ((layoutParams6 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams6) != null) {
            float f4 = 16;
            layoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        View view13 = this.d;
        if (view13 != null) {
            view13.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View view14 = this.e;
        if (view14 == null) {
            return;
        }
        view14.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }
}
