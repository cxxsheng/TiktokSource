package com.ss.android.ugc.aweme.tools.infini.generictemplate.panel;

import X.AbstractC677700QbN;
import X.C1098904Bk;
import X.C1373440ljf;
import X.C1373530ljo;
import X.C1373560ljr;
import X.C706770RhA;
import X.C772630UCk;
import X.InterfaceC1373450ljg;
import X.InterfaceC1373520ljn;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.CameraUIUnifyV1;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.seekbar.CustomEventConstraintLayout;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarAnimateState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class GenericTemplateRootScene extends UIScene<C1373530ljo, C1373560ljr> {
    public static final int d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 261, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 215, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;
    public final C772630UCk a;
    public volatile boolean b;
    public final Lazy c;

    public final InterfaceC1373520ljn LLJJIJIIJIL() {
        return (InterfaceC1373520ljn) this.c.getValue();
    }

    static {
        int iRoundToInt;
        float f2;
        DisplayMetrics displayMetrics;
        if (CameraUIUnifyV1.LIZ()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 252, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 245, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        f = iRoundToInt;
        g = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 196, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 232, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (CameraUIUnifyV1.LIZ()) {
            f2 = 63;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f2 = 56;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        i = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, displayMetrics));
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        CustomEventConstraintLayout customEventConstraintLayout;
        super.onActivityCreated(bundle);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373530ljo) obj).LIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 899), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373530ljo) obj).LIZIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 906), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373530ljo) obj).LIZJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 907), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373530ljo) obj).LJIJJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 908), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373530ljo) obj).LJIIIIZZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 889), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373530ljo) obj).LJIIJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 890), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373530ljo) obj).LJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 891), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373530ljo) obj).LJFF;
            }
        }, null, new ALambdaS913S0100000_29(this, 892), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373530ljo) obj).LJI);
            }
        }, null, new ALambdaS913S0100000_29(this, 893), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373530ljo) obj).LJII;
            }
        }, null, new ALambdaS913S0100000_29(this, 894), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373530ljo) obj).LJIIIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 895), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373530ljo) obj).LJIIJJI;
            }
        }, null, new ALambdaS913S0100000_29(this, 896), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373530ljo) obj).LJIILL);
            }
        }, null, new ALambdaS913S0100000_29(this, 897), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.27
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373530ljo) obj).LJIILJJIL);
            }
        }, null, new ALambdaS913S0100000_29(this, 898), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.29
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373530ljo) obj).LJIILLIIL;
            }
        }, null, new ALambdaS913S0100000_29(this, 900), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.31
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373530ljo) obj).LJIIZILJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 901), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.33
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373530ljo) obj).LJIIL);
            }
        }, null, new ALambdaS913S0100000_29(this, 902), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.35
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373530ljo) obj).LJIILIIL);
            }
        }, null, new ALambdaS913S0100000_29(this, 903), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.37
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373530ljo) obj).LJIJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 904), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.panel.GenericTemplateRootScene.onActivityCreated.39
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373530ljo) obj).LJIJI);
            }
        }, null, new ALambdaS913S0100000_29(this, 905), 2, null);
        LLJJIJIIJIL().getProgressBar().setRestrictDyWhenDrag(false);
        LLJJIJIIJIL().getProgressBar().setRestrictSlop(false);
        LLJJIJIIJIL().getProgressBar().setDefaultAnimateState(new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, C1098904Bk.LIZIZ(10), C1098904Bk.LIZIZ(10), 0, C1098904Bk.LIZIZ(34), 128, 872415231, 0, C1098904Bk.LIZIZ(0), C1098904Bk.LIZIZ(0), 0.0f, 0.0f, false, 123983));
        LLJJIJIIJIL().getProgressBar().setPauseAnimateState(new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, C1098904Bk.LIZIZ(10), C1098904Bk.LIZIZ(10), 0, C1098904Bk.LIZIZ(36), 255, 872415231, 0, C1098904Bk.LIZIZ(6), C1098904Bk.LIZIZ(6), 0.0f, 0.0f, false, 123983));
        LLJJIJIIJIL().getProgressBar().setDraggingAnimateState(new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, C1098904Bk.LIZIZ(10), C1098904Bk.LIZIZ(10), 0, C1098904Bk.LIZIZ(43), 204, ToolsSeekBarAnimateState.LJIJ, 0, C1098904Bk.LIZIZ(8), C1098904Bk.LIZIZ(15), 0.0f, C1098904Bk.LIZIZ(0), false, 74831));
        if ((LLJJIJIIJIL().getProgressBar() instanceof InterfaceC1373450ljg) && getActivity() != null) {
            ToolsCustomizedUISeekBar progressBar = LLJJIJIIJIL().getProgressBar();
            if (progressBar != null) {
                float f2 = 20;
                progressBar.setExpandBounding(new Rect(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }
            Activity activity = getActivity();
            if (activity != null && (customEventConstraintLayout = (CustomEventConstraintLayout) activity.findViewById(R.id.hgs)) != null) {
                Activity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2);
                customEventConstraintLayout.setTouchDelegate(new C1373440ljf(activity2, LLJJIJIIJIL().getProgressBar()));
            }
        }
        LLJJIJIIJIL().getProgressBar().setOnSeekBarChangeListener(new AbstractC677700QbN() { // from class: X.0ljF
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "tlogi UnifyEditorCropPreviewScene-onStartTrackingTouch: ");
                this.a.getUiActions().LJIIIZ.invoke(Boolean.TRUE);
                this.a.b = true;
            }

            @Override // X.AbstractC677700QbN
            public final void LIZ(float f3) {
                this.a.getUiActions().LJIIJ.invoke(Integer.valueOf((int) (f3 * this.a.getUiStates().getState().LJIILL)));
            }

            @Override // X.AbstractC677700QbN
            public final void LIZIZ(SeekBar seekBar, boolean z) {
                this.a.getUiActions().LJIIIZ.invoke(Boolean.FALSE);
                this.a.b = false;
            }
        });
        ViewCompat.setAccessibilityDelegate(LLJJIJIIJIL().LJIIL(), new AccessibilityDelegateCompat() { // from class: X.0ljq
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                String string;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setImportantForAccessibility(true);
                if (this.a.getUiStates().getState().LIZLLL) {
                    if (!this.a.getUiStates().getState().LIZJ) {
                        string = this.a.getString(R.string.__res_0x7f1135ef);
                    } else {
                        string = this.a.getString(R.string.__res_0x7f1135ed);
                    }
                } else {
                    string = this.a.getString(R.string.__res_0x7f1135f0);
                }
                info.setContentDescription(string);
            }
        });
    }

    public GenericTemplateRootScene(CreationData creationData, C772630UCk viewConfig) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        this.a = viewConfig;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(this, creationData, 104));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        ViewGroup viewGroupLIZLLL = LLJJIJIIJIL().LIZLLL(inflater, container);
        ViewGroup.LayoutParams layoutParams = viewGroupLIZLLL.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = C706770RhA.LJIILIIL(getActivity());
        }
        return viewGroupLIZLLL;
    }
}
