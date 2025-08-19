package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.C08VT;
import X.C1373670lk2;
import X.C680160QfL;
import X.C680170QfM;
import X.C684220Qlt;
import X.C684230Qlu;
import X.C692300Qyv;
import X.C694510R5y;
import X.InterfaceC680210QfQ;
import X.InterfaceC684040Qlb;
import X.InterfaceC684570QmS;
import Y.AObjectS284S0100000_13;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanDarkFlashLightScene;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanDarkFlashLightScene extends UIScene<C684220Qlt, C684230Qlu> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public DuxImageView b;
    public final C680160QfL c;
    public final C680160QfL d;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanDarkFlashLightScene.class, "scanOrientationApiComponent", "getScanOrientationApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/question/ScanOrientationApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanDarkFlashLightScene.class, "scanBottomHintApi", "getScanBottomHintApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/ScanBottomHintApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public ScanDarkFlashLightScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC684040Qlb.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC684570QmS.class);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(final View view, Bundle bundle) {
        C694510R5y bottomMargin;
        C692300Qyv c692300QyvVI0;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m2t);
        this.b = duxImageView;
        if (duxImageView != null) {
            C1373670lk2.LIZLLL(duxImageView, new ALambdaS847S0100000_16(this, 612));
        }
        C680160QfL c680160QfL = this.c;
        KProperty<?>[] kPropertyArr = e;
        InterfaceC684040Qlb interfaceC684040Qlb = (InterfaceC684040Qlb) c680160QfL.getValue(this, kPropertyArr[0]);
        if (interfaceC684040Qlb != null && (c692300QyvVI0 = interfaceC684040Qlb.vI0()) != null) {
            c692300QyvVI0.observe(this, new AObjectS284S0100000_13(this, 0));
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.record.ScanDarkFlashLightScene.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C684220Qlt) obj).LIZ);
            }
        }, null, new ALambdaS897S0100000_13(this, 645), 2, null);
        InterfaceC684570QmS interfaceC684570QmS = (InterfaceC684570QmS) this.d.getValue(this, kPropertyArr[1]);
        if (interfaceC684570QmS != null && (bottomMargin = interfaceC684570QmS.getBottomMargin()) != null) {
            bottomMargin.observe(this, new C08VT() { // from class: X.0Lbw
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    Integer num = (Integer) obj;
                    DuxImageView duxImageView2 = this.a.b;
                    ViewGroup.LayoutParams layoutParams = null;
                    if (duxImageView2 != null) {
                        layoutParams = duxImageView2.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        View view2 = view;
                        ScanDarkFlashLightScene scanDarkFlashLightScene = this.a;
                        marginLayoutParams.bottomMargin = num.intValue() + ((int) UIUtils.dip2Px(view2.getContext(), 72.0f));
                        DuxImageView duxImageView3 = scanDarkFlashLightScene.b;
                        if (duxImageView3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView3, marginLayoutParams);
                        }
                    }
                }
            });
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ded, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
