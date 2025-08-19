package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service;

import X.C0GH5;
import X.C0GHL;
import X.C0GM5;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C416620GFd;
import X.C417130GHc;
import X.C418540GMn;
import X.C418610GMu;
import X.C500380Jd3;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C699860RQn;
import X.InterfaceC417850GJw;
import X.InterfaceC680210QfQ;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.aicreation.EnableAIVideoNoticeButtonOpt;
import com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor;
import com.ss.android.ugc.aweme.aigc.IAIGCMobService;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRequestMeta;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.SceneParam;
import com.ss.android.ugc.aweme.port.in.common.AigcRequestOptions;
import com.ss.android.ugc.aweme.setting.SupportAIDanceSubmitSyncTask;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent$submitAIServerProcessTask$callback$1;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class AIGCEffectServiceTaskBizImpl implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final Lazy f;
    public final C680150QfK g;
    public final Lazy h;
    public final Lazy i;
    public final C680160QfL j;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LIZIZ() {
        return (CreationData) this.c.getValue(this, k[1]);
    }

    public final EditPageSlideEffectMobModel LIZJ() {
        return (EditPageSlideEffectMobModel) this.f.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCEffectServiceTaskBizImpl.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCEffectServiceTaskBizImpl.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIGCEffectServiceTaskBizImpl.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AIGCEffectServiceTaskBizImpl.class, "lifecycleOwner", "getLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AIGCEffectServiceTaskBizImpl.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AIGCEffectServiceTaskBizImpl.class, "imAigcApi", "getImAigcApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/IMAIGCTransferToAsyncApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final Map<String, Serializable> LIZ() {
        String effectId = null;
        if (CreationReviewerExtKt.LLILZ(LIZIZ())) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            Effect effect = LIZJ().getEffect();
            if (effect != null) {
                effectId = effect.getEffectId();
            }
            linkedHashMap.put("use_old_interaction", Boolean.valueOf(UnifyAIGCEffectConfig.LJIILJJIL(effectId)));
            return linkedHashMap;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        UnifyAIGCEffectConfig unifyAIGCEffectConfig2 = UnifyAIGCEffectConfig.LIZ;
        Effect effect2 = LIZJ().getEffect();
        if (effect2 != null) {
            effectId = effect2.getEffectId();
        }
        linkedHashMap2.put("use_old_interaction", Boolean.valueOf(UnifyAIGCEffectConfig.LJIILJJIL(effectId)));
        return linkedHashMap2;
    }

    public final boolean LIZLLL(boolean z) {
        Effect effect;
        if (SupportAIDanceSubmitSyncTask.INSTANCE.getEnable() && (effect = LIZJ().getEffect()) != null && C699860RQn.LJIILL(effect.getSdkExtra(), "is_async")) {
            return C699860RQn.LIZIZ(LIZJ().getEffect(), "is_async", false);
        }
        if (z) {
            return false;
        }
        return true;
    }

    public AIGCEffectServiceTaskBizImpl(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, Activity.class);
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC756950Tfu.class);
        this.e = C680170QfM.LIZ(diContainer, LifecycleOwner.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 438));
        this.g = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 436));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 437));
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC417850GJw.class);
    }

    public final void LJ(Effect effect, boolean z, JSONObject effectParams, List list, UnifyAIGCEditEffectComponent$submitAIServerProcessTask$callback$1 callback) {
        String effectListString;
        String shootWay;
        String effectId;
        Integer numValueOf;
        String strLJIIJ;
        String strLJJ;
        String str;
        String str2;
        boolean zLJIJI;
        AigcInfoModel aigcInfoModel;
        AIGCMobParams aigcMobParams;
        Effect effect2;
        String strLJIIJ2;
        EditReportModel editReportModel;
        boolean z2 = z;
        Intrinsics.checkNotNullParameter(effectParams, "effectParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String creationId = LIZIZ().getEditContextModel().getCreationId();
        Intrinsics.checkNotNull(creationId);
        String str3 = "";
        if ((effect == null || (effectListString = effect.getEffectId()) == null) && (effectListString = LIZJ().getEffectListString()) == null) {
            effectListString = "";
        }
        String strLIZ = C0GHL.LIZ(creationId, effectListString);
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download path ");
        sb.append(strLIZ);
        C1G59.LJII(c1776250wDM, "aigc_unify", StringBuilderCache.release(sb));
        IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ = C2268221DjV.LIZ().LJJLIIIJJIZ();
        CreationData creationDataLIZIZ = LIZIZ();
        AigcRequestMeta aigcRequestMetaLIZ = null;
        if (creationDataLIZIZ != null && (editReportModel = creationDataLIZIZ.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        String enterFrom = LIZIZ().getEditReportModel().getEnterFrom();
        Effect effect3 = LIZJ().getEffect();
        if (effect3 != null) {
            effectId = effect3.getEffectId();
        } else {
            effectId = null;
        }
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        Effect effect4 = LIZJ().getEffect();
        if (effect4 != null) {
            strLJIIJ = C418540GMn.LJIIJ(effect4);
        } else {
            strLJIIJ = null;
        }
        Effect effect5 = LIZJ().getEffect();
        if (effect5 != null) {
            strLJJ = C418540GMn.LJJ(effect5);
        } else {
            strLJJ = null;
        }
        String aiEntrance = LIZJ().getAiEntrance();
        Integer numValueOf2 = Integer.valueOf(C0GM5.LIZ(LIZJ().getEffect(), null) * 1000);
        if (z2) {
            str = SyncSampleEntry.TYPE;
        } else {
            str = "async";
        }
        iAIGCMobServiceLJJLIIIJJIZ.LIZLLL(shootWay, enterFrom, effectId, null, null, numValueOf, strLJIIJ, strLJJ, aiEntrance, numValueOf2, str, null, null, null);
        if (CreationReviewerExtKt.LLILZ(LIZIZ())) {
            str2 = "aweme_im";
        } else {
            str2 = null;
        }
        Map<String, Serializable> mapLIZ = LIZ();
        Effect effect6 = LIZJ().getEffect();
        if (effect6 != null && (strLJIIJ2 = C418540GMn.LJIIJ(effect6)) != null) {
            str3 = strLJIIJ2;
        }
        Effect effect7 = LIZJ().getEffect();
        if (effect7 != null) {
            zLJIJI = C418540GMn.LJIJI(effect7);
        } else {
            zLJIJI = true;
        }
        SceneParam sceneParamLIZIZ = C417130GHc.LIZIZ(str3, null, mapLIZ, str2, zLJIJI);
        C680160QfL c680160QfL = this.j;
        KProperty<?>[] kPropertyArr = k;
        InterfaceC417850GJw interfaceC417850GJw = (InterfaceC417850GJw) c680160QfL.getValue(this, kPropertyArr[5]);
        if (interfaceC417850GJw != null) {
            interfaceC417850GJw.rn0(sceneParamLIZIZ.getBizTypeImpl());
        }
        InfiniEditEffectData infiniEditEffectData = (InfiniEditEffectData) this.i.getValue();
        if (infiniEditEffectData != null) {
            C418540GMn.LJJJJZI(infiniEditEffectData, new ALambdaS893S0100000_9(list, 902));
        }
        AigcRequestOptions aigcRequestOptions = new AigcRequestOptions();
        if (EnableAIVideoNoticeButtonOpt.LIZIZ && (effect2 = LIZJ().getEffect()) != null && C418540GMn.LJJIJL(effect2)) {
            aigcRequestOptions.LIZIZ = new ALambdaS840S0100000_9(this, 439);
        }
        Lazy lazy = AIGCTaskProcessor.LIZ;
        Context context = (Context) this.b.getValue(this, kPropertyArr[0]);
        Intrinsics.checkNotNull(strLIZ);
        C416620GFd c416620GFdLIZ = C0GH5.LIZ(LIZJ());
        boolean zLIZLLL = LIZLLL(z2);
        Boolean boolValueOf = Boolean.valueOf(CreationReviewerExtKt.LLJ(LIZIZ()));
        Effect effect8 = LIZJ().getEffect();
        if (effect8 != null && C418540GMn.LJJIJL(effect8)) {
            z2 = false;
        }
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        InfiniEditEffectData infiniEditEffectData2 = (InfiniEditEffectData) this.i.getValue();
        if (infiniEditEffectData2 != null && (aigcInfoModel = infiniEditEffectData2.getAigcInfoModel()) != null && (aigcMobParams = aigcInfoModel.getAigcMobParams()) != null) {
            aigcRequestMetaLIZ = C418610GMu.LIZ(aigcMobParams);
        }
        String creationId2 = LIZIZ().getEditContextModel().getCreationId();
        if (creationId2 == null) {
            creationId2 = C500380Jd3.LIZ();
        }
        AIGCTaskProcessor.LJIIIIZZ(context, strLIZ, c416620GFdLIZ, zLIZLLL, effectParams, boolValueOf, boolValueOf2, sceneParamLIZIZ, false, list, null, null, false, aigcRequestMetaLIZ, creationId2, aigcRequestOptions, callback, 15616);
    }
}
