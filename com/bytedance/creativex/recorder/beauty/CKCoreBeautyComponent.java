package com.bytedance.creativex.recorder.beauty;

import X.C0R1H;
import X.C0RFG;
import X.C0RFI;
import X.C1391150mCE;
import X.C1391850mDM;
import X.C1391890mDQ;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC1373870lkM;
import X.InterfaceC383470Ety;
import X.InterfaceC687550QrG;
import Y.AObjectS286S0100000_16;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class CKCoreBeautyComponent extends C0RFG<C0RFI> implements C0RFI {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer l;

    /* renamed from: m, reason: collision with root package name */
    public final CKCoreBeautyComponent f7481m;
    public boolean n;
    public final C680150QfK o;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f7481m;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.l;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CKCoreBeautyComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        p = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C0RFG, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((C0R1H) this.o.getValue(this, p[0])).oS0().observe(this, new AObjectS286S0100000_16(this, 3));
    }

    @Override // X.C0RFG
    public final InterfaceC1373870lkM s0() {
        return new CKRecordEffectOperationApi(((C0R1H) this.o.getValue(this, p[0])).l0().getEffectController(), new ALambdaS847S0100000_16(this, 42));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKCoreBeautyComponent(C1391850mDM abBeautyConfig, C1391890mDQ providerConfig, C1391150mCE viewConfig, ObjectContainer diContainer) {
        super(abBeautyConfig, providerConfig, null, null, viewConfig);
        Intrinsics.checkNotNullParameter(abBeautyConfig, "abBeautyConfig");
        Intrinsics.checkNotNullParameter(providerConfig, "providerConfig");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.l = diContainer;
        this.f7481m = this;
        this.n = true;
        this.o = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        new C694510R5y();
    }
}
