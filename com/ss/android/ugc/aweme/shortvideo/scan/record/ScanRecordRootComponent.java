package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.AbstractC2274651Dts;
import X.AbstractC684070Qle;
import X.C1496380ovx;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C684050Qlc;
import X.C690140QvR;
import X.C690190QvW;
import X.InterfaceC383470Ety;
import X.InterfaceC687550QrG;
import X.InterfaceC688720Qt9;
import X.InterfaceC690160QvT;
import X.InterfaceC690200QvX;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.asve.recorder.camera.CameraRecordMode;
import com.ss.android.ugc.aweme.property.ToolLowEndOptimizeStateDispatch;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageOPT;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.record.AbstractRecordRootUiComponent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanRecordRootComponent extends AbstractRecordRootUiComponent<InterfaceC690200QvX> implements InterfaceC690200QvX {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final boolean c;
    public final String d;
    public final ScanRecordRootComponent e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final Lazy i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.AbstractRecordRootUiComponent
    public final String getTag() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.AbstractRecordRootUiComponent
    public final AbstractC684070Qle s0() {
        return C684050Qlc.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.AbstractRecordRootUiComponent
    public final AbstractC2274651Dts t0() {
        return this.b;
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.h.getValue(this, j[2]);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.AbstractRecordRootUiComponent
    public final Scene u0() {
        return (Scene) this.i.getValue();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.AbstractRecordRootUiComponent
    public final InterfaceC688720Qt9 x0() {
        return (InterfaceC688720Qt9) this.f.getValue(this, j[0]);
    }

    public final ShortVideoContext z0() {
        return (ShortVideoContext) this.g.getValue(this, j[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (ToolLowEndOptimizeStateDispatch.LIZ() && !this.c) {
            List<InterfaceC690160QvT> list = C690140QvR.LIZ;
            C690140QvR.LIZJ(ScheduleType.ACTIVITY_RESUME);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        if (ToolLowEndOptimizeStateDispatch.LIZ() && !this.c) {
            List<InterfaceC690160QvT> list = C690140QvR.LIZ;
            C690140QvR.LIZJ(ScheduleType.ACTIVITY_STARTED);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanRecordRootComponent.class, "switchRootApiComponent", "getSwitchRootApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRootSwitchApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanRecordRootComponent.class, "context", "getContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanRecordRootComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.AbstractRecordRootUiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (SearchVisionScanNewPageEnable.INSTANCE.getEnable() && SearchVisionScanNewPageOPT.INSTANCE.getEnable()) {
            getCameraApiComponent().l0().getEffectController().enableEffect(false);
            z0().e = 0;
            z0().d = "";
            z0().b.f12347t = 0;
            z0().LJLLI(null);
            z0().g = null;
            z0().b.j.V3();
            getCameraApiComponent().Kn(false, null);
            if (getCameraApiComponent().zs() && getCameraApiComponent().wb()) {
                getCameraApiComponent().Ot0(C1496380ovx.LIZ("bpea-camera_tools_record_wide_mode"), false);
            }
            getCameraApiComponent().l0().getEffectController().LJJLIL(null, null, null);
            getCameraApiComponent().l0().getCameraController().LLJJL(CameraRecordMode.SCAN);
        }
        if (ToolLowEndOptimizeStateDispatch.LIZ() && !this.c) {
            C690190QvW c690190QvW = new C690190QvW("scan");
            List<InterfaceC690160QvT> list = C690140QvR.LIZ;
            C690140QvR.LIZLLL = c690190QvW;
            C690140QvR.LIZJ(ScheduleType.ACTIVITY_CREATED);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanRecordRootComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, boolean z) {
        super(diContainer, parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = z;
        this.d = "ScanRecordRootComponent";
        C2268221DjV.LIZ().LJLJJLL();
        this.e = this;
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC688720Qt9.class);
        this.g = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 618));
    }
}
