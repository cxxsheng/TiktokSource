package com.ss.android.ugc.aweme.shortvideo.scan.record.question;

import X.C0K39;
import X.C679090Qdc;
import X.C680160QfL;
import X.C680170QfM;
import X.C684000QlX;
import X.C684030Qla;
import X.InterfaceC680210QfQ;
import X.InterfaceC684340Qm5;
import X.InterfaceC687550QrG;
import X.InterfaceC688550Qss;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanCenterShootHintScene extends UIScene<C684000QlX, C684030Qla> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public DuxTextView b;
    public View c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanCenterShootHintScene.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanCenterShootHintScene.class, "callbackRegisterApi", "getCallbackRegisterApi()Lcom/ss/android/ugc/aweme/shortvideo/record/ScanLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanCenterShootHintScene.class, "callbackRegisterApiOld", "getCallbackRegisterApiOld()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public ScanCenterShootHintScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC687550QrG.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC684340Qm5.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        MutableLiveData mutableLiveDataX6;
        super.onActivityCreated(bundle);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.record.question.ScanCenterShootHintScene.onActivityCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C684000QlX) obj).LIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 586), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.record.question.ScanCenterShootHintScene.onActivityCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C684000QlX) obj).LIZIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 587), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.record.question.ScanCenterShootHintScene.onActivityCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C684000QlX) obj).LIZJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 588), 2, null);
        View view = getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        C679090Qdc.LIZJ(view, 0, Integer.valueOf(aVScreenAdaptPresenter.LIZLLL()), 0, Integer.valueOf(aVScreenAdaptPresenter.LIZIZ()));
        if (SearchVisionScanNewPageEnable.INSTANCE.getEnable()) {
            InterfaceC684340Qm5 interfaceC684340Qm5 = (InterfaceC684340Qm5) this.e.getValue(this, g[1]);
            if (interfaceC684340Qm5 != null) {
                mutableLiveDataX6 = interfaceC684340Qm5.X6();
            } else {
                return;
            }
        } else {
            InterfaceC688550Qss interfaceC688550Qss = (InterfaceC688550Qss) this.f.getValue(this, g[2]);
            if (interfaceC688550Qss == null) {
                return;
            } else {
                mutableLiveDataX6 = interfaceC688550Qss.X6();
            }
        }
        if (mutableLiveDataX6 != null) {
            mutableLiveDataX6.observe(this, new C0K39(new ALambdaS900S0100000_16(this, 589)));
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id._1u__res_0x7f0ab51c);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.b = (DuxTextView) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.liw);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.c = viewRequireViewById2;
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d89, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
