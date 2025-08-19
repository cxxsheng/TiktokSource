package com.ss.android.ugc.aweme.tools.infini.effect.ai.task;

import X.C0GF6;
import X.C0GI6;
import X.C0GIK;
import X.C0GJP;
import X.C1G59;
import X.C418540GMn;
import X.C418610GMu;
import X.C500380Jd3;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.model.AIGCUnifyLocalRequestParams;
import com.ss.android.ugc.aweme.aigc.model.AILivePhotoLocalRequestParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRequestMeta;
import com.ss.android.ugc.aweme.property.ToolsAILivePhotoEffectId;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS39S0210000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class AIGCLivePhotoServiceTaskBizImpl implements InterfaceC680210QfQ {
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

    public final CreationData LIZ() {
        return (CreationData) this.c.getValue(this, g[1]);
    }

    public final EditPageSlideEffectMobModel LIZIZ() {
        return (EditPageSlideEffectMobModel) this.f.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCLivePhotoServiceTaskBizImpl.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCLivePhotoServiceTaskBizImpl.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIGCLivePhotoServiceTaskBizImpl.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public AIGCLivePhotoServiceTaskBizImpl(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, Activity.class);
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC756950Tfu.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 433));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 434));
    }

    /* JADX WARN: Type inference failed for: r0v39, types: [X.0GF7] */
    public final void LIZJ(List medias, final C0GI6 c0gi6) throws JSONException {
        String string;
        String publishModelId;
        Integer numValueOf;
        String strLJJL;
        AICreationEditModel aiCreationEditModel;
        String aigcGenerateResourceType;
        String fromTaskId;
        AigcRequestMeta aigcRequestMetaLIZ;
        AigcInfoModel aigcInfoModel;
        AIGCMobParams aigcMobParams;
        Integer numValueOf2;
        AICreationEditModel aiCreationEditModel2;
        IBenchmarkService iBenchmarkServiceBenchmarkService;
        Intrinsics.checkNotNullParameter(medias, "medias");
        String creationId = LIZ().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null || (iBenchmarkServiceBenchmarkService = orNull.benchmarkService()) == null || (string = Float.valueOf(iBenchmarkServiceBenchmarkService.getByteBenchDeviceScore()).toString()) == null) {
            string = "";
        }
        AICreationEditModel aiCreationEditModel3 = LIZIZ().getAiCreationEditModel();
        if (aiCreationEditModel3 != null) {
            publishModelId = aiCreationEditModel3.getPublishModelId();
        } else {
            publishModelId = null;
        }
        C0GIK c0gik = C0GIK.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[aigcSyncLoraAiProcess], ai/process model_id: ");
        sb.append(publishModelId);
        sb.append(", default_model_id: ");
        sb.append(C0GJP.LIZIZ());
        C1G59.LJIILJJIL(c0gik, "AIGCLivePhotoServiceTaskBizImpl", StringBuilderCache.release(sb));
        InfiniEditEffectData infiniEditEffectData = (InfiniEditEffectData) this.e.getValue();
        if (infiniEditEffectData != null) {
            C418540GMn.LJJJJZI(infiniEditEffectData, new ALambdaS39S0210000_9(this, (AIGCLivePhotoServiceTaskBizImpl) medias, (List<AigcMedia>) true, true));
        }
        Lazy lazy = AIGCTaskProcessor.LIZ;
        Context context = (Context) this.b.getValue(this, g[0]);
        Lazy lazy2 = ToolsAILivePhotoEffectId.LIZ;
        String str = (String) lazy2.getValue();
        if (CreationReviewerExtKt.w(LIZ())) {
            EditPageSlideEffectMobModel editPageSlideEffectMobModelLIZIZ = LIZIZ();
            if (editPageSlideEffectMobModelLIZIZ != null && (aiCreationEditModel2 = editPageSlideEffectMobModelLIZIZ.getAiCreationEditModel()) != null) {
                numValueOf2 = Integer.valueOf(aiCreationEditModel2.getAigcType());
            } else {
                numValueOf2 = null;
            }
            strLJJL = C418540GMn.LJJL(numValueOf2);
            if (strLJJL == null) {
                Effect effect = LIZIZ().getEffect();
                if (effect != null) {
                    strLJJL = C418540GMn.LJIIJ(effect);
                } else {
                    strLJJL = null;
                }
            }
        } else {
            Effect effect2 = LIZIZ().getEffect();
            if (effect2 == null || (strLJJL = C418540GMn.LJIIJ(effect2)) == null) {
                EditPageSlideEffectMobModel editPageSlideEffectMobModelLIZIZ2 = LIZIZ();
                if (editPageSlideEffectMobModelLIZIZ2 != null && (aiCreationEditModel = editPageSlideEffectMobModelLIZIZ2.getAiCreationEditModel()) != null) {
                    numValueOf = Integer.valueOf(aiCreationEditModel.getAigcType());
                } else {
                    numValueOf = null;
                }
                strLJJL = C418540GMn.LJJL(numValueOf);
            }
        }
        AICreationEditModel aiCreationEditModel4 = LIZIZ().getAiCreationEditModel();
        if (aiCreationEditModel4 != null) {
            aigcGenerateResourceType = aiCreationEditModel4.getAigcGenerateResourceType();
        } else {
            aigcGenerateResourceType = null;
        }
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(LIZ());
        if (aigcLivePhotoInfoLJJIIJ != null) {
            fromTaskId = aigcLivePhotoInfoLJJIIJ.getFromTaskId();
        } else {
            fromTaskId = null;
        }
        AIGCUnifyLocalRequestParams aIGCUnifyLocalRequestParams = new AIGCUnifyLocalRequestParams(str, null, strLJJL, null, false, null, null, null, aigcGenerateResourceType, new AILivePhotoLocalRequestParams(fromTaskId), false, null);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loki://");
        sb2.append((String) lazy2.getValue());
        jSONObject2.put("Source", StringBuilderCache.release(sb2));
        jSONObject.put("ParamJson", jSONObject2);
        InfiniEditEffectData infiniEditEffectData2 = (InfiniEditEffectData) this.e.getValue();
        if (infiniEditEffectData2 != null && (aigcInfoModel = infiniEditEffectData2.getAigcInfoModel()) != null && (aigcMobParams = aigcInfoModel.getAigcMobParams()) != null) {
            aigcRequestMetaLIZ = C418610GMu.LIZ(aigcMobParams);
        } else {
            aigcRequestMetaLIZ = null;
        }
        AIGCTaskProcessor.LJI(context, creationId, string, aIGCUnifyLocalRequestParams, jSONObject, Boolean.FALSE, medias, publishModelId, aigcRequestMetaLIZ, new C0GF6() { // from class: X.0GF7
            @Override // X.C0GF6
            public final void LIZ() {
            }

            @Override // X.C0GF6
            public final void LJFF() {
            }

            @Override // X.C0GF6
            public final void LJ(AigcProcessResponse aigcProcessResponse) {
                C0GF6 c0gf6 = c0gi6;
                if (c0gf6 != null) {
                    c0gf6.LJ(aigcProcessResponse);
                }
            }

            @Override // X.C0GF6
            public final void LIZJ(AigcProcessRequest aigcProcessRequest) {
                C0GF6 c0gf6;
                if (AIGCRetryConfig.LIZ() && (c0gf6 = c0gi6) != null) {
                    c0gf6.LIZJ(aigcProcessRequest);
                }
            }

            @Override // X.C0GF6
            public final void LIZLLL(int i, LocalAigcProcessResponse localAigcProcessResponse, Exception exc) {
                C0GF6 c0gf6 = c0gi6;
                if (c0gf6 != null) {
                    c0gf6.LIZLLL(i, localAigcProcessResponse, exc);
                }
            }
        });
    }
}
