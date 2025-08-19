package com.ss.android.ugc.aweme.ecommerce.im.record.ui.photo;

import X.C680150QfK;
import X.C680170QfM;
import X.C690120QvP;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC690080QvL;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ECommerceIMPhotoComponent extends LogicComponent<InterfaceC690080QvL> implements InterfaceC690080QvL, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final ECommerceIMPhotoComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final Lazy f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC690080QvL
    public final void i3() {
        ((C690120QvP) this.f.getValue()).LIZ();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InterfaceC692890Qzs) this.d.getValue(this, g[1])).wH().observe(this, new AObjectS286S0100000_16(this, 37));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ECommerceIMPhotoComponent.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ECommerceIMPhotoComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ECommerceIMPhotoComponent.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public ECommerceIMPhotoComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.e = C680170QfM.LIZ(diContainer, Activity.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 268));
    }
}
