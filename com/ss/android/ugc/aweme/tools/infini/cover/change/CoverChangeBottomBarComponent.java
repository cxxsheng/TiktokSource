package com.ss.android.ugc.aweme.tools.infini.cover.change;

import X.AbstractC2274651Dts;
import X.C1241904mk;
import X.C1299704w4;
import X.C1299804w5;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC429620GmD;
import X.InterfaceC429660GmH;
import X.InterfaceC429680GmJ;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC729040Sbz;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class CoverChangeBottomBarComponent extends UISlotComponent<InterfaceC729040Sbz, C1299704w4, C1299804w5, C1241904mk> implements InterfaceC680210QfQ, InterfaceC729040Sbz {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final Function0<C1299804w5> c;
    public final Function0<C1241904mk> d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final Lazy h;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1299804w5> getDefaultStates() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1241904mk> getSceneActions() {
        return this.d;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CoverChangeBottomBarComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CoverChangeBottomBarComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CoverChangeBottomBarComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        InterfaceC429620GmD<InterfaceC429680GmJ> interfaceC429620GmDIi1;
        super.onCreate();
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) this.g.getValue(this, i[2]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDIi1 = interfaceC429780GmT.ii1()) != null) {
            interfaceC429620GmDIi1.LIZIZ((InterfaceC429660GmH) this.h.getValue());
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        InterfaceC429620GmD<InterfaceC429680GmJ> interfaceC429620GmDIi1;
        super.onDestroy();
        InterfaceC429780GmT interfaceC429780GmT = (InterfaceC429780GmT) this.g.getValue(this, i[2]);
        if (interfaceC429780GmT != null && (interfaceC429620GmDIi1 = interfaceC429780GmT.ii1()) != null) {
            interfaceC429620GmDIi1.LIZJ((InterfaceC429660GmH) this.h.getValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverChangeBottomBarComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = AFLambdaS298S0000000_2.get$arr$(184);
        this.d = new ALambdaS848S0100000_17(this, 542);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC429780GmT.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 543));
    }
}
