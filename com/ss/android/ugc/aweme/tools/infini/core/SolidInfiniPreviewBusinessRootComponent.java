package com.ss.android.ugc.aweme.tools.infini.core;

import X.AbstractC2274651Dts;
import X.C0S0D;
import X.C0SKJ;
import X.C1373420ljd;
import X.C680150QfK;
import X.C680170QfM;
import X.C736560So7;
import X.InterfaceC383470Ety;
import X.InterfaceC762870TpS;
import android.app.Activity;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class SolidInfiniPreviewBusinessRootComponent extends UIGroupLogicComponent<C0S0D> implements C0S0D {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final C680150QfK j;
    public final C680150QfK k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13213m;
    public final Lazy n;
    public C736560So7 o;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.l;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.k.getValue(this, p[1]);
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C736560So7 c736560So7 = this.o;
        if (c736560So7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenHelper");
            c736560So7 = null;
        }
        c736560So7.LIZIZ();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        C736560So7 c736560So7 = this.o;
        if (c736560So7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenHelper");
            c736560So7 = null;
        }
        c736560So7.LIZJ();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        C736560So7 c736560So7 = this.o;
        if (c736560So7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenHelper");
            c736560So7 = null;
        }
        c736560So7.LIZLLL();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SolidInfiniPreviewBusinessRootComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SolidInfiniPreviewBusinessRootComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SolidInfiniPreviewBusinessRootComponent.class, "scenario", "getScenario()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniScenario;", 0);
        Reflection.property1(propertyReference1Impl3);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        Activity activity = childComponentsContainer.getActivity();
        Intrinsics.checkNotNull(activity);
        this.o = new C736560So7(activity, getCreationData(), (InfiniScenario) this.f13213m.getValue(this, p[2]), false, new ALambdaS901S0100000_17(childComponentsContainer, 428));
        UIGroupLogicComponent.x0(this, AFLambdaS373S0000000_17.get$arr$(153));
        AlsComponentBuilder alsComponentBuilderT0 = UIGroupLogicComponent.t0(this, new ALambdaS490S0200000_17(this, childComponentsContainer, 273));
        List<LogicComponent<?>> listLIZLLL = alsComponentBuilderT0.LIZ.LIZLLL();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZLLL) {
            if (obj instanceof InterfaceC762870TpS) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC762870TpS) it.next()).LLLLIILLL(C1373420ljd.LIZ, UIAreaManagerReason.FirstActive);
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.j.getValue(this, p[0]);
        List<LogicComponent<?>> listLIZLLL2 = alsComponentBuilderT0.LIZ.LIZLLL();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listLIZLLL2) {
            if (obj2 instanceof C0SKJ) {
                arrayList2.add(obj2);
            }
        }
        infiniWindowsPreviewApi.jr0(arrayList2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolidInfiniPreviewBusinessRootComponent(InfiniPreviewPageScene parentGroupScene, ObjectContainer diContainer) {
        super(parentGroupScene, diContainer);
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = C680170QfM.LIZ(this.b, InfiniWindowsPreviewApi.class);
        this.k = C680170QfM.LIZ(this.b, CreationData.class);
        this.l = R.layout.__res_0x7f0d2e31;
        this.f13213m = C680170QfM.LIZ(this.b, InfiniScenario.class);
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(965));
    }
}
