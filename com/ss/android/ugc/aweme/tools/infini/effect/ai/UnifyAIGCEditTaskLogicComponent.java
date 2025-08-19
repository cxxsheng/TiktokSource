package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.AbstractC2274071Dsw;
import X.C0A26;
import X.C0GGV;
import X.C0GGY;
import X.C0GHA;
import X.C0GIS;
import X.C0GIW;
import X.C0GIY;
import X.C0GIZ;
import X.C0GK0;
import X.C0GO5;
import X.C0GOD;
import X.C0GPW;
import X.C0R65;
import X.C1297560jlH;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C416630GFe;
import X.C417370GIa;
import X.C417380GIb;
import X.C418320GLr;
import X.C418540GMn;
import X.C422500Gaj;
import X.C429830GmY;
import X.C620802Nn;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC2273981Dsn;
import X.InterfaceC383470Ety;
import X.InterfaceC428000Gjb;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.aicreation.AICreationNoticeBannerInfo;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.EnableAIVideoNoticeButtonOpt;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.mob.AIGCTaskMobKt;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.draft.model.DraftDeleteFrom;
import com.ss.android.ugc.aweme.port.in.common.AigcQuerySource;
import com.ss.android.ugc.aweme.property.AICreationQueuePushText;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingProgressingDraft;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.MobExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolAigcTemplateSupportAsyncOptimizeQuery;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS108S1300000_9;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS179S1200000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes2.dex */
public final class UnifyAIGCEditTaskLogicComponent extends LogicComponent<C0GK0> implements C0GK0, InterfaceC1882870yzK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer a;
    public final UnifyAIGCEditTaskLogicComponent b;
    public final String c;
    public final EditPageSlideEffectMobModel d;
    public C0GIZ e;
    public volatile Map<String, Integer> f;
    public final Map<String, C0GIW> g;
    public long h;
    public InterfaceC428000Gjb i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13291m;
    public String n;
    public final Mutex o;

    @Override // X.C0GK0
    public final String eD0() {
        return this.n;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InfiniWindowsPreviewApi B0() {
        return (InfiniWindowsPreviewApi) this.k.getValue(this, p[1]);
    }

    public final boolean D0() {
        Boolean bool;
        C0GIZ c0giz = this.e;
        if (c0giz != null && (bool = c0giz.LIZJ) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.j.getValue(this, p[0]);
    }

    public final UnifyAIGCLoadingSceneDisplay jd1() {
        UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay;
        C0GIZ c0giz = this.e;
        if (c0giz == null || (unifyAIGCLoadingSceneDisplay = c0giz.LJII) == null) {
            return UnifyAIGCLoadingSceneDisplay.PROP;
        }
        return unifyAIGCLoadingSceneDisplay;
    }

    @Override // X.C0GK0
    public final void lS0() {
        InterfaceC428000Gjb interfaceC428000Gjb = this.i;
        if (interfaceC428000Gjb != null) {
            interfaceC428000Gjb.dismiss();
        }
        this.i = null;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        EventBus.getDefault().register(this);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        lS0();
        EventBus.getDefault().unregister(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyAIGCEditTaskLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyAIGCEditTaskLogicComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyAIGCEditTaskLogicComponent.class, "infiniSaveDraftApi", "getInfiniSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnifyAIGCEditTaskLogicComponent.class, "exitDialogApi", "getExitDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void x0() {
        boolean z;
        Unit unit;
        AbstractC2274071Dsw abstractC2274071DswLLZLL;
        Intent intent = new Intent();
        intent.putExtra("edit_to_record_time", System.currentTimeMillis());
        ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJIIIZ() && (componentCallbacks2LJ instanceof C0R65) && ((C0R65) componentCallbacks2LJ).LJJJJZI()) {
            z = true;
        } else {
            z = false;
        }
        SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
        if (singleCreativeCallScope.getEnable()) {
            CallResult callResult = singleCreativeCallScope.getCallResult();
            InterfaceC2273981Dsn interfaceC2273981DsnLIZ = C429830GmY.LIZ(C2274291DtI.LJ(this));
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
            C2274291DtI.LJ(this).setResult(-1, intent);
            callResult2.setValue(Unit.INSTANCE);
        }
        if (singleCreativeCallScope.getCallResult().getValue() != null) {
            ObjectContainer objectContainer = this.a;
            Activity activityLJ = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            new C422500Gaj(objectContainer, (FragmentActivity) activityLJ).LIZ(new ALambdaS840S0100000_9(this, 404));
            return;
        }
        "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
    }

    public final void E0(String str) {
        C1G59.LJIILJJIL(C0GGY.LIZIZ, this.c, str);
    }

    @Override // X.C0GK0
    public final void X8(String str) {
        t0(str, null);
        C2268221DjV.LIZ().LJJJI().LIZIZ().removeInterceptor(str);
    }

    public final Function1<Function0<Unit>, Unit> O0(String str) {
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ;
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        if (!UnifyAIGCEffectConfig.LJIILL(getCreationData()) || IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationQueueService().getAICreationTaskDraft(str) == null || !SupportUnifyAIGCEditLoadingProgressingDraft.INSTANCE.getConfig().getEnable() || ((aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(getCreationData())) != null && aigcLivePhotoInfoLJJIIJ.taskIsRunning())) {
            if (CreationReviewerExtKt.LLLIZZ(getCreationData())) {
                return AFLambdaS362S0000000_9.get$arr$(518);
            }
            return new ALambdaS135S1100000_9(this, str, 63);
        }
        C0GIZ c0giz = this.e;
        if (c0giz == null || !Intrinsics.areEqual(c0giz.LIZLLL, Boolean.TRUE)) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new UnifyAIGCEditTaskLogicComponent$saveDraftListener$1(this, null), 3, null);
        }
        return AFLambdaS362S0000000_9.get$arr$(517);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1297560jlH event) {
        C0GIZ c0giz;
        String str;
        Integer num;
        Function1<C416630GFe, Unit> function1;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zIsNetworkAvailable = NetworkUtils.isNetworkAvailable(C2274291DtI.LJ(this));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[NetworkChangeEvent] network changed, available: ");
        sb.append(zIsNetworkAvailable);
        E0(StringBuilderCache.release(sb));
        if (!zIsNetworkAvailable && (c0giz = this.e) != null && (str = c0giz.LIZ) != null && (num = (Integer) ((LinkedHashMap) this.f).get(str)) != null && num.intValue() == 1) {
            E0("[NetworkChangeEvent] network unavailable, cancel query job");
            C0GIZ c0giz2 = this.e;
            if (c0giz2 != null && (function1 = c0giz2.LJIIIIZZ) != null) {
                function1.invoke(new C416630GFe(false, false, null, null, null, null, 118));
            }
            t0(str, null);
            F0(-1, str);
        }
    }

    @Override // X.C0GK0
    public final void I70(C0GIZ taskLogicModel) {
        long jCurrentTimeMillis;
        C0GIZ c0giz;
        C417370GIa c417370GIa;
        C0GIZ c0giz2;
        C417380GIb c417380GIb;
        C0GIZ c0giz3;
        C417380GIb c417380GIb2;
        C0GIZ c0giz4;
        C417370GIa c417370GIa2;
        Intrinsics.checkNotNullParameter(taskLogicModel, "taskLogicModel");
        Long l = taskLogicModel.LIZIZ;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this.h = jCurrentTimeMillis;
        this.e = taskLogicModel;
        this.f.put(taskLogicModel.LIZ, 0);
        String str = taskLogicModel.LIZ;
        ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(taskLogicModel, 895);
        if ((!D0() || ((c0giz4 = this.e) != null && (c417370GIa2 = c0giz4.LJFF) != null && c417370GIa2.LIZJ)) && (D0() || ((c0giz = this.e) != null && (c417370GIa = c0giz.LJFF) != null && c417370GIa.LIZIZ))) {
            E0("connectWsCallback");
            C2268221DjV.LIZ().LJJJI().LIZIZ().LJII(str, new ALambdaS179S1200000_9(this, (UnifyAIGCEditTaskLogicComponent) aLambdaS893S0100000_9, (Function1<? super C416630GFe, Unit>) str, (String) 3));
        }
        String str2 = taskLogicModel.LIZ;
        UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplayJd1 = jd1();
        ALambdaS893S0100000_9 aLambdaS893S0100000_92 = new ALambdaS893S0100000_9(taskLogicModel, 896);
        if (getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            if ((!D0() || ((c0giz3 = this.e) != null && (c417380GIb2 = c0giz3.LJ) != null && c417380GIb2.LIZJ)) && (D0() || ((c0giz2 = this.e) != null && (c417380GIb = c0giz2.LJ) != null && c417380GIb.LIZIZ))) {
                if (((Boolean) ToolAigcTemplateSupportAsyncOptimizeQuery.LIZ.getValue()).booleanValue() && unifyAIGCLoadingSceneDisplayJd1 == UnifyAIGCLoadingSceneDisplay.TEMPLATE) {
                    E0("[startQueryTaskStatus] cancel last job...");
                    t0(null, jd1());
                }
                this.g.put(str2, new C0GIW(unifyAIGCLoadingSceneDisplayJd1, BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0GGV(this, aLambdaS893S0100000_92))), null, null, new UnifyAIGCEditTaskLogicComponent$startQueryTaskStatus$1(this, str2, aLambdaS893S0100000_92, unifyAIGCLoadingSceneDisplayJd1, null), 3, null)));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[startQueryTaskStatus] not allow query, isAsync: ");
            sb.append(D0());
            E0(StringBuilderCache.release(sb));
        }
    }

    @Override // X.C0GK0
    public final void Za0(String taskId, DraftDeleteFrom draftDeleteFrom) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(draftDeleteFrom, "draftDeleteFrom");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new UnifyAIGCEditTaskLogicComponent$clearPendingDeletionATTask$1(this, taskId, draftDeleteFrom, null), 3, null);
    }

    public static void I0(Effect effect, String str) {
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        String strLJIIJ = null;
        if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
            if (effect != null) {
                strLJIIJ = C418540GMn.LJIIJ(effect);
            }
            iAICreationQueueServiceAiCreationQueueService.popTopNotice(new AICreationNoticeBannerInfo(strLJIIJ, str, AICreationQueuePushText.LIZJ, AICreationQueuePushText.LIZLLL, null, Boolean.FALSE, null, false, null, null));
        }
    }

    public UnifyAIGCEditTaskLogicComponent(ObjectContainer diContainer, C418320GLr initData) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.a = diContainer;
        this.b = this;
        this.c = "UnifyAIGCEditTaskLogicComponent";
        this.d = initData.LIZ;
        this.f = new LinkedHashMap();
        this.g = new LinkedHashMap();
        this.j = C680170QfM.LIZ(diContainer, CreationData.class);
        this.k = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.l = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.f13291m = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.n = "";
        this.o = MutexKt.Mutex$default(false, 1, null);
    }

    public final MarkTaskStatus F0(int i, String str) {
        Integer num;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[markTaskStatusOnly] taskId: ");
        sb.append(str);
        sb.append(", taskCompleteStatus: ");
        sb.append(((LinkedHashMap) this.f).get(str));
        E0(StringBuilderCache.release(sb));
        if (str != null && this.f.containsKey(str)) {
            Integer num2 = (Integer) ((LinkedHashMap) this.f).get(str);
            if ((num2 != null && num2.intValue() == -1) || ((num = (Integer) ((LinkedHashMap) this.f).get(str)) != null && num.intValue() == 3)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[markTaskStatusOnly] duplicate completed, taskId: ");
                sb2.append(str);
                sb2.append(", taskCompleteStatus: ");
                sb2.append(((LinkedHashMap) this.f).get(str));
                E0(StringBuilderCache.release(sb2));
                return MarkTaskStatus.HAS_COMPLETED;
            }
            this.f.put(str, Integer.valueOf(i));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[markTaskStatusOnly] set state, taskId: ");
            sb3.append(str);
            sb3.append(", taskCompleteStatus: ");
            sb3.append(((LinkedHashMap) this.f).get(str));
            E0(StringBuilderCache.release(sb3));
            if (i == 3) {
                return MarkTaskStatus.COMPLETE;
            }
            if (i == -1) {
                return MarkTaskStatus.ERROR;
            }
            return MarkTaskStatus.PROGRESS;
        }
        return MarkTaskStatus.DISCARD;
    }

    @Override // X.C0GK0
    public final void Y60(String taskId, Function0 function0) {
        Integer numValueOf;
        boolean zBooleanValue;
        String str;
        AIGCUgcFusionToolsData fusionToolsData;
        AIGCUgcFusionToolsData.ContentType createObjectType;
        Boolean bool;
        Effect effect;
        IExternalService orNull;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        C0GIS submitTaskManager;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Integer numValueOf2 = null;
        if (EnableAIVideoNoticeButtonOpt.LIZIZ && (effect = this.d.getEffect()) != null && C418540GMn.LJJIJL(effect) && (orNull = IExternalService.Companion.getOrNull()) != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null && (submitTaskManager = iAICreationQueueServiceAiCreationQueueService.getSubmitTaskManager()) != null && (strLIZLLL = submitTaskManager.LIZLLL()) != null && strLIZLLL.length() > 0) {
            O0(strLIZLLL).invoke(new ALambdaS534S0200000_9(function0, (Function0<Unit>) this, (UnifyAIGCEditTaskLogicComponent) 95));
            return;
        }
        C0GHA c0ghaLIZIZ = C2268221DjV.LIZ().LJJJI().LIZIZ();
        Effect effect2 = this.d.getEffect();
        AICreationEditModel aiCreationEditModel = this.d.getAiCreationEditModel();
        if (aiCreationEditModel != null) {
            numValueOf = Integer.valueOf(aiCreationEditModel.getAigcType());
        } else {
            numValueOf = null;
        }
        C0GIZ c0giz = this.e;
        if (c0giz != null && (bool = c0giz.LIZJ) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean zLLJ = CreationReviewerExtKt.LLJ(getCreationData());
        String effectListString = this.d.getEffectListString();
        boolean zW = CreationReviewerExtKt.w(getCreationData());
        AICreationEditModel aiCreationEditModel2 = this.d.getAiCreationEditModel();
        if (aiCreationEditModel2 != null && (fusionToolsData = aiCreationEditModel2.getFusionToolsData()) != null && (createObjectType = fusionToolsData.getCreateObjectType()) != null) {
            numValueOf2 = Integer.valueOf(createObjectType.getValue());
        }
        c0ghaLIZIZ.LJIIL(taskId, effect2, numValueOf, zBooleanValue, zLLJ, effectListString, zW, numValueOf2);
        AICreationEditModel aiCreationEditModel3 = this.d.getAiCreationEditModel();
        if (aiCreationEditModel3 != null) {
            if (!UnifyAIGCEffectConfig.LIZ.LJIIL(this.d)) {
                str = "choose_async";
            } else {
                str = "async";
            }
            aiCreationEditModel3.setAigcGeneratedMode(str);
        }
        String contentSource = getCreationData().getEditReportModel().getContentSource();
        if (contentSource == null || contentSource.length() == 0) {
            getCreationData().getEditReportModel().setContentSource("upload");
        }
        O0(taskId).invoke(new ALambdaS534S0200000_9(function0, (Function0<Unit>) this, (UnifyAIGCEditTaskLogicComponent) 96));
    }

    public final void t0(String str, UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay) {
        Job job;
        if (str == null) {
            if (unifyAIGCLoadingSceneDisplay != null) {
                Collection collectionValues = ((LinkedHashMap) this.g).values();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionValues) {
                    if (((C0GIW) obj).LIZ == unifyAIGCLoadingSceneDisplay) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Job.DefaultImpls.cancel$default(((C0GIW) it.next()).LIZIZ, (CancellationException) null, 1, (Object) null);
                }
                Map<String, C0GIW> map = this.g;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    if (((C0GIW) entry.getValue()).LIZ == unifyAIGCLoadingSceneDisplay) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
                Iterator it2 = linkedHashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Map.Entry) it2.next()).getKey());
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    this.g.remove(it3.next());
                }
                return;
            }
            Iterator it4 = ((LinkedHashMap) this.g).values().iterator();
            while (it4.hasNext()) {
                Job.DefaultImpls.cancel$default(((C0GIW) it4.next()).LIZIZ, (CancellationException) null, 1, (Object) null);
            }
            ((LinkedHashMap) this.g).clear();
            return;
        }
        C0GIW c0giw = (C0GIW) ((LinkedHashMap) this.g).get(str);
        if (c0giw != null && (job = c0giw.LIZIZ) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        TypeIntrinsics.asMutableMap(this.g).remove(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A0(com.ss.android.ugc.effectmanager.effect.model.Effect r9, kotlin.coroutines.Continuation<? super X.C0GIP> r10) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent.A0(com.ss.android.ugc.effectmanager.effect.model.Effect, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x008e, code lost:
    
        if (r1 == com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData.ContentType.Portrait) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z0(com.ss.android.ugc.effectmanager.effect.model.Effect r7, kotlin.coroutines.Continuation<? super X.C0GIP> r8) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent.z0(com.ss.android.ugc.effectmanager.effect.model.Effect, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.C0GK0
    public final void ai1(Function1 function1, String taskId, Function0 function0) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        if (!NetworkUtils.isNetworkAvailable(C2274291DtI.LJ(this))) {
            C0GO5.LJI(C2274291DtI.LJ(this));
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new UnifyAIGCEditTaskLogicComponent$cancelAITask$1(taskId, this, function1, null), 3, null);
    }

    public final void s0(int i, String str, String str2) {
        String effectId;
        String aigcGeneratedMode;
        String strLJIIJ;
        String str3 = str;
        Effect effect = this.d.getEffect();
        String str4 = "default";
        if (effect == null || (effectId = effect.getEffectId()) == null) {
            effectId = "default";
        }
        if (str3 == null) {
            str3 = "default";
        }
        AICreationEditModel aiCreationEditModel = this.d.getAiCreationEditModel();
        if (aiCreationEditModel == null || (aigcGeneratedMode = aiCreationEditModel.getAigcGeneratedMode()) == null) {
            aigcGeneratedMode = "default";
        }
        CreationData creationData = getCreationData();
        Effect effect2 = this.d.getEffect();
        if (effect2 != null && (strLJIIJ = C418540GMn.LJIIJ(effect2)) != null) {
            str4 = strLJIIJ;
        }
        MobExtensionKt.LIZIZ(i, effectId, str3, aigcGeneratedMode, -1, str2, creationData, str4);
    }

    public final Object N0(String str, UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay, Continuation<? super C416630GFe> continuation) {
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        AICreationTaskInfo aICreationTaskInfo;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService2;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService3;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[queryTaskStatus] scene: ");
        sb.append(unifyAIGCLoadingSceneDisplay);
        sb.append(", taskId: ");
        sb.append(str);
        E0(StringBuilderCache.release(sb));
        if (unifyAIGCLoadingSceneDisplay == UnifyAIGCLoadingSceneDisplay.TEMPLATE) {
            C2268221DjV.LIZ().LJIIIIZZ().LIZIZ().LJ(AigcQuerySource.EDIT_PAGE.getValue(), str, 7, new ALambdaS179S1200000_9(this, (UnifyAIGCEditTaskLogicComponent) str, (String) safeContinuation, (Continuation<? super C416630GFe>) 4), new ALambdaS482S0200000_9(this, (UnifyAIGCEditTaskLogicComponent) safeContinuation, (Continuation<? super C416630GFe>) 221));
        } else if ((AigcRefactorMultiModeEnable.LIZ() || CreationReviewerExtKt.x(getCreationData())) && unifyAIGCLoadingSceneDisplay == UnifyAIGCLoadingSceneDisplay.PROP) {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null && (aICreationTaskInfo = iAICreationQueueServiceAiCreationQueueService.getAICreationTaskInfo(str)) != null) {
                C2268221DjV.LIZ().LJIIIIZZ().LIZIZ().LJ(AigcQuerySource.EDIT_PAGE.getValue(), str, aICreationTaskInfo.getAigcType(), new ALambdaS108S1300000_9(this, (UnifyAIGCEditTaskLogicComponent) aICreationTaskInfo, (AICreationTaskInfo) str, (String) safeContinuation, (Continuation<? super C416630GFe>) 1), new ALambdaS482S0200000_9(this, (UnifyAIGCEditTaskLogicComponent) safeContinuation, (Continuation<? super C416630GFe>) 222));
            } else {
                E0("[queryTaskStatus] no taskInfo");
            }
        } else {
            IExternalService.Companion companion = IExternalService.Companion;
            IExternalService orNull2 = companion.getOrNull();
            if (orNull2 != null && (iAICreationQueueServiceAiCreationQueueService3 = orNull2.aiCreationQueueService()) != null) {
                iAICreationQueueServiceAiCreationQueueService3.updateTaskInfo(new ALambdaS135S1100000_9(str, this, 61));
            }
            IExternalService orNull3 = companion.getOrNull();
            if (orNull3 != null && (iAICreationQueueServiceAiCreationQueueService2 = orNull3.aiCreationQueueService()) != null) {
                iAICreationQueueServiceAiCreationQueueService2.queryTask(AigcQuerySource.EDIT_PAGE.getValue(), CollectionsKt__CollectionsJVMKt.listOf(str), 5, true, true, null, new ALambdaS91S1200000_9(this, (UnifyAIGCEditTaskLogicComponent) str, (String) safeContinuation, (Continuation<? super C416630GFe>) 46), new ALambdaS534S0200000_9(this, (UnifyAIGCEditTaskLogicComponent) safeContinuation, (Continuation<? super C416630GFe>) 94));
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // X.C0GK0
    public final void Ot(String taskId, String cancelFrom, Function0<Unit> onTerminateConfirmed, Function0<Unit> onTerminateCancelled, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(cancelFrom, "cancelFrom");
        Intrinsics.checkNotNullParameter(onTerminateConfirmed, "onTerminateConfirmed");
        Intrinsics.checkNotNullParameter(onTerminateCancelled, "onTerminateCancelled");
        this.n = cancelFrom;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UnifyAIGCEditTaskLogicComponent$handleTerminateAITaskWithConfirmation$1(this, taskId, function0, onTerminateCancelled, onTerminateConfirmed, null), 2, null);
    }

    public static final boolean u0(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, String str, Function1<? super C416630GFe, Unit> function1, AigcProcessResponse aigcProcessResponse, Function0<Unit> function0) {
        int i;
        boolean z;
        String strLJIIJ;
        String effectId;
        if (aigcProcessResponse.getTaskIdImpl() == null) {
            return false;
        }
        int statusCodeImpl = aigcProcessResponse.getStatusCodeImpl();
        if (statusCodeImpl != AiGenerationTaskStatusEnum.AiGenerationTaskStatusFinished.getValue() && statusCodeImpl != AiGenerationTaskStatusEnum.AiGenerationTaskGeneratedButNotReviewed.getValue()) {
            if (statusCodeImpl == AiGenerationTaskStatusEnum.AiGenerationTaskStatusFailed.getValue()) {
                i = -1;
            } else {
                i = 1;
            }
        } else {
            i = 3;
        }
        unifyAIGCEditTaskLogicComponent.getClass();
        if (AIGCRetryConfig.LIZ() && unifyAIGCEditTaskLogicComponent.jd1() == UnifyAIGCLoadingSceneDisplay.PROP) {
            z = true;
        } else {
            z = false;
        }
        C0GPW c0gpw = null;
        if (z && i == -1 && Intrinsics.areEqual(aigcProcessResponse.getTaskIdImpl(), str)) {
            C620802Nn.LIZ(new ALambdaS840S0100000_9(function0, (Function0<? extends ArrayList<C0A26>>) 405));
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0GGV(unifyAIGCEditTaskLogicComponent, function1))), null, null, new UnifyAIGCEditTaskLogicComponent$showErrorForWebsocket$2(unifyAIGCEditTaskLogicComponent, str, null), 3, null);
        }
        int i2 = C0GIY.LIZ[unifyAIGCEditTaskLogicComponent.F0(i, aigcProcessResponse.getTaskIdImpl()).ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            unifyAIGCEditTaskLogicComponent.E0("[connectWsCallback] task is in progress");
                            return false;
                        }
                        if (AigcUgcFusionMainConfig.LIZ()) {
                            function0.invoke();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[connectWsCallback] task error, taskInfo = ");
                            sb.append(aigcProcessResponse);
                            unifyAIGCEditTaskLogicComponent.E0(StringBuilderCache.release(sb));
                            return true;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[connectWsCallback] not supported taskStatus: ");
                        sb2.append(i);
                        sb2.append(", taskInfo = ");
                        sb2.append(aigcProcessResponse);
                        unifyAIGCEditTaskLogicComponent.E0(StringBuilderCache.release(sb2));
                        return false;
                    }
                    function0.invoke();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[connectWsCallback] task is inProcess, taskInfo = ");
                    sb3.append(aigcProcessResponse);
                    unifyAIGCEditTaskLogicComponent.E0(StringBuilderCache.release(sb3));
                    return true;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[connectWsCallback] task has discarded, taskInfo = ");
                sb4.append(aigcProcessResponse);
                unifyAIGCEditTaskLogicComponent.E0(StringBuilderCache.release(sb4));
                return false;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[connectWsCallback] task has duplicate completed, taskInfo = ");
            sb5.append(aigcProcessResponse);
            unifyAIGCEditTaskLogicComponent.E0(StringBuilderCache.release(sb5));
            return true;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("[connectWsCallback] task is complete, taskInfo = ");
        sb6.append(aigcProcessResponse);
        unifyAIGCEditTaskLogicComponent.E0(StringBuilderCache.release(sb6));
        int statusCodeImpl2 = aigcProcessResponse.getStatusCodeImpl();
        Effect effect = unifyAIGCEditTaskLogicComponent.d.getEffect();
        if (effect != null) {
            strLJIIJ = C418540GMn.LJIIJ(effect);
        } else {
            strLJIIJ = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - unifyAIGCEditTaskLogicComponent.h;
        Effect effect2 = unifyAIGCEditTaskLogicComponent.d.getEffect();
        if (effect2 != null) {
            effectId = effect2.getEffectId();
        } else {
            effectId = null;
        }
        C0GIZ c0giz = unifyAIGCEditTaskLogicComponent.e;
        if (c0giz != null) {
            c0gpw = c0giz.LJI;
        }
        AIGCTaskMobKt.LJ(statusCodeImpl2, strLJIIJ, jCurrentTimeMillis, effectId, str, c0gpw, 2, Boolean.valueOf(unifyAIGCEditTaskLogicComponent.D0()));
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.stepEndAndReport("tools_aigc_core_ai_process_all", "query", null, AFLambdaS362S0000000_9.get$arr$(516));
        function0.invoke();
        return true;
    }
}
