package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C0GGY;
import X.C0GHL;
import X.C0GHU;
import X.C0GJ3;
import X.C0GJI;
import X.C0GJP;
import X.C0GJW;
import X.C0GKS;
import X.C0GKT;
import X.C0GKU;
import X.C0GKV;
import X.C0GKW;
import X.C0GKX;
import X.C0GLV;
import X.C0GN0;
import X.C0GN6;
import X.C0SH7;
import X.C0U8H;
import X.C1748690vUu;
import X.C1776250wDM;
import X.C1FDV;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C416440GEl;
import X.C416920GGh;
import X.C417040GGt;
import X.C417830GJu;
import X.C417920GKd;
import X.C418320GLr;
import X.C418330GLs;
import X.C418540GMn;
import X.C419430GPy;
import X.C676260QXt;
import X.C677850Qbc;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C694510R5y;
import X.C722540SFt;
import X.C723090SHw;
import X.C725320SQl;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC417940GKf;
import X.InterfaceC418000GKl;
import X.InterfaceC418070GKs;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC762870TpS;
import Y.AConsumerS97S0100000_9;
import Y.AObjectS282S0100000_9;
import android.app.Activity;
import android.app.Application;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.ProcessType;
import com.ss.android.ugc.aweme.aigc.AIGCErrorType;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionOptimizeTransition;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.AIGCRenderStrategy;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.AICreationAddEnable;
import com.ss.android.ugc.aweme.property.AiCreationFixLoadMusicConfig;
import com.ss.android.ugc.aweme.property.AiFixLivePhotoDurationBugFix;
import com.ss.android.ugc.aweme.property.AigcEnableEffectInheritance;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitor;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SaveLocalMedias;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipAIResultType;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.AIProcessResultForRetryHandler;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.RetryManager;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.InfiniSlideGroupComponent;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.PublishModel;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS130S0400000_9;
import kotlin.jvm.internal.ALambdaS138S1200000_9;
import kotlin.jvm.internal.ALambdaS1S1310000_9;
import kotlin.jvm.internal.ALambdaS20S0010000_9;
import kotlin.jvm.internal.ALambdaS361S0000000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes2.dex */
public final class InfiniAICreationComponent2 extends LogicComponent<InterfaceC418070GKs> implements InterfaceC418070GKs, InterfaceC680210QfQ, CoroutineScope, InterfaceC762870TpS, InterfaceC1882870yzK {

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13271X;
    public final Lazy A;
    public String B;
    public Effect C;
    public int D;
    public int E;
    public final CopyOnWriteArrayList<SlipEffect.SlipAIResult> F;
    public final HashMap<Integer, AICreationSlotState> G;
    public final HashMap<Integer, Integer> H;
    public final HashMap<Integer, String> I;

