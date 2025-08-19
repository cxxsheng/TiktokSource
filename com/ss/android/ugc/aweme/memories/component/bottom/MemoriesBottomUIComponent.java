package com.ss.android.ugc.aweme.memories.component.bottom;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C1373490ljk;
import X.C1386930m5Q;
import X.C2005407mb;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1374880llz;
import X.InterfaceC1374890lm0;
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
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class MemoriesBottomUIComponent extends UISlotComponent<InterfaceC1374880llz, MemoriesBottomUIScene, C2005407mb, C1386930m5Q> implements InterfaceC1374880llz, InterfaceC762870TpS, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final Function0<C2005407mb> f;
    public final Function0<C1386930m5Q> g;
    public final C679470QeE h;

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.h;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C2005407mb> getDefaultStates() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1386930m5Q> getSceneActions() {
        return this.g;
    }

    public final InterfaceC1374890lm0 s0() {
        return (InterfaceC1374890lm0) this.e.getValue(this, i[3]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = i;
        ((InterfaceC1374940lm5) c680150QfK.getValue(this, kPropertyArr[0])).yP().observe(this, new AObserverS259S0100000_29(this, 104));
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.c.getValue(this, kPropertyArr[1]);
        if (interfaceC767530Twy != null) {
            interfaceC767530Twy.SE0(new C1373490ljk(this, this, true));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MemoriesBottomUIComponent.class, "memoriesDataApi", "getMemoriesDataApi()Lcom/ss/android/ugc/aweme/memories/component/data/MemoriesDataApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MemoriesBottomUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MemoriesBottomUIComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MemoriesBottomUIComponent.class, "memoriesTarotFlowLogicApi", "getMemoriesTarotFlowLogicApi()Lcom/ss/android/ugc/aweme/memories/component/tarotflow/MemoriesTarotFlowLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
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
    public MemoriesBottomUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC1374940lm5.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC1374890lm0.class);
        this.f = AFLambdaS327S0000000_29.get$arr$(385);
        this.g = new ALambdaS860S0100000_29(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID);
        this.h = new C679470QeE(AreaType.EDITOR_PUBLISH, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }
}
