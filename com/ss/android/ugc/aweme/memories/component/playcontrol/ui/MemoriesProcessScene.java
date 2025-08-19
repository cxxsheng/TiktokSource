package com.ss.android.ugc.aweme.memories.component.playcontrol.ui;

import X.AbstractC677700QbN;
import X.C1373200ljH;
import X.C1373210ljI;
import X.C1373440ljf;
import X.InterfaceC1373450ljg;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.seekbar.CustomEventConstraintLayout;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class MemoriesProcessScene extends UIScene<C1373200ljH, C1373210ljI> {
    public ToolsCustomizedUISeekBar a;
    public RelativeLayout b;
    public RelativeLayout c;
    public RelativeLayout d;
    public TextView e;
    public TextView f;

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.a;
        if (toolsCustomizedUISeekBar != null) {
            toolsCustomizedUISeekBar.setOnSeekBarChangeListener(new AbstractC677700QbN() { // from class: X.0ljJ
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                    this.a.getUiActions().LIZ.invoke(Boolean.TRUE);
                }

                @Override // X.AbstractC677700QbN
                public final void LIZ(float f) {
                    this.a.getUiActions().LIZIZ.invoke(Integer.valueOf((int) (f * this.a.getUiStates().getState().LIZLLL)));
                }

                @Override // X.AbstractC677700QbN
                public final void LIZIZ(SeekBar seekBar, boolean z) {
                    this.a.getUiActions().LIZ.invoke(Boolean.FALSE);
                }
            });
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.playcontrol.ui.MemoriesProcessScene.onViewCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373200ljH) obj).LIZLLL);
            }
        }, null, new ALambdaS913S0100000_29(this, 419), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.playcontrol.ui.MemoriesProcessScene.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373200ljH) obj).LJII);
            }
        }, null, new ALambdaS913S0100000_29(this, 420), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.playcontrol.ui.MemoriesProcessScene.onViewCreated.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373200ljH) obj).LIZJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 421), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.playcontrol.ui.MemoriesProcessScene.onViewCreated.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373200ljH) obj).LJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 422), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.playcontrol.ui.MemoriesProcessScene.onViewCreated.10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373200ljH) obj).LJFF);
            }
        }, null, new ALambdaS913S0100000_29(this, 416), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.playcontrol.ui.MemoriesProcessScene.onViewCreated.12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373200ljH) obj).LIZIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 417), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.playcontrol.ui.MemoriesProcessScene.onViewCreated.14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373200ljH) obj).LIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 418), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        CustomEventConstraintLayout customEventConstraintLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d246c, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = (ToolsCustomizedUISeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.progress_bar);
        this.a = toolsCustomizedUISeekBar;
        if (toolsCustomizedUISeekBar != null) {
            toolsCustomizedUISeekBar.setRestrictDyWhenDrag(false);
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = this.a;
        if (toolsCustomizedUISeekBar2 != null) {
            toolsCustomizedUISeekBar2.setRestrictSlop(false);
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar3 = this.a;
        if (toolsCustomizedUISeekBar3 != null) {
            toolsCustomizedUISeekBar3.setCanProgressTouch(new ALambdaS860S0100000_29(this, 527));
        }
        this.b = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.q3_);
        this.c = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.u2p);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.d8r);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._03a_res_0x7f0ab016);
        this.d = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0i9_res_0x7f0aacd9);
        if ((this.a instanceof InterfaceC1373450ljg) && getActivity() != null) {
            ToolsCustomizedUISeekBar toolsCustomizedUISeekBar4 = this.a;
            if (toolsCustomizedUISeekBar4 != null) {
                toolsCustomizedUISeekBar4.setExpandBounding(new Rect(0, 0, 0, getUiStates().getState().LJII));
            }
            Activity activity = getActivity();
            if (activity != null && (customEventConstraintLayout = (CustomEventConstraintLayout) activity.findViewById(R.id.hgs)) != null) {
                Activity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2);
                ToolsCustomizedUISeekBar toolsCustomizedUISeekBar5 = this.a;
                Intrinsics.checkNotNull(toolsCustomizedUISeekBar5);
                customEventConstraintLayout.setTouchDelegate(new C1373440ljf(activity2, toolsCustomizedUISeekBar5));
            }
        }
        return viewGroup;
    }
}
