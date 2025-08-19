package com.ss.android.ugc.aweme.tools.infini.music.change.bottombar;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C05VY;
import X.C05VZ;
import X.C1028970cm4;
import X.C1241804mj;
import X.C1395270mIs;
import X.C679470QeE;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC762870TpS;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniChangeMusicBottomBarComponent extends UISlotComponent<InterfaceC383470Ety, C05VY, C05VZ, C1241804mj> implements InterfaceC680210QfQ, InterfaceC762870TpS {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13426m;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final Lazy e;
    public final Lazy f;
    public boolean g;
    public int h;
    public final MutableLiveData<AVMusic> i;
    public final Function0<C05VZ> j;
    public final Function0<C1241804mj> k;
    public final C679470QeE l;

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.l;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C05VZ> getDefaultStates() {
        return this.j;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1241804mj> getSceneActions() {
        return this.k;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, f13426m[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniChangeMusicBottomBarComponent.class, "musicPanelComponent", "getMusicPanelComponent()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniChangeMusicBottomBarComponent.class, "infiniDealerApi", "getInfiniDealerApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniChangeMusicBottomBarComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        f13426m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        whenReady(this, InfiniMusicPanelComponentApi.class, new ALambdaS901S0100000_17(this, 537));
        this.i.observe(this, new C1028970cm4(new ALambdaS901S0100000_17(this, 538)));
        ((InfiniWindowsPreviewApi) this.c.getValue(this, f13426m[1])).Yh().observe(this, new C1028970cm4(new ALambdaS901S0100000_17(this, 541)));
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        hide();
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == UIAreaManagerReason.FirstActive) {
            show();
            if (!((Boolean) this.f.getValue()).booleanValue() && getCreationData().getPassThroughData().getReplaceMusicModel() != null) {
                C1395270mIs.LIZJ(0L, new ALambdaS848S0100000_17(this, 629));
                return true;
            }
            return true;
        }
        show();
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniChangeMusicBottomBarComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 627));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 628));
        this.g = true;
        this.i = new MutableLiveData<>();
        this.j = AFLambdaS298S0000000_2.get$arr$(187);
        this.k = new ALambdaS848S0100000_17(this, 630);
        this.l = new C679470QeE(AreaType.UNKNOWN, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }
}
