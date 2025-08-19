package com.ss.android.ugc.aweme.shortvideo.scan.record.tag;

import X.C0RLX;
import X.C1251204oF;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C698460RLd;
import X.InterfaceC680210QfQ;
import X.InterfaceC684340Qm5;
import X.InterfaceC684570QmS;
import X.InterfaceC687550QrG;
import X.InterfaceC688550Qss;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanTagScene extends UIScene<C698460RLd, C1251204oF> implements InterfaceC680210QfQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f12531m;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680150QfK f;
    public LottieAnimationView g;
    public ScanTagView h;
    public RectF i;
    public Integer j;
    public Integer k;
    public boolean l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        this.l = false;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        LLJJIJIIJIL();
        this.g = null;
    }

    public final void LLJJIJIL() {
        LottieAnimationView lottieAnimationView = this.g;
        if (lottieAnimationView != null && ViewExtensionsKt.isVisibile(lottieAnimationView)) {
            return;
        }
        LottieAnimationView lottieAnimationView2 = this.g;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView3 = this.g;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.playAnimation();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        this.l = true;
        ScanTagView scanTagView = this.h;
        if (scanTagView != null) {
            scanTagView.LIZ();
        }
        LLJJIJIIJIL();
    }

    public final void LLJJIJIIJIL() {
        LottieAnimationView lottieAnimationView = this.g;
        if (lottieAnimationView != null && ViewExtensionsKt.LJI(lottieAnimationView)) {
            return;
        }
        LottieAnimationView lottieAnimationView2 = this.g;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.cancelAnimation();
        }
        LottieAnimationView lottieAnimationView3 = this.g;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.clearAnimation();
        }
        LottieAnimationView lottieAnimationView4 = this.g;
        if (lottieAnimationView4 != null) {
            lottieAnimationView4.setVisibility(8);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanTagScene.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanTagScene.class, "callbackRegisterApi", "getCallbackRegisterApi()Lcom/ss/android/ugc/aweme/shortvideo/record/ScanLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanTagScene.class, "callbackRegisterApiOld", "getCallbackRegisterApiOld()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ScanTagScene.class, "scanBottomHintApi", "getScanBottomHintApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/ScanBottomHintApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ScanTagScene.class, "scanRepo", "getScanRepo()Lcom/ss/android/ugc/aweme/shortvideo/scan/result/IScanResultRepo;", 0);
        Reflection.property1(propertyReference1Impl5);
        f12531m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public ScanTagScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC687550QrG.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC684340Qm5.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC684570QmS.class);
        this.f = C680170QfM.LIZ(diContainer, C0RLX.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r4, android.os.Bundle r5) {
        /*
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            super.onViewCreated(r4, r5)
            r0 = 2131386186(0x7f0a5f4a, float:1.8392823E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            com.airbnb.lottie.LottieAnimationView r0 = (com.airbnb.lottie.LottieAnimationView) r0
            r3.g = r0
            if (r0 == 0) goto L18
            r0.useHardwareAcceleration()
        L18:
            com.airbnb.lottie.LottieAnimationView r0 = r3.g
            if (r0 == 0) goto L1f
            r0.playAnimation()
        L1f:
            com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable r0 = com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable.INSTANCE
            boolean r0 = r0.getEnable()
            if (r0 == 0) goto L6b
            X.0QfL r2 = r3.c
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.shortvideo.scan.record.tag.ScanTagScene.f12531m
            r0 = 1
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            X.0Qm5 r0 = (X.InterfaceC684340Qm5) r0
            if (r0 == 0) goto L4b
            androidx.lifecycle.MutableLiveData r2 = r0.X6()
        L3a:
            if (r2 == 0) goto L4b
            kotlin.jvm.internal.ALambdaS489S0200000_16 r1 = new kotlin.jvm.internal.ALambdaS489S0200000_16
            r0 = 225(0xe1, float:3.15E-43)
            r1.<init>(r3, r4, r0)
            X.04zv r0 = new X.04zv
            r0.<init>(r1)
            r2.observe(r3, r0)
        L4b:
            X.0QfL r2 = r3.e
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.shortvideo.scan.record.tag.ScanTagScene.f12531m
            r0 = 3
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            X.0QmS r0 = (X.InterfaceC684570QmS) r0
            if (r0 == 0) goto L6a
            X.0R5y r2 = r0.getBottomMargin()
            if (r2 == 0) goto L6a
            Y.AObjectS350S0200000_16 r1 = new Y.AObjectS350S0200000_16
            r0 = 27
            r1.<init>(r4, r3, r0)
            r2.observe(r3, r1)
        L6a:
            return
        L6b:
            X.0QfL r2 = r3.d
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.shortvideo.scan.record.tag.ScanTagScene.f12531m
            r0 = 2
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            X.0Qss r0 = (X.InterfaceC688550Qss) r0
            if (r0 == 0) goto L4b
            androidx.lifecycle.MutableLiveData r2 = r0.X6()
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.scan.record.tag.ScanTagScene.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ea9, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
