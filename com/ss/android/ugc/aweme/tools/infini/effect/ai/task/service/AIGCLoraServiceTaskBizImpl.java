package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service;

import X.C0GJK;
import X.C0GK4;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.LoraAigcResource;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes2.dex */
public final class AIGCLoraServiceTaskBizImpl implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final Lazy e;
    public final Lazy f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final Activity LIZ() {
        return (Activity) this.b.getValue(this, g[0]);
    }

    public final CreationData LIZIZ() {
        return (CreationData) this.c.getValue(this, g[1]);
    }

    public final EditPageSlideEffectMobModel LIZJ() {
        return (EditPageSlideEffectMobModel) this.e.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCLoraServiceTaskBizImpl.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCLoraServiceTaskBizImpl.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIGCLoraServiceTaskBizImpl.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final List<LoraAigcResource> LIZLLL() {
        String effectId;
        AICreationEditModel aiCreationEditModel;
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        Effect effect = LIZJ().getEffect();
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (!UnifyAIGCEffectConfig.LJIJJLI(effectId) || (aiCreationEditModel = LIZJ().getAiCreationEditModel()) == null) {
            return null;
        }
        return aiCreationEditModel.getLoraPortraitPic();
    }

    public AIGCLoraServiceTaskBizImpl(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, Activity.class);
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC756950Tfu.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 441));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 440));
    }

    public final Object LJ(C0GJK c0gjk, Continuation<? super C0GK4> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AIGCLoraServiceTaskBizImpl$submitLoraAiProcessTask$2(this, c0gjk, null), continuation);
    }
}
