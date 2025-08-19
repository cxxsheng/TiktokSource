package com.ss.android.ugc.aweme.tools.infini.moment.change;

import X.AbstractC2274651Dts;
import X.C0SKJ;
import X.C0U93;
import X.C1373420ljd;
import X.C1373490ljk;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C768780Tyz;
import X.InterfaceC383470Ety;
import X.InterfaceC729650Scy;
import X.InterfaceC762870TpS;
import X.InterfaceC767530Twy;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.ArrayList;
import java.util.Arrays;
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
public final class InfiniMomentEditBusinessRootComponent extends UIGroupLogicComponent<InterfaceC383470Ety> {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer j;
    public final Lazy k;
    public final CreationData l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13415m;
    public final C680150QfK n;
    public final C680160QfL o;
    public final int p;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.p;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C0U93 c0u93LIZLLL;
        super.onCreate();
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.o.getValue(this, q[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.FirstActive);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniMomentEditBusinessRootComponent.class, "openConfigApi", "getOpenConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniMomentEditBusinessRootComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniMomentEditBusinessRootComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        UIGroupLogicComponent.x0(this, new ALambdaS901S0100000_17(this, 501));
        AlsComponentBuilder alsComponentBuilderT0 = UIGroupLogicComponent.t0(this, new ALambdaS490S0200000_17(this, childComponentsContainer, 310));
        List<LogicComponent<?>> listLIZLLL = alsComponentBuilderT0.LIZ.LIZLLL();
        ArrayList arrayList = new ArrayList();
        for (LifecycleOwner lifecycleOwner : listLIZLLL) {
            if ((lifecycleOwner instanceof InterfaceC762870TpS) && (lifecycleOwner instanceof InterfaceC383470Ety)) {
                arrayList.add(new C1373490ljk((InterfaceC383470Ety) lifecycleOwner, (InterfaceC762870TpS) lifecycleOwner, false));
            }
        }
        C1373490ljk[] c1373490ljkArr = (C1373490ljk[]) arrayList.toArray(new C1373490ljk[0]);
        C680160QfL c680160QfL = this.o;
        KProperty<?>[] kPropertyArr = q;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC767530Twy != null) {
            interfaceC767530Twy.SE0((C1373490ljk[]) Arrays.copyOf(c1373490ljkArr, c1373490ljkArr.length));
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.n.getValue(this, kPropertyArr[1]);
        List<LogicComponent<?>> listLIZLLL2 = alsComponentBuilderT0.LIZ.LIZLLL();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listLIZLLL2) {
            if (obj instanceof C0SKJ) {
                arrayList2.add(obj);
            }
        }
        infiniWindowsPreviewApi.jr0(arrayList2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniMomentEditBusinessRootComponent(InfiniMomentEditPageScene parentGroupScene, ObjectContainer diContainer) {
        super(parentGroupScene, diContainer);
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        ObjectContainer objectContainerLJIIJ = diContainer.LJIIJ();
        Intrinsics.checkNotNullExpressionValue(objectContainerLJIIJ, "getParentObjectContainer(...)");
        this.j = objectContainerLJIIJ;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 604));
        this.l = (CreationData) this.b.LJII(null, CreationData.class);
        this.f13415m = C680170QfM.LIZ(this.b, InterfaceC729650Scy.class);
        this.n = C680170QfM.LIZ(this.b, InfiniWindowsPreviewApi.class);
        this.o = C680170QfM.LIZIZ(this.b, InterfaceC767530Twy.class);
        this.p = R.layout.__res_0x7f0d2e29;
    }
}
