package com.ss.android.ugc.aweme.tools.infini.effect.ai.root;

import X.AbstractC1373430lje;
import X.C0GLT;
import X.C1776250wDM;
import X.C1G59;
import X.C418540GMn;
import X.C679470QeE;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC417840GJv;
import X.InterfaceC418070GKs;
import X.InterfaceC418310GLq;
import X.InterfaceC680210QfQ;
import X.InterfaceC756060TeT;
import X.InterfaceC756950Tfu;
import X.InterfaceC762870TpS;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCNewPipelineData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipAIResultType;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationSlotState;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class InfiniAigcEditRootComponent extends LogicComponent<InterfaceC756060TeT> implements InterfaceC756060TeT, InterfaceC680210QfQ, InterfaceC1882870yzK, InterfaceC762870TpS {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final Lazy c;
    public final C692300Qyv<Boolean> d;
    public final C694510R5y<Effect> e;
    public final C694510R5y<Unit> f;
    public final C679470QeE g;

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return false;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniAigcEditRootComponent";
    }

    @Override // X.InterfaceC756060TeT
    public final C694510R5y LJIIJ() {
        return this.e;
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.g;
    }

    @Override // X.InterfaceC756060TeT
    public final C694510R5y a4() {
        return this.f;
    }

    @Override // X.InterfaceC756060TeT
    public final C692300Qyv<Boolean> b5() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC756060TeT
    public final void LLJL() {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(this, 431));
    }

    @Override // X.InterfaceC756060TeT
    public final void Yi() {
        InterfaceC418070GKs interfaceC418070GKs = (InterfaceC418070GKs) findReadyComponent(this, InterfaceC418070GKs.class);
        if (interfaceC418070GKs != null) {
            interfaceC418070GKs.Yi();
        }
    }

    @Override // X.InterfaceC756060TeT
    public final void w6() {
        InterfaceC418070GKs interfaceC418070GKs = (InterfaceC418070GKs) findReadyComponent(this, InterfaceC418070GKs.class);
        if (interfaceC418070GKs != null) {
            interfaceC418070GKs.w6();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAigcEditRootComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC756060TeT
    public final boolean Y0() {
        InterfaceC418070GKs interfaceC418070GKs = (InterfaceC418070GKs) findReadyComponent(this, InterfaceC418070GKs.class);
        if (interfaceC418070GKs != null) {
            return interfaceC418070GKs.Y0();
        }
        return false;
    }

    @Override // X.InterfaceC756060TeT
    public final void k8() {
        if (!s0()) {
            C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "root_aigc_unify", "old exportAICreationProp");
            C0GLT c0glt = (C0GLT) findReadyComponent(this, C0GLT.class);
            if (c0glt != null) {
                c0glt.k8();
            }
        }
    }

    @Override // X.InterfaceC756060TeT
    public final boolean N91() {
        C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "root_aigc_unify", "showOldAigcToolbar");
        if ((findReadyComponent(this, InterfaceC418070GKs.class) != null && ((EditPageSlideEffectMobModel) this.c.getValue()).isAICreationProp()) || (findReadyComponent(this, C0GLT.class) != null && ((EditPageSlideEffectMobModel) this.c.getValue()).isAICreationProp())) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InterfaceC418070GKs.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC418070GKs.class, new ALambdaS893S0100000_9(this, 900));
        }
        if (this.a.LIZLLL(InterfaceC418310GLq.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC418310GLq.class, new ALambdaS893S0100000_9(this, 901));
        }
    }

    @Override // X.InterfaceC756060TeT
    public final AICreationSlotState r0() {
        if (s0()) {
            InterfaceC418070GKs interfaceC418070GKs = (InterfaceC418070GKs) findReadyComponent(this, InterfaceC418070GKs.class);
            if (interfaceC418070GKs == null) {
                return null;
            }
            return interfaceC418070GKs.r0();
        }
        C0GLT c0glt = (C0GLT) findReadyComponent(this, C0GLT.class);
        if (c0glt == null) {
            return null;
        }
        return c0glt.r0();
    }

    public final boolean s0() {
        AICreationEditModel aiCreationEditModel;
        AIGCNewPipelineData newPipelineData;
        Effect effect;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) this.c.getValue();
        if (editPageSlideEffectMobModel != null && (effect = editPageSlideEffectMobModel.getEffect()) != null && C418540GMn.LJJJJIZL(effect)) {
            return true;
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2 = (EditPageSlideEffectMobModel) this.c.getValue();
        if (editPageSlideEffectMobModel2 != null && (aiCreationEditModel = editPageSlideEffectMobModel2.getAiCreationEditModel()) != null && (newPipelineData = aiCreationEditModel.getNewPipelineData()) != null && Intrinsics.areEqual(newPipelineData.getCurrentNewPipeLine(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC756060TeT
    public final SlipAIResultType v0() {
        if (s0()) {
            InterfaceC418070GKs interfaceC418070GKs = (InterfaceC418070GKs) findReadyComponent(this, InterfaceC418070GKs.class);
            if (interfaceC418070GKs == null) {
                return null;
            }
            return interfaceC418070GKs.v0();
        }
        C0GLT c0glt = (C0GLT) findReadyComponent(this, C0GLT.class);
        if (c0glt == null) {
            return null;
        }
        return c0glt.v0();
    }

    @Override // X.InterfaceC756060TeT
    public final void w0() {
        if (s0()) {
            C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "root_aigc_unify", "main beforeNextStep");
            InterfaceC417840GJv interfaceC417840GJv = (InterfaceC417840GJv) findReadyComponent(this, InterfaceC417840GJv.class);
            if (interfaceC417840GJv != null) {
                interfaceC417840GJv.w0();
                return;
            }
            return;
        }
        C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "root_aigc_unify", "old beforeNextStep");
        C0GLT c0glt = (C0GLT) findReadyComponent(this, C0GLT.class);
        if (c0glt == null) {
            return;
        }
        c0glt.w0();
    }

    public InfiniAigcEditRootComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC756950Tfu.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 430));
        this.d = new C692300Qyv<>(Boolean.FALSE);
        this.e = new C694510R5y<>();
        this.f = new C694510R5y<>();
        this.g = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.DISABLE, AreaPriority.DEFAULT);
    }
}
