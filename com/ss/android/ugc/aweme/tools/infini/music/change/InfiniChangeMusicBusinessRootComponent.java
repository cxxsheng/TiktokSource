package com.ss.android.ugc.aweme.tools.infini.music.change;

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
import X.InterfaceC762870TpS;
import X.InterfaceC767530Twy;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniChangeMusicBusinessRootComponent extends UIGroupLogicComponent<InterfaceC383470Ety> {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13425m;
    public final C680150QfK j;
    public final C680160QfL k;
    public final int l;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.l;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C0U93 c0u93LIZLLL;
        super.onCreate();
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.k.getValue(this, f13425m[1]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.FirstActive);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniChangeMusicBusinessRootComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniChangeMusicBusinessRootComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        f13425m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        UIGroupLogicComponent.x0(this, AFLambdaS373S0000000_17.get$arr$(184));
        AlsComponentBuilder alsComponentBuilderT0 = UIGroupLogicComponent.t0(this, new ALambdaS490S0200000_17(this, childComponentsContainer, 335));
        List<LogicComponent<?>> listLIZLLL = alsComponentBuilderT0.LIZ.LIZLLL();
        ArrayList arrayList = new ArrayList();
        for (LifecycleOwner lifecycleOwner : listLIZLLL) {
            if ((lifecycleOwner instanceof InterfaceC762870TpS) && (lifecycleOwner instanceof InterfaceC383470Ety)) {
                arrayList.add(new C1373490ljk((InterfaceC383470Ety) lifecycleOwner, (InterfaceC762870TpS) lifecycleOwner, false));
            }
        }
        C1373490ljk[] c1373490ljkArr = (C1373490ljk[]) arrayList.toArray(new C1373490ljk[0]);
        C680160QfL c680160QfL = this.k;
        KProperty<?>[] kPropertyArr = f13425m;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[1]);
        if (interfaceC767530Twy != null) {
            interfaceC767530Twy.SE0((C1373490ljk[]) Arrays.copyOf(c1373490ljkArr, c1373490ljkArr.length));
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.j.getValue(this, kPropertyArr[0]);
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
    public InfiniChangeMusicBusinessRootComponent(InfiniChangeMusicPageScene parentGroupScene, ObjectContainer diContainer) {
        super(parentGroupScene, diContainer);
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = C680170QfM.LIZ(this.b, InfiniWindowsPreviewApi.class);
        this.k = C680170QfM.LIZIZ(this.b, InterfaceC767530Twy.class);
        this.l = R.layout.__res_0x7f0d2e04;
    }
}
