package com.ss.android.ugc.aweme.tools.infini.progressbar;

import X.AbstractC769270Tzm;
import X.C1374350ll8;
import X.C1374370llA;
import X.C769260Tzl;
import X.C769280Tzn;
import X.InterfaceC1374360ll9;
import X.InterfaceC1374400llD;
import X.InterfaceC1374540llR;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.ies.ugc.aweme.photos.ui.indicator.dotline.DotLineIndicatorView;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class InfiniProgressBarScene extends UIScene<C1374370llA, C1374350ll8> implements InterfaceC1374360ll9 {
    public View a;
    public InterfaceC1374400llD b;
    public DotLineIndicatorView c;
    public AbstractC769270Tzm d = C769280Tzn.LIZ;
    public int e;
    public boolean f;

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        getUiActions().LIZJ.invoke(this);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarScene.onActivityCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374370llA) obj).LIZIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 984), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarScene.onActivityCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1374370llA) obj).LJFF);
            }
        }, null, new ALambdaS913S0100000_29(this, 985), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarScene.onActivityCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374370llA) obj).LIZJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 986), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarScene.onActivityCreated.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374370llA) obj).LIZLLL;
            }
        }, null, new ALambdaS913S0100000_29(this, 987), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarScene.onActivityCreated.9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1374370llA) obj).LJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 983), 2, null);
    }

    @Override // X.InterfaceC1374360ll9
    public final void onProgress(int i, float f) {
        DotLineIndicatorView dotLineIndicatorView;
        DotLineIndicatorView dotLineIndicatorView2;
        AbstractC769270Tzm abstractC769270Tzm = this.d;
        if (abstractC769270Tzm instanceof C769280Tzn) {
            InterfaceC1374400llD interfaceC1374400llD = this.b;
            if (interfaceC1374400llD != null) {
                interfaceC1374400llD.J7(f, i);
            }
            if (this.e != i && (dotLineIndicatorView2 = this.c) != null) {
                dotLineIndicatorView2.scroll(i, f);
            }
        } else if (abstractC769270Tzm instanceof C769260Tzl) {
            InterfaceC1374400llD interfaceC1374400llD2 = this.b;
            if (interfaceC1374400llD2 != null) {
                interfaceC1374400llD2.J7(1.0f, i);
            }
            if (this.e != i && (dotLineIndicatorView = this.c) != null) {
                dotLineIndicatorView.scroll(i, f);
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.e = i;
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.b = (InterfaceC1374400llD) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lr0);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wv__res_0x7f0a959b);
        InterfaceC1374400llD interfaceC1374400llD = this.b;
        if (interfaceC1374400llD != null) {
            interfaceC1374400llD.setOnProgressClickListener(new InterfaceC1374540llR() { // from class: X.0llB
                @Override // X.InterfaceC1374540llR
                public final void LIZ(int i, int i2) {
                    this.LIZ.getUiActions().LIZ.invoke(Integer.valueOf(i), Integer.valueOf(i2));
                }
            });
        }
        this.c = (DotLineIndicatorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lry);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e0f, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        getUiActions().LIZIZ.invoke(viewGroup);
        return viewGroup;
    }
}
