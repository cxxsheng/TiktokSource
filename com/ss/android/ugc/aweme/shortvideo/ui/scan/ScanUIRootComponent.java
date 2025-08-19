package com.ss.android.ugc.aweme.shortvideo.ui.scan;

import X.C0R1H;
import X.C2269451DlU;
import X.C2274301DtJ;
import X.C512210Jw8;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC2274241DtD;
import X.InterfaceC383470Ety;
import X.InterfaceC681150Qgw;
import X.InterfaceC687550QrG;
import X.InterfaceC690290Qvg;
import X.InterfaceC694480R5v;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.UIRootComponent;
import com.bytedance.als.dsl.AlsVMContainer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.RatioSupport1TO1;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanUIRootComponent extends UIRootComponent<InterfaceC690290Qvg> implements InterfaceC690290Qvg, InterfaceC681150Qgw {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final InterfaceC2274241DtD a;
    public final InterfaceC694480R5v b;
    public final ScanUIRootComponent c;
    public final C680150QfK d;
    public final C680160QfL e;

    @Override // com.bytedance.als.UIRootComponent
    public final int layoutId() {
        return R.layout.__res_0x7f0d2e98;
    }

    @Override // com.bytedance.als.UIRootComponent
    public final int viewId() {
        return R.id.vo4;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanUIRootComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanUIRootComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.UIRootComponent
    public final void buildUIComponents() {
        AlsVMContainer alsVMContainer = (AlsVMContainer) C2269451DlU.LIZ.LIZ(getScene(), AlsVMContainer.class);
        C2274301DtJ c2274301DtJ = new C2274301DtJ(0);
        alsVMContainer.getClass();
        alsVMContainer.a = c2274301DtJ;
        UIRootComponent.data$default(this, this, null, new ALambdaS900S0100000_16(this, 741), 1, null);
        UIRootComponent.attach$default(this, this, null, new ALambdaS900S0100000_16(this, 742), 1, null);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C0R1H c0r1h;
        View viewG;
        super.onCreate();
        open();
        if (RatioSupport1TO1.LIZ() && (c0r1h = (C0R1H) this.e.getValue(this, f[1])) != null && (viewG = c0r1h.G()) != null) {
            InterfaceC694480R5v interfaceC694480R5v = this.b;
            Intrinsics.checkNotNull(interfaceC694480R5v, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ui.scan.ScanLogicCallbackComponent");
            ((ScanLogicCallbackComponent) interfaceC694480R5v).f.observe(this, new C512210Jw8(new ALambdaS900S0100000_16(viewG, 743)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanUIRootComponent(ObjectContainer diContainer, VideoScanScene groupSceneContainer, ActivityCallbackRegisterLogicComponent activityApi, ScanLogicCallbackComponent recordLogicApi) {
        super(diContainer, groupSceneContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(groupSceneContainer, "groupSceneContainer");
        Intrinsics.checkNotNullParameter(activityApi, "activityApi");
        Intrinsics.checkNotNullParameter(recordLogicApi, "recordLogicApi");
        this.a = activityApi;
        this.b = recordLogicApi;
        this.c = this;
        new MutableLiveData();
        this.d = C680170QfM.LIZ(getDiContainer(), ShortVideoContext.class);
        this.e = C680170QfM.LIZIZ(getDiContainer(), InterfaceC687550QrG.class);
    }
}