    /* renamed from: J, reason: collision with root package name */
    public final HashMap<Integer, Integer> f13272J;
    public final AtomicBoolean K;
    public final Lazy L;
    public final Lazy M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public final CompositeDisposable f13273O;
    public final Lazy P;
    public final String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public Long V;
    public final C679470QeE W;
    public final ObjectContainer a;
    public final C418320GLr b;
    public final EditPageSlideEffectMobModel c;
    public final CoroutineContext d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final Lazy g;
    public final C680160QfL h;
    public final C680160QfL i;
    public boolean j;
    public final C680150QfK k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13274m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C692300Qyv<Boolean> p;
    public final C694510R5y<C0GKX> q;
    public final C694510R5y<C0GKX> r;
    public final C694510R5y<Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final C694510R5y<String> f13275t;
    public final C694510R5y<Effect> u;
    public final C694510R5y<Unit> v;
    public final C680150QfK w;
    public boolean x;
    public boolean y;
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

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    public static final class EffectDownloadException extends Exception {
        public final int errorCode;
        public final String errorMsg;

        public final int getErrorCode() {
            return this.errorCode;
        }

        public final String getErrorMsg() {
            return this.errorMsg;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EffectDownloadException(int i, String errorMsg, Throwable th) {
            super(th);
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            this.errorCode = i;
            this.errorMsg = errorMsg;
        }
    }

    @Override // X.InterfaceC418070GKs
    public final C694510R5y LJIIJ() {
        return this.u;
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.W;
    }

    @Override // X.InterfaceC418070GKs
    public final C694510R5y a4() {
        return this.v;
    }

    @Override // X.InterfaceC418070GKs
    public final C692300Qyv<Boolean> b5() {
        return this.p;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.Q;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final InterfaceC741680SwN A0() {
        return (InterfaceC741680SwN) this.g.getValue();
    }

    public final InfiniMusicPreloadApi B0() {
        return (InfiniMusicPreloadApi) this.l.getValue(this, f13271X[6]);
    }

    public final C0GKW D0() {
        return (C0GKW) this.n.getValue(this, f13271X[8]);
    }

    public final InterfaceC417940GKf E0() {
        return (InterfaceC417940GKf) this.o.getValue(this, f13271X[9]);
    }

    public final C0GKU F0() {
        return (C0GKU) this.i.getValue(this, f13271X[3]);
    }

    @Override // X.InterfaceC418100GKv
    public final void clearEffectCache() {
        C0GKU c0gkuF0 = F0();
        if (c0gkuF0 != null) {
            c0gkuF0.clearEffectCache();
        }
    }

    public final CreationData getCreationData() {
        return (CreationData) this.w.getValue(this, f13271X[10]);
    }

    @Override // X.InterfaceC418070GKs
    public final SlipEffect.SlipAIResult getSelectedData() {
        return (SlipEffect.SlipAIResult) CollectionsKt___CollectionsKt.getOrNull(this.F, this.E);
    }

    @Override // X.InterfaceC418070GKs
    public final AICreationSlotState r0() {
        return this.G.get(Integer.valueOf(this.E));
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.f.getValue(this, f13271X[1]);
    }

    public final void I50() {
        if (this.a.LIZLLL(InfiniSaveDraftApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniSaveDraftApi.class, new ALambdaS361S0000000_9(5));
        }
    }

    @Override // X.InterfaceC418070GKs
    public final boolean Y0() {
        AIGCUGCLORAData ugcLoraData;
        Boolean boolIsLoraUGC;
        AICreationEditModel aiCreationEditModel = this.c.getAiCreationEditModel();
        if (aiCreationEditModel != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null && (boolIsLoraUGC = ugcLoraData.isLoraUGC()) != null) {
            return boolIsLoraUGC.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC418070GKs
    public final SlipAIResultType v0() {
        SlipEffect.SlipAIResult slipAIResult = (SlipEffect.SlipAIResult) CollectionsKt___CollectionsKt.getOrNull(this.F, this.E);
        if (slipAIResult != null) {
            return slipAIResult.getType();
        }
        return null;
    }

    public final void I0() {
        C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "aigc_unify", "loopMusic music");
        C723090SHw musicInfo = getCreationData().getEditorData().getAudioData().getMusicInfo();
        if (musicInfo != null) {
            ((C0SH7) this.k.getValue(this, f13271X[5])).LJJLIIIJJI(InfiniMusicPlayInfo.copy$default(musicInfo.LIZJ, 0L, 0L, false, false, 0, 31, null));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C1FDV.LJ = null;
        if (!this.f13273O.isDisposed()) {
            this.f13273O.dispose();
        }
        C0GKS.LIZIZ.clear();
        C0GKS.LIZJ.clear();
        C0GKS.LIZLLL.clear();
        C0GKS.LJFF.clear();
        C0GKS.LJ.clear();
        C0GKS.LJI.clear();
        C0GKS.LJII.clear();
    }

    @Override // X.InterfaceC418070GKs
    public final void Yi() {
        String postFirstFramePath;
        InfiniClipOriginalData infiniClipOriginalData;
        AICreationEditModel aiCreationEditModel = this.c.getAiCreationEditModel();
        if (aiCreationEditModel != null && (postFirstFramePath = aiCreationEditModel.getPostFirstFramePath()) != null && StringExtKt.isNotNullOrEmpty(postFirstFramePath) && FileUtils.LIZ(postFirstFramePath) && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) A0().getData().getOriginDataList())) != null && !Intrinsics.areEqual(infiniClipOriginalData.getOriginResourcePath(), postFirstFramePath)) {
            ((MultiModeAIGCEditUpdateHelper) this.L.getValue()).LJFF(postFirstFramePath, C0GJW.LIZ(getCreationData()), C0GJW.LIZLLL(getCreationData()));
        }
    }

    @Override // X.InterfaceC418100GKv
    public final void wh() {
        C0GKU c0gkuF0;
        AICreationQueueInfo aiCreationQueueInfo;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo2;
        C1G59.LJIILJJIL(C416440GEl.LIZIZ, "effectCache", "saveOrDropModify: dropModify");
        if (!getCreationData().realFromDraft() || ((aiCreationEditModel = this.c.getAiCreationEditModel()) != null && (aiCreationQueueInfo2 = aiCreationEditModel.getAiCreationQueueInfo()) != null && aiCreationQueueInfo2.isInProgress())) {
            AICreationEditModel aiCreationEditModel2 = this.c.getAiCreationEditModel();
            if ((aiCreationEditModel2 != null && (aiCreationQueueInfo = aiCreationEditModel2.getAiCreationQueueInfo()) != null && aiCreationQueueInfo.isInProgress()) || (c0gkuF0 = F0()) == null) {
                return;
            }
            c0gkuF0.clearEffectCache();
            return;
        }
        C0GKU c0gkuF02 = F0();
        if (c0gkuF02 == null) {
            return;
        }
        c0gkuF02.zd1();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAICreationComponent2.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAICreationComponent2.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAICreationComponent2.class, "editAIStickerGuideApi", "getEditAIStickerGuideApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniEditAIStickerGuideApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniAICreationComponent2.class, "unifyEffectApi", "getUnifyEffectApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditEffectApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniAICreationComponent2.class, "infiniSlideGroupComponent", "getInfiniSlideGroupComponent()Lcom/ss/android/ugc/aweme/tools/infini/effect/slide/refactor/InfiniSlideGroupComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniAICreationComponent2.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniAICreationComponent2.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniAICreationComponent2.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniAICreationComponent2.class, "unifyAIGCBottomApi", "getUnifyAIGCBottomApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/bottom/UnifyAIGCEditBottomSlideApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniAICreationComponent2.class, "unifyAIGCLoadingApi", "getUnifyAIGCLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniAICreationComponent2.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl11);
        f13271X = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y c694510R5yFg0;
        C694510R5y c694510R5yTU0;
        C694510R5y c694510R5yM30;
        C694510R5y c694510R5yAw;
        C694510R5y c694510R5yT41;
        C694510R5y c694510R5yQV0;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        String taskId;
        IExternalService orNull;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        AICreationTaskInfo aICreationTaskInfo;
        String str;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        AICreationEditModel aiCreationEditModel2;
        String str2;
        super.onCreate();
        if (AigcEnableEffectInheritance.LIZ() && (editPageSlideEffectMobModel = this.c) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null && (taskId = aiCreationQueueInfo.getTaskId()) != null && (orNull = IExternalService.Companion.getOrNull()) != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null && (aICreationTaskInfo = iAICreationQueueServiceAiCreationQueueService.getAICreationTaskInfo(taskId)) != null && (str = aICreationTaskInfo.LJIILL) != null && str.length() != 0 && (editPageSlideEffectMobModel2 = this.c) != null && (aiCreationEditModel2 = editPageSlideEffectMobModel2.getAiCreationEditModel()) != null) {
            if (aICreationTaskInfo != null) {
                str2 = aICreationTaskInfo.LJIILL;
            } else {
                str2 = null;
            }
            aiCreationEditModel2.setEffectExtra(str2);
        }
        C1FDV.LIZJ = null;
        C0GKU c0gkuF0 = F0();
        if (c0gkuF0 != null && (c694510R5yQV0 = c0gkuF0.qV0()) != null) {
            c694510R5yQV0.observe(this, new AObjectS282S0100000_9(this, 27));
        }
        C0GKU c0gkuF02 = F0();
        if (c0gkuF02 != null && (c694510R5yT41 = c0gkuF02.T41()) != null) {
            c694510R5yT41.observe(this, new AObjectS282S0100000_9(this, 28));
        }
        C0GKU c0gkuF03 = F0();
        if (c0gkuF03 != null && (c694510R5yAw = c0gkuF03.Aw()) != null) {
            c694510R5yAw.observe(this, new AObjectS282S0100000_9(this, 29));
        }
        C0GKU c0gkuF04 = F0();
        if (c0gkuF04 != null && (c694510R5yM30 = c0gkuF04.M30()) != null) {
            c694510R5yM30.observe(this, new AObjectS282S0100000_9(this, 30));
        }
        C0GKW c0gkwD0 = D0();
        if (c0gkwD0 != null && (c694510R5yTU0 = c0gkwD0.TU0()) != null) {
            c694510R5yTU0.observe(this, new AObjectS282S0100000_9(this, 44));
        }
        C0GKW c0gkwD02 = D0();
        if (c0gkwD02 != null && (c694510R5yFg0 = c0gkwD02.fg0()) != null) {
            c694510R5yFg0.observe(this, new AObjectS282S0100000_9(this, 26));
        }
        if (this.a.LIZLLL(InfiniNextApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniNextApi.class, new ALambdaS893S0100000_9(this, 818));
        }
    }

    public final void t0() {
        ArrayList<AVChallenge> challenges;
        String text;
        String strReplaceFirst$default;
        String text2;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        StickerInfo stickerInfo;
        InfiniPackData data2;
        InfiniEditEffectData editPageEffectData2;
        InfiniPackData data3;
        InfiniEditEffectData editPageEffectData3;
        String mStickerID;
        InfiniPackData data4;
        InfiniEditEffectData editPageEffectData4;
        StickerInfo stickerInfo2;
        InfiniPackData data5;
        InfiniEditEffectData editPageEffectData5;
        int i = this.E;
        if (i >= 0 && i < this.F.size()) {
            String str = "";
            if (this.F.get(this.E).getType() != SlipAIResultType.ORIGINAL && this.G.get(Integer.valueOf(this.E)) == AICreationSlotState.SUCCESS) {
                InterfaceC741680SwN interfaceC741680SwNA0 = A0();
                if (interfaceC741680SwNA0 != null && (data3 = interfaceC741680SwNA0.getData()) != null && (editPageEffectData3 = data3.getEditPageEffectData()) != null && (mStickerID = editPageEffectData3.getMStickerID()) != null && mStickerID.length() == 0) {
                    C1G59.LJIILJJIL(ToolsLogBusiness.InfiniBusinessRoot.LIZIZ, "aigc_unify", "sticker empty append");
                    InterfaceC741680SwN interfaceC741680SwNA02 = A0();
                    if (interfaceC741680SwNA02 != null && (data5 = interfaceC741680SwNA02.getData()) != null && (editPageEffectData5 = data5.getEditPageEffectData()) != null) {
                        String effectListString = this.c.getEffectListString();
                        if (effectListString != null) {
                            str = effectListString;
                        }
                        editPageEffectData5.setMStickerID(str);
                    }
                    InterfaceC741680SwN interfaceC741680SwNA03 = A0();
                    if (interfaceC741680SwNA03 != null && (data4 = interfaceC741680SwNA03.getData()) != null && (editPageEffectData4 = data4.getEditPageEffectData()) != null && (stickerInfo2 = editPageEffectData4.getStickerInfo()) != null) {
                        stickerInfo2.setPropSource("aigc");
                        return;
                    }
                    return;
                }
                return;
            }
            C1G59.LJIILJJIL(ToolsLogBusiness.InfiniBusinessRoot.LIZIZ, "aigc_unify", "current origin or not success, remove sticker id");
            InterfaceC741680SwN interfaceC741680SwNA04 = A0();
            if (interfaceC741680SwNA04 != null && (data2 = interfaceC741680SwNA04.getData()) != null && (editPageEffectData2 = data2.getEditPageEffectData()) != null) {
                editPageEffectData2.setMStickerID("");
            }
            InterfaceC741680SwN interfaceC741680SwNA05 = A0();
            if (interfaceC741680SwNA05 != null && (data = interfaceC741680SwNA05.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (stickerInfo = editPageEffectData.getStickerInfo()) != null) {
                stickerInfo.setPropSource("");
            }
            ChallengeCenter challengeCenter = getCreationData().getEditChallengeModel().getChallengeCenter();
            if (challengeCenter != null && (challenges = challengeCenter.getChallenges(IChallengeCenter.Type.EDIT_EFFECT)) != null) {
                Iterator<AVChallenge> it = challenges.iterator();
                while (it.hasNext()) {
                    AVChallenge next = it.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("applyChallenge: original text = ");
                    PublishModel publishModel = getCreationData().getPublishModel();
                    String text3 = null;
                    if (publishModel != null) {
                        text = publishModel.getText();
                    } else {
                        text = null;
                    }
                    sb.append(text);
                    StringBuilderCache.release(sb);
                    PublishModel publishModel2 = getCreationData().getPublishModel();
                    if (publishModel2 != null) {
                        PublishModel publishModel3 = getCreationData().getPublishModel();
                        if (publishModel3 != null && (text2 = publishModel3.getText()) != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append('#');
                            sb2.append(next.challengeName);
                            strReplaceFirst$default = StringsKt__StringsJVMKt.replaceFirst$default(text2, StringBuilderCache.release(sb2), "", false, 4, (Object) null);
                        } else {
                            strReplaceFirst$default = null;
                        }
                        publishModel2.setText(strReplaceFirst$default);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("applyChallenge: replaced text = ");
                    PublishModel publishModel4 = getCreationData().getPublishModel();
                    if (publishModel4 != null) {
                        text3 = publishModel4.getText();
                    }
                    sb3.append(text3);
                    StringBuilderCache.release(sb3);
                }
            }
            ChallengeCenter challengeCenter2 = getCreationData().getEditChallengeModel().getChallengeCenter();
            if (challengeCenter2 != null) {
                challengeCenter2.removeChallenge(IChallengeCenter.Type.EDIT_EFFECT);
            }
            this.S = true;
        }
    }

    @Override // X.InterfaceC418070GKs
    public final void w6() {
        AICreationQueueInfo aiCreationQueueInfo;
        List<AigcMedia> asyncGeneratedResult;
        AigcMedia aigcMedia;
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        AICreationEditModel aiCreationEditModel = this.c.getAiCreationEditModel();
        if (aiCreationEditModel != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null && (asyncGeneratedResult = aiCreationQueueInfo.getAsyncGeneratedResult()) != null && (aigcMedia = (AigcMedia) CollectionsKt___CollectionsKt.firstOrNull((List) asyncGeneratedResult)) != null && FileUtils.LIZ(aigcMedia.getPath())) {
            if (((Boolean) AiFixLivePhotoDurationBugFix.LIZ.getValue()).booleanValue()) {
                if (this.c.isAICreationProp()) {
                    UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                    if (UnifyAIGCEffectConfig.LJIIJ(getCreationData()) == AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto) {
                        return;
                    }
                } else {
                    return;
                }
            }
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) A0().getData().getOriginDataList());
            if (infiniClipOriginalData != null && !Intrinsics.areEqual(infiniClipOriginalData.getOriginResourcePath(), aigcMedia.getPath())) {
                MultiModeAIGCEditUpdateHelper multiModeAIGCEditUpdateHelper = (MultiModeAIGCEditUpdateHelper) this.L.getValue();
                String postImagePath = aigcMedia.getPath();
                multiModeAIGCEditUpdateHelper.getClass();
                Intrinsics.checkNotNullParameter(postImagePath, "postImagePath");
                AigcMedia aigcMedia2 = new AigcMedia("image", postImagePath, null, null, null, null, null);
                ClipComposer clipComposerLIZ = multiModeAIGCEditUpdateHelper.LIZ(multiModeAIGCEditUpdateHelper.LIZ, aigcMedia2);
                if (clipComposerLIZ != null) {
                    InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL = multiModeAIGCEditUpdateHelper.LIZLLL();
                    PackEditorRuntime editor2 = infiniWindowsPreviewApiLIZLLL.r5().getEditor();
                    editor2.LJIIJ().LJJJJL(CollectionsKt__CollectionsKt.arrayListOf(ClipGenericTemplateDecoration.class));
                    ThreadUtilsKt.runOnMainThread(new ALambdaS130S0400000_9(infiniWindowsPreviewApiLIZLLL, clipComposerLIZ, editor2.LJIIJ().LJJLIIIIJ().LJIILIIL(), editor2, 9));
                    InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL2 = multiModeAIGCEditUpdateHelper.LIZLLL();
                    if (infiniWindowsPreviewApiLIZLLL2 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiLIZLLL2.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null) {
                        iNLEMainTrackEditorRuntimeLJIIJ.LJJJLL("aigc_sync");
                    }
                    List<AigcMedia> listListOf = CollectionsKt__CollectionsJVMKt.listOf(aigcMedia2);
                    UnifyAIGCEffectConfig unifyAIGCEffectConfig2 = UnifyAIGCEffectConfig.LIZ;
                    multiModeAIGCEditUpdateHelper.LJ(listListOf, UnifyAIGCEffectConfig.LJII(multiModeAIGCEditUpdateHelper.LIZIZ()), false);
                    if (AiCreationFixLoadMusicConfig.LIZ()) {
                        CreationReviewerExtKt.Y(multiModeAIGCEditUpdateHelper.LIZIZ());
                        ((C0SH7) multiModeAIGCEditUpdateHelper.LJIIIIZZ.getValue(multiModeAIGCEditUpdateHelper, MultiModeAIGCEditUpdateHelper.LJIIL[7])).X3();
                    }
                }
            }
        }
    }

    public final void P0(String str) {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InterfaceC741680SwN interfaceC741680SwNA0 = A0();
        if (interfaceC741680SwNA0 != null && (data = interfaceC741680SwNA0.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            editPageSlideEffectMobModel.setEffectUUidInNle(str);
        }
        this.B = str;
    }

    @Override // X.InterfaceC418100GKv
    public final void Fc(final C416920GGh c416920GGh) {
        if (AIGCRetryConfig.LIZ() && c416920GGh != null) {
            C0GN0 c0gn0 = RetryManager.LIZJ;
            Activity activityLJ = C2274291DtI.LJ(this);
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
            CreationData creationData = getCreationData();
            C0GN6 c0gn6 = new C0GN6() { // from class: X.0GKA
                @Override // X.C0GN6
                public final void LIZIZ() {
                    Lazy lazy = RetryManager.LIZ;
                    C417030GGs tempData = AIProcessResultForRetryHandler.LIZJ(this.LIZ.c);
                    InterfaceC417940GKf interfaceC417940GKfE0 = this.LIZ.E0();
                    if (interfaceC417940GKfE0 != null) {
                        interfaceC417940GKfE0.RC0(null, null, false);
                    }
                    C0GKU c0gkuF0 = this.LIZ.F0();
                    if (c0gkuF0 != null) {
                        c0gkuF0.Et();
                        return;
                    }
                    InfiniAICreationComponent2 infiniAICreationComponent2 = this.LIZ;
                    Effect effect = infiniAICreationComponent2.C;
                    if (effect != null) {
                        infiniAICreationComponent2.N0(effect, true);
                    }
                    this.LIZ.d1(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, (String) null, (String) null, (String) null, (UnifyAIGCEditLoadingRetryState) null, (AigcClickType) null, (AICreationTaskInfo) null, (Function0) null, c416920GGh, 1533));
                    EditPageSlideEffectMobModel editSlideModel = this.LIZ.c;
                    Intrinsics.checkNotNullParameter(editSlideModel, "editSlideModel");
                    Intrinsics.checkNotNullParameter(tempData, "tempData");
                    AICreationEditModel aiCreationEditModel = editSlideModel.getAiCreationEditModel();
                    if (aiCreationEditModel != null) {
                        aiCreationEditModel.setAiCreationQueueInfo(tempData.LIZ);
                    }
                    AICreationEditModel aiCreationEditModel2 = editSlideModel.getAiCreationEditModel();
                    if (aiCreationEditModel2 == null) {
                        return;
                    }
                    aiCreationEditModel2.setRetryFromTaskInfo(tempData.LIZIZ);
                }

                @Override // X.C0GN6
                public final void LIZ(C0GN7 uiStatus) {
                    Intrinsics.checkNotNullParameter(uiStatus, "uiStatus");
                    if (uiStatus instanceof C0GN8) {
                        InfiniAICreationComponent2 infiniAICreationComponent2 = this.LIZ;
                        infiniAICreationComponent2.d1(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, C2274291DtI.LJ(infiniAICreationComponent2).getString(R.string.__res_0x7f11b4ee), (String) null, (String) null, (UnifyAIGCEditLoadingRetryState) null, (AigcClickType) null, (AICreationTaskInfo) null, (Function0) null, c416920GGh, 1529));
                    }
                }
            };
            c0gn0.getClass();
            C0GN0.LIZ(activityLJ, lifecycleScope, creationData, c416920GGh, c0gn6).LIZ();
            return;
        }
        O0(true);
    }

