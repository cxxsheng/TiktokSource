package com.ss.android.ugc.aweme.tools.infini.cover.change;

import X.AbstractC2274651Dts;
import X.C0SKJ;
import X.C680150QfK;
import X.C680170QfM;
import X.C736560So7;
import X.InterfaceC383470Ety;
import X.InterfaceC728980Sbt;
import android.app.Activity;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class CoverChangeBusinessRootComponent extends UIGroupLogicComponent<InterfaceC728980Sbt> implements InterfaceC728980Sbt {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final int j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13244m;
    public final Lazy n;
    public C736560So7 o;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.j;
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
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CoverChangeBusinessRootComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CoverChangeBusinessRootComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CoverChangeBusinessRootComponent.class, "scenario", "getScenario()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniScenario;", 0);
        Reflection.property1(propertyReference1Impl3);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        Activity activity = childComponentsContainer.getActivity();
        Intrinsics.checkNotNull(activity);
        C680150QfK c680150QfK = this.l;
        KProperty<?>[] kPropertyArr = p;
        this.o = new C736560So7(activity, (CreationData) c680150QfK.getValue(this, kPropertyArr[1]), (InfiniScenario) this.f13244m.getValue(this, kPropertyArr[2]), false, new ALambdaS901S0100000_17(childComponentsContainer, 449));
        UIGroupLogicComponent.x0(this, new ALambdaS901S0100000_17(this, 450));
        AlsComponentBuilder alsComponentBuilderT0 = UIGroupLogicComponent.t0(this, new ALambdaS490S0200000_17(childComponentsContainer, this, 291));
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.k.getValue(this, kPropertyArr[0]);
        List<LogicComponent<?>> listLIZLLL = alsComponentBuilderT0.LIZ.LIZLLL();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZLLL) {
            if (obj instanceof C0SKJ) {
                arrayList.add(obj);
            }
        }
        infiniWindowsPreviewApi.jr0(arrayList);
        ((InfiniWindowsPreviewApi) this.k.getValue(this, p[0])).Mc0(InfiniWindowsPreviewApi.LoopMode.SINGLE, "cover_change");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverChangeBusinessRootComponent(CoverChangeGroupScene parentGroupScene, ObjectContainer diContainer) {
        super(parentGroupScene, diContainer);
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = R.layout.__res_0x7f0d2d8f;
        this.k = C680170QfM.LIZ(this.b, InfiniWindowsPreviewApi.class);
        this.l = C680170QfM.LIZ(this.b, CreationData.class);
        this.f13244m = C680170QfM.LIZ(this.b, InfiniScenario.class);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 544));
    }
}
