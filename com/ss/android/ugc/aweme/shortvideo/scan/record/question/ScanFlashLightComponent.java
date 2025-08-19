package com.ss.android.ugc.aweme.shortvideo.scan.record.question;

import X.AbstractC2274651Dts;
import X.C0R1H;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C684180Qlp;
import X.C684200Qlr;
import X.C692300Qyv;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC684040Qlb;
import X.InterfaceC684210Qls;
import X.InterfaceC687550QrG;
import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanFlashLightComponent extends UIStateComponent<InterfaceC684210Qls, C684200Qlr, C684180Qlp> implements InterfaceC684210Qls, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final ScanFlashLightComponent d;
    public final Function0<C684200Qlr> e;
    public final Function0<C684180Qlp> f;
    public final Lazy g;
    public final C680160QfL h;
    public final C680150QfK i;
    public boolean j;
    public final C680150QfK k;

    @Override // com.bytedance.als.ui.UIStateComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C684200Qlr> getDefaultStates() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C684180Qlp> getSceneActions() {
        return this.f;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        s0(false);
        super.onPause();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanFlashLightComponent.class, "orientationApiComponent", "getOrientationApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/question/ScanOrientationApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanFlashLightComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanFlashLightComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C692300Qyv c692300QyvVI0;
        super.onCreate();
        InterfaceC684040Qlb interfaceC684040Qlb = (InterfaceC684040Qlb) this.h.getValue(this, l[0]);
        if (interfaceC684040Qlb != null && (c692300QyvVI0 = interfaceC684040Qlb.vI0()) != null) {
            c692300QyvVI0.observe(this, new AObjectS286S0100000_16(this, 250));
        }
    }

    public final void s0(boolean z) {
        this.j = z;
        if (z) {
            ((C0R1H) this.i.getValue(this, l[1])).NM0(2);
        } else {
            ((C0R1H) this.i.getValue(this, l[1])).NM0(0);
        }
        setState(new ALambdaS26S0010000_16(z, 44));
    }

    @Override // X.InterfaceC684210Qls
    public final void df(boolean z) throws Resources.NotFoundException {
        if (z) {
            if (!this.a.isAdded((Scene) this.g.getValue())) {
                this.a.add(this.c, (Scene) this.g.getValue(), "ScanFlashLightScene");
            }
            this.a.show((Scene) this.g.getValue());
        } else {
            if (this.j) {
                s0(false);
            }
            if (!this.a.isAdded((Scene) this.g.getValue())) {
                return;
            }
            this.a.hide((Scene) this.g.getValue());
        }
    }

    public ScanFlashLightComponent(ObjectContainer diContainer, ScanRecordRootScene parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.vo9;
        this.d = this;
        this.e = AFLambdaS314S0000000_16.get$arr$(583);
        this.f = new ALambdaS847S0100000_16(this, 630);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 629));
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC684040Qlb.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.k = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
    }
}
