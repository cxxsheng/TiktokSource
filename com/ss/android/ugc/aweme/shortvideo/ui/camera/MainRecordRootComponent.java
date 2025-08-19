package com.ss.android.ugc.aweme.shortvideo.ui.camera;

import X.AbstractC2274651Dts;
import X.AbstractC684070Qle;
import X.C680150QfK;
import X.C680170QfM;
import X.C684080Qlf;
import X.C690140QvR;
import X.InterfaceC383470Ety;
import X.InterfaceC688720Qt9;
import X.InterfaceC690160QvT;
import X.InterfaceC690210QvY;
import X.InterfaceC690230Qva;
import android.os.Bundle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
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
public final class MainRecordRootComponent extends AbstractRecordRootUiComponent<InterfaceC690210QvY> implements InterfaceC690210QvY {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final Bundle c;
    public final String d;
    public final MainRecordRootComponent e;
    public final C680150QfK f;
    public final Lazy g;
    public final Lazy h;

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
        return C684080Qlf.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.AbstractRecordRootUiComponent
    public final AbstractC2274651Dts t0() {
        return this.b;
    }

    @Override // X.InterfaceC690210QvY
    public final InterfaceC690230Qva ac() {
        return ((MainRecordRootScene) this.h.getValue()).e;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.AbstractRecordRootUiComponent
    public final Scene u0() {
        return (Scene) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.AbstractRecordRootUiComponent
    public final InterfaceC688720Qt9 x0() {
        return (InterfaceC688720Qt9) this.f.getValue(this, i[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MainRecordRootComponent.class, "switchRootApiComponent", "getSwitchRootApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRootSwitchApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.record.AbstractRecordRootUiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((MainRecordRootComponentDelegate) this.g.getValue()).LIZ(C684080Qlf.LIZ, new ALambdaS847S0100000_16(this, 711));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        this.g.getValue().getClass();
        List<InterfaceC690160QvT> list = C690140QvR.LIZ;
        C690140QvR.LIZJ(ScheduleType.ACTIVITY_RESUME);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        this.g.getValue().getClass();
        List<InterfaceC690160QvT> list = C690140QvR.LIZ;
        C690140QvR.LIZJ(ScheduleType.ACTIVITY_STARTED);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainRecordRootComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, Bundle bundle) {
        super(diContainer, parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = bundle;
        this.d = "MainRecordRootComponent";
        this.e = this;
        this.f = C680170QfM.LIZ(diContainer, InterfaceC688720Qt9.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 710));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 712));
    }
}