    public final void O0(boolean z) {
        InterfaceC417940GKf interfaceC417940GKf;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("retry ");
        sb.append(1);
        C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
        if (z) {
            if (1 == this.E || ((interfaceC417940GKf = (InterfaceC417940GKf) findReadyComponent(this, InterfaceC417940GKf.class)) != null && interfaceC417940GKf.gg())) {
                if (V0(1)) {
                    C0GKU c0gkuF0 = F0();
                    if (c0gkuF0 != null) {
                        c0gkuF0.Et();
                        return;
                    }
                    Effect effect = this.C;
                    if (effect == null) {
                        return;
                    }
                    N0(effect, true);
                    return;
                }
                Activity activityLJ = C2274291DtI.LJ(this);
                C677850Qbc c677850Qbc = new C677850Qbc();
                c677850Qbc.LIZ.LIZ = this.I.get(1);
                c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
            }
        }
    }

    public final void T0(boolean z) {
        Long lValueOf;
        String strLJIIJ;
        String strLJIIIZ;
        if (this.j) {
            return;
        }
        InterfaceC417940GKf interfaceC417940GKfE0 = E0();
        if (interfaceC417940GKfE0 != null) {
            interfaceC417940GKfE0.O01(!z);
        }
        C0GLV c0glv = (C0GLV) this.h.getValue(this, f13271X[2]);
        if (c0glv != null) {
            c0glv.yj(z);
        }
        if (z) {
            lValueOf = Long.valueOf(System.currentTimeMillis());
        } else {
            Long l = this.V;
            lValueOf = null;
            if (l != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
                String effectListString = this.c.getEffectListString();
                boolean zFromDraft = getCreationData().fromDraft();
                Effect effect = this.c.getEffect();
                if (effect != null) {
                    strLJIIJ = C418540GMn.LJIIJ(effect);
                } else {
                    strLJIIJ = null;
                }
                Effect effect2 = this.c.getEffect();
                if (effect2 != null) {
                    strLJIIIZ = C418540GMn.LJIIIZ(effect2);
                } else {
                    strLJIIIZ = null;
                }
                CreativeMonitorExperiment.LJII("ai_creation_edit_loading", new InfiniAIStickerMobExtKt$mobAICreationEditLoading$1(jCurrentTimeMillis, effectListString, zFromDraft, strLJIIJ, strLJIIIZ, false));
            }
        }
        this.V = lValueOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0063 A[PHI: r0
      0x0063: PHI (r0v16 java.lang.String) = (r0v26 java.lang.String), (r0v27 java.lang.String) binds: [B:14:0x0049, B:10:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c1(int r3) {
        /*
            r2 = this;
            if (r3 < 0) goto L62
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect$SlipAIResult> r0 = r2.F
            int r0 = r0.size()
            if (r3 >= r0) goto L62
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect$SlipAIResult> r0 = r2.F
            java.lang.Object r0 = r0.get(r3)
            com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect$SlipAIResult r0 = (com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect.SlipAIResult) r0
            com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipAIResultType r1 = r0.getType()
            com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipAIResultType r0 = com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipAIResultType.PLUS
            if (r1 == r0) goto L62
            X.0SwN r0 = r2.A0()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            java.util.List r0 = r0.getOriginDataList()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData) r0
            java.lang.String r1 = r0.getDraftDirFilePath()
            if (r3 != 0) goto L65
            r0 = r1
        L33:
            if (r0 != 0) goto L63
        L35:
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect$SlipAIResult> r0 = r2.F
            int r0 = r0.size()
            if (r3 >= r0) goto L4b
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect$SlipAIResult> r0 = r2.F
            java.lang.Object r0 = r0.get(r3)
            com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect$SlipAIResult r0 = (com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect.SlipAIResult) r0
            java.lang.String r0 = r0.getImgPath()
            if (r0 != 0) goto L63
        L4b:
            X.0SwN r0 = r2.A0()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r0.getEditPageEffectData()
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r0.getEditPageSlideEffectMobModel()
            if (r0 == 0) goto L62
            r0.setAiCreationSelectedImgPath(r1)
        L62:
            return
        L63:
            r1 = r0
            goto L4b
        L65:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r2.c
            if (r0 == 0) goto L35
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
            if (r0 == 0) goto L35
            java.util.List r0 = r0.getRawMediaList()
            if (r0 == 0) goto L35
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2.c1(int):void");
    }

    public final void d1(C418330GLs c418330GLs) {
        C418330GLs c418330GLsLIZLLL;
        C694510R5y<C418330GLs> c694510R5yLLLLJI;
        C694510R5y<C418330GLs> c694510R5yLLLLJI2;
        InterfaceC417940GKf interfaceC417940GKfE0 = E0();
        if (interfaceC417940GKfE0 == null || (c694510R5yLLLLJI2 = interfaceC417940GKfE0.LLLLJI()) == null || (c418330GLsLIZLLL = c694510R5yLLLLJI2.LIZLLL()) == null) {
            c418330GLsLIZLLL = c418330GLs;
        }
        InterfaceC417940GKf interfaceC417940GKfE02 = E0();
        if (interfaceC417940GKfE02 != null && (c694510R5yLLLLJI = interfaceC417940GKfE02.LLLLJI()) != null) {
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
            C417830GJu.LIZ(c694510R5yLLLLJI, C418330GLs.LIZ(c418330GLsLIZLLL, unifyAIGCLoadingSceneDisplay, aIGCLoadingEnum, str, unifyAIGCEditLoadingRetryState, aigcClickType, aICreationTaskInfo, function0, null, 1560));
        }
    }

    @Override // X.InterfaceC418070GKs
    public final void ez0(boolean z) {
        AICreationEditModel aiCreationEditModel;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        if (z) {
            this.D = this.z ? 1 : 0;
            InterfaceC741680SwN interfaceC741680SwNA0 = A0();
            if (interfaceC741680SwNA0 != null && (data = interfaceC741680SwNA0.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                editPageSlideEffectMobModel.setCustomizedKeywordsPassCheck(false);
            }
            Q0(0);
            C0GKS.LIZ.LIZJ();
            AICreationEditModel aiCreationEditModel2 = this.c.getAiCreationEditModel();
            if (aiCreationEditModel2 != null) {
                aiCreationEditModel2.setAiCreationQueueInfo(null);
            }
            EditPageSlideEffectMobModel editPageSlideEffectMobModel2 = this.c;
            if (editPageSlideEffectMobModel2 != null && (aiCreationEditModel = editPageSlideEffectMobModel2.getAiCreationEditModel()) != null) {
                aiCreationEditModel.setSynGeneratedResult(null);
            }
        }
        C0GKU c0gkuF0 = F0();
        if (c0gkuF0 != null) {
            c0gkuF0.dq0(null, z, "", "", false, false);
        }
        this.s.LJI(Unit.INSTANCE);
    }

    @Override // X.InterfaceC418070GKs
    public final void rD(boolean z) {
        String effectId;
        boolean zGg;
        InterfaceC417940GKf interfaceC417940GKfE0;
        Effect effect;
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        boolean zLJIJJ = UnifyAIGCEffectConfig.LJIJJ(this.c.getEffect(), this.c, getCreationData());
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBottomSlipStickerView show=");
        sb.append(z);
        sb.append(" config=");
        sb.append(zLJIJJ);
        C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = this.c;
        if (editPageSlideEffectMobModel != null && (effect = editPageSlideEffectMobModel.getEffect()) != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (UnifyAIGCEffectConfig.LJIJJLI(effectId) && (interfaceC417940GKfE0 = E0()) != null) {
            zGg = interfaceC417940GKfE0.gg();
        } else {
            zGg = false;
        }
        if (z && zLJIJJ && !zGg) {
            C0GKW c0gkwD0 = D0();
            if (c0gkwD0 != null) {
                c0gkwD0.Cc(-1, "", true, false);
                return;
            }
            return;
        }
        C0GKW c0gkwD02 = D0();
        if (c0gkwD02 == null) {
            return;
        }
        c0gkwD02.Cc(-1, "", false, false);
    }

    public final void Q0(int i) {
        SlipAIResultType type;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InfiniPackData data2;
        InfiniEditEffectData editPageEffectData2;
        StickerInfo stickerInfo;
        InfiniPackData data3;
        InfiniEditEffectData editPageEffectData3;
        InfiniPackData data4;
        InfiniEditEffectData editPageEffectData4;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel3;
        InfiniPackData data5;
        InfiniEditEffectData editPageEffectData5;
        StickerInfo stickerInfo2;
        InfiniPackData data6;
        InfiniEditEffectData editPageEffectData6;
        InfiniPackData data7;
        InfiniEditEffectData editPageEffectData7;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel4;
        SlipEffect.SlipAIResult slipAIResult = (SlipEffect.SlipAIResult) CollectionsKt___CollectionsKt.getOrNull(this.F, i);
        if (slipAIResult != null) {
            type = slipAIResult.getType();
        } else {
            type = null;
        }
        String str = "";
        if (type == SlipAIResultType.ORIGINAL) {
            InterfaceC741680SwN interfaceC741680SwNA0 = A0();
            if (interfaceC741680SwNA0 != null && (data7 = interfaceC741680SwNA0.getData()) != null && (editPageEffectData7 = data7.getEditPageEffectData()) != null && (editPageSlideEffectMobModel4 = editPageEffectData7.getEditPageSlideEffectMobModel()) != null) {
                editPageSlideEffectMobModel4.setAICreationProp(false);
            }
            InterfaceC741680SwN interfaceC741680SwNA02 = A0();
            if (interfaceC741680SwNA02 != null && (data6 = interfaceC741680SwNA02.getData()) != null && (editPageEffectData6 = data6.getEditPageEffectData()) != null) {
                editPageEffectData6.setMStickerID("");
            }
            InterfaceC741680SwN interfaceC741680SwNA03 = A0();
            if (interfaceC741680SwNA03 != null && (data5 = interfaceC741680SwNA03.getData()) != null && (editPageEffectData5 = data5.getEditPageEffectData()) != null && (stickerInfo2 = editPageEffectData5.getStickerInfo()) != null) {
                stickerInfo2.setPropSource("");
            }
        } else {
            InterfaceC741680SwN interfaceC741680SwNA04 = A0();
            if (interfaceC741680SwNA04 != null && (data = interfaceC741680SwNA04.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && !editPageSlideEffectMobModel.isAICreationProp()) {
                InterfaceC741680SwN interfaceC741680SwNA05 = A0();
                if (interfaceC741680SwNA05 != null && (data4 = interfaceC741680SwNA05.getData()) != null && (editPageEffectData4 = data4.getEditPageEffectData()) != null && (editPageSlideEffectMobModel2 = editPageEffectData4.getEditPageSlideEffectMobModel()) != null) {
                    editPageSlideEffectMobModel2.setAICreationProp(true);
                }
                InterfaceC741680SwN interfaceC741680SwNA06 = A0();
                if (interfaceC741680SwNA06 != null && (data3 = interfaceC741680SwNA06.getData()) != null && (editPageEffectData3 = data3.getEditPageEffectData()) != null) {
                    String effectListString = this.c.getEffectListString();
                    if (effectListString != null) {
                        str = effectListString;
                    }
                    editPageEffectData3.setMStickerID(str);
                }
                InterfaceC741680SwN interfaceC741680SwNA07 = A0();
                if (interfaceC741680SwNA07 != null && (data2 = interfaceC741680SwNA07.getData()) != null && (editPageEffectData2 = data2.getEditPageEffectData()) != null && (stickerInfo = editPageEffectData2.getStickerInfo()) != null) {
                    stickerInfo.setPropSource("aigc");
                }
            }
        }
        InfiniEditEffectData editPageEffectData8 = A0().getData().getEditPageEffectData();
        if (editPageEffectData8 != null && (editPageSlideEffectMobModel3 = editPageEffectData8.getEditPageSlideEffectMobModel()) != null) {
            editPageSlideEffectMobModel3.setAICreationForSave(true);
        }
        this.E = i;
    }

    public final boolean V0(int i) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("retry ");
        sb.append(i);
        sb.append(" state: ");
        sb.append(this.G.get(Integer.valueOf(i)));
        sb.append(" failType: ");
        sb.append(this.H.get(Integer.valueOf(i)));
        C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
        if (this.G.get(Integer.valueOf(i)) == AICreationSlotState.FAILURE) {
            Integer num = this.H.get(Integer.valueOf(i));
            if (num == null || num.intValue() != 1) {
                Integer num2 = this.H.get(Integer.valueOf(i));
                if ((num2 != null && num2.intValue() == 3002467) || Intrinsics.areEqual(String.valueOf(this.H.get(Integer.valueOf(i))), "23003") || Intrinsics.areEqual(String.valueOf(this.H.get(Integer.valueOf(i))), "23001")) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X0(com.ss.android.ugc.effectmanager.effect.model.Effect r19) {
        /*
            r18 = this;
            boolean r0 = X.C417890GKa.LIZ(r19)
            r3 = 1
            r5 = 0
            r2 = r18
            if (r0 == 0) goto L82
            if (r19 == 0) goto L14
            boolean r0 = X.C418080GKt.LIZ(r19)
            if (r0 != r3) goto L84
        L12:
            r2.j = r3
        L14:
            boolean r0 = r2.j
            if (r0 == 0) goto Le3
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r2.c
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
            r9 = 0
            if (r0 == 0) goto L27
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo r0 = r0.getAiCreationQueueInfo()
            if (r0 != 0) goto Le3
        L27:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r2.getCreationData()
            boolean r0 = r0.realFromDraft()
            if (r0 != 0) goto Le3
            r2.j = r3
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r2.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.lang.Object r0 = r0.get(r5)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            java.util.List r0 = r0.getOriginDataList()
            java.lang.Object r0 = r0.get(r5)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData) r0
            r0.getDraftDirFilePath()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r2.c
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r1 = r0.getAiCreationEditModel()
            if (r1 == 0) goto L61
            com.ss.ugc.aweme.creative.CreativeRecommendMobModel r0 = X.C2318591FiY.LIZIZ()
            r1.setCurRecommendMobModel(r0)
        L61:
            X.0GUF r0 = X.C0GUF.LIZJ
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L8f
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r2.c
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto L8f
            boolean r0 = X.C418080GKt.LIZIZ(r0)
            if (r0 != r3) goto L8f
            X.0R5y<X.0GKX> r1 = r2.q
            X.0GIf r0 = new X.0GIf
            r0.<init>(r5)
            r1.LJI(r0)
            return
        L82:
            if (r19 == 0) goto L14
        L84:
            com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig r1 = com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig.LIZ
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r2.c
            boolean r0 = r1.LJIIL(r0)
            if (r0 == 0) goto L14
            goto L12
        L8f:
            X.0R5y<X.0GKX> r1 = r2.q
            X.0GKY r0 = new X.0GKY
            r0.<init>(r5)
            r1.LJI(r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r2.c
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
            if (r0 == 0) goto Lb9
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo r3 = new com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo
            r10 = 0
            r4 = 1
            java.lang.String r6 = ""
            r7 = 60000(0xea60, double:2.9644E-319)
            r12 = r6
            r14 = r6
            r13 = r9
            r15 = r6
            r16 = r5
            r17 = r9
            r3.<init>(r4, r5, r6, r7, r9, r10, r12, r13, r14, r15, r16, r17)
            r0.setAiCreationQueueInfo(r3)
        Lb9:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r2.c
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r1 = r0.getAiCreationEditModel()
            if (r1 == 0) goto Lc8
            java.lang.String r0 = X.C1289670jYY.LIZIZ()
            r1.setAigcFromGroupId(r0)
        Lc8:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "update from_group_id when queue:  "
            r1.append(r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r2.c
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
            if (r0 == 0) goto Ldd
            java.lang.String r9 = r0.getAigcFromGroupId()
        Ldd:
            r1.append(r9)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        Le3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2.X0(com.ss.android.ugc.effectmanager.effect.model.Effect):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(String str) {
        Observable<AVMusic> observableQp0;
        Disposable disposableSubscribe;
        MutableLiveData mutableLiveDataTF;
        C722540SFt c722540SFt;
        AVMusic aVMusic;
        AVMusic aVMusic2;
        C723090SHw musicInfo = getCreationData().getEditorData().getAudioData().getMusicInfo();
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyMusic targetMusicId: ");
        sb.append(str);
        sb.append(" music: ");
        sb.append(musicInfo);
        sb.append(" autoload: ");
        sb.append(getCreationData().getEditorData().getAudioData().getAutoLoadMusicId());
        C1G59.LJIILJJIL(c1776250wDM, "aigc_unify", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            String musicId = null;
            if (musicInfo != null && (aVMusic2 = musicInfo.LIZ) != null) {
                musicId = aVMusic2.getMusicId();
            }
            if (!Intrinsics.areEqual(str, musicId)) {
                if (!Intrinsics.areEqual(getCreationData().getEditorData().getAudioData().getAutoLoadMusicId(), str)) {
                    InfiniMusicPreloadApi infiniMusicPreloadApiB0 = B0();
                    if (infiniMusicPreloadApiB0 != null && (mutableLiveDataTF = infiniMusicPreloadApiB0.tF()) != null && (c722540SFt = (C722540SFt) mutableLiveDataTF.getValue()) != null && c722540SFt.LIZ() && musicInfo != null && (aVMusic = musicInfo.LIZ) != null && aVMusic.getMusicPriority() == -20) {
                        InfiniMusicPreloadApi infiniMusicPreloadApiB02 = B0();
                        if (infiniMusicPreloadApiB02 != null) {
                            infiniMusicPreloadApiB02.KM0();
                        }
                    } else {
                        InfiniMusicPreloadApi infiniMusicPreloadApiB03 = B0();
                        if (infiniMusicPreloadApiB03 != null) {
                            infiniMusicPreloadApiB03.m0();
                        }
                    }
                }
                this.f13273O.clear();
                InfiniMusicPreloadApi infiniMusicPreloadApiB04 = B0();
                if (infiniMusicPreloadApiB04 != null && (observableQp0 = infiniMusicPreloadApiB04.Qp0(str, null)) != null && (disposableSubscribe = observableQp0.subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 815), 91), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 816), 91))) != null) {
                    this.f13273O.add(disposableSubscribe);
                    return;
                }
                return;
            }
        }
        I0();
    }

    public final void Z0(UnifyAIGCEditEffectComponent.AIGCPostProcessResult aIGCPostProcessResult) {
        AICreationEditModel aiCreationEditModel;
        List<String> iconCoverPaths;
        String str;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel2;
        InfiniEditEffectData editPageEffectData2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        AICreationEditModel aiCreationEditModel3;
        AICreationEditModel aiCreationEditModel4;
        AICreationQueueInfo aiCreationQueueInfo;
        if (C1748690vUu.LIZIZ(aIGCPostProcessResult.getResourcePaths()) && (aiCreationEditModel4 = this.c.getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel4.getAiCreationQueueInfo()) != null) {
            aiCreationQueueInfo.setAsyncGeneratedResult(aIGCPostProcessResult.getResourcePaths());
        }
        List<String> watermarkImagePaths = aIGCPostProcessResult.getWatermarkImagePaths();
        if (watermarkImagePaths != null && (!watermarkImagePaths.isEmpty())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("post waterMarkImages: ");
            sb.append(watermarkImagePaths.size());
            sb.append(' ');
            sb.append(watermarkImagePaths);
            C417920GKd.LJFF(StringBuilderCache.release(sb));
            C0GJW.LJI(getCreationData(), watermarkImagePaths);
        }
        List<String> coverPaths = aIGCPostProcessResult.getCoverPaths();
        if (coverPaths != null && (!coverPaths.isEmpty()) && FileUtils.LIZ((String) CollectionsKt___CollectionsKt.firstOrNull((List) coverPaths))) {
            C0GJW.LJFF(getCreationData(), (String) CollectionsKt___CollectionsKt.first((List) coverPaths));
            C0GJW.LJ(getCreationData(), (String) CollectionsKt___CollectionsKt.first((List) coverPaths));
        }
        List<String> firstFramePaths = aIGCPostProcessResult.getFirstFramePaths();
        if (firstFramePaths != null && (!firstFramePaths.isEmpty()) && FileUtils.LIZ((String) CollectionsKt___CollectionsKt.firstOrNull((List) firstFramePaths))) {
            CreationData creationData = getCreationData();
            String path = (String) CollectionsKt___CollectionsKt.first((List) aIGCPostProcessResult.getFirstFramePaths());
            Intrinsics.checkNotNullParameter(creationData, "<this>");
            Intrinsics.checkNotNullParameter(path, "path");
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
            if (infiniPackData != null && (editPageEffectData2 = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel3 = editPageSlideEffectMobModel2.getAiCreationEditModel()) != null) {
                aiCreationEditModel3.setPostFirstFramePath(path);
            }
        }
        if (C1748690vUu.LIZIZ(aIGCPostProcessResult.getIconCoverPaths()) && (iconCoverPaths = aIGCPostProcessResult.getIconCoverPaths()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) iconCoverPaths)) != null) {
            CreationData creationData2 = getCreationData();
            Intrinsics.checkNotNullParameter(creationData2, "<this>");
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData2.getEditorData().getPackData());
            if (infiniPackData2 != null && (editPageEffectData = infiniPackData2.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel2 = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
                aiCreationEditModel2.setBottomSlideIconCover(str);
            }
        }
        String processedEffectExtra = aIGCPostProcessResult.getProcessedEffectExtra();
        if (processedEffectExtra != null && StringExtKt.isNotNullOrEmpty(processedEffectExtra) && (aiCreationEditModel = this.c.getAiCreationEditModel()) != null) {
            aiCreationEditModel.setEffectExtra(processedEffectExtra);
        }
    }

    @Override // X.InterfaceC418070GKs
    public final void H80(String str) {
        String name;
        String name2;
        SlipAIResultType type;
        String effect_id;
        String strLJIIJ;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processSynResult currentIndex=");
        sb.append(this.E);
        sb.append(" picName=");
        Effect effect = this.C;
        if (effect != null) {
            name = effect.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(", picPath=");
        sb.append(str);
        C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
        if (str != null) {
            C0GKS c0gks = C0GKS.LIZ;
            AICreationSlotState aICreationSlotState = AICreationSlotState.SUCCESS;
            c0gks.getClass();
            String strLJIIIZ = null;
            C0GKS.LIZ(1, aICreationSlotState, null, null, null, null);
            Effect effect2 = this.C;
            if (effect2 == null || (name2 = effect2.getName()) == null) {
                name2 = "";
            }
            boolean z = false;
            if (1 >= this.F.size() || (1 <= this.F.size() && this.F.get(1).getType() != SlipAIResultType.EFFECT && this.F.get(1).getType() != SlipAIResultType.STYLE)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateSlideData error, index=");
                sb2.append(1);
                sb2.append(", size=");
                sb2.append(this.F.size());
                sb2.append(", type=");
                SlipEffect.SlipAIResult slipAIResult = (SlipEffect.SlipAIResult) CollectionsKt___CollectionsKt.getOrNull(this.F, 1);
                if (slipAIResult != null) {
                    type = slipAIResult.getType();
                } else {
                    type = null;
                }
                sb2.append(type);
                C1G59.LJII(c1776250wDM, "bottom_aigc_unify", StringBuilderCache.release(sb2));
            } else {
                Effect effect3 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                effect3.setName(name2);
                z = false;
                this.F.set(1, SlipEffect.SlipAIResult.copy$default(this.F.get(1), 0, SlipAIResultType.EFFECT, effect3, null, str, false, 9, null));
            }
            C0GKW c0gkwD0 = D0();
            if (c0gkwD0 != null) {
                c0gkwD0.Hm();
            }
            if (1 == this.E) {
                c1(1);
                if (this.x) {
                    this.x = z;
                }
                if (this.y) {
                    this.y = z;
                }
                if (this.K.get()) {
                    this.K.compareAndSet(true, z);
                }
            }
            this.N = 1;
            long jCurrentTimeMillis = System.currentTimeMillis() - 0;
            Effect effect4 = this.C;
            if (effect4 != null) {
                effect_id = effect4.getEffect_id();
            } else {
                effect_id = null;
            }
            Effect effect5 = this.c.getEffect();
            if (effect5 != null) {
                strLJIIJ = C418540GMn.LJIIJ(effect5);
            } else {
                strLJIIJ = null;
            }
            Effect effect6 = this.c.getEffect();
            if (effect6 != null) {
                strLJIIIZ = C418540GMn.LJIIIZ(effect6);
            }
            InfiniAIStickerMobExtKt.LIZJ(z ? 1 : 0, jCurrentTimeMillis, effect_id, 1, 1, strLJIIJ, strLJIIIZ, z);
        }
    }

    @Override // X.InterfaceC418100GKv
    public final void vh(C0GJ3 resultGetter) {
        String effectId;
        AICreationQueueInfo aiCreationQueueInfo;
        List<AigcMedia> listLJIIJJI;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String effectListString;
        AICreationEditModel aiCreationEditModel;
        C723090SHw musicInfo;
        AVMusic aVMusic;
        Long lValueOf;
        String str;
        C723090SHw musicInfo2;
        AVMusic aVMusic2;
        C723090SHw musicInfo3;
        AVMusic aVMusic3;
        C723090SHw musicInfo4;
        AVMusic aVMusic4;
        C723090SHw musicInfo5;
        List<String> music;
        C723090SHw musicInfo6;
        AVMusic aVMusic5;
        C723090SHw musicInfo7;
        AICreationQueueInfo aiCreationQueueInfo2;
        String savePath;
        AICreationEditModel aiCreationEditModel2;
        AICreationEditModel aiCreationEditModel3;
        int i;
        C0GKU c0gkuF0;
        AICreationEditModel aiCreationEditModel4;
        AIGCUgcFusionToolsData fusionToolsData;
        AICreationEditModel aiCreationEditModel5;
        AICreationEditModel aiCreationEditModel6;
        AICreationEditModel aiCreationEditModel7;
        AICreationQueueInfo aiCreationQueueInfo3;
        AICreationQueueInfo aiCreationQueueInfo4;
        Effect effect;
        Intrinsics.checkNotNullParameter(resultGetter, "resultGetter");
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2 = this.c;
        Long lValueOf2 = null;
        if (editPageSlideEffectMobModel2 != null && (effect = editPageSlideEffectMobModel2.getEffect()) != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (!UnifyAIGCEffectConfig.LJIJJLI(effectId)) {
            return;
        }
        AICreationTaskInfo aICreationTaskInfoLJI = resultGetter.LJI();
        C0GGY c0ggy = C0GGY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("completeTask, resultGetter:");
        sb.append(resultGetter.getClass().getName());
        sb.append(" task: ");
        sb.append(aICreationTaskInfoLJI);
        C1G59.LJIILJJIL(c0ggy, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
        if (aICreationTaskInfoLJI != null && aICreationTaskInfoLJI.getTaskStatus() != -1 && (listLJIIJJI = resultGetter.LJIIJJI()) != null && !listLJIIJJI.isEmpty()) {
            if (UnifyAIGCEffectConfig.LJFF(getCreationData()) && CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{5, 4}).contains(Integer.valueOf(aICreationTaskInfoLJI.getTaskStatus())) && UnifyAIGCEffectConfig.LJIILL(getCreationData())) {
                U0(resultGetter.LJIIJJI(), resultGetter.LJIILIIL(), resultGetter.LIZIZ(), resultGetter.LJI(), false);
                return;
            }
            if (aICreationTaskInfoLJI.getAigcType() == 4 || aICreationTaskInfoLJI.getAigcType() == 6) {
                EventBus.getDefault().post(C417040GGt.LIZ);
                C0GJP.LIZ();
            }
            AICreationEditModel aiCreationEditModel8 = this.b.LIZ.getAiCreationEditModel();
            if (aiCreationEditModel8 != null && (aiCreationQueueInfo4 = aiCreationEditModel8.getAiCreationQueueInfo()) != null) {
                aiCreationQueueInfo4.setStatus(4);
            }
            if (resultGetter.processType() == ProcessType.MULTI_MODE) {
                Effect effectLJIIIIZZ = resultGetter.LJIIIIZZ();
                if (effectLJIIIIZZ != null) {
                    this.f13275t.LJI(effectLJIIIIZZ.getEffect_id());
                    C417920GKd.LIZ("send addChallengeEvent when query result success");
                }
                AICreationEditModel aiCreationEditModel9 = this.c.getAiCreationEditModel();
                if ((aiCreationEditModel9 == null || aiCreationEditModel9.getAiCreationQueueInfo() == null) && (aiCreationEditModel3 = this.c.getAiCreationEditModel()) != null) {
                    if (AigcRefactorMultiModeEnable.LIZ()) {
                        i = 5;
                    } else {
                        i = 4;
                    }
                    aiCreationEditModel3.setAiCreationQueueInfo(new AICreationQueueInfo(true, i, "", 60000L, null, 0L, "", null, "", "", 0, null));
                }
                AICreationEditModel aiCreationEditModel10 = this.c.getAiCreationEditModel();
                if (aiCreationEditModel10 != null && (aiCreationQueueInfo3 = aiCreationEditModel10.getAiCreationQueueInfo()) != null) {
                    aiCreationQueueInfo3.setAsyncGeneratedResult(resultGetter.LJIIJJI());
                    aiCreationQueueInfo3.setMediaType(resultGetter.getMediaType().getValue());
                    AICreationEditModel aiCreationEditModel11 = this.c.getAiCreationEditModel();
                    if (aiCreationEditModel11 != null) {
                        aiCreationEditModel11.setAigcGenerateResourceType(C0GHU.LIZIZ(resultGetter.getMediaType(), false).getValue());
                    }
                }
                List<String> listLJIILIIL = resultGetter.LJIILIIL();
                if (!listLJIILIIL.isEmpty()) {
                    C0GJW.LJI(getCreationData(), listLJIILIIL);
                }
                String strLIZIZ = resultGetter.LIZIZ();
                if (strLIZIZ != null && strLIZIZ.length() > 0 && FileUtils.LIZ(strLIZIZ)) {
                    C0GJW.LJFF(getCreationData(), strLIZIZ);
                    C0GJW.LJ(getCreationData(), strLIZIZ);
                }
                Effect effectLJIIIIZZ2 = resultGetter.LJIIIIZZ();
                if (effectLJIIIIZZ2 != null) {
                    C0GJW.LJIIIIZZ(getCreationData(), effectLJIIIIZZ2);
                }
                List<UGCFusionPostProcessResource> listLJ = resultGetter.LJ();
                if (listLJ != null && C1748690vUu.LIZIZ(listLJ)) {
                    C0GJW.LJIIJ(getCreationData(), listLJ);
                }
                Effect effectLIZ = resultGetter.LIZ();
                if (effectLIZ != null) {
                    C0GJW.LJII(getCreationData(), effectLIZ);
                }
                UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabelLIZJ = resultGetter.LIZJ();
                if (uGCFusionResultAlgorithmLabelLIZJ != null) {
                    C0GJW.LJIIIZ(getCreationData(), uGCFusionResultAlgorithmLabelLIZJ);
                }
                boolean zLJIIL = resultGetter.LJIIL();
                AIGCUgcFusionToolsData aIGCUgcFusionToolsDataLIZ = C419430GPy.LIZ(getCreationData());
                if (aIGCUgcFusionToolsDataLIZ != null) {
                    aIGCUgcFusionToolsDataLIZ.setNeedRequestMultiSlotTemplate(Boolean.valueOf(zLJIIL));
                }
                String strLJII = resultGetter.LJII();
                if (strLJII != null && StringExtKt.isNotNullOrEmpty(strLJII) && (aiCreationEditModel7 = this.c.getAiCreationEditModel()) != null) {
                    aiCreationEditModel7.setEffectExtra(strLJII);
                }
                String strLJIIIZ = resultGetter.LJIIIZ();
                if (strLJIIIZ != null && StringExtKt.isNotNullOrEmpty(strLJIIIZ) && (aiCreationEditModel6 = this.c.getAiCreationEditModel()) != null) {
                    aiCreationEditModel6.setAipOutput(strLJIIIZ);
                }
                String strLJFF = resultGetter.LJFF();
                if (strLJFF != null && StringExtKt.isNotNullOrEmpty(strLJFF) && (aiCreationEditModel5 = this.c.getAiCreationEditModel()) != null) {
                    aiCreationEditModel5.setPublishModePicPath(strLJFF);
                }
                SaveLocalMedias saveLocalMediasLJIIJ = resultGetter.LJIIJ();
                if (saveLocalMediasLJIIJ != null && (aiCreationEditModel4 = this.b.LIZ.getAiCreationEditModel()) != null && (fusionToolsData = aiCreationEditModel4.getFusionToolsData()) != null) {
                    fusionToolsData.setSaveLocalMedias(saveLocalMediasLJIIJ);
                }
                List<AigcMedia> listLJIIJJI2 = resultGetter.LJIIJJI();
                List<String> listLJIILIIL2 = resultGetter.LJIILIIL();
                String strLIZIZ2 = resultGetter.LIZIZ();
                if (UnifyAIGCEffectConfig.LJFF(getCreationData()) && this.a.LJIILIIL(null, C0U8H.class) != null) {
                    U0(listLJIIJJI2, listLJIILIIL2, strLIZIZ2, resultGetter.LJI(), AigcUgcFusionOptimizeTransition.LIZ());
                } else if (!UnifyAIGCEffectConfig.LJI(getCreationData()) && (((InterfaceC418000GKl) this.M.getValue()).LIZIZ() != AIGCRenderStrategy.CLIENT_RENDER || ((c0gkuF0 = F0()) != null && c0gkuF0.Hi0()))) {
                    C0GKU c0gkuF02 = F0();
                    if (c0gkuF02 != null) {
                        c0gkuF02.GQ0(resultGetter.LJIIJJI());
                    }
                } else {
                    a1(strLIZIZ2, true, listLJIIJJI2, listLJIILIIL2);
                }
            } else {
                String creationId = getCreationData().getEditContextModel().getCreationId();
                Intrinsics.checkNotNull(creationId);
                Effect effect2 = this.c.getEffect();
                if ((effect2 == null || (effectListString = effect2.getEffectId()) == null) && ((editPageSlideEffectMobModel = this.c) == null || (effectListString = editPageSlideEffectMobModel.getEffectListString()) == null)) {
                    effectListString = "";
                }
                String strLIZ = C0GHL.LIZ(creationId, effectListString);
                AICreationEditModel aiCreationEditModel12 = this.b.LIZ.getAiCreationEditModel();
                if (aiCreationEditModel12 != null) {
                    aiCreationEditModel12.setEffectExtra(aICreationTaskInfoLJI.LJIILL);
                }
                if (UnifyAIGCEffectConfig.LJFF(getCreationData()) && this.a.LJIILIIL(null, C0U8H.class) != null) {
                    U0(resultGetter.LJIIJJI(), resultGetter.LJIILIIL(), resultGetter.LIZIZ(), resultGetter.LJI(), false);
                } else if (aICreationTaskInfoLJI.getAigcType() != 2 && aICreationTaskInfoLJI.getAigcType() != 1) {
                    if (aICreationTaskInfoLJI.getMediaType() == AiGenerationTaskMediaEnum.AiGenerationTaskMediaVideo) {
                        if (AigcEnableEffectInheritance.LIZ() && (aiCreationEditModel2 = this.b.LIZ.getAiCreationEditModel()) != null) {
                            aiCreationEditModel2.setEffectExtra(aICreationTaskInfoLJI.LJIILL);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        AICreationEditModel aiCreationEditModel13 = this.b.LIZ.getAiCreationEditModel();
                        if (aiCreationEditModel13 != null && (aiCreationQueueInfo2 = aiCreationEditModel13.getAiCreationQueueInfo()) != null && (savePath = aiCreationQueueInfo2.getSavePath()) != null) {
                            strLIZ = savePath;
                        }
                        sb2.append(strLIZ);
                        sb2.append("image_0.png");
                        String strRelease = StringBuilderCache.release(sb2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("start apply musicInfo: ");
                        InterfaceC756950Tfu interfaceC756950TfuVd0 = vd0();
                        if (interfaceC756950TfuVd0 != null) {
                            musicInfo = interfaceC756950TfuVd0.getMusicInfo();
                        } else {
                            musicInfo = null;
                        }
                        sb3.append(musicInfo);
                        sb3.append("  music: ");
                        InterfaceC756950Tfu interfaceC756950TfuVd02 = vd0();
                        if (interfaceC756950TfuVd02 != null && (musicInfo7 = interfaceC756950TfuVd02.getMusicInfo()) != null) {
                            aVMusic = musicInfo7.LIZ;
                        } else {
                            aVMusic = null;
                        }
                        sb3.append(aVMusic);
                        sb3.append("  id: ");
                        InterfaceC756950Tfu interfaceC756950TfuVd03 = vd0();
                        if (interfaceC756950TfuVd03 != null && (musicInfo6 = interfaceC756950TfuVd03.getMusicInfo()) != null && (aVMusic5 = musicInfo6.LIZ) != null) {
                            lValueOf = Long.valueOf(aVMusic5.id);
                        } else {
                            lValueOf = null;
                        }
                        sb3.append(lValueOf);
                        StringBuilderCache.release(sb3);
                        Effect effect3 = this.c.getEffect();
                        if (effect3 == null || (music = effect3.getMusic()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music)) == null || !StringExtKt.isNotNullOrEmpty(str)) {
                            InterfaceC756950Tfu interfaceC756950TfuVd04 = vd0();
                            if (interfaceC756950TfuVd04 != null && (musicInfo2 = interfaceC756950TfuVd04.getMusicInfo()) != null && (aVMusic2 = musicInfo2.LIZ) != null) {
                                str = aVMusic2.mid;
                            } else {
                                str = null;
                            }
                        }
                        C0GKU c0gkuF03 = F0();
                        if (c0gkuF03 != null) {
                            c0gkuF03.c8(new ALambdaS138S1200000_9(this, aICreationTaskInfoLJI, strRelease, 12));
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("start apply after refresh musicInfo: ");
                        InterfaceC756950Tfu interfaceC756950TfuVd05 = vd0();
                        if (interfaceC756950TfuVd05 != null) {
                            musicInfo3 = interfaceC756950TfuVd05.getMusicInfo();
                        } else {
                            musicInfo3 = null;
                        }
                        sb4.append(musicInfo3);
                        sb4.append("  music: ");
                        InterfaceC756950Tfu interfaceC756950TfuVd06 = vd0();
                        if (interfaceC756950TfuVd06 != null && (musicInfo5 = interfaceC756950TfuVd06.getMusicInfo()) != null) {
                            aVMusic3 = musicInfo5.LIZ;
                        } else {
                            aVMusic3 = null;
                        }
                        sb4.append(aVMusic3);
                        sb4.append("  id: ");
                        InterfaceC756950Tfu interfaceC756950TfuVd07 = vd0();
                        if (interfaceC756950TfuVd07 != null && (musicInfo4 = interfaceC756950TfuVd07.getMusicInfo()) != null && (aVMusic4 = musicInfo4.LIZ) != null) {
                            lValueOf2 = Long.valueOf(aVMusic4.id);
                        }
                        sb4.append(lValueOf2);
                        StringBuilderCache.release(sb4);
                        s0(str);
                    } else if (C1748690vUu.LIZIZ(aICreationTaskInfoLJI.LJIIJJI)) {
                        HistoryUnifyAIGCEditUpdateHelper historyUnifyAIGCEditUpdateHelper = new HistoryUnifyAIGCEditUpdateHelper(C2274291DtI.LJ(this), this.a);
                        List<AigcMedia> listLJIIJJI3 = resultGetter.LJIIJJI();
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIJJI3, 10));
                        Iterator<T> it = listLJIIJJI3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((AigcMedia) it.next()).getPath());
                        }
                        historyUnifyAIGCEditUpdateHelper.LIZJ(arrayList, resultGetter.LJIILIIL());
                    } else {
                        HistoryUnifyAIGCEditUpdateHelper historyUnifyAIGCEditUpdateHelper2 = new HistoryUnifyAIGCEditUpdateHelper(C2274291DtI.LJ(this), this.a);
                        List<AigcMedia> listLJIIJJI4 = resultGetter.LJIIJJI();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIJJI4, 10));
                        Iterator<T> it2 = listLJIIJJI4.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((AigcMedia) it2.next()).getPath());
                        }
                        historyUnifyAIGCEditUpdateHelper2.LIZJ(arrayList2, resultGetter.LJIILIIL());
                    }
                } else {
                    C0GKU c0gkuF04 = F0();
                    if (c0gkuF04 != null) {
                        c0gkuF04.GQ0(resultGetter.LJIIJJI());
                    }
                    if (AigcEnableEffectInheritance.LIZ() && (aiCreationEditModel = this.b.LIZ.getAiCreationEditModel()) != null) {
                        aiCreationEditModel.setEffectExtra(aICreationTaskInfoLJI.LJIILL);
                    }
                }
            }
            C694510R5y<C0GKX> c694510R5y = this.q;
            if (c694510R5y != null) {
                c694510R5y.LJI(new C0GKV(aICreationTaskInfoLJI));
                return;
            }
            return;
        }
        AICreationEditModel aiCreationEditModel14 = this.b.LIZ.getAiCreationEditModel();
        if (aiCreationEditModel14 != null && (aiCreationQueueInfo = aiCreationEditModel14.getAiCreationQueueInfo()) != null) {
            aiCreationQueueInfo.setStatus(-1);
        }
        C694510R5y<C0GKX> c694510R5y2 = this.q;
        if (c694510R5y2 != null) {
            c694510R5y2.LJI(new C0GKT(C2274291DtI.LJ(this).getString(R.string.__res_0x7f11b4ee), (Integer) null, AIGCErrorType.ServerError, 10));
        }
    }

    public final void N0(final Effect effect, boolean z) {
        PackEditorRuntime editor;
        Function0<C725320SQl> function0;
        C725320SQl c725320SQlInvoke;
        INLEPlayer iNLEPlayerLJIIJ;
        ez0(true);
        if (z) {
            InterfaceC741680SwN interfaceC741680SwNA0 = A0();
            if (interfaceC741680SwNA0 != null && (editor = interfaceC741680SwNA0.getEditor()) != null && (function0 = editor.LJIJJ) != null && (c725320SQlInvoke = function0.invoke()) != null && (iNLEPlayerLJIIJ = c725320SQlInvoke.LJIIJ()) != null) {
                iNLEPlayerLJIIJ.R0(0L, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, new INLEListenerSeek() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$removeAndAddNewEffect$1
                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                    public final void LIZ(int i) {
                        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("seekTimeDone ret=");
                        sb.append(i);
                        C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
                        InfiniAICreationComponent2 infiniAICreationComponent2 = this.LIZ;
                        MapModeKtxKt.runOnUiThread(infiniAICreationComponent2, 0L, new ALambdaS534S0200000_9(infiniAICreationComponent2, effect, 71));
                    }
                });
                return;
            }
            return;
        }
        x0(effect, true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void z0(InfiniAICreationComponent2 infiniAICreationComponent2, EffectDownloadException effectDownloadException) {
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.stepEndAndReport("tools_aigc_core_ai_process_all", "download_effect", null, new ALambdaS893S0100000_9(effectDownloadException, 817));
        infiniAICreationComponent2.T0(false);
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = "特效下载失败，请稍后重试";
        CreativeStyleToastFactory.LIZ(applicationLIZIZ, c677850Qbc).show();
        infiniAICreationComponent2.d1(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (UnifyAIGCEditLoadingRetryState) (0 == true ? 1 : 0), (AigcClickType) (0 == true ? 1 : 0), (AICreationTaskInfo) (0 == true ? 1 : 0), (Function0) (0 == true ? 1 : 0), (C416920GGh) (0 == true ? 1 : 0), 2045));
    }

    public final void b1(Effect effect, Effect effect2) {
        StickerInfo stickerInfo;
        String effect_id;
        if (!Intrinsics.areEqual(effect, effect2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applyEffect and bizEffect different applyEffect=");
            if (effect != null) {
                effect_id = effect.getEffect_id();
            } else {
                effect_id = null;
            }
            sb.append(effect_id);
            sb.append(" bizEffect:");
            sb.append(effect2.getEffect_id());
            StringBuilderCache.release(sb);
        }
        this.c.setEffect(effect2);
        AICreationEditModel aiCreationEditModel = this.c.getAiCreationEditModel();
        if (aiCreationEditModel != null) {
            aiCreationEditModel.setBackupEffect(effect2);
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = this.c;
        String effect_source_id = effect2.getEffect_source_id();
        if (effect_source_id == null) {
            effect_source_id = effect2.getEffect_id();
        }
        editPageSlideEffectMobModel.setTemplateId(effect_source_id);
        this.c.setEffectListString(effect2.getEffect_id());
        InfiniEditEffectData editPageEffectData = A0().getData().getEditPageEffectData();
        if (editPageEffectData != null) {
            String effectListString = this.c.getEffectListString();
            if (effectListString == null) {
                effectListString = "";
            }
            editPageEffectData.setMStickerID(effectListString);
        }
        InfiniEditEffectData editPageEffectData2 = A0().getData().getEditPageEffectData();
        if (editPageEffectData2 != null && (stickerInfo = editPageEffectData2.getStickerInfo()) != null) {
            stickerInfo.setPropSource("aigc");
        }
    }

    public InfiniAICreationComponent2(AbstractC2274651Dts parentScene, ObjectContainer diContainer, C418320GLr initData) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.a = diContainer;
        this.b = initData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = initData.LIZ;
        this.c = editPageSlideEffectMobModel;
        this.d = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC756950Tfu.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 349));
        this.h = C680170QfM.LIZIZ(diContainer, C0GLV.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0GKU.class);
        C680170QfM.LIZIZ(diContainer, InfiniSlideGroupComponent.class);
        this.k = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.l = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.f13274m = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.n = C680170QfM.LIZIZ(diContainer, C0GKW.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC417940GKf.class);
        this.p = new C692300Qyv<>(Boolean.FALSE);
        this.q = new C694510R5y<>();
        this.r = new C694510R5y<>();
        this.s = new C694510R5y<>();
        this.f13275t = new C694510R5y<>();
        this.u = new C694510R5y<>();
        this.v = new C694510R5y<>();
        this.w = C680170QfM.LIZ(diContainer, CreationData.class);
        editPageSlideEffectMobModel.getEffect();
        AICreationAddEnable.LIZ();
        editPageSlideEffectMobModel.getEffect();
        this.z = true;
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(747));
        this.B = "";
        this.D = this.z ? 1 : 0;
        this.F = C0GKS.LIZIZ;
        this.G = C0GKS.LIZJ;
        this.H = C0GKS.LIZLLL;
        this.I = C0GKS.LJ;
        this.f13272J = C0GKS.LJI;
        this.K = new AtomicBoolean(false);
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 350));
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 348));
        this.f13273O = new CompositeDisposable();
        this.P = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(748));
        this.Q = "InfiniAICreationComponent";
        this.W = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.DISABLE, AreaPriority.DEFAULT);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u0(com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo r44, java.lang.String r45, kotlin.coroutines.Continuation<? super java.lang.Boolean> r46) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2.u0(com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x024d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x0(com.ss.android.ugc.effectmanager.effect.model.Effect r15, boolean r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2.x0(com.ss.android.ugc.effectmanager.effect.model.Effect, boolean, boolean):void");
    }

    public final void a1(final String str, final boolean z, final List list, final List list2) {
        String str2;
        C723090SHw musicInfo;
        AVMusic aVMusic;
        C723090SHw musicInfo2;
        AVMusic aVMusic2;
        C723090SHw musicInfo3;
        AVMusic aVMusic3;
        C723090SHw musicInfo4;
        List<String> music;
        Effect effect = this.c.getEffect();
        Long lValueOf = null;
        if (effect == null || (music = effect.getMusic()) == null || (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music)) == null || !StringExtKt.isNotNullOrEmpty(str2)) {
            InterfaceC756950Tfu interfaceC756950TfuVd0 = vd0();
            if (interfaceC756950TfuVd0 != null && (musicInfo = interfaceC756950TfuVd0.getMusicInfo()) != null && (aVMusic = musicInfo.LIZ) != null) {
                str2 = aVMusic.mid;
            } else {
                str2 = null;
            }
        }
        C0GKU c0gkuF0 = F0();
        if (c0gkuF0 != null) {
            c0gkuF0.c8(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent2$updateClientRenderPacksForMultiMode$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    MultiModeAIGCEditUpdateHelper multiModeAIGCEditUpdateHelper = (MultiModeAIGCEditUpdateHelper) this.this$0.L.getValue();
                    List<AigcMedia> resultPaths = list;
                    List<String> downloadPaths = list2;
                    String str3 = str;
                    boolean z2 = z;
                    multiModeAIGCEditUpdateHelper.getClass();
                    Intrinsics.checkNotNullParameter(resultPaths, "resultPaths");
                    Intrinsics.checkNotNullParameter(downloadPaths, "downloadPaths");
                    multiModeAIGCEditUpdateHelper.LJI(resultPaths, downloadPaths, str3, AIGCRenderStrategy.CLIENT_RENDER, z2);
                    if (list.size() > 1) {
                        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                        if (UnifyAIGCEffectConfig.LJIIJ(this.this$0.getCreationData()) != AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto) {
                            this.this$0.v.LJI(Unit.INSTANCE);
                        }
                    }
                    this.this$0.P0("");
                    return Unit.INSTANCE;
                }
            });
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start apply after refresh musicInfo: ");
        InterfaceC756950Tfu interfaceC756950TfuVd02 = vd0();
        if (interfaceC756950TfuVd02 != null) {
            musicInfo2 = interfaceC756950TfuVd02.getMusicInfo();
        } else {
            musicInfo2 = null;
        }
        sb.append(musicInfo2);
        sb.append("  music: ");
        InterfaceC756950Tfu interfaceC756950TfuVd03 = vd0();
        if (interfaceC756950TfuVd03 != null && (musicInfo4 = interfaceC756950TfuVd03.getMusicInfo()) != null) {
            aVMusic2 = musicInfo4.LIZ;
        } else {
            aVMusic2 = null;
        }
        sb.append(aVMusic2);
        sb.append("  id: ");
        InterfaceC756950Tfu interfaceC756950TfuVd04 = vd0();
        if (interfaceC756950TfuVd04 != null && (musicInfo3 = interfaceC756950TfuVd04.getMusicInfo()) != null && (aVMusic3 = musicInfo3.LIZ) != null) {
            lValueOf = Long.valueOf(aVMusic3.id);
        }
        sb.append(lValueOf);
        StringBuilderCache.release(sb);
        s0(str2);
    }

    public final void U0(List<AigcMedia> list, List<String> list2, String str, AICreationTaskInfo aICreationTaskInfo, boolean z) {
        Pair pair;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        String effectId;
        List<UGCFusionPostProcessResource> listEmptyList;
        List<UGCFusionPostProcessResource> listEmptyList2;
        Effect effectLIZ;
        AIGCUgcFusionToolsData fusionToolsData;
        AIGCUgcFusionToolsData fusionToolsData2;
        Effect effect = null;
        if (CreationReviewerExtKt.w(getCreationData())) {
            AICreationEditModel aiCreationEditModel2 = this.b.LIZ.getAiCreationEditModel();
            if (aiCreationEditModel2 == null || (fusionToolsData2 = aiCreationEditModel2.getFusionToolsData()) == null || (listEmptyList2 = fusionToolsData2.getPostProcessResources()) == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            AICreationEditModel aiCreationEditModel3 = this.b.LIZ.getAiCreationEditModel();
            if (aiCreationEditModel3 != null && (fusionToolsData = aiCreationEditModel3.getFusionToolsData()) != null) {
                effectLIZ = C0GJI.LIZ(fusionToolsData);
            } else {
                effectLIZ = null;
            }
            pair = new Pair(listEmptyList2, effectLIZ);
        } else {
            Effect effectLJJIIZI = CreationReviewerExtKt.LJJIIZI(this.b.LIZ);
            if (effectLJJIIZI != null && !C418540GMn.LJIILL(effectLJJIIZI) && (aiCreationEditModel = this.c.getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null && aiCreationQueueInfo.getMediaType() == AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage.getValue()) {
                Effect effectLJJIIZI2 = CreationReviewerExtKt.LJJIIZI(this.b.LIZ);
                if (effectLJJIIZI2 != null) {
                    effectId = effectLJJIIZI2.getEffectId();
                } else {
                    effectId = null;
                }
                pair = new Pair(CollectionsKt__CollectionsJVMKt.listOf(new UGCFusionPostProcessResource(effectId, "effect")), CreationReviewerExtKt.LJJIIZI(this.b.LIZ));
            } else {
                pair = null;
            }
        }
        C0U8H c0u8h = (C0U8H) this.a.LJIILIIL(null, C0U8H.class);
        if (c0u8h != null) {
            List<AigcMedia> listLIZIZ = C0GJW.LIZIZ(getCreationData());
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            AiGenerationTaskMediaEnum aiGenerationTaskMediaEnumLJIIJ = UnifyAIGCEffectConfig.LJIIJ(getCreationData());
            ALambdaS1S1310000_9 aLambdaS1S1310000_9 = new ALambdaS1S1310000_9(z, (boolean) this, (InfiniAICreationComponent2) list, (List<AigcMedia>) list2, (List<String>) str, (String) 0);
            if (pair == null || (listEmptyList = (List) pair.getFirst()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (pair != null) {
                effect = (Effect) pair.getSecond();
            }
            c0u8h.E9(listLIZIZ, aiGenerationTaskMediaEnumLJIIJ, list, aLambdaS1S1310000_9, listEmptyList, effect, aICreationTaskInfo, new ALambdaS893S0100000_9(this, 821));
        }
    }

    public final void W0(Effect effect, Effect effect2, boolean z, boolean z2, boolean z3) {
        String effectListString;
        String name;
        PackEditorRuntime editor;
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI;
        AIGCPerfMonitor aIGCPerfMonitor = AIGCPerfMonitor.LIZ;
        AIGCPerfMonitor.LIZ.stepEndAndReport("tools_aigc_core_ai_process_all", "download_effect", null, new ALambdaS20S0010000_9(z3, 12));
        T0(false);
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        String str = "";
        if (UnifyAIGCEffectConfig.LJIILL(getCreationData()) && z2) {
            if (this.B != null) {
                InterfaceC741680SwN interfaceC741680SwNA0 = A0();
                if (interfaceC741680SwNA0 != null && (editor = interfaceC741680SwNA0.getEditor()) != null && (iNLEEffectEditorRuntimeLJI = editor.LJI()) != null) {
                    iNLEEffectEditorRuntimeLJI.LJIILLIIL(new String[]{this.B});
                }
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeNormalEffect ");
                sb.append(this.B);
                C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
            }
            P0("");
        }
        AICreationAddEnable.LIZ();
        this.z = true;
        C0GKS.LIZ.LIZJ();
        this.C = effect;
        b1(effect, effect2);
        boolean z4 = this.z;
        this.D = z4 ? 1 : 0;
        Q0(z4 ? 1 : 0);
        Unit unit = null;
        AIGCPerfMonitor.LIZ.stepStartAndReport("tools_aigc_core_ai_process_all", "apply_effect", null, null);
        C0GKU c0gkuF0 = F0();
        if (c0gkuF0 != null) {
            c0gkuF0.v51(effect, z, !this.j);
        }
        String effectUUidInNle = this.c.getEffectUUidInNle();
        if (effectUUidInNle == null) {
            effectUUidInNle = this.B;
        }
        P0(effectUUidInNle);
        rD(true);
        Effect effect3 = this.C;
        if (effect3 != null && (name = effect3.getName()) != null) {
            str = name;
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
        if (!this.F.isEmpty()) {
            Iterator<SlipEffect.SlipAIResult> it = this.F.iterator();
            int i = 0;
            while (it.hasNext()) {
                SlipEffect.SlipAIResult next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                SlipEffect.SlipAIResult slipAIResult = next;
                if (slipAIResult.getType() == SlipAIResultType.EFFECT) {
                    if (this.z) {
                        i--;
                    }
                    if ((!listListOf.isEmpty()) && i >= 0 && i < listListOf.size()) {
                        slipAIResult.getEffect().setName((String) listListOf.get(i));
                    }
                }
                i = i2;
            }
            try {
                C0GKW c0gkwD0 = D0();
                if (c0gkwD0 != null) {
                    c0gkwD0.updateSlideToolView(this.F.get(this.E).getEffect(), false);
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.ai.inf154", "upro4nam1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        C417920GKd.LIZ("send addChallengeEvent when applyEffect");
        C694510R5y<String> c694510R5y = this.f13275t;
        Effect effect4 = this.c.getEffect();
        if (effect4 == null || (effectListString = effect4.getEffectId()) == null) {
            effectListString = this.c.getEffectListString();
        }
        c694510R5y.LJI(effectListString);
        I50();
    }
}
