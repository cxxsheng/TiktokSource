package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C0GH5;
import X.C0GHL;
import X.C0GIS;
import X.C0GJK;
import X.C0GJW;
import X.C0GKP;
import X.C0GKT;
import X.C0GKU;
import X.C0GKW;
import X.C0GKX;
import X.C0GKY;
import X.C0GNE;
import X.C0GZ7;
import X.C1776250wDM;
import X.C1898770zOy;
import X.C1G59;
import X.C416440GEl;
import X.C416620GFd;
import X.C416920GGh;
import X.C417130GHc;
import X.C417950GKg;
import X.C417970GKi;
import X.C418320GLr;
import X.C418540GMn;
import X.C418610GMu;
import X.C500380Jd3;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C699860RQn;
import X.C712040Rpf;
import X.C712070Rpi;
import X.C714730Ru0;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC417850GJw;
import X.InterfaceC417940GKf;
import X.InterfaceC418070GKs;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC762870TpS;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEAllowListOperationType;
import com.bytedance.ies.nle.editor_jni.NLEMediaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.aicreation.EnableAIVideoNoticeButtonOpt;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.AIGCErrorType;
import com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.mob.AIGCTaskMobKt;
import com.ss.android.ugc.aweme.aigc.model.AigcAsyncProcessResponseJson;
import com.ss.android.ugc.aweme.aigc.model.AigcProcessResponseJson;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRequestMeta;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.CustomParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.SceneParam;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.AICreationFixLoraPostProcessImage;
import com.ss.android.ugc.aweme.property.AigcEnableEffectInheritance;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.EnableClearEffectCacheFix;
import com.ss.android.ugc.aweme.setting.MobAigcFileDeleteExp;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcNetWorkInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcProcessInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcRecordParams;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EffectMsgData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.NLEEffectEditorImplRuntime$runtimeApi$2$1;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.AIProcessResultForRetryHandler;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.RetryManager;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AIGCEffectServiceTaskBizImpl;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class UnifyAIGCEditEffectComponent extends LogicComponent<C0GKU> implements C0GKU, InterfaceC1882870yzK, InterfaceC680210QfQ, InterfaceC762870TpS {
    public static final C0GKP Q;
    public static final /* synthetic */ KProperty<Object>[] R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public final Lazy A;
    public final C680160QfL B;
    public final C680160QfL C;
    public boolean D;
    public boolean E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f13282J;
    public final Function4<Boolean, Boolean, Boolean, Boolean, Unit> K;
    public final Function1<C417950GKg, Unit> L;
    public JSONObject M;
    public List<AigcMedia> N;

    /* renamed from: O, reason: collision with root package name */
    public final Function2<List<AigcMedia>, String, Unit> f13283O;
    public final C679470QeE P;
    public final ObjectContainer a;
    public final C418320GLr b;
    public final UnifyAIGCEditEffectComponent c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C694510R5y<Boolean> h;
    public final C694510R5y<C0GKX> i;
    public final C694510R5y<C0GKX> j;
    public final C694510R5y<Pair<Boolean, String>> k;
    public final C694510R5y<AIGCPostProcessResult> l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13284m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final EditPageSlideEffectMobModel r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13285t;
    public long u;
    public long v;
    public String w;
    public String x;
    public Effect y;
    public boolean z;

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

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "UnifyEditAIGCEffectComponent";
    }

    public static final class AIGCPostProcessResult implements Serializable {
        public final List<String> coverPaths;
        public final List<String> firstFramePaths;
        public final List<String> iconCoverPaths;
        public final String processedEffectExtra;
        public final List<AigcMedia> resourcePaths;
        public final List<String> watermarkImagePaths;

        public final AIGCPostProcessResult copy(List<AigcMedia> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, String str) {
            return new AIGCPostProcessResult(list, list2, list3, list4, list5, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AIGCPostProcessResult)) {
                return false;
            }
            AIGCPostProcessResult aIGCPostProcessResult = (AIGCPostProcessResult) obj;
            return Intrinsics.areEqual(this.resourcePaths, aIGCPostProcessResult.resourcePaths) && Intrinsics.areEqual(this.watermarkImagePaths, aIGCPostProcessResult.watermarkImagePaths) && Intrinsics.areEqual(this.firstFramePaths, aIGCPostProcessResult.firstFramePaths) && Intrinsics.areEqual(this.coverPaths, aIGCPostProcessResult.coverPaths) && Intrinsics.areEqual(this.iconCoverPaths, aIGCPostProcessResult.iconCoverPaths) && Intrinsics.areEqual(this.processedEffectExtra, aIGCPostProcessResult.processedEffectExtra);
        }

        public int hashCode() {
            List<AigcMedia> list = this.resourcePaths;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<String> list2 = this.watermarkImagePaths;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<String> list3 = this.firstFramePaths;
            int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
            List<String> list4 = this.coverPaths;
            int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
            List<String> list5 = this.iconCoverPaths;
            int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
            String str = this.processedEffectExtra;
            return iHashCode5 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AIGCPostProcessResult(resourcePaths=");
            sb.append(this.resourcePaths);
            sb.append(", watermarkImagePaths=");
            sb.append(this.watermarkImagePaths);
            sb.append(", firstFramePaths=");
            sb.append(this.firstFramePaths);
            sb.append(", coverPaths=");
            sb.append(this.coverPaths);
            sb.append(", iconCoverPaths=");
            sb.append(this.iconCoverPaths);
            sb.append(", processedEffectExtra=");
            sb.append(this.processedEffectExtra);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<String> getCoverPaths() {
            return this.coverPaths;
        }

        public final List<String> getFirstFramePaths() {
            return this.firstFramePaths;
        }

        public final List<String> getIconCoverPaths() {
            return this.iconCoverPaths;
        }

        public final String getProcessedEffectExtra() {
            return this.processedEffectExtra;
        }

        public final List<AigcMedia> getResourcePaths() {
            return this.resourcePaths;
        }

        public final List<String> getWatermarkImagePaths() {
            return this.watermarkImagePaths;
        }

        public AIGCPostProcessResult(List<AigcMedia> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, String str) {
            this.resourcePaths = list;
            this.watermarkImagePaths = list2;
            this.firstFramePaths = list3;
            this.coverPaths = list4;
            this.iconCoverPaths = list5;
            this.processedEffectExtra = str;
        }
    }

    @Override // X.C0GKU
    public final C694510R5y Aw() {
        return this.k;
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.P;
    }

    @Override // X.C0GKU
    public final C694510R5y M30() {
        return this.l;
    }

    @Override // X.C0GKU
    public final C694510R5y T41() {
        return this.i;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0GKU
    public final C694510R5y qV0() {
        return this.h;
    }

    @Override // X.C0GKU
    public final C694510R5y sf0() {
        return this.j;
    }

    @Override // X.C0GKU
    public final void Ce0() {
        N0("");
    }

    @Override // X.C0GKU
    public final boolean Hi0() {
        return F0().LJII;
    }

    public final List<AigcMedia> A0() {
        return C0GJW.LIZIZ(getCreationData());
    }

    public final InterfaceC741680SwN D0() {
        return (InterfaceC741680SwN) this.n.getValue();
    }

    public final InfiniEditEffectData E0() {
        return (InfiniEditEffectData) this.s.getValue();
    }

    public final UnifyAIGCEffectMsgHelper F0() {
        return (UnifyAIGCEffectMsgHelper) this.p.getValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, R[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Lazy lazy = AIGCTaskProcessor.LIZ;
        AIGCTaskProcessor.LIZJ();
    }

    public final boolean I0() {
        AICreationEditModel aiCreationEditModel;
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        boolean zLJIIJJI = UnifyAIGCEffectConfig.LJIIJJI(this.r, getCreationData().isFromCrash());
        if (!zLJIIJJI && (aiCreationEditModel = this.r.getAiCreationEditModel()) != null) {
            aiCreationEditModel.setSynGeneratedResult(null);
        }
        return zLJIIJJI;
    }

    @Override // X.C0GKU
    public final void Et() {
        AigcRecordParams aigcRecordParams;
        String effectParam;
        this.i.LJI(new C0GKY(I0(), this.E));
        if (this.M == null && (aigcRecordParams = this.r.getAigcRecordParams()) != null && (effectParam = aigcRecordParams.getEffectParam()) != null) {
            this.M = new JSONObject(effectParam);
        }
        if (this.N == null) {
            this.N = A0();
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resendServer failed currentEffectParams=");
        sb.append(this.M);
        sb.append("  medias=");
        sb.append(this.N);
        sb.append("  needFullCanvas=");
        sb.append(this.D);
        C1G59.LJII(c1776250wDM, "aigc_unify", StringBuilderCache.release(sb));
        JSONObject jSONObject = this.M;
        List<AigcMedia> listEmptyList = this.N;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        O0(listEmptyList, jSONObject);
    }

    @Override // X.C0GKU
    public final void QJ() throws JSONException {
        Effect effect;
        if (this.y != null && (effect = this.r.getEffect()) != null) {
            C712070Rpi c712070Rpi = new C712070Rpi();
            String strS0 = s0(x0(), effect);
            C416440GEl c416440GEl = C416440GEl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setRenderCache by filter value=");
            sb.append(strS0);
            C1G59.LJIILJJIL(c416440GEl, "aigc_unify", StringBuilderCache.release(sb));
            c712070Rpi.LJIILJJIL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("aigc_context", strS0));
            String str = this.x;
            if (str != null && str.length() != 0) {
                c712070Rpi.LIZIZ(this.x);
                D0().getEditor().LJI().e5(c712070Rpi);
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateRenderCache ");
                sb2.append(this.x);
                sb2.append(" renderCache: ");
                sb2.append(strS0);
                C1G59.LJII(c1776250wDM, "aigc_unify", StringBuilderCache.release(sb2));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)) == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.tools.infini.effect.ai.AIGCEffectContext x0() {
        /*
            r3 = this;
            kotlin.Lazy r0 = r3.f13285t
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4c
            boolean r0 = com.ss.android.ugc.aweme.property.AigcFixClearEffectCacheError.LIZIZ()
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r3.r
            java.util.List r0 = r0.getCustomizedKeywords()
            boolean r0 = X.C1748690vUu.LIZIZ(r0)
            if (r0 != 0) goto L4c
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r3.r
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcRecordParams r0 = r0.getAigcRecordParams()
            if (r0 == 0) goto L49
            java.lang.String r2 = r0.getRecordEffectId()
            if (r2 == 0) goto L49
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r2)
            r1 = 0
            if (r0 == 0) goto L49
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r3.r
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto L41
            java.lang.String r1 = r0.getEffectId()
        L41:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            r0 = r0 ^ 1
            if (r0 != 0) goto L4c
        L49:
            com.ss.android.ugc.aweme.tools.infini.effect.ai.AIGCEffectContext r0 = com.ss.android.ugc.aweme.tools.infini.effect.ai.AIGCEffectContext.EDIT_FROM_RECORD
            return r0
        L4c:
            com.ss.android.ugc.aweme.tools.infini.effect.ai.AIGCEffectContext r0 = com.ss.android.ugc.aweme.tools.infini.effect.ai.AIGCEffectContext.EDIT
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent.x0():com.ss.android.ugc.aweme.tools.infini.effect.ai.AIGCEffectContext");
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0GKP] */
    static {
        String str;
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyAIGCEditEffectComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyAIGCEditEffectComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyAIGCEditEffectComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnifyAIGCEditEffectComponent.class, "infiniModeChangeApi", "getInfiniModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(UnifyAIGCEditEffectComponent.class, "unifyLoadingUIApi", "getUnifyLoadingUIApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(UnifyAIGCEditEffectComponent.class, "unifyAIGCBottomApi", "getUnifyAIGCBottomApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/bottom/UnifyAIGCEditBottomSlideApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(UnifyAIGCEditEffectComponent.class, "infiniAICreationApi2", "getInfiniAICreationApi2()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationApi2;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(UnifyAIGCEditEffectComponent.class, "imAigcApi", "getImAigcApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/IMAIGCTransferToAsyncApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        R = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
        Q = new Object() { // from class: X.0GKP
        };
        S = "reI.png";
        if (AICreationFixLoraPostProcessImage.LIZ()) {
            str = "image_1.png";
        } else {
            str = "image_0.png";
        }
        T = str;
        U = "aiLoraMulti0.jpg";
        V = "live_photo_image_0.png";
    }

    public final List<AigcMedia> B0() {
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        String savePath;
        List<AigcMedia> listListOf;
        AICreationQueueInfo aiCreationQueueInfo2;
        List<AigcMedia> asyncGeneratedResult;
        List<AigcMedia> synGeneratedResult;
        AICreationEditModel aiCreationEditModel2 = this.r.getAiCreationEditModel();
        if (aiCreationEditModel2 == null || (synGeneratedResult = aiCreationEditModel2.getSynGeneratedResult()) == null) {
            AICreationEditModel aiCreationEditModel3 = this.r.getAiCreationEditModel();
            if (aiCreationEditModel3 == null || (aiCreationQueueInfo2 = aiCreationEditModel3.getAiCreationQueueInfo()) == null || (asyncGeneratedResult = aiCreationQueueInfo2.getAsyncGeneratedResult()) == null) {
                EditPageSlideEffectMobModel editPageSlideEffectMobModel = this.r;
                if (editPageSlideEffectMobModel != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null && (savePath = aiCreationQueueInfo.getSavePath()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(savePath);
                    String str = T;
                    sb.append(str);
                    if (!FileUtils.LIZ(StringBuilderCache.release(sb))) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(savePath);
                        sb2.append(S);
                        listListOf = CollectionsKt__CollectionsJVMKt.listOf(new AigcMedia("image", StringBuilderCache.release(sb2), null, null, null, null, null));
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(savePath);
                        sb3.append(str);
                        listListOf = CollectionsKt__CollectionsJVMKt.listOf(new AigcMedia("image", StringBuilderCache.release(sb3), null, null, null, null, null));
                    }
                    if (listListOf != null) {
                        return listListOf;
                    }
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return asyncGeneratedResult;
        }
        return synGeneratedResult;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        PackEditorRuntime editor;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        NLEEffectEditorImplRuntime$runtimeApi$2$1 nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ;
        LiveData<C714730Ru0> liveDataLIZIZ;
        PackEditorRuntime editor2;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI2;
        NLEEffectEditorImplRuntime$runtimeApi$2$1 nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ2;
        LiveData<C714730Ru0> liveDataLIZIZ2;
        PackEditorRuntime editor3;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI3;
        NLEEffectEditorImplRuntime$runtimeApi$2$1 nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ3;
        String effectUUidInNle;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        super.onCreate();
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        if (UnifyAIGCEffectConfig.LJIILL(getCreationData())) {
            InterfaceC741680SwN interfaceC741680SwND0 = D0();
            if (interfaceC741680SwND0 == null || (data = interfaceC741680SwND0.getData()) == null || (editPageEffectData = data.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (effectUUidInNle = editPageSlideEffectMobModel.getEffectUUidInNle()) == null) {
                effectUUidInNle = "";
            }
            N0(effectUUidInNle);
        }
        InterfaceC741680SwN interfaceC741680SwND02 = D0();
        if (interfaceC741680SwND02 != null && (editor3 = interfaceC741680SwND02.getEditor()) != null && (iNLEEffectEditorRuntimeLJI3 = editor3.LJI()) != null && (nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ3 = iNLEEffectEditorRuntimeLJI3.LIZ()) != null) {
            nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ3.LIZLLL();
        }
        InterfaceC741680SwN interfaceC741680SwND03 = D0();
        if (interfaceC741680SwND03 != null && (editor2 = interfaceC741680SwND03.getEditor()) != null && (iNLEEffectEditorRuntimeLJI2 = editor2.LJI()) != null && (nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ2 = iNLEEffectEditorRuntimeLJI2.LIZ()) != null && (liveDataLIZIZ2 = nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ2.LIZIZ(41)) != null) {
            liveDataLIZIZ2.observe(this, new C0GZ7(new ALambdaS893S0100000_9(this, 864)));
        }
        InterfaceC741680SwN interfaceC741680SwND04 = D0();
        if (interfaceC741680SwND04 != null && (editor = interfaceC741680SwND04.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null && (nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ = iNLEEffectEditorRuntimeLJI.LIZ()) != null && (liveDataLIZIZ = nLEEffectEditorImplRuntime$runtimeApi$2$1LIZ.LIZIZ(69)) != null) {
            liveDataLIZIZ.observe(this, new C0GZ7(new ALambdaS893S0100000_9(this, 865)));
        }
        C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "aigc_unify", "aigc_unify: initMessageHandler done");
        Log.INSTANCE.d("xhgg", "UnifyAIGCEditEffectComponent onCreate");
    }

    @Override // X.C0GKU
    public final void clearEffectCache() {
        PackEditorRuntime editor;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        String str;
        String taskId;
        String effectId;
        Integer numValueOf;
        AICreationQueueInfo aiCreationQueueInfo;
        AICreationQueueInfo aiCreationQueueInfo2;
        String str2;
        String taskId2;
        AICreationQueueInfo aiCreationQueueInfo3;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        C1G59.LJII(c1776250wDM, "aigc_unify", "clearEffectCache");
        InterfaceC741680SwN interfaceC741680SwND0 = D0();
        if (interfaceC741680SwND0 != null && (editor = interfaceC741680SwND0.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null) {
            C712040Rpf c712040RpfLJ = iNLEEffectEditorRuntimeLJI.LJ(this.x);
            if ((c712040RpfLJ == null || (str = c712040RpfLJ.LJIIL) == null) && (str = this.w) == null) {
                return;
            }
            if (FileUtils.LIZ(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clearEffectCache path=");
                sb.append(str);
                C1G59.LJII(c1776250wDM, "aigc_unifyedit-effect-cache", StringBuilderCache.release(sb));
                UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                Integer numValueOf2 = null;
                if (UnifyAIGCEffectConfig.LJIILL(getCreationData()) && ((str2 = this.I) == null || str2.length() == 0)) {
                    this.I = StringsKt__StringsJVMKt.replaceFirst$default(str, "effect_cache", "effect_cache_copy", false, 4, (Object) null);
                    AICreationEditModel aiCreationEditModel = this.r.getAiCreationEditModel();
                    if (aiCreationEditModel != null && (aiCreationQueueInfo3 = aiCreationEditModel.getAiCreationQueueInfo()) != null) {
                        taskId2 = aiCreationQueueInfo3.getTaskId();
                    } else {
                        taskId2 = null;
                    }
                    if (!Boolean.valueOf(StringExtKt.isNotNullOrEmpty(taskId2)).booleanValue()) {
                        taskId2 = null;
                    }
                    this.f13282J = taskId2;
                    new File(str).renameTo(new File(this.I));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("copy path=");
                    sb2.append(this.I);
                    C1G59.LJII(c1776250wDM, "aigc_unifyedit-effect-cache", StringBuilderCache.release(sb2));
                }
                FileUtils.LJIIIZ(str);
                if (MobAigcFileDeleteExp.INSTANCE.getEnable()) {
                    String creationId = getCreationData().getEditContextModel().getCreationId();
                    if (creationId == null) {
                        creationId = C500380Jd3.LIZ();
                    }
                    AICreationEditModel aiCreationEditModel2 = this.r.getAiCreationEditModel();
                    if (aiCreationEditModel2 != null && (aiCreationQueueInfo2 = aiCreationEditModel2.getAiCreationQueueInfo()) != null) {
                        taskId = aiCreationQueueInfo2.getTaskId();
                    } else {
                        taskId = null;
                    }
                    Effect effect = this.r.getEffect();
                    if (effect != null) {
                        effectId = effect.getEffectId();
                    } else {
                        effectId = null;
                    }
                    AICreationEditModel aiCreationEditModel3 = this.r.getAiCreationEditModel();
                    if (aiCreationEditModel3 != null && (aiCreationQueueInfo = aiCreationEditModel3.getAiCreationQueueInfo()) != null) {
                        numValueOf = Integer.valueOf(aiCreationQueueInfo.getStatus());
                    } else {
                        numValueOf = null;
                    }
                    AICreationEditModel aiCreationEditModel4 = this.r.getAiCreationEditModel();
                    if (aiCreationEditModel4 != null) {
                        numValueOf2 = Integer.valueOf(aiCreationEditModel4.getAigcType());
                    }
                    InfiniAIStickerMobExtKt.LJI(numValueOf, str, numValueOf2, creationId, taskId, effectId, android.util.Log.getStackTraceString(new Throwable()));
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                NLEMediaUtil.LIZ(arrayList, NLEAllowListOperationType.NLE_ALLOWLISTOPERATION_TYPE_REMOVE);
            }
            if (EnableClearEffectCacheFix.INSTANCE.getEnable()) {
                this.w = "";
            }
        }
    }

    public final JSONObject u0() throws JSONException {
        String publishModePicPath;
        String effectId;
        int modelUserType;
        AIGCUGCLORAData ugcLoraData;
        String publishModelId = null;
        if (!CreationReviewerExtKt.LLJJIJIL(getCreationData()) && !CreationReviewerExtKt.LLJJJ(getCreationData())) {
            return null;
        }
        AICreationEditModel aiCreationEditModel = this.r.getAiCreationEditModel();
        if (aiCreationEditModel == null || (publishModePicPath = aiCreationEditModel.getPublishModePicPath()) == null) {
            publishModePicPath = "";
        }
        Effect effect = this.y;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (effectId != null) {
            String creationId = getCreationData().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            String strLIZ = C0GHL.LIZ(creationId, effectId);
            if (FileUtils.LIZ(publishModePicPath) && !Intrinsics.areEqual(C1898770zOy.LIZ(publishModePicPath, false).getParentFile(), C1898770zOy.LIZ(strLIZ, false))) {
                if (!C1898770zOy.LIZ(strLIZ, false).exists()) {
                    C1898770zOy.LIZ(strLIZ, false).mkdirs();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append("lora.png");
                String strRelease = StringBuilderCache.release(sb);
                boolean zLJFF = com.ss.android.ugc.tools.utils.FileUtils.LJFF(publishModePicPath, strRelease);
                Log log = Log.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("copy loraPath=");
                sb2.append(strRelease);
                sb2.append(" copyResult=");
                sb2.append(zLJFF);
                sb2.append(" originExist: ");
                sb2.append(FileUtils.LIZ(publishModePicPath));
                log.d("aigc_unify", StringBuilderCache.release(sb2));
                if (zLJFF) {
                    AICreationEditModel aiCreationEditModel2 = this.r.getAiCreationEditModel();
                    if (aiCreationEditModel2 != null) {
                        aiCreationEditModel2.setPublishModePicPath(strRelease);
                    }
                    publishModePicPath = strRelease;
                }
            }
        }
        Log log2 = Log.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("modelId is ");
        AICreationEditModel aiCreationEditModel3 = this.r.getAiCreationEditModel();
        if (aiCreationEditModel3 != null) {
            publishModelId = aiCreationEditModel3.getPublishModelId();
        }
        sb3.append(publishModelId);
        sb3.append(", picPath:");
        sb3.append(publishModePicPath);
        sb3.append(" exist: ");
        sb3.append(FileUtils.LIZ(publishModePicPath));
        log2.d("aigc_unify", StringBuilderCache.release(sb3));
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("original_pic_path", publishModePicPath);
        AICreationEditModel aiCreationEditModel4 = this.b.LIZ.getAiCreationEditModel();
        if (aiCreationEditModel4 != null && (ugcLoraData = aiCreationEditModel4.getUgcLoraData()) != null) {
            modelUserType = ugcLoraData.getModelUserType();
        } else {
            modelUserType = -1;
        }
        jSONObject2.put("gender", modelUserType);
        jSONObject.put("ai_lora_client_effect", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        return jSONObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c8, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5, r8) != false) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    @Override // X.C0GKU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zd1() {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent.zd1():void");
    }

    public static String z0(List list) {
        String type;
        AigcMedia aigcMedia = (AigcMedia) CollectionsKt___CollectionsKt.firstOrNull(list);
        if (aigcMedia == null || (type = aigcMedia.getType()) == null) {
            return "image";
        }
        return type;
    }

    @Override // X.C0GKU
    public final void GQ0(List<AigcMedia> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.v = System.currentTimeMillis();
        F0().LIZ(t0(result));
    }

    public final void N0(String str) {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InterfaceC741680SwN interfaceC741680SwND0 = D0();
        if (interfaceC741680SwND0 != null && (data = interfaceC741680SwND0.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            editPageSlideEffectMobModel.setEffectUUidInNle(str);
        }
        this.x = str;
    }

    @Override // X.C0GKU
    public final void c8(Function0<Unit> function0) {
        boolean z;
        C0GNE c0gne;
        PackEditorRuntime editor;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        String str = this.x;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            InterfaceC741680SwN interfaceC741680SwND0 = D0();
            if (interfaceC741680SwND0 != null && (editor = interfaceC741680SwND0.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null) {
                iNLEEffectEditorRuntimeLJI.LJIILLIIL(new String[]{this.x});
            }
            N0("");
            InterfaceC741680SwN interfaceC741680SwND02 = D0();
            if (interfaceC741680SwND02 != null && (c0gne = (C0GNE) this.g.getValue(this, R[3])) != null) {
                c0gne.UR(interfaceC741680SwND02, "remove effect");
            }
            function0.invoke();
            C1G59.LJII(C1776250wDM.LIZIZ, "aigc_unify", "remove effect success");
            return;
        }
        C1G59.LJII(C1776250wDM.LIZIZ, "aigc_unify", "not remove effect because effectUUId is empty");
        function0.invoke();
    }

    public final C417970GKi t0(List<AigcMedia> list) throws JSONException {
        C417950GKg c417950GKg;
        boolean z;
        C417950GKg c417950GKg2;
        String effectExtra;
        AICreationEditModel aiCreationEditModel;
        AICreationEditModel aiCreationEditModel2;
        EffectMsgData effectMsgData;
        EffectMsgData effectMsgData2;
        AICreationEditModel aiCreationEditModel3 = this.r.getAiCreationEditModel();
        boolean z2 = true;
        if ((aiCreationEditModel3 != null && (effectMsgData2 = aiCreationEditModel3.getEffectMsgData()) != null && effectMsgData2.getNeedMediaExtra()) || ((c417950GKg = F0().LJIIIZ) != null && c417950GKg.LJFF)) {
            z = true;
        } else {
            z = false;
        }
        AICreationEditModel aiCreationEditModel4 = this.r.getAiCreationEditModel();
        if ((aiCreationEditModel4 == null || (effectMsgData = aiCreationEditModel4.getEffectMsgData()) == null || !effectMsgData.getNeedOutPut()) && ((c417950GKg2 = F0().LJIIIZ) == null || !c417950GKg2.LJ)) {
            z2 = false;
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needMediaExtra=");
        sb.append(z);
        sb.append(" needOutput=");
        sb.append(z2);
        log.d("aigc_unify", StringBuilderCache.release(sb));
        String aipOutput = null;
        if (!z) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (AigcMedia aigcMedia : list) {
                aigcMedia.setExtra(null);
                arrayList.add(aigcMedia);
            }
            list = arrayList;
        }
        JSONObject jSONObjectU0 = u0();
        if (AigcEnableEffectInheritance.LIZ() && (aiCreationEditModel2 = this.r.getAiCreationEditModel()) != null) {
            effectExtra = aiCreationEditModel2.getEffectExtra();
        } else {
            effectExtra = null;
        }
        if (z2 && (aiCreationEditModel = this.r.getAiCreationEditModel()) != null) {
            aipOutput = aiCreationEditModel.getAipOutput();
        }
        return new C417970GKi(effectExtra, aipOutput, jSONObjectU0, list);
    }

    public final String s0(AIGCEffectContext aIGCEffectContext, Effect effect) throws JSONException {
        JSONObject jSONObject;
        String effectExtra;
        boolean z;
        boolean z2;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(Scene.SCENE_SERVICE, aIGCEffectContext.getValue());
        jSONObject2.put("has_server_result", I0());
        String strLJJIIZ = C418540GMn.LJJIIZ(effect);
        boolean z3 = false;
        String effectExtra2 = null;
        if (strLJJIIZ != null) {
            if (strLJJIIZ.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!(!z2)) {
                strLJJIIZ = null;
            }
            if (strLJJIIZ != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = StringsKt__StringsKt.split$default((CharSequence) strLJJIIZ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject2.put("aicreation_tags", jSONArray);
            }
        }
        List<String> customizedKeywords = this.r.getCustomizedKeywords();
        if (customizedKeywords != null) {
            if (customizedKeywords.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!(!z)) {
                customizedKeywords = null;
            }
            if (customizedKeywords != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<T> it2 = customizedKeywords.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next());
                }
                jSONObject2.put("aicreation_tags", jSONArray2);
            }
        }
        Intrinsics.checkNotNullParameter(effect, "<this>");
        try {
            String extra = effect.getExtra();
            if (extra == null || extra.length() == 0) {
                z3 = true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aic.aic2", "gugtag1j", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!z3) {
            jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(effect.getExtra()), "ugc_prompt");
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            jSONObject2.put("ugc_tags", jSONObject);
        }
        if (AigcEnableEffectInheritance.LIZ()) {
            AICreationEditModel aiCreationEditModel = this.r.getAiCreationEditModel();
            if (aiCreationEditModel != null) {
                effectExtra = aiCreationEditModel.getEffectExtra();
            } else {
                effectExtra = null;
            }
            if (!TextUtils.isEmpty(effectExtra)) {
                AICreationEditModel aiCreationEditModel2 = this.r.getAiCreationEditModel();
                if (aiCreationEditModel2 != null) {
                    effectExtra2 = aiCreationEditModel2.getEffectExtra();
                }
                jSONObject2.put("effect_extra", effectExtra2);
            }
        }
        jSONObject2.put("aigc_type", C418540GMn.LJIIJ(effect));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent$submitAIServerProcessTask$callback$1] */
    public final void O0(final List list, JSONObject jSONObject) {
        List listA0;
        Effect effect;
        C0GIS submitTaskManager;
        AigcInfoModel aigcInfoModel;
        String strLJIIJ;
        String str;
        JSONObject jSONObject2;
        AigcRequestMeta aigcRequestMetaLIZ;
        AigcInfoModel aigcInfoModel2;
        AIGCMobParams aigcMobParams;
        String strLIZLLL;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        JSONObject jSONObject3 = jSONObject;
        boolean zLJIJI = true;
        if (list != null && !list.isEmpty()) {
            listA0 = list;
        } else {
            listA0 = A0();
        }
        this.M = jSONObject3;
        this.N = listA0;
        ?? r1 = new C0GJK() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent$submitAIServerProcessTask$callback$1
            @Override // X.C0GF6
            public final void LIZ() {
            }

            @Override // X.C0GF6
            public final void LJFF() {
            }

            @Override // X.C0GJK
            public final void LIZIZ(AiProfileTaskResponse aiProfileTaskResponse) {
                String effectId;
                String statusMsgImpl;
                Effect effect2;
                UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                EditPageSlideEffectMobModel editPageSlideEffectMobModel = this.LIZ.r;
                Integer numValueOf = null;
                if (editPageSlideEffectMobModel != null && (effect2 = editPageSlideEffectMobModel.getEffect()) != null) {
                    effectId = effect2.getEffectId();
                } else {
                    effectId = null;
                }
                if (UnifyAIGCEffectConfig.LJIJJLI(effectId)) {
                    Lazy lazy = RetryManager.LIZ;
                    C416920GGh c416920GGhLIZIZ = AIProcessResultForRetryHandler.LIZIZ(aiProfileTaskResponse);
                    C694510R5y<C0GKX> c694510R5y = this.LIZ.j;
                    if (aiProfileTaskResponse != null) {
                        statusMsgImpl = aiProfileTaskResponse.getStatusMsgImpl();
                        numValueOf = Integer.valueOf(aiProfileTaskResponse.getStatusCodeImpl());
                    } else {
                        statusMsgImpl = null;
                    }
                    c694510R5y.LJFF(new C0GKT(statusMsgImpl, numValueOf, AIGCErrorType.ServerError, c416920GGhLIZIZ));
                }
            }

            @Override // X.C0GF6
            public final void LIZJ(AigcProcessRequest aigcProcessRequest) {
                Effect effect2;
                IAICreationQueueService iAICreationQueueServiceAiCreationQueueService2;
                C0GIS submitTaskManager2;
                AigcInfoModel aigcInfoModel3;
                CustomParams customParamsImpl;
                SceneParam sceneImpl;
                if (AIGCRetryConfig.LIZ()) {
                    Lazy lazy = RetryManager.LIZ;
                    if (aigcProcessRequest != null && (sceneImpl = aigcProcessRequest.getSceneImpl()) != null) {
                        customParamsImpl = sceneImpl.getCustomParamsImpl();
                    } else {
                        customParamsImpl = null;
                    }
                    AIProcessResultForRetryHandler.LIZ(customParamsImpl, this.LIZ.r);
                }
                if (EnableAIVideoNoticeButtonOpt.LIZIZ && (effect2 = this.LIZ.r.getEffect()) != null && C418540GMn.LJJIJL(effect2)) {
                    UnifyAIGCEditEffectComponent unifyAIGCEditEffectComponent = this.LIZ;
                    unifyAIGCEditEffectComponent.getClass();
                    IExternalService orNull = IExternalService.Companion.getOrNull();
                    if (orNull != null && (iAICreationQueueServiceAiCreationQueueService2 = orNull.aiCreationQueueService()) != null && (submitTaskManager2 = iAICreationQueueServiceAiCreationQueueService2.getSubmitTaskManager()) != null) {
                        submitTaskManager2.LJFF(aigcProcessRequest);
                        if (((Number) EnableAIVideoNoticeButtonOpt.LIZ.getValue()).intValue() == 1) {
                            submitTaskManager2.LIZ(unifyAIGCEditEffectComponent);
                            InterfaceC417940GKf interfaceC417940GKf = (InterfaceC417940GKf) unifyAIGCEditEffectComponent.f13284m.getValue(unifyAIGCEditEffectComponent, UnifyAIGCEditEffectComponent.R[4]);
                            if (interfaceC417940GKf != null) {
                                interfaceC417940GKf.RC0(submitTaskManager2.LIZLLL(), UnifyAIGCLoadingSceneDisplay.PROP, true);
                            }
                        }
                        InfiniEditEffectData infiniEditEffectDataE0 = unifyAIGCEditEffectComponent.E0();
                        if (infiniEditEffectDataE0 != null && (aigcInfoModel3 = infiniEditEffectDataE0.getAigcInfoModel()) != null) {
                            aigcInfoModel3.setAigcNetWorkInfo(new AigcNetWorkInfo(new AigcProcessInfo(aigcProcessRequest, submitTaskManager2.LIZLLL(), null)));
                        }
                    }
                }
            }

            @Override // X.C0GF6
            public final void LJ(AigcProcessResponse aigcProcessResponse) {
                AigcAsyncProcessResponseJson aigcAsyncProcessResponseJson;
                AigcProcessResponseJson aigcProcessResponseJson;
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onServerApiResult sync=");
                sb.append(this.LIZ.z);
                sb.append(" error=");
                String effectId = null;
                sb.append((Object) null);
                log.d("aigc_unify", StringBuilderCache.release(sb));
                if (this.LIZ.z) {
                    if (aigcProcessResponse != null && aigcProcessResponse.getRespJsonImpl() != null) {
                        aigcProcessResponseJson = (AigcProcessResponseJson) GsonProtectorUtils.fromJson((Gson) this.LIZ.o.getValue(), aigcProcessResponse.getRespJsonImpl(), AigcProcessResponseJson.class);
                    } else {
                        aigcProcessResponseJson = null;
                    }
                    C694510R5y<Pair<Boolean, String>> c694510R5y = this.LIZ.k;
                    Boolean bool = Boolean.TRUE;
                    if (aigcProcessResponseJson != null) {
                        effectId = aigcProcessResponseJson.getEffectId();
                    }
                    c694510R5y.LJI(new Pair<>(bool, effectId));
                    return;
                }
                if (aigcProcessResponse != null && aigcProcessResponse.getRespJsonImpl() != null) {
                    aigcAsyncProcessResponseJson = (AigcAsyncProcessResponseJson) GsonProtectorUtils.fromJson((Gson) this.LIZ.o.getValue(), aigcProcessResponse.getRespJsonImpl(), AigcAsyncProcessResponseJson.class);
                } else {
                    aigcAsyncProcessResponseJson = null;
                }
                C694510R5y<Pair<Boolean, String>> c694510R5y2 = this.LIZ.k;
                Boolean bool2 = Boolean.FALSE;
                if (aigcAsyncProcessResponseJson != null) {
                    effectId = aigcAsyncProcessResponseJson.getEffectId();
                }
                c694510R5y2.LJI(new Pair<>(bool2, effectId));
            }

            /* JADX WARN: Removed duplicated region for block: B:101:0x01fa  */
            /* JADX WARN: Removed duplicated region for block: B:122:0x0258  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
            @Override // X.C0GF6
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(int r9, com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse r10, java.lang.Exception r11) {
                /*
                    Method dump skipped, instructions count: 647
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent$submitAIServerProcessTask$callback$1.LIZLLL(int, com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse, java.lang.Exception):void");
            }
        };
        String strLIZLLL2 = null;
        if (!CreationReviewerExtKt.x(getCreationData())) {
            if (!CreationReviewerExtKt.LLJJIJIL(getCreationData()) && !CreationReviewerExtKt.LLJJJ(getCreationData())) {
                InfiniEditEffectData infiniEditEffectDataE0 = E0();
                if (infiniEditEffectDataE0 != null) {
                    C418540GMn.LJJJJZI(infiniEditEffectDataE0, new ALambdaS893S0100000_9(listA0, 868));
                }
                if (((Number) EnableAIVideoNoticeButtonOpt.LIZ.getValue()).intValue() == 2 && (effect = this.y) != null && C418540GMn.LJJIJL(effect)) {
                    IExternalService orNull = IExternalService.Companion.getOrNull();
                    if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
                        submitTaskManager = iAICreationQueueServiceAiCreationQueueService.getSubmitTaskManager();
                        if (submitTaskManager != null) {
                            submitTaskManager.LIZ(this);
                        }
                    } else {
                        submitTaskManager = null;
                    }
                    InterfaceC417940GKf interfaceC417940GKf = (InterfaceC417940GKf) this.f13284m.getValue(this, R[4]);
                    if (interfaceC417940GKf != null) {
                        if (submitTaskManager != null) {
                            strLIZLLL = submitTaskManager.LIZLLL();
                        } else {
                            strLIZLLL = null;
                        }
                        interfaceC417940GKf.RC0(strLIZLLL, UnifyAIGCLoadingSceneDisplay.PROP, true);
                    }
                    InfiniEditEffectData infiniEditEffectDataE02 = E0();
                    if (infiniEditEffectDataE02 != null && (aigcInfoModel = infiniEditEffectDataE02.getAigcInfoModel()) != null) {
                        Effect effect2 = this.r.getEffect();
                        if (effect2 == null || (strLJIIJ = C418540GMn.LJIIJ(effect2)) == null) {
                            strLJIIJ = "";
                        }
                        Effect effect3 = this.r.getEffect();
                        if (effect3 != null) {
                            zLJIJI = C418540GMn.LJIJI(effect3);
                        }
                        if (CreationReviewerExtKt.LLILZ(((AIGCEffectServiceTaskBizImpl) this.G.getValue()).LIZIZ())) {
                            str = "aweme_im";
                        } else {
                            str = null;
                        }
                        SceneParam sceneParamLIZIZ = C417130GHc.LIZIZ(strLJIIJ, null, ((AIGCEffectServiceTaskBizImpl) this.G.getValue()).LIZ(), str, zLJIJI);
                        Boolean boolValueOf = Boolean.valueOf(((AIGCEffectServiceTaskBizImpl) this.G.getValue()).LIZLLL(this.z));
                        Lazy lazy = AIGCTaskProcessor.LIZ;
                        C416620GFd c416620GFdLIZ = C0GH5.LIZ(this.r);
                        if (jSONObject3 == null) {
                            jSONObject2 = new JSONObject();
                        } else {
                            jSONObject2 = jSONObject3;
                        }
                        String strLIZ = AIGCTaskProcessor.LIZ(c416620GFdLIZ, jSONObject2, Boolean.valueOf(CreationReviewerExtKt.LLJ(getCreationData())));
                        InfiniEditEffectData infiniEditEffectDataE03 = E0();
                        if (infiniEditEffectDataE03 != null && (aigcInfoModel2 = infiniEditEffectDataE03.getAigcInfoModel()) != null && (aigcMobParams = aigcInfoModel2.getAigcMobParams()) != null) {
                            aigcRequestMetaLIZ = C418610GMu.LIZ(aigcMobParams);
                        } else {
                            aigcRequestMetaLIZ = null;
                        }
                        AigcProcessRequest aigcProcessRequest = new AigcProcessRequest(sceneParamLIZIZ, boolValueOf, strLIZ, null, aigcRequestMetaLIZ);
                        if (submitTaskManager != null) {
                            strLIZLLL2 = submitTaskManager.LIZLLL();
                        }
                        aigcInfoModel.setAigcNetWorkInfo(new AigcNetWorkInfo(new AigcProcessInfo(aigcProcessRequest, strLIZLLL2, AIGCTaskProcessor.LIZIZ(listA0))));
                    }
                }
                AIGCEffectServiceTaskBizImpl aIGCEffectServiceTaskBizImpl = (AIGCEffectServiceTaskBizImpl) this.G.getValue();
                Effect effect4 = this.r.getEffect();
                boolean z = this.z;
                if (jSONObject3 == null) {
                    jSONObject3 = new JSONObject();
                }
                aIGCEffectServiceTaskBizImpl.LJ(effect4, z, jSONObject3, listA0, r1);
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UnifyAIGCEditEffectComponent$submitAIServerProcessTask$2(this, r1, null), 2, null);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UnifyAIGCEditEffectComponent$submitAIServerProcessTask$1(this, listA0, r1, null), 2, null);
    }

    public UnifyAIGCEditEffectComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer, C418320GLr initData) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.a = diContainer;
        this.b = initData;
        this.c = this;
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC756950Tfu.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0GNE.class);
        this.h = new C694510R5y<>();
        this.i = new C694510R5y<>();
        this.j = new C694510R5y<>();
        this.k = new C694510R5y<>();
        this.l = new C694510R5y<>();
        this.f13284m = C680170QfM.LIZIZ(diContainer, InterfaceC417940GKf.class);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 379));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(759));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 383));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 381));
        this.r = initData.LIZ;
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 380));
        this.f13285t = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 385));
        this.u = -1L;
        this.v = -1L;
        this.x = "";
        this.z = true;
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 387));
        this.B = C680170QfM.LIZIZ(diContainer, C0GKW.class);
        this.C = C680170QfM.LIZIZ(diContainer, InterfaceC418070GKs.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC417850GJw.class);
        this.E = true;
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 386));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 384));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 388));
        this.I = "";
        this.K = new Function4<Boolean, Boolean, Boolean, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent$onAIGCStartCallback$1
            {
                super(4);
            }

            /* JADX WARN: Removed duplicated region for block: B:100:0x027a  */
            /* JADX WARN: Removed duplicated region for block: B:106:0x02a2  */
            /* JADX WARN: Removed duplicated region for block: B:171:0x0425  */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // kotlin.jvm.functions.Function4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean r28, java.lang.Boolean r29, java.lang.Boolean r30, java.lang.Boolean r31) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1507
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent$onAIGCStartCallback$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        this.L = new ALambdaS893S0100000_9(this, 867);
        this.f13283O = new Function2<List<? extends AigcMedia>, String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent$onAIGCPostProcessResultCallback$1
            {
                super(2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable] */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends AigcMedia> list, String str) {
                List listEmptyList;
                List listFilterNotNull;
                List listFilterNotNull2;
                List listFilterNotNull3;
                List listFilterNotNull4;
                String str2;
                ArrayList arrayList;
                String effectId;
                AICreationQueueInfo aiCreationQueueInfo;
                String strLJIIJ;
                AICreationEditModel aiCreationEditModel;
                String str3;
                List<? extends AigcMedia> medias = list;
                String str4 = str;
                Intrinsics.checkNotNullParameter(medias, "medias");
                if (this.this$0.F0().LJII) {
                    String taskId = null;
                    if (!AigcRefactorMultiModeEnable.LIZ()) {
                        if (AigcEnableEffectInheritance.LIZ() && StringExtKt.isNotNullOrEmpty(str4)) {
                            str3 = str4;
                        } else {
                            str3 = null;
                        }
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(medias, 10));
                        Iterator it = medias.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((AigcMedia) it.next()).getPath());
                        }
                        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                        if (true ^ mutableList.isEmpty()) {
                            UnifyAIGCEditEffectComponent unifyAIGCEditEffectComponent = this.this$0;
                            Log log = Log.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("rawMedias ");
                            sb.append(mutableList);
                            log.d("aigc_unify", StringBuilderCache.release(sb));
                            AICreationEditModel aiCreationEditModel2 = unifyAIGCEditEffectComponent.r.getAiCreationEditModel();
                            if (aiCreationEditModel2 != null) {
                                aiCreationEditModel2.setRawMediaList(mutableList);
                            }
                            unifyAIGCEditEffectComponent.l.LJI(new UnifyAIGCEditEffectComponent.AIGCPostProcessResult(null, mutableList, null, null, null, str3));
                        }
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj : medias) {
                            String usage = ((AigcMedia) obj).getUsage();
                            if (!StringExtKt.isNotNullOrEmpty(usage) || usage == null) {
                                usage = AIGCPostResultUsage.SAVE_LOCAL.getValue();
                            }
                            Object arrayList3 = linkedHashMap.get(usage);
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                                linkedHashMap.put(usage, arrayList3);
                            }
                            ((List) arrayList3).add(obj);
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object key = entry.getKey();
                            List<AigcMedia> list2 = (List) entry.getValue();
                            if (Intrinsics.areEqual(((AigcMedia) CollectionsKt___CollectionsKt.first(list2)).getUsage(), AIGCPostResultUsage.CLIENT_RENDER.getValue())) {
                                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                for (AigcMedia aigcMedia : list2) {
                                    arrayList.add(new AigcMedia(aigcMedia.getType(), aigcMedia.getPath(), null, aigcMedia.getUsage(), null, null, null));
                                }
                            } else {
                                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    arrayList.add(((AigcMedia) it2.next()).getPath());
                                }
                            }
                            linkedHashMap2.put(key, arrayList);
                        }
                        List list3 = (List) linkedHashMap2.get(AIGCPostResultUsage.CLIENT_RENDER.getValue());
                        if (list3 != null) {
                            listEmptyList = new ArrayList();
                            for (Object obj2 : list3) {
                                if (obj2 instanceof AigcMedia) {
                                    listEmptyList.add(obj2);
                                }
                            }
                        } else {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        List<Serializable> list4 = (List) linkedHashMap2.get(AIGCPostResultUsage.SAVE_LOCAL.getValue());
                        if (list4 != null) {
                            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                            for (Serializable serializable : list4) {
                                if (!(serializable instanceof String)) {
                                    serializable = null;
                                }
                                arrayList4.add(serializable);
                            }
                            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList4);
                        } else {
                            listFilterNotNull = null;
                        }
                        List<Serializable> list5 = (List) linkedHashMap2.get(AIGCPostResultUsage.FIRST_FRAME.getValue());
                        if (list5 != null) {
                            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                            for (Serializable serializable2 : list5) {
                                if (!(serializable2 instanceof String)) {
                                    serializable2 = null;
                                }
                                arrayList5.add(serializable2);
                            }
                            listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(arrayList5);
                        } else {
                            listFilterNotNull2 = null;
                        }
                        List<Serializable> list6 = (List) linkedHashMap2.get(AIGCPostResultUsage.COVER.getValue());
                        if (list6 != null) {
                            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
                            for (Serializable serializable3 : list6) {
                                if (!(serializable3 instanceof String)) {
                                    serializable3 = null;
                                }
                                arrayList6.add(serializable3);
                            }
                            listFilterNotNull3 = CollectionsKt___CollectionsKt.filterNotNull(arrayList6);
                        } else {
                            listFilterNotNull3 = null;
                        }
                        List<Serializable> list7 = (List) linkedHashMap2.get(AIGCPostResultUsage.ICON_COVER.getValue());
                        if (list7 != null) {
                            ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list7, 10));
                            for (Serializable serializable4 : list7) {
                                if (!(serializable4 instanceof String)) {
                                    serializable4 = null;
                                }
                                arrayList7.add(serializable4);
                            }
                            listFilterNotNull4 = CollectionsKt___CollectionsKt.filterNotNull(arrayList7);
                        } else {
                            listFilterNotNull4 = null;
                        }
                        if (AigcEnableEffectInheritance.LIZ() && StringExtKt.isNotNullOrEmpty(str4)) {
                            str2 = str4;
                        } else {
                            str2 = null;
                        }
                        List<AigcMedia> listB0 = this.this$0.B0();
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj3 : listB0) {
                            if (Intrinsics.areEqual(((AigcMedia) obj3).getType(), UGCMonitor.TYPE_VIDEO)) {
                                arrayList8.add(obj3);
                            }
                        }
                        if (arrayList8.size() > 0) {
                            ArrayList arrayList9 = new ArrayList();
                            for (Object obj4 : listEmptyList) {
                                if (Intrinsics.areEqual(((AigcMedia) obj4).getType(), UGCMonitor.TYPE_VIDEO)) {
                                    arrayList9.add(obj4);
                                }
                            }
                            int i = 0;
                            if (arrayList9.size() == arrayList8.size()) {
                                Iterator it3 = arrayList9.iterator();
                                while (it3.hasNext()) {
                                    Object next = it3.next();
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    AigcMedia aigcMedia2 = (AigcMedia) next;
                                    aigcMedia2.setCoverPath(((AigcMedia) arrayList8.get(i)).getCoverPath());
                                    Log log2 = Log.INSTANCE;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("post video cover: ");
                                    sb2.append(aigcMedia2.getCoverPath());
                                    log2.d("aigc", StringBuilderCache.release(sb2));
                                    i = i2;
                                }
                            }
                        }
                        this.this$0.l.LJI(new UnifyAIGCEditEffectComponent.AIGCPostProcessResult(listEmptyList, listFilterNotNull, listFilterNotNull2, listFilterNotNull3, listFilterNotNull4, str2));
                    }
                    if (AigcEnableEffectInheritance.LIZ() && StringExtKt.isNotNullOrEmpty(str4) && (aiCreationEditModel = this.this$0.r.getAiCreationEditModel()) != null) {
                        aiCreationEditModel.setEffectExtra(str4);
                    }
                    int size = medias.size();
                    Effect effect = this.this$0.y;
                    String str5 = "";
                    if (effect == null || (effectId = effect.getEffectId()) == null) {
                        effectId = "";
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.this$0.v;
                    String strZ0 = UnifyAIGCEditEffectComponent.z0(medias);
                    Effect effect2 = this.this$0.y;
                    if (effect2 != null && (strLJIIJ = C418540GMn.LJIIJ(effect2)) != null) {
                        str5 = strLJIIJ;
                    }
                    AICreationEditModel aiCreationEditModel3 = this.this$0.r.getAiCreationEditModel();
                    if (aiCreationEditModel3 != null && (aiCreationQueueInfo = aiCreationEditModel3.getAiCreationQueueInfo()) != null) {
                        taskId = aiCreationQueueInfo.getTaskId();
                    }
                    AIGCTaskMobKt.LIZJ(size, effectId, jCurrentTimeMillis, strZ0, str5, taskId);
                }
                return Unit.INSTANCE;
            }
        };
        this.P = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.DISABLE, AreaPriority.DEFAULT);
    }

    @Override // X.C0GKU
    public final void v51(Effect effect, boolean z, boolean z2) throws JSONException {
        String effect_id;
        long jLongValue;
        InfiniEditEffectData editPageEffectData;
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.y = effect;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyEffect effect=");
        sb.append(effect.getEffect_id());
        sb.append(" bizEffect:");
        Effect effect2 = this.r.getEffect();
        if (effect2 != null) {
            effect_id = effect2.getEffect_id();
        } else {
            effect_id = null;
        }
        sb.append(effect_id);
        log.d("aigc_unify", StringBuilderCache.release(sb));
        this.z = z2;
        this.D = C699860RQn.LJIILJJIL(effect.getSdk_extra(), "is_full_screen");
        System.currentTimeMillis();
        int iLJ = C699860RQn.LJ(10, effect.getSdk_extra(), "AIGCVideoDuration");
        long j = iLJ * 1000;
        D0().getEditor().LJIIJ().LJJLIIIIJ().LJIIJJI(1.0f, 0L, j, 0L, j, "UnifyAIGCEditApplyEffect");
        getCreationData().getPublishModel().setCoverTsp(iLJ);
        InfiniPackData data = D0().getData();
        if (data != null && (editPageEffectData = data.getEditPageEffectData()) != null) {
            editPageEffectData.setCoverTimestamp(Float.valueOf(C699860RQn.LIZ(-1.0f, effect.getExtra())));
        }
        VEEffectFilterParam vEEffectFilterParam = new VEEffectFilterParam();
        vEEffectFilterParam.effectPath = effect.getUnzipPath();
        vEEffectFilterParam.useLongId = true;
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(effect.getEffectId());
        long jLongValue2 = 0;
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        vEEffectFilterParam.longStickerId = jLongValue;
        Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(effect.getEffectId());
        if (longOrNull2 != null) {
            jLongValue2 = longOrNull2.longValue();
        }
        vEEffectFilterParam.longRequestId = jLongValue2;
        String extra = effect.getExtra();
        if (extra == null) {
            extra = "";
        }
        vEEffectFilterParam.stickerTag = extra;
        vEEffectFilterParam.needReload = false;
        dq0(vEEffectFilterParam, z, effect.getEffectId(), effect.getResourceId(), C699860RQn.LJIILIIL(effect, "needDraftCacheDir"), this.D);
        this.r.setEffectUUidInNle(this.x);
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("aigc_unify: applyEffect isSync=");
        sb2.append(z2);
        sb2.append(" needFullScreen=");
        sb2.append(this.D);
        C1G59.LJIILJJIL(aIGCSyncEffect, "aigc_unify", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0215  */
    @Override // X.C0GKU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int dq0(com.ss.android.vesdk.filterparam.VEEffectFilterParam r15, boolean r16, java.lang.String r17, java.lang.String r18, boolean r19, boolean r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent.dq0(com.ss.android.vesdk.filterparam.VEEffectFilterParam, boolean, java.lang.String, java.lang.String, boolean, boolean):int");
    }
}
