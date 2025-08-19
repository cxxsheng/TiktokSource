package com.ss.android.ugc.aweme.memories.component.top;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C1373490ljk;
import X.C1374860llx;
import X.C2005507mc;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1374870lly;
import X.InterfaceC1374940lm5;
import X.InterfaceC680210QfQ;
import X.InterfaceC762870TpS;
import X.InterfaceC767530Twy;
import Y.AObserverS259S0100000_29;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class MemoriesTopUIComponent extends UISlotComponent<InterfaceC1374870lly, MemoriesTopUIScene, C2005507mc, C1374860llx> implements InterfaceC762870TpS, InterfaceC1374870lly, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final Function0<C2005507mc> d;
    public final Function0<C1374860llx> e;
    public final C679470QeE f;

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.f;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C2005507mc> getDefaultStates() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1374860llx> getSceneActions() {
        return this.e;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MemoriesTopUIComponent.class, "memoriesDataApi", "getMemoriesDataApi()Lcom/ss/android/ugc/aweme/memories/component/data/MemoriesDataApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MemoriesTopUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680160QfL c680160QfL = this.c;
        KProperty<?>[] kPropertyArr = g;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[1]);
        if (interfaceC767530Twy != null) {
            interfaceC767530Twy.SE0(new C1373490ljk(this, this, true));
        }
        ((InterfaceC1374940lm5) this.b.getValue(this, kPropertyArr[0])).yP().observe(this, new AObserverS259S0100000_29(this, 109));
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        show();
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        hide();
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesTopUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC1374940lm5.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.d = AFLambdaS327S0000000_29.get$arr$(391);
        this.e = new ALambdaS860S0100000_29(this, 533);
        this.f = new C679470QeE(AreaType.EDITOR_TOP, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }
}
