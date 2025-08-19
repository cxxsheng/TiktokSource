package com.ss.android.ugc.aweme.tools.infini.effect.ai.logic;

import X.AbstractC2274071Dsw;
import X.C0GF6;
import X.C0GFA;
import X.C0GGY;
import X.C0GHL;
import X.C0GJH;
import X.C0GJW;
import X.C0GL7;
import X.C0GOD;
import X.C0GPW;
import X.C0R65;
import X.C1748690vUu;
import X.C1G59;
import X.C2268221DjV;
import X.C416630GFe;
import X.C416640GFf;
import X.C416880GGd;
import X.C416920GGh;
import X.C417370GIa;
import X.C417380GIb;
import X.C417790GJq;
import X.C417830GJu;
import X.C417880GJz;
import X.C417920GKd;
import X.C418330GLs;
import X.C418540GMn;
import X.C418690GNc;
import X.C418700GNd;
import X.C418820GNp;
import X.C422500Gaj;
import X.C429830GmY;
import X.C500380Jd3;
import X.C680150QfK;
import X.C680160QfL;
import X.C694510R5y;
import X.InterfaceC2273981Dsn;
import X.InterfaceC417840GJv;
import X.InterfaceC417940GKf;
import X.InterfaceC418710GNe;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSceneMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSourceMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcTypeMobEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.port.in.common.model.AigcQueryResponseJson;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionAIIntentExtra;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS283S0300000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class AIGCEffectLoadingBusinessImpl implements InterfaceC418710GNe, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] x;
    public static final List<Integer> y;
    public final ObjectContainer a;
    public final EditPageSlideEffectMobModel b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680160QfL j;
    public InterfaceC417940GKf k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f13292m;
    public volatile String n;
    public final C418820GNp o;
    public final C417370GIa p;
    public final C417880GJz q;
    public final C418700GNd r;
    public final C417380GIb s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13293t;
    public final Lazy u;
    public final Lazy v;
    public final boolean w;

    @Override // X.InterfaceC418710GNe
    public final void LIZ(AICreationTaskInfo aICreationTaskInfo, AigcProcessResponse aigcProcessResponse) {
    }

    @Override // X.InterfaceC418710GNe
    public final void LJIIJJI(AigcProcessResponse aigcProcessResponse) {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC418710GNe
    public final C0GPW LJFF() {
        return (C0GPW) this.u.getValue();
    }

    @Override // X.InterfaceC418710GNe
    public final C418690GNc LJIIIIZZ() {
        return (C418690GNc) this.f13293t.getValue();
    }

    public final Activity LJIILLIIL() {
        return (Activity) this.f.getValue(this, x[3]);
    }

    public final CreationData LJIIZILJ() {
        return (CreationData) this.c.getValue(this, x[0]);
    }

    public final C0GOD LJIJ() {
        return (C0GOD) this.e.getValue(this, x[2]);
    }

    public final String LJIJI() {
        String str = this.n;
        if (str == null) {
            InterfaceC417940GKf interfaceC417940GKf = this.k;
            if (interfaceC417940GKf != null) {
                return interfaceC417940GKf.getTaskId();
            }
            return null;
        }
        return str;
    }

    public final InterfaceC417840GJv LJIJJ() {
        return (InterfaceC417840GJv) this.i.getValue(this, x[6]);
    }

    public final boolean LJIL() {
        return ((Boolean) this.v.getValue()).booleanValue();
    }

    public final boolean LJIJJLI() {
        boolean zLJIIL = UnifyAIGCEffectConfig.LIZ.LJIIL(this.b);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isAIProcessAsync] isAsync: ");
        sb.append(zLJIIL);
        LJJ(StringBuilderCache.release(sb));
        return zLJIIL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILIIL() {
        LIZJ(LJIJI(), true);
        AIGCLoadingEnum aIGCLoadingEnum = AIGCLoadingEnum.AIGC_PROGRESS;
        CreationData creationDataLJIIZILJ = LJIIZILJ();
        LJJI(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, aIGCLoadingEnum, C0GL7.LIZ(LJIILLIIL(), creationDataLJIIZILJ), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (0 == true ? 1 : 0), (AigcClickType) (0 == true ? 1 : 0), (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (C416920GGh) (0 == true ? 1 : 0), 2041));
        InterfaceC417840GJv interfaceC417840GJvLJIJJ = LJIJJ();
        if (interfaceC417840GJvLJIJJ != null) {
            interfaceC417840GJvLJIJJ.Fc(null);
        }
    }

    public final void LJIILL() {
        boolean z;
        Unit unit;
        AbstractC2274071Dsw abstractC2274071DswLLZLL;
        Intent intent = new Intent();
        intent.putExtra("edit_to_record_time", System.currentTimeMillis());
        ComponentCallbacks2 componentCallbacks2LJIILLIIL = LJIILLIIL();
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJIIIZ() && (componentCallbacks2LJIILLIIL instanceof C0R65) && ((C0R65) componentCallbacks2LJIILLIIL).LJJJJZI()) {
            z = true;
        } else {
            z = false;
        }
        SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
        if (singleCreativeCallScope.getEnable()) {
            CallResult callResult = singleCreativeCallScope.getCallResult();
            InterfaceC2273981Dsn interfaceC2273981DsnLIZ = C429830GmY.LIZ(LJIILLIIL());
            if (interfaceC2273981DsnLIZ != null && (abstractC2274071DswLLZLL = interfaceC2273981DsnLIZ.LLZLL()) != null) {
                abstractC2274071DswLLZLL.LLLFF(-1, intent);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            callResult.setValue(unit);
        }
        if (!singleCreativeCallScope.getEnable()) {
            CallResult callResult2 = singleCreativeCallScope.getCallResult();
            LJIILLIIL().setResult(-1, intent);
            callResult2.setValue(Unit.INSTANCE);
        }
        if (singleCreativeCallScope.getCallResult().getValue() != null) {
            ObjectContainer objectContainer = this.a;
            Activity activityLJIILLIIL = LJIILLIIL();
            Intrinsics.checkNotNull(activityLJIILLIIL, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            new C422500Gaj(objectContainer, (FragmentActivity) activityLJIILLIIL).LIZ(new ALambdaS840S0100000_9(this, 415));
            return;
        }
        "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCEffectLoadingBusinessImpl.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCEffectLoadingBusinessImpl.class, "imApi", "getImApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/IMAIGCTransferToAsyncApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIGCEffectLoadingBusinessImpl.class, "exitDialogApi", "getExitDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AIGCEffectLoadingBusinessImpl.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AIGCEffectLoadingBusinessImpl.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AIGCEffectLoadingBusinessImpl.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AIGCEffectLoadingBusinessImpl.class, "unifyAIGCApi", "getUnifyAIGCApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditMainApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AIGCEffectLoadingBusinessImpl.class, "taskLogicApi", "getTaskLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditTaskLogicApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
        y = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{22000, 23001, 23002, 26023003, 26023004, 21003, 201310, 201311, 201312, 26023001, 26023002, 26023005, 26023006, 26023007, 26023008, 3002467});
    }

    @Override // X.InterfaceC418710GNe
    public final void LIZIZ(String str) {
        this.n = str;
    }

    public final void LJJ(String str) {
        C1G59.LJIILJJIL(C0GGY.LIZIZ, "AIGCEffectLoadingBusinessImpl", str);
    }

    @Override // X.InterfaceC418710GNe
    public final void LJIIL(C416630GFe queryResult) {
        List<String> list;
        List<String> list2;
        Intrinsics.checkNotNullParameter(queryResult, "queryResult");
        AICreationTaskInfo aICreationTaskInfo = queryResult.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[startQueryTaskStatus] query complete, isAsync = ");
        sb.append(LJIJJLI());
        sb.append(", taskInfo = ");
        sb.append(aICreationTaskInfo);
        sb.append(",multiImageList = ");
        Integer numValueOf = null;
        if (aICreationTaskInfo != null) {
            list = aICreationTaskInfo.LJIIJJI;
        } else {
            list = null;
        }
        sb.append(list);
        sb.append(", rawMediaSize = ");
        if (aICreationTaskInfo != null) {
            list2 = aICreationTaskInfo.LJIIJ;
        } else {
            list2 = null;
        }
        sb.append(list2);
        sb.append(", aigcType = ");
        if (aICreationTaskInfo != null) {
            numValueOf = Integer.valueOf(aICreationTaskInfo.getAigcType());
        }
        sb.append(numValueOf);
        LJJ(StringBuilderCache.release(sb));
        ThreadUtilsKt.runOnMainThread(new ALambdaS283S0300000_9(queryResult, aICreationTaskInfo, this, 25));
    }

    public final void LJJI(C418330GLs c418330GLs) {
        C418330GLs c418330GLsLIZLLL;
        C694510R5y<C418330GLs> c694510R5yLLLLJI;
        C694510R5y<C418330GLs> c694510R5yLLLLJI2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[updateLoadingConfig] config: ");
        sb.append(c418330GLs);
        LJJ(StringBuilderCache.release(sb));
        InterfaceC417940GKf interfaceC417940GKf = this.k;
        if (interfaceC417940GKf == null || (c694510R5yLLLLJI2 = interfaceC417940GKf.LLLLJI()) == null || (c418330GLsLIZLLL = c694510R5yLLLLJI2.LIZLLL()) == null) {
            c418330GLsLIZLLL = c418330GLs;
        }
        InterfaceC417940GKf interfaceC417940GKf2 = this.k;
        if (interfaceC417940GKf2 != null && (c694510R5yLLLLJI = interfaceC417940GKf2.LLLLJI()) != null) {
            UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay = c418330GLs.LIZ;
            if (unifyAIGCLoadingSceneDisplay == null) {
                unifyAIGCLoadingSceneDisplay = c418330GLsLIZLLL.LIZ;
            }
            AIGCLoadingEnum aIGCLoadingEnum = c418330GLs.LIZIZ;
            if (aIGCLoadingEnum == null) {
                aIGCLoadingEnum = c418330GLsLIZLLL.LIZIZ;
            }
            String str = c418330GLs.LIZJ;
            if (str == null) {
                str = c418330GLsLIZLLL.LIZJ;
            }
            UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState = c418330GLs.LJFF;
            if (unifyAIGCEditLoadingRetryState == null) {
                unifyAIGCEditLoadingRetryState = c418330GLsLIZLLL.LJFF;
            }
            AigcClickType aigcClickType = c418330GLs.LJI;
            if (aigcClickType == null) {
                aigcClickType = c418330GLsLIZLLL.LJI;
            }
            AICreationTaskInfo aICreationTaskInfo = c418330GLs.LJII;
            if (aICreationTaskInfo == null) {
                aICreationTaskInfo = c418330GLsLIZLLL.LJII;
            }
            Function0<Unit> function0 = c418330GLs.LJIIIIZZ;
            if (function0 == null) {
                function0 = c418330GLsLIZLLL.LJIIIIZZ;
            }
            C416920GGh c416920GGh = c418330GLs.LJIIIZ;
            if (c416920GGh == null) {
                c416920GGh = c418330GLsLIZLLL.LJIIIZ;
            }
            C417830GJu.LIZ(c694510R5yLLLLJI, C418330GLs.LIZ(c418330GLsLIZLLL, unifyAIGCLoadingSceneDisplay, aIGCLoadingEnum, str, unifyAIGCEditLoadingRetryState, aigcClickType, aICreationTaskInfo, function0, c416920GGh, 1048));
        }
    }

    @Override // X.InterfaceC418710GNe
    public final void LJII(AIGCMobParams mobParams) {
        boolean z;
        String strLJIJJ;
        AigcSceneMobEnum aigcSceneMobEnumLJIIL;
        AigcTypeMobEnum aigcTypeMobEnumLJIILJJIL;
        AigcSourceMobEnum aigcSourceMobEnumLJIILIIL;
        String name;
        String effectListString;
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        AIGCCoreMobParams coreMobParams = mobParams.getCoreMobParams();
        if (coreMobParams.getStickerId().length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            Effect effect = this.b.getEffect();
            if ((effect == null || (effectListString = effect.getEffectId()) == null) && (effectListString = this.b.getEffectListString()) == null) {
                effectListString = "";
            }
            coreMobParams.setStickerId(effectListString);
        }
        if (coreMobParams.getStickerName().length() == 0) {
            Effect effect2 = this.b.getEffect();
            if (effect2 != null && (name = effect2.getName()) != null) {
                str = name;
            }
            coreMobParams.setStickerName(str);
        }
        Integer numValueOf = null;
        if (coreMobParams.getAigcSource() == null) {
            Effect effect3 = this.b.getEffect();
            if (effect3 != null) {
                aigcSourceMobEnumLJIILIIL = C418540GMn.LJIILIIL(effect3);
            } else {
                aigcSourceMobEnumLJIILIIL = null;
            }
            coreMobParams.setAigcSource(aigcSourceMobEnumLJIILIIL);
        }
        if (coreMobParams.getAigcType() == null) {
            Effect effect4 = this.b.getEffect();
            if (effect4 != null) {
                aigcTypeMobEnumLJIILJJIL = C418540GMn.LJIILJJIL(effect4);
            } else {
                aigcTypeMobEnumLJIILJJIL = null;
            }
            coreMobParams.setAigcType(aigcTypeMobEnumLJIILJJIL);
        }
        if (coreMobParams.getAigcScene() == null) {
            Effect effect5 = this.b.getEffect();
            if (effect5 != null) {
                aigcSceneMobEnumLJIIL = C418540GMn.LJIIL(effect5);
            } else {
                aigcSceneMobEnumLJIIL = null;
            }
            coreMobParams.setAigcScene(aigcSceneMobEnumLJIIL);
        }
        String lokiBizParam = coreMobParams.getLokiBizParam();
        if (lokiBizParam == null || lokiBizParam.length() == 0) {
            Effect effect6 = this.b.getEffect();
            if (effect6 != null) {
                strLJIJJ = C418540GMn.LJIJJ(effect6);
            } else {
                strLJIJJ = null;
            }
            coreMobParams.setLokiBizParam(strLJIJJ);
        }
        if (coreMobParams.getUgcVersion() == null) {
            Effect effect7 = this.b.getEffect();
            if (effect7 != null) {
                numValueOf = Integer.valueOf(C418540GMn.LJJIJIIJI(effect7));
            }
            coreMobParams.setUgcVersion(numValueOf);
        }
        AIGCBusinessMobParams businessMobParams = mobParams.getBusinessMobParams();
        if (mobParams.getCoreMobParams().getAigcType() == AigcTypeMobEnum.AIVideo) {
            businessMobParams.setAigcMediaEnum(AigcMediaEnum.Video);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILJJIL(C416630GFe c416630GFe) {
        UGCFusionAIIntentExtra aiIntentExtra;
        UGCFusionResultAlgorithmLabel algorithmLabel;
        final AICreationTaskInfo aICreationTaskInfo = c416630GFe.LIZJ;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = c416630GFe.LJ;
        if (c416630GFe.LIZIZ && aICreationTaskInfo != null && aigcProcessTaskInfoResponse != null) {
            if (aigcProcessTaskInfoResponse.getTaskStatusImpl() == AiGenerationTaskStatusEnum.AiGenerationTaskStatusFailed.getValue()) {
                C416920GGh c416920GGhLIZIZ = C416880GGd.LIZIZ(aigcProcessTaskInfoResponse);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[dealMultiModeResultWhenSuccess], task error,  retryData: ");
                sb.append(c416920GGhLIZIZ);
                LJJ(StringBuilderCache.release(sb));
                LJJI(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), UnifyAIGCEditLoadingRetryState.RETRY, (AigcClickType) (0 == true ? 1 : 0), (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), c416920GGhLIZIZ, 1501));
                AigcQueryResponseJson aigcQueryResponseJsonLJ = C416880GGd.LJ(aigcProcessTaskInfoResponse);
                if (aigcQueryResponseJsonLJ != null && (aiIntentExtra = aigcQueryResponseJsonLJ.getAiIntentExtra()) != null && (algorithmLabel = aiIntentExtra.getAlgorithmLabel()) != null) {
                    C0GJW.LJIIIZ(LJIIZILJ(), algorithmLabel);
                }
                C0GJH.LJFF(LJIIZILJ(), false);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[process results]: dealMultiModeResultWhenSuccess: taskId: ");
            sb2.append(aICreationTaskInfo.getTaskId());
            sb2.append(" status: ");
            sb2.append(aICreationTaskInfo.getTaskStatus());
            sb2.append(" effectId: ");
            sb2.append(aICreationTaskInfo.getEffectId());
            C417920GKd.LJII(StringBuilderCache.release(sb2));
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            final boolean zLJIILL = UnifyAIGCEffectConfig.LJIILL(LJIIZILJ());
            C2268221DjV.LIZ().LJIIIIZZ().LIZIZ().LIZLLL(aigcProcessTaskInfoResponse, aICreationTaskInfo, zLJIILL, new C0GF6() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl$dealMultiModeResultWhenSuccess$2
                @Override // X.C0GF6
                public final void LIZ() {
                }

                @Override // X.C0GF6
                public final void LIZJ(AigcProcessRequest aigcProcessRequest) {
                }

                @Override // X.C0GF6
                public final void LJ(AigcProcessResponse aigcProcessResponse) {
                }

                @Override // X.C0GF6
                public final void LJFF() {
                }

                @Override // X.C0GF6
                public final void LIZLLL(int i, LocalAigcProcessResponse localAigcProcessResponse, Exception exc) {
                    if (i == 0 && localAigcProcessResponse != null && localAigcProcessResponse.getDownloadResourceMap() != null) {
                        ThreadUtilsKt.runOnMainThread(new ALambdaS534S0200000_9(this, new C416640GFf(aICreationTaskInfo, localAigcProcessResponse), 97));
                        if (!zLJIILL && CreationReviewerExtKt.x(this.LJIIZILJ())) {
                            C0GJH.LJFF(this.LJIIZILJ(), true);
                            return;
                        }
                        return;
                    }
                    aICreationTaskInfo.setTaskStatus(-1);
                    ThreadUtilsKt.runOnMainThread(new ALambdaS283S0300000_9(this, aICreationTaskInfo, localAigcProcessResponse, 24));
                }
            });
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[startQueryTaskStatus] query success, but wrong state  useNew: ");
        sb3.append(c416630GFe.LIZIZ);
        sb3.append(" taskInfo: ");
        sb3.append(aICreationTaskInfo);
        sb3.append(" response: ");
        sb3.append(aigcProcessTaskInfoResponse);
        LJJ(StringBuilderCache.release(sb3));
    }

    @Override // X.InterfaceC418710GNe
    public final void LJIIIZ(C416630GFe queryResult) {
        String effectListString;
        int size;
        String str;
        boolean z;
        String value;
        AIGCUGCLORAData ugcLoraData;
        List<AigcRefImageResource> refImageResources;
        Intrinsics.checkNotNullParameter(queryResult, "queryResult");
        if (queryResult.LIZIZ) {
            AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = queryResult.LJ;
            if (aigcProcessTaskInfoResponse != null && aigcProcessTaskInfoResponse.getTaskIdImpl() != null) {
                if (!Intrinsics.areEqual(aigcProcessTaskInfoResponse.getTaskIdImpl(), this.n)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[connectWsCallback] resp_taskId: ");
                    sb.append(aigcProcessTaskInfoResponse.getTaskIdImpl());
                    sb.append(", now_taskId: ");
                    sb.append(this.n);
                    LJJ(StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[connectWsCallback] taskId: ");
                sb2.append(aigcProcessTaskInfoResponse.getTaskIdImpl());
                LJJ(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[process results]: connect process: taskId: ");
                sb3.append(aigcProcessTaskInfoResponse.getTaskIdImpl());
                C417920GKd.LJII(StringBuilderCache.release(sb3));
                LJIILJJIL(queryResult);
                return;
            }
            return;
        }
        final AigcProcessResponse aigcProcessResponse = queryResult.LIZLLL;
        if (aigcProcessResponse != null && aigcProcessResponse.getTaskIdImpl() != null) {
            if (!Intrinsics.areEqual(aigcProcessResponse.getTaskIdImpl(), this.n)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[connectWsCallback] resp_taskId: ");
                sb4.append(aigcProcessResponse.getTaskIdImpl());
                sb4.append(", now_taskId: ");
                sb4.append(this.n);
                LJJ(StringBuilderCache.release(sb4));
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[connectWsCallback] taskId: ");
            sb5.append(aigcProcessResponse.getTaskIdImpl());
            LJJ(StringBuilderCache.release(sb5));
            Effect effect = this.b.getEffect();
            if (effect == null || (effectListString = effect.getEffectId()) == null) {
                effectListString = this.b.getEffectListString();
            }
            AICreationEditModel aiCreationEditModel = this.b.getAiCreationEditModel();
            if (aiCreationEditModel != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null && (refImageResources = ugcLoraData.getRefImageResources()) != null) {
                size = refImageResources.size();
            } else {
                size = 0;
            }
            String creationId = LJIIZILJ().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            if (effectListString == null) {
                str = "";
            } else {
                str = effectListString;
            }
            String strLIZ = C0GHL.LIZ(creationId, str);
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, List<AigcResource>> resourceMapImpl = aigcProcessResponse.getResourceMapImpl();
            if (resourceMapImpl != null) {
                for (Map.Entry<String, List<AigcResource>> entry : resourceMapImpl.entrySet()) {
                    String key = entry.getKey();
                    List<AigcResource> value2 = entry.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (AigcResource aigcResource : value2) {
                        arrayList.add(new AigcResource(aigcResource.getMediaTypeImpl(), aigcResource.getMaterialTypeImpl(), aigcResource.getUriImpl(), aigcResource.getUrlImpl(), (UrlStruct) null, aigcResource.getBinaryDataImpl(), (String) null, (String) null));
                    }
                    linkedHashMap.put(key, arrayList);
                }
            }
            if (aigcProcessResponse.getStatusCodeImpl() == AiGenerationTaskStatusEnum.AiGenerationTaskGeneratedButNotReviewed.getValue()) {
                z = true;
            } else {
                z = false;
            }
            Lazy lazy = AIGCTaskProcessor.LIZ;
            Activity activityLJIILLIIL = LJIILLIIL();
            String taskIdImpl = aigcProcessResponse.getTaskIdImpl();
            Intrinsics.checkNotNull(taskIdImpl);
            AigcProcessResponse aigcProcessResponse2 = new AigcProcessResponse(aigcProcessResponse.getStatusCodeImpl(), aigcProcessResponse.getStatusMsgImpl(), aigcProcessResponse.getTaskIdImpl(), aigcProcessResponse.getRespJsonImpl(), linkedHashMap, aigcProcessResponse.getTimeStatisticsImpl(), (AigcRetryDetail) null, (AigcTaskCodeInfo) null);
            Effect effect2 = this.b.getEffect();
            if (effect2 == null || (value = C418540GMn.LJIIJ(effect2)) == null) {
                value = AIType.AIUGCLora.getValue();
            }
            AIGCTaskProcessor.LIZLLL(activityLJIILLIIL, taskIdImpl, strLIZ, effectListString, aigcProcessResponse2, z, value, false, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ref_image_cnt", Integer.valueOf(size))), LJIJJLI(), new C0GF6() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl$connectWsResultCallback$2
                @Override // X.C0GF6
                public final void LIZ() {
                }

                @Override // X.C0GF6
                public final void LIZJ(AigcProcessRequest aigcProcessRequest) {
                }

                @Override // X.C0GF6
                public final void LJ(AigcProcessResponse aigcProcessResponse3) {
                }

                @Override // X.C0GF6
                public final void LJFF() {
                }

                /* JADX WARN: Removed duplicated region for block: B:112:0x01c1  */
                /* JADX WARN: Removed duplicated region for block: B:117:0x01d9  */
                /* JADX WARN: Removed duplicated region for block: B:126:0x020a  */
                /* JADX WARN: Removed duplicated region for block: B:131:0x023a  */
                /* JADX WARN: Removed duplicated region for block: B:133:0x0241  */
                /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
                /* JADX WARN: Removed duplicated region for block: B:87:0x0166 A[Catch: all -> 0x01c3, TryCatch #0 {all -> 0x01c3, blocks: (B:15:0x005a, B:18:0x0062, B:20:0x0074, B:21:0x0078, B:24:0x007f, B:26:0x0085, B:28:0x0090, B:29:0x0094, B:31:0x009c, B:32:0x00a1, B:37:0x00ae, B:39:0x00b4, B:41:0x00ba, B:42:0x00be, B:43:0x00c1, B:51:0x00d8, B:84:0x014c, B:85:0x0152, B:87:0x0166, B:89:0x016c, B:90:0x0176, B:92:0x017c, B:93:0x0182, B:95:0x0188, B:97:0x018e, B:104:0x01a8, B:106:0x01ae, B:107:0x01b4, B:99:0x0196, B:101:0x019c, B:103:0x01a4, B:108:0x01b7, B:109:0x01b9, B:53:0x00e0, B:83:0x0146, B:56:0x00ea, B:58:0x00f0, B:60:0x00f8, B:61:0x00fc, B:63:0x0102, B:65:0x0108, B:66:0x010e, B:68:0x0114, B:70:0x011c, B:71:0x0120, B:76:0x012c, B:77:0x0132, B:79:0x013a), top: B:140:0x005a }] */
                /* JADX WARN: Removed duplicated region for block: B:92:0x017c A[Catch: all -> 0x01c3, TryCatch #0 {all -> 0x01c3, blocks: (B:15:0x005a, B:18:0x0062, B:20:0x0074, B:21:0x0078, B:24:0x007f, B:26:0x0085, B:28:0x0090, B:29:0x0094, B:31:0x009c, B:32:0x00a1, B:37:0x00ae, B:39:0x00b4, B:41:0x00ba, B:42:0x00be, B:43:0x00c1, B:51:0x00d8, B:84:0x014c, B:85:0x0152, B:87:0x0166, B:89:0x016c, B:90:0x0176, B:92:0x017c, B:93:0x0182, B:95:0x0188, B:97:0x018e, B:104:0x01a8, B:106:0x01ae, B:107:0x01b4, B:99:0x0196, B:101:0x019c, B:103:0x01a4, B:108:0x01b7, B:109:0x01b9, B:53:0x00e0, B:83:0x0146, B:56:0x00ea, B:58:0x00f0, B:60:0x00f8, B:61:0x00fc, B:63:0x0102, B:65:0x0108, B:66:0x010e, B:68:0x0114, B:70:0x011c, B:71:0x0120, B:76:0x012c, B:77:0x0132, B:79:0x013a), top: B:140:0x005a }] */
                /* JADX WARN: Removed duplicated region for block: B:95:0x0188 A[Catch: all -> 0x01c3, TryCatch #0 {all -> 0x01c3, blocks: (B:15:0x005a, B:18:0x0062, B:20:0x0074, B:21:0x0078, B:24:0x007f, B:26:0x0085, B:28:0x0090, B:29:0x0094, B:31:0x009c, B:32:0x00a1, B:37:0x00ae, B:39:0x00b4, B:41:0x00ba, B:42:0x00be, B:43:0x00c1, B:51:0x00d8, B:84:0x014c, B:85:0x0152, B:87:0x0166, B:89:0x016c, B:90:0x0176, B:92:0x017c, B:93:0x0182, B:95:0x0188, B:97:0x018e, B:104:0x01a8, B:106:0x01ae, B:107:0x01b4, B:99:0x0196, B:101:0x019c, B:103:0x01a4, B:108:0x01b7, B:109:0x01b9, B:53:0x00e0, B:83:0x0146, B:56:0x00ea, B:58:0x00f0, B:60:0x00f8, B:61:0x00fc, B:63:0x0102, B:65:0x0108, B:66:0x010e, B:68:0x0114, B:70:0x011c, B:71:0x0120, B:76:0x012c, B:77:0x0132, B:79:0x013a), top: B:140:0x005a }] */
                @Override // X.C0GF6
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZLLL(int r13, com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse r14, java.lang.Exception r15) {
                    /*
                        Method dump skipped, instructions count: 635
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl$connectWsResultCallback$2.LIZLLL(int, com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse, java.lang.Exception):void");
                }
            });
        }
    }

    @Override // X.InterfaceC418710GNe
    public final void LJ(AIGCMobParams aIGCMobParams, AigcProcessResponse aigcProcessResponse) {
        C417790GJq.LIZ(aIGCMobParams, aigcProcessResponse);
    }

    @Override // X.InterfaceC418710GNe
    public final void LJI(final UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, final Function1<? super UnifyAIGCEditLoadingRetryState, Unit> callback) {
        List<String> modelIdList;
        Intrinsics.checkNotNullParameter(callback, "callback");
        AICreationEditModel aiCreationEditModel = this.b.getAiCreationEditModel();
        if (aiCreationEditModel != null) {
            modelIdList = aiCreationEditModel.getModelIdList();
        } else {
            modelIdList = null;
        }
        boolean zLIZIZ = C1748690vUu.LIZIZ(modelIdList);
        if (AIGCRetryConfig.LIZ() && !zLIZIZ) {
            callback.invoke(unifyAIGCEditLoadingRetryState);
        } else {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationService().loadLoraMultiPortraitDataList("loading_retry", new C0GFA() { // from class: X.0GIC
                @Override // X.C0GFA
                public final void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
                }

                @Override // X.C0GFA
                public final void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
                }

                @Override // X.C0GFA
                public final void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse) {
                    callback.invoke(unifyAIGCEditLoadingRetryState);
                }

                @Override // X.C0GFA
                public final void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse data) {
                    String publishModelId;
                    Intrinsics.checkNotNullParameter(data, "data");
                    AICreationEditModel aiCreationEditModel2 = this.LIZ.b.getAiCreationEditModel();
                    ArrayList arrayList = null;
                    if (aiCreationEditModel2 != null) {
                        publishModelId = aiCreationEditModel2.getPublishModelId();
                    } else {
                        publishModelId = null;
                    }
                    List<AiPortraitModelStruct> listLIZJ = C0GHO.LIZJ(data);
                    if (listLIZJ != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
                        Iterator<T> it = listLIZJ.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((AiPortraitModelStruct) it.next()).getModeIdImpl());
                        }
                    }
                    if (publishModelId != null && arrayList != null && !arrayList.contains(publishModelId)) {
                        callback.invoke(UnifyAIGCEditLoadingRetryState.NULL);
                    } else {
                        callback.invoke(unifyAIGCEditLoadingRetryState);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC418710GNe
    public final void LIZJ(String str, boolean z) {
        AICreationTaskInfo aICreationTaskInfo;
        int iAigcType;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        String strLJIIJ;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService2;
        if (str != null && str.length() != 0) {
            IExternalService.Companion companion = IExternalService.Companion;
            IExternalService orNull = companion.getOrNull();
            if (orNull != null && (iAICreationQueueServiceAiCreationQueueService2 = orNull.aiCreationQueueService()) != null) {
                aICreationTaskInfo = iAICreationQueueServiceAiCreationQueueService2.getAICreationTaskInfo(str);
            } else {
                aICreationTaskInfo = null;
            }
            if (this.f13292m || (aICreationTaskInfo != null && !z)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[cancelRunningTasks] isSameTask, taskId: ");
                sb.append(str);
                LJJ(StringBuilderCache.release(sb));
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Effect effect = this.b.getEffect();
            if (effect != null && (strLJIIJ = C418540GMn.LJIIJ(effect)) != null) {
                iAigcType = EditReportModelKt.aigcType(strLJIIJ);
            } else {
                iAigcType = -1;
            }
            linkedHashMap.put(str, Integer.valueOf(iAigcType));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            String creationId = LJIIZILJ().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            linkedHashMap2.put(creationId, str);
            IExternalService orNull2 = companion.getOrNull();
            if (orNull2 != null && (iAICreationQueueServiceAiCreationQueueService = orNull2.aiCreationQueueService()) != null) {
                iAICreationQueueServiceAiCreationQueueService.cancelRunningTasks(linkedHashMap, linkedHashMap2);
                return;
            }
            return;
        }
        LJJ("[cancelRunningTasks] taskId is null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03e3  */
    /* JADX WARN: Type inference failed for: r2v18, types: [com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AIGCEffectLoadingBusinessImpl(com.bytedance.objectcontainer.ObjectContainer r28, com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r29) {
        /*
            Method dump skipped, instructions count: 1422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl.<init>(com.bytedance.objectcontainer.ObjectContainer, com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel):void");
    }

    @Override // X.InterfaceC418710GNe
    public final void LIZLLL(AIGCMobParams mobParams, AICreationTaskInfo aICreationTaskInfo, String exitClickType) {
        Effect effect;
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(exitClickType, "exitClickType");
        AIGCCoreMobParams coreMobParams = mobParams.getCoreMobParams();
        if (aICreationTaskInfo != null && (effect = aICreationTaskInfo.LJIIL) != null) {
            coreMobParams.setStickerId(effect.getEffectId());
            coreMobParams.setStickerName(effect.getName());
            coreMobParams.setAigcType(C418540GMn.LJIILJJIL(effect));
            coreMobParams.setAigcSource(C418540GMn.LJIILIIL(effect));
            coreMobParams.setAigcScene(C418540GMn.LJIIL(effect));
            coreMobParams.setLokiBizParam(C418540GMn.LJIJJ(effect));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0437 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ec  */
    /* JADX WARN: Type inference failed for: r5v121 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [T] */
    /* JADX WARN: Type inference failed for: r6v21, types: [T, com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // X.InterfaceC418710GNe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse r45, com.ss.android.ugc.aweme.aigc.model.AigcAsyncProcessResponseJson r46, com.ss.android.ugc.effectmanager.effect.model.Effect r47, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r48, kotlin.coroutines.Continuation<? super kotlin.Unit> r49) {
        /*
            Method dump skipped, instructions count: 1272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl.LJIIJ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse, com.ss.android.ugc.aweme.aigc.model.AigcAsyncProcessResponseJson, com.ss.android.ugc.effectmanager.effect.model.Effect, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
