package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.AbstractC2274651Dts;
import X.C0GGY;
import X.C0GH0;
import X.C0GIZ;
import X.C0GK0;
import X.C0GO5;
import X.C0GOD;
import X.C0GPW;
import X.C0GQE;
import X.C0U8H;
import X.C0U93;
import X.C1373420ljd;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C416630GFe;
import X.C416880GGd;
import X.C416920GGh;
import X.C417370GIa;
import X.C417380GIb;
import X.C417680GJf;
import X.C417880GJz;
import X.C418320GLr;
import X.C418330GLs;
import X.C418340GLt;
import X.C418540GMn;
import X.C418690GNc;
import X.C418700GNd;
import X.C418750GNi;
import X.C418760GNj;
import X.C418770GNk;
import X.C418820GNp;
import X.C418880GNv;
import X.C620802Nn;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C723090SHw;
import X.C768780Tyz;
import X.InterfaceC1882870yzK;
import X.InterfaceC2397861In7;
import X.InterfaceC417940GKf;
import X.InterfaceC418710GNe;
import X.InterfaceC418790GNm;
import X.InterfaceC428450GkK;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC767530Twy;
import Y.AObjectS282S0100000_9;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.Build;
import android.text.Html;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingScene;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneType;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingTopRightStatus;
import com.ss.android.ugc.aweme.aigc.model.AICreationInfiniAvatar;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.draft.model.DraftDeleteFrom;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.UnifyLoadingTimeConsumingModel;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitorParamProvidersKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AIGCTemplateLoadingBusinessImpl;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolAigcTemplateLoadingOptimizeErrorCanApply;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolAigcTemplateSupportAsyncForSafe;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.core.audio.AudioPlayComponent;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS138S1200000_9;
import kotlin.jvm.internal.ALambdaS20S0010000_9;
import kotlin.jvm.internal.ALambdaS39S0210000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class UnifyAIGCEditLoadingUIComponent extends UIStateComponent<InterfaceC417940GKf, C418770GNk, C418820GNp> implements InterfaceC680210QfQ, InterfaceC417940GKf, InterfaceC1882870yzK {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13286J;
    public boolean A;
    public final Lazy B;
    public final C694510R5y<C418330GLs> C;
    public final Function0<C418770GNk> D;
    public final Function0<C418820GNp> E;
    public final AObjectS282S0100000_9 F;
    public AIGCLoadingEnum G;
    public C417680GJf H;
    public boolean I;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public UnifyAIGCEditLoadingScene d;
    public long e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final EditPageSlideEffectMobModel k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13287m;
    public final C680150QfK n;
    public final C680150QfK o;
    public volatile String p;
    public volatile String q;
    public volatile boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Mutex f13288t;
    public AIGCTemplateLoadingBusinessImpl u;
    public InterfaceC418710GNe v;
    public long w;
    public AnimatorSet x;
    public ValueAnimator y;
    public ValueAnimator z;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "UnifyAIGCEditLoadingUIComponent";
    }

    @Override // X.InterfaceC417940GKf
    public final void rG0() {
        this.r = true;
    }

    @Override // X.InterfaceC417940GKf
    public final C694510R5y<C418330GLs> LLLLJI() {
        return this.C;
    }

    @Override // X.InterfaceC417940GKf
    public final boolean Tv() {
        return this.r;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C418770GNk> getDefaultStates() {
        return this.D;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C418820GNp> getSceneActions() {
        return this.E;
    }

    @Override // X.InterfaceC417940GKf
    public final String getTaskId() {
        return this.p;
    }

    @Override // X.InterfaceC417940GKf
    public final String Xy() {
        String str = this.q;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final InfiniEditEffectData A0() {
        return (InfiniEditEffectData) this.l.getValue();
    }

    public final C0GK0 B0() {
        return (C0GK0) this.o.getValue(this, f13286J[7]);
    }

    public final InterfaceC767530Twy D0() {
        return (InterfaceC767530Twy) this.g.getValue(this, f13286J[1]);
    }

    @Override // X.InterfaceC417940GKf
    public final boolean f41() {
        if (getState().LJI == UnifyAIGCLoadingSceneType.AIGC_IMMERSIVE) {
            return true;
        }
        return false;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.h.getValue(this, f13286J[2]);
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.f.getValue(this, f13286J[0]);
    }

    public final void x0() {
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.endReportableProcedure("tools_aigc_core_ai_process_all", "loading", null, null);
        this.A = false;
    }

    public final boolean I0() {
        C418690GNc c418690GNcLJIIIIZZ;
        C418700GNd c418700GNd;
        Function0<Boolean> function0;
        InterfaceC418710GNe interfaceC418710GNe = this.v;
        if (interfaceC418710GNe != null && (c418690GNcLJIIIIZZ = interfaceC418710GNe.LJIIIIZZ()) != null && (c418700GNd = c418690GNcLJIIIIZZ.LJ) != null && (function0 = c418700GNd.LIZ) != null) {
            return function0.invoke().booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC417940GKf
    public final boolean Iz() {
        if (this.d != null && getState().LJ == UnifyAIGCEditLoadingState.ERROR) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC417940GKf
    public final boolean ZO() {
        if (this.d != null && getState().LJ == UnifyAIGCEditLoadingState.CANCEL) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC417940GKf
    public final boolean gg() {
        AnimatorSet animatorSet;
        UnifyAIGCEditLoadingScene unifyAIGCEditLoadingScene = this.d;
        if (unifyAIGCEditLoadingScene == null) {
            return false;
        }
        if (!this.a.isShowing(unifyAIGCEditLoadingScene) && ((animatorSet = this.x) == null || !animatorSet.isRunning())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC417940GKf
    public final UnifyAIGCLoadingSceneDisplay jd1() {
        C418690GNc c418690GNcLJIIIIZZ;
        C418760GNj c418760GNj;
        Function0<? extends UnifyAIGCLoadingSceneDisplay> function0;
        UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplayInvoke;
        InterfaceC418710GNe interfaceC418710GNe = this.v;
        if (interfaceC418710GNe == null || (c418690GNcLJIIIIZZ = interfaceC418710GNe.LJIIIIZZ()) == null || (c418760GNj = c418690GNcLJIIIIZZ.LIZ) == null || (function0 = c418760GNj.LJ) == null || (unifyAIGCLoadingSceneDisplayInvoke = function0.invoke()) == null) {
            return UnifyAIGCLoadingSceneDisplay.PROP;
        }
        return unifyAIGCLoadingSceneDisplayInvoke;
    }

    @Override // X.InterfaceC417940GKf
    public final boolean mE() {
        C418690GNc c418690GNcLJIIIIZZ;
        C418700GNd c418700GNd;
        InterfaceC418710GNe interfaceC418710GNe = this.v;
        if (interfaceC418710GNe != null && (c418690GNcLJIIIIZZ = interfaceC418710GNe.LJIIIIZZ()) != null && (c418700GNd = c418690GNcLJIIIIZZ.LJ) != null) {
            return c418700GNd.LIZIZ;
        }
        return false;
    }

    public final boolean u0() {
        if (AIGCRetryConfig.LIZ() && jd1() == UnifyAIGCLoadingSceneDisplay.PROP) {
            return true;
        }
        return false;
    }

    public final UnifyAIGCLoadingSceneType z0() {
        C418690GNc c418690GNcLJIIIIZZ;
        C418760GNj c418760GNj;
        Function0<? extends UnifyAIGCLoadingSceneType> function0;
        UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneTypeInvoke;
        InterfaceC418710GNe interfaceC418710GNe = this.v;
        if (interfaceC418710GNe == null || (c418690GNcLJIIIIZZ = interfaceC418710GNe.LJIIIIZZ()) == null || (c418760GNj = c418690GNcLJIIIIZZ.LIZ) == null || (function0 = c418760GNj.LJFF) == null || (unifyAIGCLoadingSceneTypeInvoke = function0.invoke()) == null) {
            return UnifyAIGCLoadingSceneType.AIGC_IMMERSIVE;
        }
        return unifyAIGCLoadingSceneTypeInvoke;
    }

    public final void c1() {
        C418690GNc c418690GNcLJIIIIZZ;
        C417370GIa c417370GIa;
        InterfaceC418710GNe interfaceC418710GNe = this.v;
        if ((interfaceC418710GNe != null && (c418690GNcLJIIIIZZ = interfaceC418710GNe.LJIIIIZZ()) != null && (c417370GIa = c418690GNcLJIIIIZZ.LIZJ) != null && c417370GIa.LIZ) || jd1() == UnifyAIGCLoadingSceneDisplay.PROP) {
            C2268221DjV.LIZ().LJJJI().LIZIZ().removeInterceptor(this.p);
            N0("checkCanDisConnect true");
        } else {
            N0("checkCanDisConnect false");
        }
    }

    @Override // X.InterfaceC417940GKf
    public final void j11() {
        C418690GNc c418690GNcLJIIIIZZ;
        C418700GNd c418700GNd;
        C417880GJz c417880GJz;
        Map<String, Object> map;
        InterfaceC418710GNe interfaceC418710GNe = this.v;
        if (interfaceC418710GNe != null && (c418690GNcLJIIIIZZ = interfaceC418710GNe.LJIIIIZZ()) != null && (c418700GNd = c418690GNcLJIIIIZZ.LJ) != null && (c417880GJz = c418700GNd.LIZJ) != null && (map = c417880GJz.LIZLLL) != null) {
            map.put("ai_process_time", Long.valueOf(System.currentTimeMillis()));
        }
    }

    public final void show() {
        N0("[show]");
        AbstractC2274651Dts abstractC2274651Dts = this.a;
        UnifyAIGCEditLoadingScene unifyAIGCEditLoadingScene = this.d;
        UnifyAIGCEditLoadingScene unifyAIGCEditLoadingScene2 = null;
        if (unifyAIGCEditLoadingScene == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
            unifyAIGCEditLoadingScene = null;
        }
        if (!abstractC2274651Dts.isAdded(unifyAIGCEditLoadingScene)) {
            AbstractC2274651Dts abstractC2274651Dts2 = this.a;
            int i = this.b;
            UnifyAIGCEditLoadingScene unifyAIGCEditLoadingScene3 = this.d;
            if (unifyAIGCEditLoadingScene3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
            } else {
                unifyAIGCEditLoadingScene2 = unifyAIGCEditLoadingScene3;
            }
            abstractC2274651Dts2.add(i, unifyAIGCEditLoadingScene2, "unify_loading");
            return;
        }
        AbstractC2274651Dts abstractC2274651Dts3 = this.a;
        UnifyAIGCEditLoadingScene unifyAIGCEditLoadingScene4 = this.d;
        if (unifyAIGCEditLoadingScene4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
        } else {
            unifyAIGCEditLoadingScene2 = unifyAIGCEditLoadingScene4;
        }
        abstractC2274651Dts3.show(unifyAIGCEditLoadingScene2);
    }

    @Override // X.InterfaceC417940GKf
    public final boolean Ml() {
        InterfaceC756950Tfu interfaceC756950TfuVd0;
        List<InterfaceC741680SwN> listLJJIJLIJ;
        InterfaceC741680SwN interfaceC741680SwN;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        if (this.q != null || this.p == null || !getCreationData().realFromDraft() || (interfaceC756950TfuVd0 = vd0()) == null || (listLJJIJLIJ = interfaceC756950TfuVd0.LJJIJLIJ()) == null || (interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJIJLIJ)) == null || (data = interfaceC741680SwN.getData()) == null || (editPageEffectData = data.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) == null || (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) == null || !aiCreationQueueInfo.isInProgress()) {
            return false;
        }
        return true;
    }

    public final void a1() {
        C418690GNc c418690GNcLJIIIIZZ;
        C417380GIb c417380GIb;
        if (this.A) {
            return;
        }
        this.A = true;
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.startReportableProcedure("tools_aigc_core_ai_process_all", "loading", null, AIGCPerfMonitorParamProvidersKt.LIZ(), new ALambdaS893S0100000_9(this, 884));
        AIGCPerfMonitor.LIZ.stepStartAndReport("tools_aigc_core_ai_process_all", "trans_async_enable", null, null);
        AIGCPerfMonitor.LIZ.stepStartAndReport("tools_aigc_core_ai_process_all", "time_estimate", null, null);
        InterfaceC418710GNe interfaceC418710GNe = this.v;
        if (interfaceC418710GNe != null && (c418690GNcLJIIIIZZ = interfaceC418710GNe.LJIIIIZZ()) != null && (c417380GIb = c418690GNcLJIIIIZZ.LIZLLL) != null && c417380GIb.LIZLLL && this.I) {
            AIGCPerfMonitor.LIZ.stepStartAndReport("tools_aigc_core_ai_process_all", "query", null, null);
        }
    }

    public final void hide() {
        N0("[hide]");
        AbstractC2274651Dts abstractC2274651Dts = this.a;
        UnifyAIGCEditLoadingScene unifyAIGCEditLoadingScene = this.d;
        if (unifyAIGCEditLoadingScene == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
            unifyAIGCEditLoadingScene = null;
        }
        if (!abstractC2274651Dts.isAdded(unifyAIGCEditLoadingScene)) {
            return;
        }
        C418750GNi c418750GNi = getState().LJIILLIIL;
        int i = c418750GNi.LIZIZ;
        List<AICreationInfiniAvatar> avatarList = c418750GNi.LIZJ;
        c418750GNi.getClass();
        Intrinsics.checkNotNullParameter(avatarList, "avatarList");
        C418750GNi c418750GNi2 = new C418750GNi(false, i, avatarList);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setAvatarState] state: ");
        sb.append(c418750GNi2);
        N0(StringBuilderCache.release(sb));
        setState(new ALambdaS893S0100000_9(c418750GNi2, 880));
        UnifyAIGCEditLoadingScene unifyAIGCEditLoadingScene2 = this.d;
        if (unifyAIGCEditLoadingScene2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
            unifyAIGCEditLoadingScene2 = null;
        }
        unifyAIGCEditLoadingScene2.LLJJIJIIJIL();
        setState(new ALambdaS893S0100000_9(this, 870));
        AbstractC2274651Dts abstractC2274651Dts2 = this.a;
        UnifyAIGCEditLoadingScene unifyAIGCEditLoadingScene3 = this.d;
        if (unifyAIGCEditLoadingScene3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
            unifyAIGCEditLoadingScene3 = null;
        }
        abstractC2274651Dts2.hide(unifyAIGCEditLoadingScene3);
        this.x = null;
        B0().lS0();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        Activity activity;
        InterfaceC418790GNm interfaceC418790GNmLS;
        List<C0GQE> listLIZJ;
        super.onDestroy();
        N0("[onDestroy]");
        String str = this.q;
        if (str != null && !Intrinsics.areEqual(str, this.p)) {
            C1G59.LJIILJJIL(C0GGY.LIZIZ, "UnifyAIGCEditLoadingUIComponent", "clearPendingDeletionATTask");
            B0().Za0(str, DraftDeleteFrom.AI_LOADING);
        }
        X8(null);
        if (ToolAigcTemplateSupportAsyncForSafe.LIZ()) {
            Activity activity2 = C2274291DtI.LJ(this);
            Intrinsics.checkNotNullParameter(activity2, "activity");
            WeakReference<Activity> weakReference = C418880GNv.LIZIZ;
            if (weakReference != null) {
                activity = weakReference.get();
            } else {
                activity = null;
            }
            if (Intrinsics.areEqual(activity, activity2)) {
                InterfaceC428450GkK interfaceC428450GkK = C418880GNv.LIZ;
                if (interfaceC428450GkK != null && (interfaceC418790GNmLS = interfaceC428450GkK.LS()) != null && (listLIZJ = interfaceC418790GNmLS.LIZJ()) != null) {
                    listLIZJ.clear();
                }
                C418880GNv.LIZ = null;
                ToolsUtilKt.LJI("AigcTemplateAsyncManager onDestroy");
            } else {
                ToolsUtilKt.LJI("AigcTemplateAsyncManager onDestroy not");
            }
        }
        ((InfiniWindowsPreviewApi) this.i.getValue(this, f13286J[3])).Q10().LIZ(this.F);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnifyAIGCEditLoadingUIComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(UnifyAIGCEditLoadingUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(UnifyAIGCEditLoadingUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(UnifyAIGCEditLoadingUIComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(UnifyAIGCEditLoadingUIComponent.class, "infiniGestureApi", "getInfiniGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(UnifyAIGCEditLoadingUIComponent.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(UnifyAIGCEditLoadingUIComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(UnifyAIGCEditLoadingUIComponent.class, "taskLogicApi", "getTaskLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditTaskLogicApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        f13286J = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        InterfaceC428450GkK interfaceC428450GkK;
        super.onCreate();
        s0(false);
        this.C.observe(this, new AObjectS282S0100000_9(this, 16));
        ((InfiniWindowsPreviewApi) this.i.getValue(this, f13286J[3])).Q10().observe(this, this.F);
        if (ToolAigcTemplateSupportAsyncForSafe.LIZ() && (interfaceC428450GkK = (InterfaceC428450GkK) findReadyComponent(this, InterfaceC428450GkK.class)) != null) {
            ObjectContainer diContainer = this.c;
            Intrinsics.checkNotNullParameter(diContainer, "diContainer");
            C418880GNv.LIZ = interfaceC428450GkK;
            C418880GNv.LIZIZ = new WeakReference<>(C2274291DtI.LJ(this));
            AIGCTemplateLoadingBusinessImpl aIGCTemplateLoadingBusinessImpl = new AIGCTemplateLoadingBusinessImpl(diContainer);
            aIGCTemplateLoadingBusinessImpl.c = this;
            InterfaceC418790GNm bridge = interfaceC428450GkK.LS();
            Intrinsics.checkNotNullParameter(bridge, "bridge");
            aIGCTemplateLoadingBusinessImpl.g = bridge;
            bridge.LIZIZ(aIGCTemplateLoadingBusinessImpl.LJIILJJIL());
            this.u = aIGCTemplateLoadingBusinessImpl;
        }
        if (EnableEditKitAudio.LIZ() && this.c.LIZLLL(AudioPlayComponent.class)) {
            whenReadyOrThrowInternal(this.c, AudioPlayComponent.class, new ALambdaS893S0100000_9(this, 871));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        C418690GNc c418690GNcLJIIIIZZ;
        C418820GNp c418820GNp;
        Function0<Unit> function0;
        C418690GNc c418690GNcLJIIIIZZ2;
        C417380GIb c417380GIb;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        C418690GNc c418690GNcLJIIIIZZ3;
        C418760GNj c418760GNj;
        Function0<? extends UnifyAIGCLoadingSceneType> function02;
        UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneTypeInvoke;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ;
        super.onResume();
        N0("[onResume]");
        if (jd1() == UnifyAIGCLoadingSceneDisplay.PROP && (aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(getCreationData())) != null && aigcLivePhotoInfoLJJIIJ.taskIsRunning()) {
            return;
        }
        InterfaceC418710GNe interfaceC418710GNe = this.v;
        if (interfaceC418710GNe != null && (c418690GNcLJIIIIZZ3 = interfaceC418710GNe.LJIIIIZZ()) != null && (c418760GNj = c418690GNcLJIIIIZZ3.LIZ) != null && (function02 = c418760GNj.LJFF) != null && (unifyAIGCLoadingSceneTypeInvoke = function02.invoke()) != null) {
            O0(unifyAIGCLoadingSceneTypeInvoke, gg());
        }
        InterfaceC418710GNe interfaceC418710GNe2 = this.v;
        if (interfaceC418710GNe2 != null && (c418690GNcLJIIIIZZ2 = interfaceC418710GNe2.LJIIIIZZ()) != null && (c417380GIb = c418690GNcLJIIIIZZ2.LIZLLL) != null && c417380GIb.LIZLLL && !this.I) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onResume] draft recover start query taskId: ");
            sb.append(this.p);
            N0(StringBuilderCache.release(sb));
            String str = this.p;
            if (str != null && str.length() != 0) {
                this.I = true;
                if (!u0() || (aiCreationEditModel = this.k.getAiCreationEditModel()) == null || (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) == null || aiCreationQueueInfo.getStatus() != -1) {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass2(str, null), 3, null);
                }
            }
        }
        InterfaceC418710GNe interfaceC418710GNe3 = this.v;
        if (interfaceC418710GNe3 != null && (c418690GNcLJIIIIZZ = interfaceC418710GNe3.LJIIIIZZ()) != null && (c418820GNp = c418690GNcLJIIIIZZ.LIZIZ) != null && (function0 = c418820GNp.LJ) != null) {
            function0.invoke();
        }
    }

    public final void N0(String str) {
        C1G59.LJIILJJIL(C0GGY.LIZIZ, "UnifyAIGCEditLoadingUIComponent", str);
    }

    @Override // X.InterfaceC417940GKf
    public final void O01(final boolean z) {
        View viewFindViewById;
        if (gg() && (viewFindViewById = this.a.findViewById(R.id.anp)) != null) {
            TimonTransmit.android_view_View_post(viewFindViewById, new Runnable() { // from class: X.0GNs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    View viewFindViewById2 = this.a.a.findViewById(R.id.anp);
                    if (viewFindViewById2 != null) {
                        if (z) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        viewFindViewById2.setVisibility(i);
                    }
                }
            });
        }
    }

    public final void T0(CharSequence charSequence) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setDescription] description: ");
        sb.append((Object) charSequence);
        N0(StringBuilderCache.release(sb));
        postState(new ALambdaS893S0100000_9(charSequence, 881));
    }

    public final void W0(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setNoticeBtnEnable] enable: ");
        sb.append(z);
        N0(StringBuilderCache.release(sb));
        postState(new ALambdaS20S0010000_9(z, 13));
    }

    @Override // X.InterfaceC417940GKf
    public final void X8(String str) {
        B0().X8(str);
        this.p = null;
        InterfaceC418710GNe interfaceC418710GNe = this.v;
        if (interfaceC418710GNe != null) {
            interfaceC418710GNe.LIZIZ(null);
        }
    }

    @Override // X.InterfaceC417940GKf
    public final void sK0(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setDeleteTaskId] deleteTaskId: ");
        sb.append(str);
        N0(StringBuilderCache.release(sb));
        this.q = str;
    }

    public final UnifyAIGCEditLoadingState E0(long j) {
        UnifyLoadingTimeConsumingModel unifyLoadingTimeConsumingModel;
        C418690GNc c418690GNcLJIIIIZZ;
        C417380GIb c417380GIb;
        InterfaceC418710GNe interfaceC418710GNe = this.v;
        if (interfaceC418710GNe == null || (c418690GNcLJIIIIZZ = interfaceC418710GNe.LJIIIIZZ()) == null || (c417380GIb = c418690GNcLJIIIIZZ.LIZLLL) == null || (unifyLoadingTimeConsumingModel = c417380GIb.LIZ) == null) {
            unifyLoadingTimeConsumingModel = new UnifyLoadingTimeConsumingModel(30000L, 30000L, 60000L, null, null, false);
        }
        return C0GO5.LJ(j, unifyLoadingTimeConsumingModel);
    }

    public final void V0(UnifyAIGCEditLoadingState unifyAIGCEditLoadingState) {
        boolean z = false;
        if (unifyAIGCEditLoadingState != null && unifyAIGCEditLoadingState.isLoadingState()) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setLoadingState] state: ");
        sb.append(unifyAIGCEditLoadingState);
        sb.append(", isLoadingState: ");
        sb.append(z);
        N0(StringBuilderCache.release(sb));
        if (!z) {
            B0().lS0();
        }
        postState(new ALambdaS39S0210000_9(unifyAIGCEditLoadingState, this, z, 13));
    }

    public final UnifyAIGCLoadingTopRightStatus t0(boolean z) {
        C418690GNc c418690GNcLJIIIIZZ;
        C418760GNj c418760GNj;
        Function0<Boolean> function0;
        InterfaceC418710GNe interfaceC418710GNe = this.v;
        if (interfaceC418710GNe != null && (c418690GNcLJIIIIZZ = interfaceC418710GNe.LJIIIIZZ()) != null && (c418760GNj = c418690GNcLJIIIIZZ.LIZ) != null && (function0 = c418760GNj.LJIJI) != null && function0.invoke().booleanValue()) {
            if (z && this.p != null) {
                return UnifyAIGCLoadingTopRightStatus.VISIBLE;
            }
            return UnifyAIGCLoadingTopRightStatus.ALPHA;
        }
        return UnifyAIGCLoadingTopRightStatus.GONE;
    }

    public final void Q0(UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay) {
        InterfaceC418710GNe interfaceC418710GNe;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setBusinessApi], display: ");
        sb.append(unifyAIGCLoadingSceneDisplay);
        N0(StringBuilderCache.release(sb));
        int i = C418340GLt.LIZIZ[unifyAIGCLoadingSceneDisplay.ordinal()];
        if (i != 1) {
            if (i == 2) {
                interfaceC418710GNe = this.u;
                if (interfaceC418710GNe == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("templateBusinessApi");
                    interfaceC418710GNe = null;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            interfaceC418710GNe = (InterfaceC418710GNe) this.s.getValue();
        }
        this.v = interfaceC418710GNe;
        if (this.d == null) {
            UnifyAIGCEditLoadingScene unifyAIGCEditLoadingScene = new UnifyAIGCEditLoadingScene();
            attachStateAndAction(unifyAIGCEditLoadingScene);
            this.d = unifyAIGCEditLoadingScene;
        }
    }

    public final void d1(C418330GLs c418330GLs) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[updateLoadingConfig] config: ");
        sb.append(c418330GLs);
        N0(StringBuilderCache.release(sb));
        C418330GLs c418330GLsLIZLLL = this.C.LIZLLL();
        if (c418330GLsLIZLLL == null) {
            c418330GLsLIZLLL = c418330GLs;
        }
        C694510R5y<C418330GLs> c694510R5y = this.C;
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
        c694510R5y.LJFF(C418330GLs.LIZ(c418330GLsLIZLLL, unifyAIGCLoadingSceneDisplay, aIGCLoadingEnum, str, unifyAIGCEditLoadingRetryState, aigcClickType, aICreationTaskInfo, function0, c416920GGh, 1048));
    }

    public final void s0(boolean z) {
        C723090SHw musicInfo;
        if (!mE()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeVolume open: ");
        sb.append(z);
        sb.append(" music: ");
        InterfaceC756950Tfu interfaceC756950TfuVd0 = vd0();
        if (interfaceC756950TfuVd0 != null) {
            musicInfo = interfaceC756950TfuVd0.getMusicInfo();
        } else {
            musicInfo = null;
        }
        sb.append(musicInfo);
        N0(StringBuilderCache.release(sb));
        if (this.c.LIZLLL(C0U8H.class)) {
            whenReadyOrThrowInternal(this.c, C0U8H.class, new ALambdaS80S0110000_9(this, z, 32));
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent$onResume$2", f = "UnifyAIGCEditLoadingUIComponent.kt", i = {}, l = {477}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent$onResume$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $taskId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$taskId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UnifyAIGCEditLoadingUIComponent.this.new AnonymousClass2(this.$taskId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Boolean boolInvoke;
            C417380GIb c417380GIb;
            C417370GIa c417370GIa;
            C0GPW c0gpwLJFF;
            C418690GNc c418690GNcLJIIIIZZ;
            C418760GNj c418760GNj;
            Function0<? extends UnifyAIGCLoadingSceneDisplay> function0;
            C418690GNc c418690GNcLJIIIIZZ2;
            C418690GNc c418690GNcLJIIIIZZ3;
            C418690GNc c418690GNcLJIIIIZZ4;
            C418700GNd c418700GNd;
            Function0<Boolean> function02;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C0GK0 c0gk0B0 = UnifyAIGCEditLoadingUIComponent.this.B0();
            String str = this.$taskId;
            Long lBoxLong = Boxing.boxLong(UnifyAIGCEditLoadingUIComponent.this.e);
            InterfaceC418710GNe interfaceC418710GNe = UnifyAIGCEditLoadingUIComponent.this.v;
            UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplayInvoke = null;
            if (interfaceC418710GNe != null && (c418690GNcLJIIIIZZ4 = interfaceC418710GNe.LJIIIIZZ()) != null && (c418700GNd = c418690GNcLJIIIIZZ4.LJ) != null && (function02 = c418700GNd.LIZ) != null) {
                boolInvoke = function02.invoke();
            } else {
                boolInvoke = null;
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(UnifyAIGCEditLoadingUIComponent.this.Ml());
            InterfaceC418710GNe interfaceC418710GNe2 = UnifyAIGCEditLoadingUIComponent.this.v;
            if (interfaceC418710GNe2 != null && (c418690GNcLJIIIIZZ3 = interfaceC418710GNe2.LJIIIIZZ()) != null) {
                c417380GIb = c418690GNcLJIIIIZZ3.LIZLLL;
            } else {
                c417380GIb = null;
            }
            InterfaceC418710GNe interfaceC418710GNe3 = UnifyAIGCEditLoadingUIComponent.this.v;
            if (interfaceC418710GNe3 != null && (c418690GNcLJIIIIZZ2 = interfaceC418710GNe3.LJIIIIZZ()) != null) {
                c417370GIa = c418690GNcLJIIIIZZ2.LIZJ;
            } else {
                c417370GIa = null;
            }
            InterfaceC418710GNe interfaceC418710GNe4 = UnifyAIGCEditLoadingUIComponent.this.v;
            if (interfaceC418710GNe4 != null) {
                c0gpwLJFF = interfaceC418710GNe4.LJFF();
            } else {
                c0gpwLJFF = null;
            }
            InterfaceC418710GNe interfaceC418710GNe5 = UnifyAIGCEditLoadingUIComponent.this.v;
            if (interfaceC418710GNe5 != null && (c418690GNcLJIIIIZZ = interfaceC418710GNe5.LJIIIIZZ()) != null && (c418760GNj = c418690GNcLJIIIIZZ.LIZ) != null && (function0 = c418760GNj.LJ) != null) {
                unifyAIGCLoadingSceneDisplayInvoke = function0.invoke();
            }
            c0gk0B0.I70(new C0GIZ(str, lBoxLong, boolInvoke, boolBoxBoolean, c417380GIb, c417370GIa, c0gpwLJFF, unifyAIGCLoadingSceneDisplayInvoke, new ALambdaS893S0100000_9(UnifyAIGCEditLoadingUIComponent.this, 872), new ALambdaS893S0100000_9(UnifyAIGCEditLoadingUIComponent.this, 873)));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0(C416630GFe c416630GFe) {
        String taskIdImpl;
        C418330GLs c418330GLs;
        AICreationTaskInfo aICreationTaskInfo;
        if (!c416630GFe.LIZ || ((aICreationTaskInfo = c416630GFe.LIZJ) != null && aICreationTaskInfo.getTaskStatus() == -1)) {
            if (((Boolean) ToolAigcTemplateLoadingOptimizeErrorCanApply.LIZ.getValue()).booleanValue() && jd1() == UnifyAIGCLoadingSceneDisplay.TEMPLATE) {
                InterfaceC418710GNe interfaceC418710GNe = this.v;
                if (interfaceC418710GNe != null) {
                    interfaceC418710GNe.LIZ(c416630GFe.LIZJ, c416630GFe.LIZLLL);
                    return;
                }
                return;
            }
            C416920GGh c416920GGhLIZIZ = null;
            C0GH0 c0gh0LIZIZ = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationQueueService().getRetryController().LIZIZ();
            AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = c416630GFe.LJ;
            if (aigcProcessTaskInfoResponse == null || (taskIdImpl = aigcProcessTaskInfoResponse.getTaskIdImpl()) == null) {
                taskIdImpl = "";
            }
            C416920GGh c416920GGhLIZIZ2 = c0gh0LIZIZ.LIZIZ(taskIdImpl);
            if (c416920GGhLIZIZ2 == null) {
                AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse2 = c416630GFe.LJ;
                if (aigcProcessTaskInfoResponse2 != null) {
                    c416920GGhLIZIZ = C416880GGd.LIZIZ(aigcProcessTaskInfoResponse2);
                }
            } else {
                c416920GGhLIZIZ = c416920GGhLIZIZ2;
            }
            C418330GLs c418330GLsLIZLLL = this.C.LIZLLL();
            if (c418330GLsLIZLLL != null) {
                c418330GLs = C418330GLs.LIZ(c418330GLsLIZLLL, null, AIGCLoadingEnum.AIGC_ERROR, null, UnifyAIGCEditLoadingRetryState.RETRY, null, null, null, c416920GGhLIZIZ, 1501);
            } else {
                c418330GLs = new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), UnifyAIGCEditLoadingRetryState.RETRY, (AigcClickType) (0 == true ? 1 : 0), (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), c416920GGhLIZIZ, 1501);
            }
            d1(c418330GLs);
            return;
        }
        AICreationTaskInfo aICreationTaskInfo2 = c416630GFe.LIZJ;
        if (aICreationTaskInfo2 != null && aICreationTaskInfo2.getTaskStatus() == 1) {
            C620802Nn.LIZ(new ALambdaS138S1200000_9(this, c416630GFe, "query", 14));
            return;
        }
        InfiniEditEffectData infiniEditEffectDataA0 = A0();
        if (infiniEditEffectDataA0 != null) {
            C418540GMn.LJJJJZI(infiniEditEffectDataA0, new ALambdaS482S0200000_9(this, c416630GFe, 217));
        }
        InterfaceC418710GNe interfaceC418710GNe2 = this.v;
        if (interfaceC418710GNe2 == null) {
            return;
        }
        interfaceC418710GNe2.LJIIL(c416630GFe);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(C416630GFe c416630GFe) {
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse;
        AigcProcessResponse aigcProcessResponse;
        String taskIdImpl;
        InterfaceC418710GNe interfaceC418710GNe;
        if (!gg()) {
            N0("connectWsCallback end when loading hide");
            c1();
            if (jd1() == UnifyAIGCLoadingSceneDisplay.TEMPLATE && (interfaceC418710GNe = this.v) != null) {
                interfaceC418710GNe.LJIIJJI(c416630GFe.LIZLLL);
                return;
            }
            return;
        }
        if (u0() && (((aigcProcessTaskInfoResponse = c416630GFe.LJ) != null && aigcProcessTaskInfoResponse.getTaskStatusImpl() == AiGenerationTaskStatusEnum.AiGenerationTaskStatusFailed.getValue()) || ((aigcProcessResponse = c416630GFe.LIZLLL) != null && aigcProcessResponse.getStatusCodeImpl() == AiGenerationTaskStatusEnum.AiGenerationTaskStatusFailed.getValue()))) {
            C416920GGh c416920GGhLIZIZ = null;
            C0GH0 c0gh0LIZIZ = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationQueueService().getRetryController().LIZIZ();
            AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse2 = c416630GFe.LJ;
            if (aigcProcessTaskInfoResponse2 == null || (taskIdImpl = aigcProcessTaskInfoResponse2.getTaskIdImpl()) == null) {
                taskIdImpl = "";
            }
            C416920GGh c416920GGhLIZIZ2 = c0gh0LIZIZ.LIZIZ(taskIdImpl);
            if (c416920GGhLIZIZ2 == null) {
                AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse3 = c416630GFe.LJ;
                if (aigcProcessTaskInfoResponse3 != null) {
                    c416920GGhLIZIZ = C416880GGd.LIZIZ(aigcProcessTaskInfoResponse3);
                }
            } else {
                c416920GGhLIZIZ = c416920GGhLIZIZ2;
            }
            d1(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), UnifyAIGCEditLoadingRetryState.RETRY, (AigcClickType) (0 == true ? 1 : 0), (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), c416920GGhLIZIZ, 1501));
            return;
        }
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse4 = c416630GFe.LJ;
        if (aigcProcessTaskInfoResponse4 != null && aigcProcessTaskInfoResponse4.getTaskStatusImpl() == 1) {
            if (AigcUgcFusionMainConfig.LIZ() && jd1() == UnifyAIGCLoadingSceneDisplay.PROP) {
                Integer waitMinutesImpl = c416630GFe.LJ.getWaitMinutesImpl();
                if (waitMinutesImpl == null || waitMinutesImpl.intValue() > 0 || StringExtKt.isNotNullOrEmpty(c416630GFe.LJ.getWaitTimeTipImpl())) {
                    C620802Nn.LIZ(new ALambdaS138S1200000_9(this, c416630GFe, "connect", 14));
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC418710GNe interfaceC418710GNe2 = this.v;
        if (interfaceC418710GNe2 != null) {
            interfaceC418710GNe2.LJIIIZ(c416630GFe);
        }
    }

    public final void U0(UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, C416920GGh c416920GGh) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setLoadingRetryState] state: ");
        sb.append(unifyAIGCEditLoadingRetryState);
        N0(StringBuilderCache.release(sb));
        postState(new ALambdaS482S0200000_9(unifyAIGCEditLoadingRetryState, c416920GGh, 218));
    }

    public final void Z0(UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneType, Function0<Unit> function0) {
        C0U93 c0u93LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showEditWhenExit] type: ");
        sb.append(unifyAIGCLoadingSceneType);
        N0(StringBuilderCache.release(sb));
        hide();
        s0(true);
        if (unifyAIGCLoadingSceneType == null) {
            unifyAIGCLoadingSceneType = UnifyAIGCLoadingSceneType.AIGC_IMMERSIVE;
        }
        O0(unifyAIGCLoadingSceneType, false);
        InterfaceC767530Twy interfaceC767530TwyD0 = D0();
        if (interfaceC767530TwyD0 != null && (c0u93LJFF = C768780Tyz.LJFF(interfaceC767530TwyD0)) != null) {
            c0u93LJFF.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.UnifyAIGCLoading);
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC417940GKf
    public final void a61(AigcClickType aigcClickType, InterfaceC2397861In7 interfaceC2397861In7) {
        C418690GNc c418690GNcLJIIIIZZ;
        C418820GNp c418820GNp;
        Function2<AigcClickType, Function0<Unit>, Unit> function2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[clickNoticeBtn] clickType: ");
        sb.append(aigcClickType);
        sb.append(", dialogAbility: ");
        sb.append(interfaceC2397861In7);
        N0(StringBuilderCache.release(sb));
        InterfaceC418710GNe interfaceC418710GNe = this.v;
        if (interfaceC418710GNe != null && (c418690GNcLJIIIIZZ = interfaceC418710GNe.LJIIIIZZ()) != null && (c418820GNp = c418690GNcLJIIIIZZ.LIZIZ) != null && (function2 = c418820GNp.LIZIZ) != null) {
            function2.invoke(aigcClickType, AFLambdaS305S0000000_9.get$arr$(760));
        }
    }

    public final void X0(UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setRetryBtnState] state: ");
        sb.append(unifyAIGCEditLoadingRetryState);
        sb.append(", msg: ");
        sb.append(str);
        N0(StringBuilderCache.release(sb));
        V0(UnifyAIGCEditLoadingState.ERROR);
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState2 = UnifyAIGCEditLoadingRetryState.NULL;
        if (unifyAIGCEditLoadingRetryState != unifyAIGCEditLoadingRetryState2 && unifyAIGCEditLoadingRetryState != UnifyAIGCEditLoadingRetryState.PROGRESSING) {
            if (unifyAIGCEditLoadingRetryState == null) {
                unifyAIGCEditLoadingRetryState = UnifyAIGCEditLoadingRetryState.RETRY;
            }
            U0(unifyAIGCEditLoadingRetryState, null);
        } else {
            U0(unifyAIGCEditLoadingRetryState2, null);
        }
        if (str == null || str.length() == 0) {
            str = C2274291DtI.LJ(this).getString(R.string.__res_0x7f11b4ee);
        }
        Intrinsics.checkNotNull(str);
        T0(str);
    }

    public final void g1(Long l, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[updateMsgForUploadWaitingTime] waitingTimeTip: ");
        sb.append(str);
        sb.append(", waitingTime: ");
        sb.append(l);
        sb.append(", lastWaitingTime: ");
        sb.append(this.w);
        N0(StringBuilderCache.release(sb));
        if (l != null) {
            long jLongValue = l.longValue();
            long j = this.w;
            if (jLongValue < j || j == 0) {
                if (l.longValue() >= 3600000) {
                    long j2 = 60;
                    String string = C2274291DtI.LJ(this).getString(R.string.__res_0x7f11b4ec, Long.valueOf(((l.longValue() / 1000) / j2) / j2));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    T0(string);
                } else {
                    b1(l, str);
                }
            }
            this.w = l.longValue();
            return;
        }
        b1(l, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h1(java.lang.String r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent$updateTerminatedTaskInfo$1
            if (r0 == 0) goto L30
            r3 = r9
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent$updateTerminatedTaskInfo$1 r3 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent$updateTerminatedTaskInfo$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L30
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r6 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r3.label
            r5 = 0
            r0 = 1
            if (r1 == 0) goto L3e
            if (r1 != r0) goto L36
            java.lang.Object r4 = r3.L$2
            kotlinx.coroutines.sync.Mutex r4 = (kotlinx.coroutines.sync.Mutex) r4
            java.lang.Object r8 = r3.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r3 = r3.L$0
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent r3 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent) r3
            kotlin.ResultKt.throwOnFailure(r6)
            goto L58
        L30:
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent$updateTerminatedTaskInfo$1 r3 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent$updateTerminatedTaskInfo$1
            r3.<init>(r7, r9)
            goto L12
        L36:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3e:
            kotlin.ResultKt.throwOnFailure(r6)
            if (r8 != 0) goto L46
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L46:
            kotlinx.coroutines.sync.Mutex r4 = r7.f13288t
            r3.L$0 = r7
            r3.L$1 = r8
            r3.L$2 = r4
            r3.label = r0
            java.lang.Object r0 = r4.lock(r5, r3)
            if (r0 != r2) goto L57
            return r2
        L57:
            r3 = r7
        L58:
            java.lang.String r0 = r3.q     // Catch: java.lang.Throwable -> L74
            if (r0 == 0) goto L6e
            X.0Tsv r0 = X.C2268221DjV.LIZ()     // Catch: java.lang.Throwable -> L74
            com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl r2 = r0.LJJLIL()     // Catch: java.lang.Throwable -> L74
            kotlin.jvm.internal.ALambdaS135S1100000_9 r1 = new kotlin.jvm.internal.ALambdaS135S1100000_9     // Catch: java.lang.Throwable -> L74
            r0 = 60
            r1.<init>(r3, r8, r0)     // Catch: java.lang.Throwable -> L74
            r2.updateTaskInfo(r1)     // Catch: java.lang.Throwable -> L74
        L6e:
            r4.unlock(r5)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L74:
            r0 = move-exception
            r4.unlock(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent.h1(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b1(Long l, String str) {
        String strLIZJ;
        CharSequence charSequenceFromHtml;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[transferSubtitle] waitingTimeTip: ");
        sb.append(str);
        sb.append(", waitingTime: ");
        sb.append(l);
        N0(StringBuilderCache.release(sb));
        if (StringExtKt.isNotNullOrEmpty(str)) {
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNullParameter(str, "str");
            if (Build.VERSION.SDK_INT >= 24) {
                charSequenceFromHtml = Html.fromHtml(str, 63);
                Intrinsics.checkNotNull(charSequenceFromHtml);
            } else {
                charSequenceFromHtml = Html.fromHtml(str);
                Intrinsics.checkNotNull(charSequenceFromHtml);
            }
            T0(charSequenceFromHtml);
            return;
        }
        if (l != null && l.longValue() > 0) {
            strLIZJ = C0GO5.LIZJ((int) l.longValue());
        } else if (((C418770GNk) getState()).LIZJ > 0) {
            strLIZJ = C0GO5.LIZJ((int) ((C418770GNk) getState()).LIZJ);
        } else {
            strLIZJ = "";
        }
        Activity activityLJ = C2274291DtI.LJ(this);
        boolean z = ((C418770GNk) getState()).LJIIL;
        String strLIZLLL = C0GO5.LIZLLL(activityLJ, strLIZJ, z);
        if (strLIZLLL.length() <= 0) {
            return;
        }
        T0(strLIZLLL);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void O0(com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneType r5, boolean r6) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent.O0(com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneType, boolean):void");
    }

    @Override // X.InterfaceC417940GKf
    public final void RC0(final String str, UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setTaskId] taskId: ");
        sb.append(str);
        sb.append(", display: ");
        sb.append(unifyAIGCLoadingSceneDisplay);
        N0(StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            if (unifyAIGCLoadingSceneDisplay != null) {
                Q0(unifyAIGCLoadingSceneDisplay);
            }
            this.p = str;
            InterfaceC418710GNe interfaceC418710GNe = this.v;
            if (interfaceC418710GNe != null) {
                interfaceC418710GNe.LIZIZ(str);
            }
            if (str == null) {
                str = "";
            }
            new Object(str) { // from class: X.01Zj
                public final String LIZ;
                public final int LIZIZ;

                public final Object[] LIZ() {
                    return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C396801Zj) {
                        return CheckNpe.checkEqual(((C396801Zj) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("UnifyAIGCTaskModel:%s,%s", LIZ());
                }

                {
                    Intrinsics.checkNotNullParameter(str, "taskId");
                    this.LIZ = str;
                    this.LIZIZ = 0;
                }
            };
            if (this.d == null) {
                UnifyAIGCEditLoadingScene unifyAIGCEditLoadingScene = new UnifyAIGCEditLoadingScene();
                attachStateAndAction(unifyAIGCEditLoadingScene);
                this.d = unifyAIGCEditLoadingScene;
            }
            if (z) {
                if (gg()) {
                    W0(true);
                    return;
                }
                return;
            } else {
                UnifyAIGCEditLoadingScene unifyAIGCEditLoadingScene2 = this.d;
                if (unifyAIGCEditLoadingScene2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
                    unifyAIGCEditLoadingScene2 = null;
                }
                SceneExtensionsKt.LIZJ(unifyAIGCEditLoadingScene2, new Runnable() { // from class: X.0GNg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Boolean boolInvoke;
                        C418690GNc c418690GNcLJIIIIZZ;
                        C418760GNj c418760GNj;
                        Function0<Boolean> function0;
                        if (this.a.gg()) {
                            boolean z2 = true;
                            this.a.W0(true);
                            UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent = this.a;
                            UnifyAIGCEditLoadingState unifyAIGCEditLoadingState = unifyAIGCEditLoadingUIComponent.getState().LJ;
                            if (unifyAIGCEditLoadingState == null || !unifyAIGCEditLoadingState.isLoadingState()) {
                                z2 = false;
                            }
                            UnifyAIGCLoadingTopRightStatus unifyAIGCLoadingTopRightStatusT0 = unifyAIGCEditLoadingUIComponent.t0(z2);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[setTopRightBtnStatus] show: ");
                            sb2.append(unifyAIGCLoadingTopRightStatusT0);
                            sb2.append(", topRightBtnEnable: ");
                            InterfaceC418710GNe interfaceC418710GNe2 = unifyAIGCEditLoadingUIComponent.v;
                            Boolean boolValueOf = null;
                            if (interfaceC418710GNe2 != null && (c418690GNcLJIIIIZZ = interfaceC418710GNe2.LJIIIIZZ()) != null && (c418760GNj = c418690GNcLJIIIIZZ.LIZ) != null && (function0 = c418760GNj.LJIJI) != null) {
                                boolInvoke = function0.invoke();
                            } else {
                                boolInvoke = null;
                            }
                            sb2.append(boolInvoke);
                            sb2.append(", taskId: ");
                            sb2.append(unifyAIGCEditLoadingUIComponent.p);
                            sb2.append(", loadingState: ");
                            UnifyAIGCEditLoadingState unifyAIGCEditLoadingState2 = unifyAIGCEditLoadingUIComponent.getState().LJ;
                            if (unifyAIGCEditLoadingState2 != null) {
                                boolValueOf = Boolean.valueOf(unifyAIGCEditLoadingState2.isLoadingState());
                            }
                            sb2.append(boolValueOf);
                            unifyAIGCEditLoadingUIComponent.N0(StringBuilderCache.release(sb2));
                            unifyAIGCEditLoadingUIComponent.postState(new ALambdaS893S0100000_9(unifyAIGCLoadingTopRightStatusT0, 883));
                        }
                    }
                });
                return;
            }
        }
        this.p = str;
    }

    public UnifyAIGCEditLoadingUIComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, C418320GLr initData) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.a = parentScene;
        this.b = R.id.adi;
        this.c = diContainer;
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC756950Tfu.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.j = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.k = initData.LIZ;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 390));
        this.f13287m = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.n = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.o = C680170QfM.LIZ(diContainer, C0GK0.class);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 391));
        this.f13288t = MutexKt.Mutex$default(false, 1, null);
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(761));
        this.C = new C694510R5y<>();
        this.D = new ALambdaS840S0100000_9(this, 389);
        this.E = new ALambdaS840S0100000_9(this, 395);
        this.F = new AObjectS282S0100000_9(this, 31);
        this.H = new C417680GJf(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0099  */
    @Override // X.InterfaceC417940GKf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object KK(com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay r15, com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse r16, com.ss.android.ugc.effectmanager.effect.model.Effect r17, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent.KK(com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay, com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse, com.ss.android.ugc.effectmanager.effect.model.Effect, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void F0(final com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent r27, final java.lang.String r28, com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo r29, kotlin.jvm.functions.Function0 r30, int r31) {
        /*
            Method dump skipped, instructions count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent.F0(com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent, java.lang.String, com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo, kotlin.jvm.functions.Function0, int):void");
    }
}
