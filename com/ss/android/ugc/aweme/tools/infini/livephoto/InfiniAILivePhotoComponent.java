package com.ss.android.ugc.aweme.tools.infini.livephoto;

import X.C0A26;
import X.C0GF6;
import X.C0GGF;
import X.C0GGK;
import X.C0GK0;
import X.C0GKK;
import X.C0GNE;
import X.C0GQB;
import X.C0SH7;
import X.C0TMK;
import X.C1G59;
import X.C2260281DSd;
import X.C2260291DSe;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C416630GFe;
import X.C416640GFf;
import X.C416880GGd;
import X.C416920GGh;
import X.C417380GIb;
import X.C417520GIp;
import X.C421770GYy;
import X.C425550Gfe;
import X.C500380Jd3;
import X.C635802Th;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C693630R2o;
import X.C723090SHw;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC417940GKf;
import X.InterfaceC425450GfU;
import X.InterfaceC680210QfQ;
import X.InterfaceC701680RXn;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC761440Tn9;
import X.InterfaceC767530Twy;
import Y.ACListenerS538S0100000_9;
import Y.ACListenerS68S1100000_9;
import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequestKt;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingConfig;
import com.ss.android.ugc.aweme.setting.UnifyLoadingTimeConsumingModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftQueryService;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS123S0110000_9;
import kotlin.jvm.internal.ALambdaS138S1200000_9;
import kotlin.jvm.internal.ALambdaS185S1100000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS72S0100100_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes2.dex */
public final class InfiniAILivePhotoComponent extends LogicComponent<InterfaceC425450GfU> implements InterfaceC425450GfU, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] F;
    public static final List<Pair<String, String>> G;
    public static final List<Pair<String, String>> H;
    public static final List<Pair<String, String>> I;
    public ValueAnimator A;
    public C0GQB B;
    public boolean C;
    public boolean D;
    public AigcAsyncTemplateInfo E;
    public final ObjectContainer a;
    public final MutableLiveData<C693630R2o<InterfaceC741680SwN>> b;
    public final MutableLiveData c;
    public final MutableLiveData<Float> d;
    public final MutableLiveData<Integer> e;
    public final MutableLiveData<C416920GGh> f;
    public final MutableLiveData<Unit> g;
    public final MutableLiveData<AIGCLivePhotoLoadingState> h;
    public final C680150QfK i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13407m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final CompositeDisposable q;
    public final MutableLiveData<C693630R2o<InterfaceC741680SwN>> r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f13408t;
    public final Set<UIAreaManagerReason> u;
    public final Mutex v;
    public final Lazy w;
    public final Lazy x;
    public C416640GFf y;
    public boolean z;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniAILivePhotoComponent";
    }

    @Override // X.InterfaceC425450GfU
    public final MutableLiveData QS0() {
        return this.f;
    }

    @Override // X.InterfaceC425450GfU
    public final MutableLiveData<AIGCLivePhotoLoadingState> Wt0() {
        return this.h;
    }

    @Override // X.InterfaceC425450GfU
    public final MutableLiveData dj() {
        return this.r;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC425450GfU
    public final LiveData getProgress() {
        return this.d;
    }

    @Override // X.InterfaceC425450GfU
    public final MutableLiveData og() {
        return this.c;
    }

    @Override // X.InterfaceC425450GfU
    public final MutableLiveData zf1() {
        return this.e;
    }

    public final InfiniWindowsPreviewApi A0() {
        return (InfiniWindowsPreviewApi) this.f13408t.getValue(this, F[10]);
    }

    public final C0GK0 D0() {
        return (C0GK0) this.s.getValue(this, F[9]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.i.getValue(this, F[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        I0("[onDestroy]");
        t0(false);
    }

    public final InfiniMusicPreloadApi z0() {
        return (InfiniMusicPreloadApi) this.l.getValue(this, F[3]);
    }

    public final void P0() {
        C635802Th.LIZ(this.r, new C693630R2o(A0().r5()));
    }

    @Override // X.InterfaceC425450GfU
    public final boolean PI() {
        if (!this.u.isEmpty()) {
            if (this.u.size() != 1 || !this.u.contains(UIAreaManagerReason.SlideSlipBottomSticker)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        I0("[onPause]");
        this.z = false;
        C425550Gfe.LIZIZ.LIZ();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        I0("[onResume]");
        this.z = true;
        if (!this.C && !getCreationData().realFromDraft()) {
            VO(false);
        }
    }

    @Override // X.InterfaceC425450GfU
    public final boolean vC() {
        Pair<String, String> pairE0 = E0("result");
        String first = pairE0.getFirst();
        pairE0.getSecond();
        if (first.length() > 0) {
            return true;
        }
        return false;
    }

    public final void N0() {
        I0("loopMusic music");
        C723090SHw musicInfo = getCreationData().getEditorData().getAudioData().getMusicInfo();
        if (musicInfo != null) {
            ((C0SH7) this.f13407m.getValue(this, F[4])).LJJLIIIJJI(InfiniMusicPlayInfo.copy$default(musicInfo.LIZJ, 0L, 0L, false, false, 0, 31, null));
        }
    }

    public final void Q0() {
        InterfaceC701680RXn interfaceC701680RXnLJJJJJ = C2268221DjV.LIZ().LJJJJJ();
        CreationData creationData = getCreationData();
        String creationId = getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        interfaceC701680RXnLJJJJJ.saveInfiniCheckPoint(creationData, creationId, 4, null);
    }

    public final C417380GIb B0() {
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ;
        UnifyLoadingTimeConsumingModel unifyLoadingTimeConsumingModel = SupportUnifyAIGCEditLoadingConfig.INSTANCE.getGetConfig().get(UnifyAIGCLoadingSceneDisplay.PROP.getValue());
        if (unifyLoadingTimeConsumingModel == null) {
            unifyLoadingTimeConsumingModel = new UnifyLoadingTimeConsumingModel(30000L, 30000L, 60000L, null, null, false);
        }
        boolean z = false;
        if (getCreationData().realFromDraft() && (aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(getCreationData())) != null && aigcLivePhotoInfoLJJIIJ.taskIsRunning()) {
            z = true;
        }
        return new C417380GIb(unifyLoadingTimeConsumingModel, true, true, z);
    }

    public final void T0() {
        if (!getCreationData().realFromDraft() && !getCreationData().fromDraft()) {
            I0("ai live photo skip save draft manually because not from draft");
            return;
        }
        if (Intrinsics.areEqual(getCreationData().getEditorData().getEnterFrom(), "aigc_notice_queue_without_draft")) {
            I0("ai live photo skip save draft manually because from no draft");
            return;
        }
        C2268221DjV.LIZ().LJJLIIIJL();
        DraftQueryService draftQueryService = C0GGK.LIZJ;
        String creationId = getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        if (draftQueryService.queryDraft(creationId, RestoreRequestKt.restore(AFLambdaS362S0000000_9.get$arr$(549))) == null) {
            I0("ai live photo skip save draft manually because draft is null");
            return;
        }
        I0("ai live photo start save draft manually");
        InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) this.o.getValue(this, F[6]);
        if (infiniSaveDraftApi != null) {
            infiniSaveDraftApi.OH(DraftSaveFrom.AI_CREATION_QUEUE, new ALambdaS893S0100000_9(this, 957), new ALambdaS946S0100000_9(this, 88), null);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        AigcAsyncTemplateInfo aigcAsyncTemplateInfo;
        InfiniEditEffectData editPageEffectData;
        AigcInfoModel aigcInfoModel;
        super.onCreate();
        C2268221DjV.LIZ().LJJJI().LIZIZ().LJIIZILJ();
        if (getCreationData().realFromDraft()) {
            InfiniPackData infiniPackData = getCreationData().getEditorData().getPackData().get(0);
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (aigcInfoModel = editPageEffectData.getAigcInfoModel()) != null) {
                aigcAsyncTemplateInfo = aigcInfoModel.getAigcAsyncTemplateInfo();
            } else {
                aigcAsyncTemplateInfo = null;
            }
            this.E = aigcAsyncTemplateInfo;
        }
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS893S0100000_9(this, 948));
        }
        if (this.a.LIZLLL(InterfaceC767530Twy.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC767530Twy.class, new ALambdaS893S0100000_9(this, 949));
        }
        if (this.a.LIZLLL(InterfaceC417940GKf.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC417940GKf.class, new ALambdaS893S0100000_9(this, 950));
        }
        if (this.a.LIZLLL(InfiniSaveDraftApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniSaveDraftApi.class, new ALambdaS893S0100000_9(this, 951));
        }
        this.g.observe(this, new C421770GYy(new ALambdaS893S0100000_9(this, 956)));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAILivePhotoComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAILivePhotoComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAILivePhotoComponent.class, "infiniModeChangeApi", "getInfiniModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/maintrack/InfiniModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniAILivePhotoComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniAILivePhotoComponent.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniAILivePhotoComponent.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniAILivePhotoComponent.class, "infiniSaveDraftApi", "getInfiniSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniAILivePhotoComponent.class, "infiniAiEditConflictApi", "getInfiniAiEditConflictApi()Lcom/ss/android/ugc/aweme/tools/infini/aiediting/InfiniAIEditConflictApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniAILivePhotoComponent.class, "unifyLoadingApi", "getUnifyLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniAILivePhotoComponent.class, "unifyTaskLogicApi", "getUnifyTaskLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditTaskLogicApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniAILivePhotoComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        F = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.ERASE;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition2 = OptimizeEditToolbarLocalPosition.AI_IMAGE_EXPAND;
        G = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(optimizeEditToolbarLocalPosition.getConfName(), "eraser"), new Pair(optimizeEditToolbarLocalPosition2.getConfName(), "expend")});
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition3 = OptimizeEditToolbarLocalPosition.IMAGE_TEMPLATE;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition4 = OptimizeEditToolbarLocalPosition.GENERIC_TEMPLATE;
        H = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(optimizeEditToolbarLocalPosition3.getConfName(), "mv"), new Pair(optimizeEditToolbarLocalPosition4.getConfName(), "mv")});
        I = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(optimizeEditToolbarLocalPosition.getConfName(), "eraser"), new Pair(optimizeEditToolbarLocalPosition2.getConfName(), "expend"), new Pair(optimizeEditToolbarLocalPosition3.getConfName(), "mv"), new Pair(optimizeEditToolbarLocalPosition4.getConfName(), "mv")});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02be A[PHI: r10 r12
      0x02be: PHI (r10v11 com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel) = 
      (r10v9 com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel)
      (r10v12 com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel)
     binds: [B:197:0x0440, B:132:0x02bc] A[DONT_GENERATE, DONT_INLINE]
      0x02be: PHI (r12v5 java.lang.String) = (r12v2 java.lang.String), (r12v7 java.lang.String) binds: [B:197:0x0440, B:132:0x02bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0421  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U0() {
        /*
            Method dump skipped, instructions count: 1218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent.U0():void");
    }

    public final void I0(String str) {
        C1G59.LJIILJJIL(ToolsLogBusiness.AigcCore.INSTANCE, "InfiniAILivePhotoComponent", str);
    }

    public final void t0(boolean z) {
        C417520GIp.LIZ(new ALambdaS123S0110000_9(this, z, 2));
    }

    public final void O0(float f) {
        this.d.setValue(Float.valueOf(f));
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(getCreationData());
        if (aigcLivePhotoInfoLJJIIJ != null) {
            aigcLivePhotoInfoLJJIIJ.setTaskProgress((int) f);
        }
    }

    public final void x0(C416920GGh c416920GGh) {
        C635802Th.LIZ(this.h, AIGCLivePhotoLoadingState.CANCEL);
        CreationReviewerExtKt.e0(getCreationData(), AFLambdaS362S0000000_9.get$arr$(546));
        C417520GIp.LIZ(new ALambdaS534S0200000_9(this, c416920GGh, 103));
    }

    public final boolean F0(boolean z) {
        List<AIGenerationLivePhotoInfo> livePhotoResult;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ2;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ3 = CreationReviewerExtKt.LJJIIJ(getCreationData());
        if (aigcLivePhotoInfoLJJIIJ3 != null && (livePhotoResult = aigcLivePhotoInfoLJJIIJ3.getLivePhotoResult()) != null && !livePhotoResult.isEmpty() && (aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(getCreationData())) != null && aigcLivePhotoInfoLJJIIJ.getMode() == -2 && (aigcLivePhotoInfoLJJIIJ2 = CreationReviewerExtKt.LJJIIJ(getCreationData())) != null && aigcLivePhotoInfoLJJIIJ2.getTaskStatus() == 3 && ((this.u.isEmpty() || (this.u.size() == 1 && this.u.contains(UIAreaManagerReason.SlideSlipBottomSticker))) && this.z && (z || !this.C))) {
            return true;
        }
        return false;
    }

    public InfiniAILivePhotoComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        MutableLiveData<C693630R2o<InterfaceC741680SwN>> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = mutableLiveData;
        this.d = new MutableLiveData<>(Float.valueOf(0.0f));
        this.e = new MutableLiveData<>(0);
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>(AIGCLivePhotoLoadingState.IDLE);
        this.i = C680170QfM.LIZ(diContainer, CreationData.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC756950Tfu.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0GNE.class);
        this.l = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.f13407m = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.n = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.o = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC761440Tn9.class);
        this.q = new CompositeDisposable();
        this.r = new MutableLiveData<>();
        C680170QfM.LIZIZ(diContainer, InterfaceC417940GKf.class);
        this.s = C680170QfM.LIZIZ(diContainer, C0GK0.class);
        this.f13408t = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.u = new LinkedHashSet();
        this.v = MutexKt.Mutex$default(false, 1, null);
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 485));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 479));
    }

    public final Pair<String, String> E0(String str) {
        List<Pair<String, String>> list;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        if (Intrinsics.areEqual(str, "before")) {
            list = H;
        } else {
            list = I;
        }
        for (Pair<String, String> pair : list) {
            Function0 function0 = (Function0) MapsKt__MapsKt.mapOf(TuplesKt.to(OptimizeEditToolbarLocalPosition.ERASE.getConfName(), new ALambdaS185S1100000_9(str, this, 17)), TuplesKt.to(OptimizeEditToolbarLocalPosition.AI_IMAGE_EXPAND.getConfName(), new ALambdaS185S1100000_9(str, this, 18)), TuplesKt.to(OptimizeEditToolbarLocalPosition.IMAGE_TEMPLATE.getConfName(), new ALambdaS840S0100000_9(this, 483)), TuplesKt.to(OptimizeEditToolbarLocalPosition.GENERIC_TEMPLATE.getConfName(), new ALambdaS840S0100000_9(this, 484))).get(pair.getFirst());
            String str2 = "";
            if (function0 != null) {
                Pair pair2 = (Pair) function0.invoke();
                boolean zBooleanValue = ((Boolean) pair2.getFirst()).booleanValue();
                String str3 = (String) pair2.getSecond();
                if (!zBooleanValue) {
                    str3 = "";
                } else if (str3 != null) {
                }
                str2 = str3;
            }
            if (str2.length() != 0) {
                Intrinsics.checkNotNull(str2);
                if (sb.length() == 0) {
                    sb.append(str2);
                    sb2.append(pair.getSecond());
                } else {
                    sb.append("、");
                    sb.append(str2);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(pair.getSecond());
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[getUnsupportedToolbarConfigNames] effectOperation: ");
        sb3.append((Object) sb);
        I0(StringBuilderCache.release(sb3));
        return new Pair<>(sb.toString(), sb2.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0115  */
    @Override // X.InterfaceC425450GfU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M5(X.InterfaceC741680SwN r12) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent.M5(X.0SwN):void");
    }

    @Override // X.InterfaceC425450GfU
    public final void VO(boolean z) {
        InfiniEditEffectData editPageEffectData;
        AICreationEditModel aiCreationEditModel;
        Effect backupEffect;
        AIGCMobParams aigcMobParams;
        AIGCCoreMobParams coreMobParams;
        String stickerId;
        TextView textViewLIZ;
        Effect effect;
        String effectId;
        List<AIGenerationLivePhotoInfo> livePhotoResult;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[dealUpdateClips] isNeedUpdateClip: ");
        sb.append(F0(z));
        I0(StringBuilderCache.release(sb));
        String effectId2 = null;
        if (!F0(z)) {
            AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ3 = CreationReviewerExtKt.LJJIIJ(getCreationData());
            if (aigcLivePhotoInfoLJJIIJ3 != null && (livePhotoResult = aigcLivePhotoInfoLJJIIJ3.getLivePhotoResult()) != null && !livePhotoResult.isEmpty() && (aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(getCreationData())) != null && aigcLivePhotoInfoLJJIIJ.getMode() == -2 && (aigcLivePhotoInfoLJJIIJ2 = CreationReviewerExtKt.LJJIIJ(getCreationData())) != null && aigcLivePhotoInfoLJJIIJ2.getTaskStatus() == 3 && this.z) {
                P0();
                return;
            }
            return;
        }
        Pair<String, String> pairE0 = E0("result");
        String first = pairE0.getFirst();
        String second = pairE0.getSecond();
        if (first.length() > 0) {
            if (!this.C) {
                P0();
                this.C = true;
                return;
            }
            if (this.B == null) {
                Context contextLJFF = C2274291DtI.LJFF(this);
                C0GKK c0gkk = new C0GKK();
                c0gkk.LIZ.LIZIZ = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f11047d);
                c0gkk.LIZ.LIZ = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f11047a, first);
                String string = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f110cca);
                ACListenerS538S0100000_9 aCListenerS538S0100000_9 = new ACListenerS538S0100000_9(this, 13);
                C2260291DSe c2260291DSe = c0gkk.LIZ;
                c2260291DSe.LJI = string;
                c2260291DSe.LJII = new ACListenerS538S0100000_9(aCListenerS538S0100000_9, 16);
                String string2 = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f11647a);
                ACListenerS68S1100000_9 aCListenerS68S1100000_9 = new ACListenerS68S1100000_9(this, second, 2);
                C2260291DSe c2260291DSe2 = c0gkk.LIZ;
                c2260291DSe2.LIZLLL = string2;
                c2260291DSe2.LJ = new ACListenerS538S0100000_9(aCListenerS68S1100000_9, 17);
                this.B = C2260281DSd.LIZ(contextLJFF, c0gkk);
            }
            C0GQB c0gqb = this.B;
            if (c0gqb != null && c0gqb.LIZJ.isShowing()) {
                return;
            }
            String strLIZIZ = C0TMK.LIZIZ(getCreationData());
            String value = AigcMediaEnum.LivePhoto.getValue();
            AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ4 = CreationReviewerExtKt.LJJIIJ(getCreationData());
            if (aigcLivePhotoInfoLJJIIJ4 != null && (effect = aigcLivePhotoInfoLJJIIJ4.getEffect()) != null && (effectId = effect.getEffectId()) != null) {
                effectId2 = effectId;
            } else {
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
                if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
                    AigcInfoModel aigcInfoModel = editPageEffectData.getAigcInfoModel();
                    if (aigcInfoModel != null && (aigcMobParams = aigcInfoModel.getAigcMobParams()) != null && (coreMobParams = aigcMobParams.getCoreMobParams()) != null && (stickerId = coreMobParams.getStickerId()) != null) {
                        effectId2 = stickerId;
                    } else {
                        EditPageSlideEffectMobModel editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel();
                        if (editPageSlideEffectMobModel != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (backupEffect = aiCreationEditModel.getBackupEffect()) != null) {
                            effectId2 = backupEffect.getEffectId();
                        }
                    }
                }
            }
            InfiniAIStickerMobExtKt.LJIILJJIL(strLIZIZ, value, second, effectId2);
            C0GQB c0gqb2 = this.B;
            if (c0gqb2 != null && (textViewLIZ = c0gqb2.LIZ()) != null) {
                textViewLIZ.setText(C2274291DtI.LJFF(this).getString(R.string.__res_0x7f11047a, first));
            }
            C0GQB c0gqb3 = this.B;
            if (c0gqb3 == null) {
                return;
            }
            c0gqb3.LIZIZ();
            return;
        }
        if (!this.u.isEmpty()) {
            return;
        }
        U0();
    }

    public final void u0(C416630GFe c416630GFe) {
        Integer waitMinutesImpl;
        int iIntValue;
        final AICreationTaskInfo aICreationTaskInfo = c416630GFe.LIZJ;
        final AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = c416630GFe.LJ;
        C416920GGh c416920GGhLIZIZ = null;
        if (!c416630GFe.LIZ || (aigcProcessTaskInfoResponse != null && aigcProcessTaskInfoResponse.getTaskStatusImpl() == AiGenerationTaskStatusEnum.AiGenerationTaskStatusFailed.getValue())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[dealAigcQueryResult] query fail, queryResult: ");
            sb.append(c416630GFe);
            I0(StringBuilderCache.release(sb));
            if (aigcProcessTaskInfoResponse != null) {
                c416920GGhLIZIZ = C416880GGd.LIZIZ(aigcProcessTaskInfoResponse);
            }
            x0(c416920GGhLIZIZ);
            return;
        }
        if (c416630GFe.LIZIZ && aigcProcessTaskInfoResponse != null && aICreationTaskInfo != null) {
            if (aigcProcessTaskInfoResponse.getTaskStatusImpl() != AiGenerationTaskStatusEnum.AiGenerationTaskStatusFinished.getValue() && aigcProcessTaskInfoResponse.getTaskStatusImpl() != AiGenerationTaskStatusEnum.AiGenerationTaskGeneratedButNotReviewed.getValue()) {
                if (aigcProcessTaskInfoResponse.getTaskStatusImpl() == AiGenerationTaskStatusEnum.AiGenerationTaskStatusRunning.getValue()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[dealAigcQueryResult] query success, in progress, taskInfo: ");
                    sb2.append(aICreationTaskInfo);
                    sb2.append(", response: ");
                    sb2.append(aigcProcessTaskInfoResponse);
                    I0(StringBuilderCache.release(sb2));
                    AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse2 = c416630GFe.LJ;
                    if (aigcProcessTaskInfoResponse2 != null && (waitMinutesImpl = aigcProcessTaskInfoResponse2.getWaitMinutesImpl()) != null && (iIntValue = waitMinutesImpl.intValue()) > 0) {
                        C417520GIp.LIZ(new ALambdaS72S0100100_9(this, iIntValue * 60 * 1000, 3));
                        return;
                    }
                    return;
                }
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[dealAigcQueryResult] query success, update result, taskInfo: ");
            sb3.append(aICreationTaskInfo);
            sb3.append(", response: ");
            sb3.append(aigcProcessTaskInfoResponse);
            I0(StringBuilderCache.release(sb3));
            C0GGF c0ggfLIZIZ = C2268221DjV.LIZ().LJIIIIZZ().LIZIZ();
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            c0ggfLIZIZ.LIZLLL(aigcProcessTaskInfoResponse, aICreationTaskInfo, UnifyAIGCEffectConfig.LJIILL(getCreationData()), new C0GF6() { // from class: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent$dealAigcQueryResult$1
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

                /* JADX WARN: Removed duplicated region for block: B:48:0x00f7  */
                /* JADX WARN: Removed duplicated region for block: B:51:0x00fc A[PHI: r7
                  0x00fc: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:49:0x00f8, B:34:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.C0GF6
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZLLL(int r14, com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse r15, java.lang.Exception r16) {
                    /*
                        Method dump skipped, instructions count: 279
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent$dealAigcQueryResult$1.LIZLLL(int, com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse, java.lang.Exception):void");
                }
            });
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[dealAigcQueryResult] query success, but wrong state, useNew: ");
        sb4.append(c416630GFe.LIZIZ);
        sb4.append(" taskInfo: ");
        sb4.append(aICreationTaskInfo);
        sb4.append(" response: ");
        sb4.append(aigcProcessTaskInfoResponse);
        I0(StringBuilderCache.release(sb4));
        if (aigcProcessTaskInfoResponse != null) {
            c416920GGhLIZIZ = C416880GGd.LIZIZ(aigcProcessTaskInfoResponse);
        }
        x0(c416920GGhLIZIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0276 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s0(boolean r29, kotlin.coroutines.Continuation<? super kotlin.Unit> r30) {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent.s0(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC425450GfU
    public final void ub1(String reason, Function0<Unit> function0, Function0<Unit> function02) {
        AICreationQueueInfo aiCreationQueueInfo;
        String taskId;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ;
        Intrinsics.checkNotNullParameter(reason, "reason");
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ2 = CreationReviewerExtKt.LJJIIJ(getCreationData());
        if (aigcLivePhotoInfoLJJIIJ2 != null && (taskId = aigcLivePhotoInfoLJJIIJ2.getTaskId()) != null) {
            if (taskId != null && (aigcLivePhotoInfoLJJIIJ = CreationReviewerExtKt.LJJIIJ(getCreationData())) != null && aigcLivePhotoInfoLJJIIJ.taskIsRunning()) {
                C0GK0 c0gk0D0 = D0();
                if (c0gk0D0 != null) {
                    c0gk0D0.Ot(taskId, reason, new ALambdaS138S1200000_9(this, (InfiniAILivePhotoComponent) taskId, (String) function0, (Function0<Unit>) 20), new ALambdaS138S1200000_9(this, (InfiniAILivePhotoComponent) taskId, (String) function02, (Function0<Unit>) 21), new ALambdaS840S0100000_9(function02, (Function0<? extends ArrayList<C0A26>>) 481));
                    return;
                }
                return;
            }
        } else {
            if (!Intrinsics.areEqual(this.d.getValue(), 0.0f)) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11047b, C2274291DtI.LJ(this));
            }
            CreationReviewerExtKt.e0(getCreationData(), AFLambdaS362S0000000_9.get$arr$(545));
            AICreationEditModel aICreationEditModelLJJIFFI = CreationReviewerExtKt.LJJIFFI(getCreationData());
            if (aICreationEditModelLJJIFFI != null && (aiCreationQueueInfo = aICreationEditModelLJJIFFI.getAiCreationQueueInfo()) != null) {
                aiCreationQueueInfo.setStatus(5);
            }
            P0();
            t0(true);
        }
        if (function0 != null) {
            function0.invoke();
        }
    }
}
