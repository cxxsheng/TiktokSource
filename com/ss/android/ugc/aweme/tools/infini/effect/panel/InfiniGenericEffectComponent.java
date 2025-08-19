package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import X.AbstractC2274651Dts;
import X.C0RVK;
import X.C0U8O;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1386560m4p;
import X.InterfaceC1882870yzK;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.slideslip.model.GenericEffectPanelRecommendEvent;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelEnable;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelSideBarShowSlide;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class InfiniGenericEffectComponent extends UIGroupLogicComponent<C0U8O> implements C0U8O, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final AppCompatActivity j;
    public final C680150QfK k;
    public AbstractC2274651Dts l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13298m;
    public final MutableLiveData<Boolean> n;
    public final String o;
    public final MutableLiveData p;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return R.layout.__res_0x7f0d1d31;
    }

    @Override // X.C0U8O
    public final LiveData<Boolean> LIZLLL() {
        return this.p;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.o;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0U8O
    public final void Ui0() {
        this.n.setValue(Boolean.FALSE);
    }

    public final InterfaceC1386560m4p D0() {
        return (InterfaceC1386560m4p) this.f13298m.getValue();
    }

    @Override // X.C0U8O
    public final void Eg() {
        InterfaceC1386560m4p interfaceC1386560m4pD0 = D0();
        if (interfaceC1386560m4pD0 != null) {
            interfaceC1386560m4pD0.Eg();
        }
    }

    @Override // X.C0U8O
    public final void LJJ() {
        InterfaceC1386560m4p interfaceC1386560m4pD0 = D0();
        if (interfaceC1386560m4pD0 != null) {
            interfaceC1386560m4pD0.LJJ();
        }
    }

    @Override // X.C0U8O
    public final void LJLJI() {
        InterfaceC1386560m4p interfaceC1386560m4pD0 = D0();
        if (interfaceC1386560m4pD0 != null) {
            interfaceC1386560m4pD0.LJLJI();
        }
    }

    @Override // X.C0U8O
    public final Effect LLJZ() {
        InterfaceC1386560m4p interfaceC1386560m4pD0 = D0();
        if (interfaceC1386560m4pD0 != null) {
            return interfaceC1386560m4pD0.LLJZ();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniGenericEffectComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        q = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C0U8O
    public final boolean LJIIIIZZ() {
        Boolean value = this.n.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.C0U8O
    public final boolean Eh0() {
        if (!EditGenericEffectPanelEnable.LIZ() || ((Boolean) EditGenericEffectPanelSideBarShowSlide.LIZ.getValue()).booleanValue()) {
            return false;
        }
        C680150QfK c680150QfK = this.k;
        KProperty<?>[] kPropertyArr = q;
        if (CreationReviewerExtKt.B((CreationData) c680150QfK.getValue(this, kPropertyArr[0])) || CreationReviewerExtKt.A((CreationData) this.k.getValue(this, kPropertyArr[0]))) {
            return false;
        }
        return true;
    }

    @Override // X.C0U8O
    public final void H3(C0RVK<?> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        InterfaceC1386560m4p interfaceC1386560m4pD0 = D0();
        if (interfaceC1386560m4pD0 != null) {
            interfaceC1386560m4pD0.H3(request);
        }
    }

    @Override // X.C0U8O
    public final void Ug(GenericEffectPanelRecommendEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1386560m4p interfaceC1386560m4pD0 = D0();
        if (interfaceC1386560m4pD0 != null) {
            interfaceC1386560m4pD0.Ug(event);
        }
    }

    @Override // X.C0U8O
    public final void l6(UIAreaManagerReason uIAreaManagerReason) {
        InterfaceC1386560m4p interfaceC1386560m4pD0 = D0();
        if (interfaceC1386560m4pD0 != null) {
            interfaceC1386560m4pD0.l6(uIAreaManagerReason);
        }
    }

    @Override // X.C0U8O
    public final void WI(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        show();
        this.n.setValue(Boolean.TRUE);
        InterfaceC1386560m4p interfaceC1386560m4pD0 = D0();
        if (interfaceC1386560m4pD0 != null) {
            interfaceC1386560m4pD0.c9(enterMethod);
        }
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        this.l = childComponentsContainer;
        C2274291DtI.LIZIZ(childComponentsContainer, true, new ALambdaS933S0100000_49(this, 246), 1);
        AlsDSLKt.LIZIZ(childComponentsContainer, new ALambdaS502S0200000_29(this, childComponentsContainer, 153));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniGenericEffectComponent(AbstractC2274651Dts parentScene, AppCompatActivity activity, ObjectContainer diContainer) {
        super(parentScene, diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.j = activity;
        this.k = C680170QfM.LIZ(this.b, CreationData.class);
        this.f13298m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 900));
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(Boolean.FALSE);
        this.n = mutableLiveData;
        this.o = "InfiniGenericEffectComponent";
        this.p = mutableLiveData;
    }
}
