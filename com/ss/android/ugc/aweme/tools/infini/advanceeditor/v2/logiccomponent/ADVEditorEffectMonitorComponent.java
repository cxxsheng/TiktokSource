package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent;

import X.C0G1J;
import X.C680150QfK;
import X.C680170QfM;
import X.C728960Sbr;
import X.InterfaceC1826070xVi;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC725530SRg;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageAdvanceEditEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.generic.mob.GenericEffectPanelInfoData;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditorEffectPanelMobHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class ADVEditorEffectMonitorComponent extends LogicComponent<InterfaceC725530SRg> implements InterfaceC725530SRg, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "ADVEditorEffectMonitorComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    @Override // X.InterfaceC725530SRg
    public final GenericEffectPanelInfoData M31() {
        return (GenericEffectPanelInfoData) this.d.getValue();
    }

    @Override // X.InterfaceC725530SRg
    public final C728960Sbr fm() {
        return (C728960Sbr) this.e.getValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, h[1]);
    }

    @Override // X.InterfaceC725530SRg
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public final ADVEditorEffectPanelMobHelper Qf1() {
        return (ADVEditorEffectPanelMobHelper) this.g.getValue();
    }

    @Override // X.InterfaceC725530SRg
    public final C0G1J w01() {
        return (C0G1J) this.f.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorEffectMonitorComponent.class, "effectDataApi", "getEffectDataApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectDataApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorEffectMonitorComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC725530SRg
    public final void Of0(EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModel) {
        Qf1().LJIIZILJ(editPageAdvanceEditEffectMobModel);
    }

    @Override // X.InterfaceC725530SRg
    public final void X20(EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModel) {
        Qf1().LJIJ(editPageAdvanceEditEffectMobModel);
    }

    @Override // X.InterfaceC725530SRg
    public final void lZ(EditPageAdvanceEditEffectMobModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Qf1().LJIJJLI(model);
    }

    @Override // X.InterfaceC725530SRg
    public final void qG(Effect curEffect) {
        Intrinsics.checkNotNullParameter(curEffect, "curEffect");
        Qf1().LJIL(curEffect);
    }

    public ADVEditorEffectMonitorComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC1826070xVi.class);
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(802));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 887));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 888));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 886));
    }

    @Override // X.InterfaceC725530SRg
    public final void dk0(Effect effect, String str) {
        Qf1().LJIJJ(effect, str);
    }

    @Override // X.InterfaceC725530SRg
    public final void mO0(Effect effect, String str) {
        Qf1().LJJ(effect, str);
    }

    @Override // X.InterfaceC725530SRg
    public final void hR0(String str, String str2, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Qf1().LJIJI(str, str2, enterMethod);
    }
}
