package com.ss.android.ugc.aweme.shortvideo.scan.qrcode;

import X.C03N5;
import X.C0R66;
import X.C679090Qdc;
import X.C680160QfL;
import X.C680170QfM;
import X.C831760WdH;
import X.InterfaceC680210QfQ;
import X.InterfaceC684340Qm5;
import X.InterfaceC687550QrG;
import X.InterfaceC688550Qss;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable;
import com.ss.android.ugc.aweme.shortvideo.scan.qrcode.view.ScanLineView;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanQRAnimLineScene extends Scene implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680160QfL d;
    public ScanLineView e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ScanLineView scanLineView = this.e;
        if (scanLineView != null && (lifecycleOwner = scanLineView.a) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(scanLineView);
        }
        super.onDestroyView();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanQRAnimLineScene.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanQRAnimLineScene.class, "callbackRegisterApi", "getCallbackRegisterApi()Lcom/ss/android/ugc/aweme/shortvideo/record/ScanLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanQRAnimLineScene.class, "callbackRegisterApiOld", "getCallbackRegisterApiOld()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        Object objCreateFailure;
        Lifecycle lifecycle;
        super.onStart();
        ExtKt.px(1200);
        if (getSceneContext() != null) {
            float fLIZIZ = (C831760WdH.LIZIZ(r1) - ((C831760WdH.LIZIZ(r1) - ExtKt.px(565)) * 0.45f)) - ExtKt.px(320);
            ScanLineView scanLineView = this.e;
            if (scanLineView != null) {
                LifecycleOwner lifecycleOwnerLJIIIZ = C0R66.LJIIIZ(this, SceneExtensionsKt.LJ(this));
                float fPx = ExtKt.px(20);
                scanLineView.a = lifecycleOwnerLJIIIZ;
                scanLineView.b = 2000L;
                scanLineView.c = fPx;
                scanLineView.d = fLIZIZ;
                if (lifecycleOwnerLJIIIZ != null && (lifecycle = lifecycleOwnerLJIIIZ.getLifecycle()) != null) {
                    lifecycle.addObserver(scanLineView);
                }
                try {
                    objCreateFailure = C831760WdH.LIZ(scanLineView.getContext());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.sca.qr.v.qrc3", "gscalin1bitsaf", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Bitmap bitmap = (Bitmap) objCreateFailure;
                if (bitmap != null) {
                    scanLineView.setImageBitmap(bitmap);
                }
            }
            ScanLineView scanLineView2 = this.e;
            if (scanLineView2 != null) {
                scanLineView2.LIZJ();
            }
            ScanLineView scanLineView3 = this.e;
            if (scanLineView3 != null) {
                scanLineView3.setVisibility(0);
            }
        }
    }

    public ScanQRAnimLineScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC687550QrG.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC684340Qm5.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData mutableLiveDataX6;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e = (ScanLineView) findViewById(R.id.wu__res_0x7f0a9573);
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        float f2 = 20;
        C679090Qdc.LIZJ(view, 0, Integer.valueOf(aVScreenAdaptPresenter.LIZLLL() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0, Integer.valueOf(aVScreenAdaptPresenter.LIZIZ() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        view.setVisibility(0);
        if (SearchVisionScanNewPageEnable.INSTANCE.getEnable()) {
            InterfaceC684340Qm5 interfaceC684340Qm5 = (InterfaceC684340Qm5) this.c.getValue(this, f[1]);
            if (interfaceC684340Qm5 != null) {
                mutableLiveDataX6 = interfaceC684340Qm5.X6();
            } else {
                return;
            }
        } else {
            InterfaceC688550Qss interfaceC688550Qss = (InterfaceC688550Qss) this.d.getValue(this, f[2]);
            if (interfaceC688550Qss == null) {
                return;
            } else {
                mutableLiveDataX6 = interfaceC688550Qss.X6();
            }
        }
        if (mutableLiveDataX6 != null) {
            mutableLiveDataX6.observe(this, new C03N5(new ALambdaS489S0200000_16(this, view, 220)));
        }
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d20cd, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
