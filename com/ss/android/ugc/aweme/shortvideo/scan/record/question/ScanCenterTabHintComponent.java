package com.ss.android.ugc.aweme.shortvideo.scan.record.question;

import X.AbstractC2274651Dts;
import X.C470540IQn;
import X.C680160QfL;
import X.C680170QfM;
import X.C684100Qlh;
import X.C692300Qyv;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC684040Qlb;
import X.InterfaceC684090Qlg;
import X.InterfaceC684120Qlj;
import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanCenterTabHintComponent extends UIStateComponent<InterfaceC383470Ety, C684100Qlh, C470540IQn> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final ScanCenterTabHintComponent d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final Function0<C684100Qlh> h;
    public final Function0<C470540IQn> i;
    public final Lazy j;

    @Override // com.bytedance.als.ui.UIStateComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C684100Qlh> getDefaultStates() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C470540IQn> getSceneActions() {
        return this.i;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanCenterTabHintComponent.class, "bottomTabComponent", "getBottomTabComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/tab/ScanBottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanCenterTabHintComponent.class, "centerShootHintApi", "getCenterShootHintApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/question/ScanCenterShootHintApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanCenterTabHintComponent.class, "orientationApiComponent", "getOrientationApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/question/ScanOrientationApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        C692300Qyv c692300QyvVI0;
        C694510R5y c694510R5yR0;
        super.onCreate();
        if (!this.a.isAdded((Scene) this.j.getValue())) {
            this.a.add(this.c, (Scene) this.j.getValue(), "ScanCenterTabHintScene");
        }
        this.a.show((Scene) this.j.getValue());
        setState(new ALambdaS900S0100000_16(this, 590));
        C680160QfL c680160QfL = this.e;
        KProperty<?>[] kPropertyArr = k;
        InterfaceC684120Qlj interfaceC684120Qlj = (InterfaceC684120Qlj) c680160QfL.getValue(this, kPropertyArr[0]);
        if (interfaceC684120Qlj != null && (c694510R5yR0 = interfaceC684120Qlj.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 248));
        }
        InterfaceC684040Qlb interfaceC684040Qlb = (InterfaceC684040Qlb) this.g.getValue(this, kPropertyArr[2]);
        if (interfaceC684040Qlb != null && (c692300QyvVI0 = interfaceC684040Qlb.vI0()) != null) {
            c692300QyvVI0.observe(this, new AObjectS286S0100000_16(this, 249));
        }
    }

    public ScanCenterTabHintComponent(ObjectContainer diContainer, ScanRecordRootScene parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.vo8;
        this.d = this;
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC684120Qlj.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC684090Qlg.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC684040Qlb.class);
        this.h = AFLambdaS314S0000000_16.get$arr$(582);
        this.i = new ALambdaS847S0100000_16(this, 627);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 625));
    }
}
