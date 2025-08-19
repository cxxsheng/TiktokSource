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
import X.C0GK5;
import X.C0GK6;
import X.C0GK7;
import X.C0GKB;
import X.C0GKC;
import X.C0GKD;
import X.C0GZ4;
import X.C0RQX;
import X.C0SH7;
import X.C0SPH;
import X.C0TD2;
import X.C0U8H;
import X.C0UCM;
import X.C1748690vUu;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2276561Dwx;
import X.C415120G9j;
import X.C416440GEl;
import X.C416920GGh;
import X.C417040GGt;
import X.C417340GHx;
import X.C417830GJu;
import X.C417920GKd;
import X.C418320GLr;
import X.C418330GLs;
import X.C418540GMn;
import X.C419430GPy;
import X.C429440Glv;
import X.C500380Jd3;
import X.C676260QXt;
import X.C677850Qbc;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C691240QxD;
import X.C692300Qyv;
import X.C694510R5y;
import X.C699860RQn;
import X.C723090SHw;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC417940GKf;
import X.InterfaceC418310GLq;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC762870TpS;
import Y.AObjectS282S0100000_9;
import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.ProcessType;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.AICreationLoraCustomBusinessReEnterOriginalParams;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.experiment.EnableMultiEffectFollowShootConfig;
import com.ss.android.ugc.aweme.experiment.EnableMultiEffectFollowShootLoraUgc;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.AICreationCancelInProgressTask;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingProgressingDraft;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SaveLocalMedias;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.toolbar.AILivePhotoEditToolbarExperiment;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.task.MultiModeCreationDataAIGCResultDataProcessor;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creative.AigcLoraCoverImgModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.RecordPropModel;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import com.ss.ugc.aweme.creative.ShootModel;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS130S0400000_9;
import kotlin.jvm.internal.ALambdaS2S1201100_9;
import kotlin.jvm.internal.ALambdaS361S0000000_9;
import kotlin.jvm.internal.ALambdaS42S1300000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS79S1300000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes2.dex */
public final class InfiniAICreationNewComponent extends LogicComponent<InterfaceC418310GLq> implements InterfaceC418310GLq, InterfaceC1882870yzK, InterfaceC680210QfQ, CoroutineScope, InterfaceC762870TpS {
    public static final /* synthetic */ KProperty<Object>[] L;
    public SynRequestStatus A;
    public Integer B;
    public String C;
    public Effect D;
    public final Effect E;
    public final Function0<Unit> F;
    public Job G;
    public final CompositeDisposable H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f13277J;
    public final C679470QeE K;
    public final ObjectContainer a;
    public final C418320GLr b;
    public final C694510R5y<Effect> c;
    public final C692300Qyv<Boolean> d;
    public final C692300Qyv<Effect> e;
    public final CoroutineContext f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13278m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680160QfL p;
    public final MutableLiveData<Boolean> q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13279t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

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

    @Override // X.InterfaceC418100GKv
    public final void clearEffectCache() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniAICreationNewComponent";
    }

    @Override // X.InterfaceC418310GLq
    public final void start() {
    }

    @Override // X.InterfaceC418100GKv
    public final void wh() {
    }

    @Override // X.InterfaceC418310GLq
    public final C692300Qyv Je0() {
        return this.d;
    }

    @Override // X.InterfaceC418310GLq
    public final C692300Qyv LJIIJ() {
        return this.e;
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.K;
    }

    @Override // X.InterfaceC418310GLq
    public final Integer Oo() {
        return this.B;
    }

    @Override // X.InterfaceC418310GLq
    public final C694510R5y Rk0() {
        return this.c;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC418310GLq
    public final boolean Y0() {
        return T0();
    }

    public final InfiniEditEffectData A0() {
        return (InfiniEditEffectData) this.r.getValue();
    }

    public final EditPageSlideEffectMobModel B0() {
        return (EditPageSlideEffectMobModel) this.s.getValue();
    }

    public final InfiniWindowsPreviewApi E0() {
        return (InfiniWindowsPreviewApi) this.j.getValue(this, L[3]);
    }

    public final C0SH7 F0() {
        return (C0SH7) this.l.getValue(this, L[7]);
    }

    public final InfiniMusicPreloadApi I0() {
        return (InfiniMusicPreloadApi) this.n.getValue(this, L[9]);
    }

    @Override // X.InterfaceC418310GLq
    public final boolean Jk() {
        SynRequestStatus synRequestStatus = this.A;
        if (synRequestStatus != SynRequestStatus.START && synRequestStatus != SynRequestStatus.FAILURE) {
            return false;
        }
        return true;
    }

    public final boolean N0() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    public final InterfaceC417940GKf P0() {
        return (InterfaceC417940GKf) this.p.getValue(this, L[11]);
    }

    public final boolean T0() {
        return ((Boolean) this.v.getValue()).booleanValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.g.getValue(this, L[0]);
    }

    @Override // X.InterfaceC418310GLq
    public final boolean isSuccess() {
        if (this.A == SynRequestStatus.SUCCESS) {
            return true;
        }
        return false;
    }

    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.h.getValue(this, L[1]);
    }

    public final C0GKB x0() {
        return (C0GKB) this.k.getValue(this, L[6]);
    }

    public final C0GK7 z0() {
        return (C0GK7) this.i.getValue(this, L[2]);
    }

    public final boolean D0() {
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        return UnifyAIGCEffectConfig.LJIIJJI(B0(), getCreationData().isFromCrash());
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        if (AICreationCancelInProgressTask.LIZIZ()) {
            Job job = this.G;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.G = null;
        }
    }

    public final boolean O0() {
        Effect effect;
        if (T0() || (((effect = this.D) != null || (effect = B0().getEffect()) != null) && C418540GMn.LJJIJLIJ(effect))) {
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            if (!UnifyAIGCEffectConfig.LJFF(getCreationData())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void U0() {
        C0SH7 c0sh7F0;
        C723090SHw musicInfo = getCreationData().getEditorData().getAudioData().getMusicInfo();
        if (musicInfo != null && (c0sh7F0 = F0()) != null) {
            c0sh7F0.LJJLIIIJJI(InfiniMusicPlayInfo.copy$default(musicInfo.LIZJ, 0L, 0L, false, false, 0, 31, null));
        }
    }

    public final String getStickerId() {
        String effectListString;
        Effect effect;
        String effectId;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelB0 = B0();
        if (editPageSlideEffectMobModelB0 == null || (effect = editPageSlideEffectMobModelB0.getEffect()) == null || (effectId = effect.getEffectId()) == null) {
            EditPageSlideEffectMobModel editPageSlideEffectMobModelB02 = B0();
            if (editPageSlideEffectMobModelB02 == null || (effectListString = editPageSlideEffectMobModelB02.getEffectListString()) == null) {
                return "";
            }
            return effectListString;
        }
        return effectId;
    }

    public final void u0() {
        Log.INSTANCE.d("aigc_sync", "click retry");
        Integer num = this.B;
        if (num != null && num.intValue() == 3002467) {
            Activity activityLJ = C2274291DtI.LJ(this);
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = "请修改关键词后再重试";
            c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
            return;
        }
        d1(true);
    }

    @Override // X.InterfaceC418310GLq
    public final String uz0() {
        if (!T0() && !CreationReviewerExtKt.LLJJIJIL(getCreationData())) {
            String string = C2274291DtI.LJ(this).getString(R.string.__res_0x7f114e3c);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = C2274291DtI.LJ(this).getString(R.string.__res_0x7f114e3b);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniAICreationNewComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniAICreationNewComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniAICreationNewComponent.class, "aigcLoadingApi", "getAigcLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniAICreationNewComponent.class, "infiniPreviewApi", "getInfiniPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniAICreationNewComponent.class, "editSlideSlipBottomStickerApi", "getEditSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniAICreationNewComponent.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniAICreationNewComponent.class, "aiLoraPostProcessApi", "getAiLoraPostProcessApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAILoraPostProcessApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniAICreationNewComponent.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InfiniAICreationNewComponent.class, "musicPanelApi", "getMusicPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/music/edit/panel/InfiniMusicPanelComponentApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InfiniAICreationNewComponent.class, "musicPreloadApi", "getMusicPreloadApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniMusicPreloadApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InfiniAICreationNewComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InfiniAICreationNewComponent.class, "unifyAigcLoadingApi", "getUnifyAigcLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/UnifyAIGCEditLoadingApiComponent;", 0);
        Reflection.property1(propertyReference1Impl12);
        L = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC418310GLq
    public final void g21() {
        AIGCUGCLORAData ugcLoraData;
        IExternalService orNull;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        AICreationLoraCustomBusinessReEnterOriginalParams originalParams;
        String strLJIIJ;
        AIGCUGCLORAData ugcLoraData2;
        AIGCUGCLORAData ugcLoraData3;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        AICreationEditModel aiCreationEditModel2 = this.b.LIZ.getAiCreationEditModel();
        List<AigcRefImageResource> refImageResources = null;
        if (aiCreationEditModel2 == null || (ugcLoraData = aiCreationEditModel2.getUgcLoraData()) == null || !Intrinsics.areEqual(ugcLoraData.getFromCustomKeywords(), Boolean.TRUE) || getCreationData().realFromDraft()) {
            return;
        }
        if ((!AIGCRetryConfig.LIZ() || !Intrinsics.areEqual(getCreationData().getEditorData().getEnterFrom(), "aigc_notice_queue_without_draft") || (aiCreationEditModel = this.b.LIZ.getAiCreationEditModel()) == null || (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) == null || !aiCreationQueueInfo.isFailed()) && !AigcUgcFusionMainConfig.LIZ() && (orNull = IExternalService.Companion.getOrNull()) != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
            Activity activityLJ = C2274291DtI.LJ(this);
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_internal", true);
            bundle.putString("type", "lora_custom");
            bundle.putString("aigc_create_way", this.b.LIZ.getAigcCreateWay());
            LoraUgcPrompt ugcPrompts = ugcLoraData.getUgcPrompts();
            Effect effect = this.E;
            String lokiParamStr = ugcLoraData.getLokiParamStr();
            AICreationEditModel aiCreationEditModel3 = this.b.LIZ.getAiCreationEditModel();
            if (aiCreationEditModel3 != null && (ugcLoraData3 = aiCreationEditModel3.getUgcLoraData()) != null) {
                originalParams = ugcLoraData3.getOriginalParams();
            } else {
                originalParams = null;
            }
            AICreationEditModel aiCreationEditModel4 = this.b.LIZ.getAiCreationEditModel();
            if (aiCreationEditModel4 != null && (ugcLoraData2 = aiCreationEditModel4.getUgcLoraData()) != null) {
                refImageResources = ugcLoraData2.getRefImageResources();
            }
            boolean z = true;
            bundle.putParcelable("lora_custom_params", new AICreationLoraCustomBusinessParams(null, ugcPrompts, refImageResources, z, z, effect, lokiParamStr, z, originalParams, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, C0RQX.LIZLLL(this.E), 3584));
            bundle.putString("enter_from", getCreationData().getEditReportModel().getEnterFrom());
            bundle.putString("shoot_way", getCreationData().getEditReportModel().getShootWay());
            bundle.putString("shoot_enter_from", getCreationData().getEditReportModel().getShootEnterFrom());
            bundle.putInt("shoot_mode", getCreationData().getShootModel().getShootMode());
            bundle.putString("creation_id", C500380Jd3.LIZ());
            bundle.putString("ai_creation_queue_tab_name", ugcLoraData.getAiTabName());
            Effect effect2 = B0().getEffect();
            if (effect2 == null || (strLJIIJ = C418540GMn.LJIIJ(effect2)) == null) {
                strLJIIJ = "lora_ai_ugc";
            }
            bundle.putString("aigc_type", strLJIIJ);
            iAICreationQueueServiceAiCreationQueueService.gotoAILoraUgcCustomKeywordsPage(activityLJ, bundle);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        String text;
        String effectId;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        AICreationEditModel aiCreationEditModel2;
        AICreationQueueInfo aiCreationQueueInfo2;
        String effectListString;
        String taskId;
        String effectListString2;
        AICreationQueueInfo aiCreationQueueInfo3;
        AICreationQueueInfo aiCreationQueueInfo4;
        AICreationEditModel aiCreationEditModel3;
        AICreationEditModel aiCreationEditModel4;
        AICreationQueueInfo aiCreationQueueInfo5;
        String effectId2;
        AICreationQueueInfo aiCreationQueueInfo6;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        AICreationTaskInfo aICreationTaskInfo;
        AICreationQueueInfo aiCreationQueueInfo7;
        AICreationQueueInfo aiCreationQueueInfo8;
        String taskId2;
        String postResultPath;
        String postFirstFramePath;
        String postResultPath2;
        String postWatermarkResultPath;
        AIGCUGCLORAData ugcLoraData;
        AIGCUGCLORAData ugcLoraData2;
        String postResultPath3;
        String postWatermarkResultPath2;
        AIGCUGCLORAData ugcLoraData3;
        AIGCUGCLORAData ugcLoraData4;
        AIGCUGCLORAData ugcLoraData5;
        AIGCUGCLORAData ugcLoraData6;
        MutableLiveData mutableLiveDataDg0;
        MutableLiveData mutableLiveDataII;
        MutableLiveData mutableLiveDataVj;
        C694510R5y c694510R5yRW0;
        super.onCreate();
        C0GK7 c0gk7Z0 = z0();
        if (c0gk7Z0 != null && (c694510R5yRW0 = c0gk7Z0.RW0()) != null) {
            c694510R5yRW0.observe(this, new AObjectS282S0100000_9(this, 32));
        }
        C0GKB c0gkbX0 = x0();
        if (c0gkbX0 != null && (mutableLiveDataVj = c0gkbX0.vj()) != null) {
            mutableLiveDataVj.observe(this, new C0GZ4(new ALambdaS893S0100000_9(this, 840)));
        }
        C0GKB c0gkbX02 = x0();
        if (c0gkbX02 != null && (mutableLiveDataII = c0gkbX02.iI()) != null) {
            mutableLiveDataII.observe(this, new C0GZ4(new ALambdaS893S0100000_9(this, 841)));
        }
        C0SH7 c0sh7F0 = F0();
        if (c0sh7F0 != null && (mutableLiveDataDg0 = c0sh7F0.dg0()) != null) {
            mutableLiveDataDg0.observe(this, new C0GZ4(new ALambdaS893S0100000_9(this, 842)));
        }
        if (this.a.LIZLLL(UnifyEditorApi.class)) {
            whenReadyOrThrowInternal(this.a, UnifyEditorApi.class, new ALambdaS893S0100000_9(this, 835));
        }
        if (this.a.LIZLLL(C0SPH.class)) {
            whenReadyOrThrowInternal(this.a, C0SPH.class, new ALambdaS893S0100000_9(this, 836));
        }
        if (EnableMultiEffectFollowShootConfig.LIZIZ() && EnableMultiEffectFollowShootLoraUgc.LIZ() && this.a.LIZLLL(C0U8H.class)) {
            whenReadyOrThrowInternal(this.a, C0U8H.class, new ALambdaS893S0100000_9(this, 837));
        }
        if (this.a.LIZLLL(InfiniNextApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniNextApi.class, new ALambdaS893S0100000_9(this, 838));
        }
        if (C0GKD.LIZ() && this.a.LIZLLL(C0TD2.class)) {
            whenReadyOrThrowInternal(this.a, C0TD2.class, new ALambdaS893S0100000_9(this, 839));
        }
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        String taskId3 = null;
        asyncGeneratedResult = null;
        List<AigcMedia> asyncGeneratedResult = null;
        taskId3 = null;
        String str = "";
        if (UnifyAIGCEffectConfig.LJIILL(getCreationData())) {
            AICreationEditModel aiCreationEditModel5 = this.b.LIZ.getAiCreationEditModel();
            if (aiCreationEditModel5 != null && (ugcLoraData6 = aiCreationEditModel5.getUgcLoraData()) != null) {
                postResultPath = ugcLoraData6.getPostResultPath();
            } else {
                postResultPath = null;
            }
            if (FileUtils.LIZ(postResultPath)) {
                AICreationEditModel aiCreationEditModel6 = this.b.LIZ.getAiCreationEditModel();
                if (aiCreationEditModel6 != null && (ugcLoraData5 = aiCreationEditModel6.getUgcLoraData()) != null) {
                    postFirstFramePath = ugcLoraData5.getPostFirstFramePath();
                } else {
                    postFirstFramePath = null;
                }
                if (FileUtils.LIZ(postFirstFramePath)) {
                    C0GKB c0gkbX03 = x0();
                    if (c0gkbX03 != null) {
                        AICreationEditModel aiCreationEditModel7 = this.b.LIZ.getAiCreationEditModel();
                        if (aiCreationEditModel7 == null || (ugcLoraData4 = aiCreationEditModel7.getUgcLoraData()) == null || (postResultPath3 = ugcLoraData4.getPostResultPath()) == null) {
                            postResultPath3 = "";
                        }
                        AICreationEditModel aiCreationEditModel8 = this.b.LIZ.getAiCreationEditModel();
                        if (aiCreationEditModel8 == null || (ugcLoraData3 = aiCreationEditModel8.getUgcLoraData()) == null || (postWatermarkResultPath2 = ugcLoraData3.getPostWatermarkResultPath()) == null) {
                            postWatermarkResultPath2 = "";
                        }
                        if (postFirstFramePath == null) {
                            postFirstFramePath = "";
                        }
                        c0gkbX03.Vr(postResultPath3, postWatermarkResultPath2, postFirstFramePath);
                    }
                } else {
                    C0GKB c0gkbX04 = x0();
                    if (c0gkbX04 != null) {
                        AICreationEditModel aiCreationEditModel9 = this.b.LIZ.getAiCreationEditModel();
                        if (aiCreationEditModel9 == null || (ugcLoraData2 = aiCreationEditModel9.getUgcLoraData()) == null || (postResultPath2 = ugcLoraData2.getPostResultPath()) == null) {
                            postResultPath2 = "";
                        }
                        AICreationEditModel aiCreationEditModel10 = this.b.LIZ.getAiCreationEditModel();
                        if (aiCreationEditModel10 == null || (ugcLoraData = aiCreationEditModel10.getUgcLoraData()) == null || (postWatermarkResultPath = ugcLoraData.getPostWatermarkResultPath()) == null) {
                            postWatermarkResultPath = "";
                        }
                        c0gkbX04.onResponse(postResultPath2, postWatermarkResultPath);
                    }
                }
            }
        }
        if (UnifyAIGCEffectConfig.LJIILL(getCreationData()) && UnifyAIGCEffectConfig.LJFF(getCreationData()) && D0()) {
            AICreationEditModel aiCreationEditModel11 = this.b.LIZ.getAiCreationEditModel();
            if (aiCreationEditModel11 != null && (aiCreationQueueInfo8 = aiCreationEditModel11.getAiCreationQueueInfo()) != null && (taskId2 = aiCreationQueueInfo8.getTaskId()) != null) {
                str = taskId2;
            }
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null && (aICreationTaskInfo = iAICreationQueueServiceAiCreationQueueService.getAICreationTaskInfo(str)) != null) {
                AICreationEditModel aiCreationEditModel12 = this.b.LIZ.getAiCreationEditModel();
                if (aiCreationEditModel12 != null && (aiCreationQueueInfo7 = aiCreationEditModel12.getAiCreationQueueInfo()) != null) {
                    asyncGeneratedResult = aiCreationQueueInfo7.getAsyncGeneratedResult();
                }
                if (!C1748690vUu.LIZIZ(asyncGeneratedResult) && !aICreationTaskInfo.LJIJJLI) {
                    vh(new C417340GHx(aICreationTaskInfo));
                    return;
                } else {
                    vh(new MultiModeCreationDataAIGCResultDataProcessor(aICreationTaskInfo, getCreationData()));
                    return;
                }
            }
            C1G59.LJII(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "aigc_unify", "taskInfo null return");
            return;
        }
        if (!UnifyAIGCEffectConfig.LJIILL(getCreationData()) && (((aiCreationEditModel3 = this.b.LIZ.getAiCreationEditModel()) != null && (aiCreationQueueInfo6 = aiCreationEditModel3.getAiCreationQueueInfo()) != null && aiCreationQueueInfo6.getStatus() == 4) || ((aiCreationEditModel4 = this.b.LIZ.getAiCreationEditModel()) != null && (aiCreationQueueInfo5 = aiCreationEditModel4.getAiCreationQueueInfo()) != null && aiCreationQueueInfo5.getStatus() == 5))) {
            Effect effect = B0().getEffect();
            if (effect != null) {
                effectId2 = effect.getEffectId();
            } else {
                effectId2 = null;
            }
            if (UnifyAIGCEffectConfig.LJIJJLI(effectId2) && UnifyAIGCEffectConfig.LJIJI(B0(), false)) {
                C1G59.LJII(C416440GEl.LIZIZ, "InfiniAICreationNewComponent", "Activity is being recreated after being destroyed");
                return;
            }
        }
        AILivePhotoEditToolbarExperiment aILivePhotoEditToolbarExperiment = AILivePhotoEditToolbarExperiment.LIZ;
        if (AILivePhotoEditToolbarExperiment.LIZIZ() && CreationReviewerExtKt.LJJIIJ(getCreationData()) != null) {
            return;
        }
        C416440GEl c416440GEl = C416440GEl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensureLoraUgcPublishText onCreate ");
        PublishModel publishModel = getCreationData().getPublishModel();
        if (publishModel != null) {
            text = publishModel.getText();
        } else {
            text = null;
        }
        sb.append(text);
        C1G59.LJIILIIL(c416440GEl, StringBuilderCache.release(sb));
        Effect effect2 = B0().getEffect();
        if (effect2 != null) {
            effectId = effect2.getEffectId();
        } else {
            effectId = null;
        }
        if (UnifyAIGCEffectConfig.LJIJJLI(effectId) && UnifyAIGCEffectConfig.LJIJI(B0(), false) && UnifyAIGCEffectConfig.LJIILL(getCreationData()) && (aiCreationEditModel2 = B0().getAiCreationEditModel()) != null && (aiCreationQueueInfo2 = aiCreationEditModel2.getAiCreationQueueInfo()) != null && aiCreationQueueInfo2.getStatus() == 1 && SupportUnifyAIGCEditLoadingProgressingDraft.INSTANCE.getConfig().getEnable()) {
            IAICreationQueueService iAICreationQueueServiceAiCreationQueueService2 = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aiCreationQueueService();
            AICreationTaskInfo[] aICreationTaskInfoArr = new AICreationTaskInfo[1];
            Effect effect3 = B0().getEffect();
            if ((effect3 == null || (effectListString = effect3.getEffectId()) == null) && (effectListString = B0().getEffectListString()) == null) {
                effectListString = "";
            }
            String creationId = getCreationData().getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            AICreationEditModel aiCreationEditModel13 = B0().getAiCreationEditModel();
            if (aiCreationEditModel13 == null || (aiCreationQueueInfo4 = aiCreationEditModel13.getAiCreationQueueInfo()) == null || (taskId = aiCreationQueueInfo4.getTaskId()) == null) {
                taskId = "";
            }
            Effect effect4 = B0().getEffect();
            String creationId2 = getCreationData().getEditContextModel().getCreationId();
            if (creationId2 == null) {
                creationId2 = C500380Jd3.LIZ();
            }
            Effect effect5 = B0().getEffect();
            if ((effect5 != null && (effectListString2 = effect5.getEffectId()) != null) || (effectListString2 = B0().getEffectListString()) != null) {
                str = effectListString2;
            }
            aICreationTaskInfoArr[0] = new AICreationTaskInfo(effectListString, null, taskId, 1, creationId, 0, C0GHL.LIZ(creationId2, str), null, 0L, null, null, null, effect4, null, null, 0, 0, false, 16773026);
            iAICreationQueueServiceAiCreationQueueService2.updateTaskInfoStatus(CollectionsKt__CollectionsKt.arrayListOf(aICreationTaskInfoArr));
            n1(this, SynRequestStatus.START);
            InterfaceC417940GKf interfaceC417940GKfP0 = P0();
            if (interfaceC417940GKfP0 != null) {
                AICreationEditModel aiCreationEditModel14 = B0().getAiCreationEditModel();
                if (aiCreationEditModel14 != null && (aiCreationQueueInfo3 = aiCreationEditModel14.getAiCreationQueueInfo()) != null) {
                    taskId3 = aiCreationQueueInfo3.getTaskId();
                }
                interfaceC417940GKfP0.RC0(taskId3, UnifyAIGCLoadingSceneDisplay.PROP, false);
                return;
            }
            return;
        }
        if (AIGCRetryConfig.LIZ() && (aiCreationEditModel = B0().getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null && aiCreationQueueInfo.getStatus() == -1) {
            return;
        }
        d1(false);
    }

    public final void Z0(String str) {
        if (N0()) {
            EditPageSlideEffectMobModel editPageSlideEffectMobModelB0 = B0();
            if (editPageSlideEffectMobModelB0 != null) {
                editPageSlideEffectMobModelB0.setEffectListString(str);
            }
            this.C = str;
        }
    }

    public final void a1(Effect effect) {
        List<InterfaceC741680SwN> listLJJIJLIJ;
        InterfaceC741680SwN interfaceC741680SwN;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InterfaceC756950Tfu interfaceC756950TfuVd0 = vd0();
        if (interfaceC756950TfuVd0 != null && (listLJJIJLIJ = interfaceC756950TfuVd0.LJJIJLIJ()) != null && (interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) listLJJIJLIJ)) != null && (data = interfaceC741680SwN.getData()) != null && (editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            editPageSlideEffectMobModel.setEffect(effect);
            AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel != null) {
                aiCreationEditModel.setBackupEffect(effect);
            }
        }
        this.e.LJ(effect);
        this.D = effect;
    }

    public final void d1(boolean z) {
        this.G = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C0GK5(CoroutineExceptionHandler.Key, this))), null, null, new InfiniAICreationNewComponent$startGenerating$2(this, z, null), 3, null);
    }

    @Override // X.InterfaceC418100GKv
    public final void Fc(C416920GGh c416920GGh) {
        InterfaceC417940GKf interfaceC417940GKfP0 = P0();
        if (interfaceC417940GKfP0 != null && interfaceC417940GKfP0.gg()) {
            if (AIGCRetryConfig.LIZ() && c416920GGh != null) {
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startRetry ");
                sb.append(c416920GGh);
                log.d("sumauto", StringBuilderCache.release(sb));
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new InfiniAICreationNewComponent$clickRetry$1(this, c416920GGh, null), 3, null);
                return;
            }
            u0();
        }
    }

    public final Object Q0(Continuation<? super Effect> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (N0()) {
            Result.m1866constructorimpl(null);
            safeContinuation.resumeWith(null);
        } else if (B0().getEffect() != null) {
            a1(B0().getEffect());
            Effect effect = this.D;
            Result.m1866constructorimpl(effect);
            safeContinuation.resumeWith(effect);
        } else {
            AICreationEffectDownloader aICreationEffectDownloader = AICreationEffectDownloader.LIZ;
            String effectListString = B0().getEffectListString();
            Intrinsics.checkNotNull(effectListString);
            aICreationEffectDownloader.LIZJ(effectListString, new ALambdaS482S0200000_9(this, (InfiniAICreationNewComponent) safeContinuation, (Continuation<? super Effect>) 208), new ALambdaS893S0100000_9(safeContinuation, (Continuation<? super C415120G9j>) 834));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final void b1(boolean z) {
        if (z) {
            if (this.a.LIZLLL(EditSlideSlipBottomStickerApi.class)) {
                whenReadyOrThrowInternal(this.a, EditSlideSlipBottomStickerApi.class, new ALambdaS361S0000000_9(8));
            }
            if (this.a.LIZLLL(C0U8H.class)) {
                whenReadyOrThrowInternal(this.a, C0U8H.class, new ALambdaS361S0000000_9(9));
                return;
            }
            return;
        }
        if (this.a.LIZLLL(EditSlideSlipBottomStickerApi.class)) {
            whenReadyOrThrowInternal(this.a, EditSlideSlipBottomStickerApi.class, new ALambdaS361S0000000_9(10));
        }
        if (!this.a.LIZLLL(C0U8H.class)) {
            return;
        }
        whenReadyOrThrowInternal(this.a, C0U8H.class, new ALambdaS361S0000000_9(11));
    }

    public final void o1(C418330GLs c418330GLs) {
        C418330GLs c418330GLsLIZLLL;
        C694510R5y<C418330GLs> c694510R5yLLLLJI;
        AIGCLoadingEnum aIGCLoadingEnum;
        C416920GGh c416920GGh;
        C694510R5y<C418330GLs> c694510R5yLLLLJI2;
        InterfaceC417940GKf interfaceC417940GKfP0 = P0();
        if (interfaceC417940GKfP0 == null || (c694510R5yLLLLJI2 = interfaceC417940GKfP0.LLLLJI()) == null || (c418330GLsLIZLLL = c694510R5yLLLLJI2.LIZLLL()) == null) {
            c418330GLsLIZLLL = c418330GLs;
        }
        InterfaceC417940GKf interfaceC417940GKfP02 = P0();
        if (interfaceC417940GKfP02 != null && (c694510R5yLLLLJI = interfaceC417940GKfP02.LLLLJI()) != null) {
            UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay = c418330GLs.LIZ;
            if (unifyAIGCLoadingSceneDisplay == null) {
                unifyAIGCLoadingSceneDisplay = c418330GLsLIZLLL.LIZ;
            }
            AIGCLoadingEnum aIGCLoadingEnum2 = c418330GLs.LIZIZ;
            if (aIGCLoadingEnum2 == null) {
                aIGCLoadingEnum = c418330GLsLIZLLL.LIZIZ;
            } else {
                aIGCLoadingEnum = aIGCLoadingEnum2;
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
            if (aIGCLoadingEnum2 == AIGCLoadingEnum.AIGC_ERROR) {
                c416920GGh = c418330GLs.LJIIIZ;
            } else {
                c416920GGh = null;
            }
            C417830GJu.LIZ(c694510R5yLLLLJI, C418330GLs.LIZ(c418330GLsLIZLLL, unifyAIGCLoadingSceneDisplay, aIGCLoadingEnum, str, unifyAIGCEditLoadingRetryState, aigcClickType, aICreationTaskInfo, function0, c416920GGh, 1048));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x005f, code lost:
    
        if (X.C418540GMn.LJJJJIZL(r0) == true) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W0(int r15) {
        /*
            r14 = this;
            boolean r0 = com.ss.android.ugc.aweme.property.AICreationUgcLoraFixMusic.LIZ()
            if (r0 == 0) goto L7
            return
        L7:
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r14.D
            if (r0 != 0) goto L13
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r14.B0()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
        L13:
            r2 = 0
            if (r0 == 0) goto Lbc
            java.lang.String r1 = X.C418540GMn.LJJIIJZLJL(r0)
        L1a:
            java.lang.String r0 = "video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L61
            com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig r0 = com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig.LIZ
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r14.B0()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto L32
            java.lang.String r2 = r0.getEffectId()
        L32:
            boolean r0 = com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig.LJIJJLI(r2)
            if (r0 == 0) goto Lbf
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r14.D
            if (r0 != 0) goto L44
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r14.B0()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
        L44:
            r1 = 1
            if (r0 == 0) goto Lbf
            boolean r0 = X.C418540GMn.LJJIJL(r0)
            if (r0 != r1) goto Lbf
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r14.D
            if (r0 != 0) goto L5b
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r14.B0()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto Lbf
        L5b:
            boolean r0 = X.C418540GMn.LJJJJIZL(r0)
            if (r0 != r1) goto Lbf
        L61:
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r14.E0()
            if (r0 == 0) goto Lbb
            X.0SwN r0 = r0.r5()
            if (r0 == 0) goto Lbb
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r0 = r0.getEditor()
            if (r0 == 0) goto Lbb
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime r0 = r0.LJIIJ()
            if (r0 == 0) goto Lbb
            X.0Sgu r0 = r0.LJJLIIIIJ()
            if (r0 == 0) goto Lbb
            long r6 = r0.LJJIL()
            float r1 = (float) r6
            r0 = 1148846080(0x447a0000, float:1000.0)
            float r1 = r1 / r0
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r14.E0()
            if (r0 == 0) goto Lb0
            X.0SwN r0 = r0.r5()
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r0 = r0.getEditor()
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime r0 = r0.LJIIJ()
            if (r0 == 0) goto Lb0
            X.0Sgu r2 = r0.LJJLIIIIJ()
            if (r2 == 0) goto Lb0
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            java.lang.String r12 = "AICreationProcessMusicDuration"
            r8 = r4
            r10 = r6
            r2.LJIIJJI(r3, r4, r6, r8, r10, r12)
        Lb0:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r14.getCreationData()
            com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
            r0.setCoverTsp(r1)
        Lbb:
            return
        Lbc:
            r1 = r2
            goto L1a
        Lbf:
            r0 = 30
            int r2 = java.lang.Math.min(r15, r0)
            long r7 = (long) r2
            r0 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 * r0
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r14.E0()
            if (r0 == 0) goto Lf2
            X.0SwN r0 = r0.r5()
            if (r0 == 0) goto Lf2
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime r0 = r0.getEditor()
            if (r0 == 0) goto Lf2
            com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime r0 = r0.LJIIJ()
            if (r0 == 0) goto Lf2
            X.0Sgu r3 = r0.LJJLIIIIJ()
            if (r3 == 0) goto Lf2
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            java.lang.String r13 = "AICreationProcessMusicDuration"
            r9 = r5
            r11 = r7
            r3.LJIIJJI(r4, r5, r7, r9, r11, r13)
        Lf2:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r14.getCreationData()
            com.ss.ugc.aweme.creative.PublishModel r1 = r0.getPublishModel()
            float r0 = (float) r2
            r1.setCoverTsp(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent.W0(int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC418100GKv
    public final void vh(C0GJ3 resultGetter) {
        AICreationQueueInfo aiCreationQueueInfo;
        String stickerId;
        AICreationQueueInfo aiCreationQueueInfo2;
        AIGCUGCLORAData ugcLoraData;
        AigcLoraCoverImgModel aigcLoraCoverImgModel;
        AICreationEditModel aiCreationEditModel;
        int i;
        AICreationEditModel aiCreationEditModel2;
        AIGCUgcFusionToolsData fusionToolsData;
        AICreationEditModel aiCreationEditModel3;
        AICreationEditModel aiCreationEditModel4;
        AICreationEditModel aiCreationEditModel5;
        AICreationQueueInfo aiCreationQueueInfo3;
        Intrinsics.checkNotNullParameter(resultGetter, "resultGetter");
        AICreationTaskInfo aICreationTaskInfoLJI = resultGetter.LJI();
        C0GGY c0ggy = C0GGY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wht completeTask, task: ");
        sb.append(aICreationTaskInfoLJI);
        C1G59.LJIILJJIL(c0ggy, "InfiniAICreationNewComponent", StringBuilderCache.release(sb));
        if (aICreationTaskInfoLJI != null && aICreationTaskInfoLJI.getTaskStatus() != -1) {
            AiGenerationTaskMediaEnum mediaType = resultGetter.getMediaType();
            int aigcType = aICreationTaskInfoLJI.getAigcType();
            List<AigcMedia> listLJIIJJI = resultGetter.LJIIJJI();
            List<String> listLJIILIIL = resultGetter.LJIILIIL();
            String strLIZIZ = resultGetter.LIZIZ();
            String strLJII = resultGetter.LJII();
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            String str = "";
            if (UnifyAIGCEffectConfig.LJFF(getCreationData()) && CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{5, 4}).contains(Integer.valueOf(aICreationTaskInfoLJI.getTaskStatus())) && UnifyAIGCEffectConfig.LJIILL(getCreationData())) {
                if (strLJII != null) {
                    str = strLJII;
                }
                c1(listLJIIJJI, aigcType, mediaType, listLJIILIIL, strLIZIZ, str, resultGetter.LJI());
                return;
            }
            if (aICreationTaskInfoLJI.getAigcType() == 4 || aICreationTaskInfoLJI.getAigcType() == 6) {
                EventBus.getDefault().post(C417040GGt.LIZ);
                C0GJP.LIZ();
            }
            if (resultGetter.processType() == ProcessType.MULTI_MODE) {
                AICreationEditModel aiCreationEditModel6 = this.b.LIZ.getAiCreationEditModel();
                if ((aiCreationEditModel6 == null || aiCreationEditModel6.getAiCreationQueueInfo() == null) && (aiCreationEditModel = this.b.LIZ.getAiCreationEditModel()) != null) {
                    if (AigcRefactorMultiModeEnable.LIZ()) {
                        i = 5;
                    } else {
                        i = 4;
                    }
                    aiCreationEditModel.setAiCreationQueueInfo(new AICreationQueueInfo(true, i, "", 60000L, null, 0L, "", null, "", "", 0, null));
                }
                AICreationEditModel aiCreationEditModel7 = this.b.LIZ.getAiCreationEditModel();
                if (aiCreationEditModel7 != null && (aiCreationQueueInfo3 = aiCreationEditModel7.getAiCreationQueueInfo()) != null) {
                    aiCreationQueueInfo3.setAsyncGeneratedResult(resultGetter.LJIIJJI());
                    aiCreationQueueInfo3.setMediaType(resultGetter.getMediaType().getValue());
                    AICreationEditModel aiCreationEditModel8 = this.b.LIZ.getAiCreationEditModel();
                    if (aiCreationEditModel8 != null) {
                        aiCreationEditModel8.setAigcGenerateResourceType(C0GHU.LIZIZ(resultGetter.getMediaType(), false).getValue());
                    }
                }
                String strLIZIZ2 = resultGetter.LIZIZ();
                if (strLIZIZ2 != null && strLIZIZ2.length() > 0 && FileUtils.LIZ(strLIZIZ2)) {
                    C0GJW.LJFF(getCreationData(), strLIZIZ2);
                    C0GJW.LJ(getCreationData(), strLIZIZ2);
                }
                Effect effectLJIIIIZZ = resultGetter.LJIIIIZZ();
                if (effectLJIIIIZZ != null) {
                    C0GJW.LJIIIIZZ(getCreationData(), effectLJIIIIZZ);
                }
                Effect effectLIZ = resultGetter.LIZ();
                if (effectLIZ != null) {
                    C0GJW.LJII(getCreationData(), effectLIZ);
                }
                List<UGCFusionPostProcessResource> listLJ = resultGetter.LJ();
                if (listLJ != null && C1748690vUu.LIZIZ(listLJ)) {
                    C0GJW.LJIIJ(getCreationData(), listLJ);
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
                String strLJII2 = resultGetter.LJII();
                if (strLJII2 != null && StringExtKt.isNotNullOrEmpty(strLJII2) && (aiCreationEditModel5 = this.b.LIZ.getAiCreationEditModel()) != null) {
                    aiCreationEditModel5.setEffectExtra(strLJII2);
                }
                String strLJIIIZ = resultGetter.LJIIIZ();
                if (strLJIIIZ != null && StringExtKt.isNotNullOrEmpty(strLJIIIZ) && (aiCreationEditModel4 = this.b.LIZ.getAiCreationEditModel()) != null) {
                    aiCreationEditModel4.setAipOutput(strLJIIIZ);
                }
                String strLJFF = resultGetter.LJFF();
                if (strLJFF != null && StringExtKt.isNotNullOrEmpty(strLJFF) && (aiCreationEditModel3 = this.b.LIZ.getAiCreationEditModel()) != null) {
                    aiCreationEditModel3.setPublishModePicPath(strLJFF);
                }
                SaveLocalMedias saveLocalMediasLJIIJ = resultGetter.LJIIJ();
                if (saveLocalMediasLJIIJ != null && (aiCreationEditModel2 = this.b.LIZ.getAiCreationEditModel()) != null && (fusionToolsData = aiCreationEditModel2.getFusionToolsData()) != null) {
                    fusionToolsData.setSaveLocalMedias(saveLocalMediasLJIIJ);
                }
            }
            getCreationData().getPublishModel().setCoverImagePath(strLIZIZ);
            CoverImgModel coverImgModel = getCreationData().getPublishModel().getCoverImgModel();
            if (coverImgModel != null && (aigcLoraCoverImgModel = coverImgModel.getAigcLoraCoverImgModel()) != null) {
                aigcLoraCoverImgModel.setAigcResultImg(strLIZIZ);
            }
            AICreationEditModel aiCreationEditModel9 = B0().getAiCreationEditModel();
            if (aiCreationEditModel9 != null && (ugcLoraData = aiCreationEditModel9.getUgcLoraData()) != null) {
                ugcLoraData.setDraftCover(strLIZIZ);
            }
            EditPageSlideEffectMobModel editPageSlideEffectMobModel = this.b.LIZ;
            AICreationEditModel aiCreationEditModel10 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel10 != null && (aiCreationQueueInfo2 = aiCreationEditModel10.getAiCreationQueueInfo()) != null) {
                aiCreationQueueInfo2.setStatus(4);
            }
            AICreationEditModel aiCreationEditModel11 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel11 != null) {
                aiCreationEditModel11.setRawMediaList(aICreationTaskInfoLJI.LJIIJ);
            }
            Effect effectLJIIIIZZ2 = resultGetter.LJIIIIZZ();
            if (effectLJIIIIZZ2 == null) {
                effectLJIIIIZZ2 = editPageSlideEffectMobModel.getEffect();
            }
            editPageSlideEffectMobModel.setEffect(effectLJIIIIZZ2);
            AICreationEditModel aiCreationEditModel12 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel12 != null) {
                Effect effectLJIIIIZZ3 = resultGetter.LJIIIIZZ();
                if (effectLJIIIIZZ3 == null) {
                    effectLJIIIIZZ3 = editPageSlideEffectMobModel.getEffect();
                }
                aiCreationEditModel12.setBackupEffect(effectLJIIIIZZ3);
            }
            if (N0()) {
                stickerId = this.C;
            } else {
                stickerId = getStickerId();
            }
            if (stickerId != null && stickerId.length() != 0) {
                boolean zN0 = N0();
                if (N0()) {
                    stickerId = this.C;
                }
                if (stickerId == null) {
                    stickerId = "";
                }
                t0(zN0, stickerId, AFLambdaS305S0000000_9.get$arr$(754), AFLambdaS362S0000000_9.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mediaType: ");
            sb2.append(mediaType);
            sb2.append(" aigcType: ");
            sb2.append(aigcType);
            sb2.append(" resourceList: ");
            sb2.append(listLJIIJJI);
            sb2.append(" downloadImages: ");
            sb2.append(listLJIILIIL);
            sb2.append(" coverPath: ");
            sb2.append(strLIZIZ);
            sb2.append(", effectExtra: ");
            sb2.append(strLJII);
            C417920GKd.LIZLLL(StringBuilderCache.release(sb2));
            if (UnifyAIGCEffectConfig.LJFF(getCreationData()) && this.a.LJIILIIL(null, C0U8H.class) != null) {
                if (strLJII != null) {
                    str = strLJII;
                }
                c1(listLJIIJJI, aigcType, mediaType, listLJIILIIL, strLIZIZ, str, resultGetter.LJI());
                return;
            } else {
                if (strLJII != null) {
                    str = strLJII;
                }
                m1(aigcType, mediaType, listLJIIJJI, listLJIILIIL, strLIZIZ, str);
                return;
            }
        }
        AICreationEditModel aiCreationEditModel13 = this.b.LIZ.getAiCreationEditModel();
        if (aiCreationEditModel13 != null && (aiCreationQueueInfo = aiCreationEditModel13.getAiCreationQueueInfo()) != null) {
            aiCreationQueueInfo.setStatus(-1);
        }
        o1(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, C2274291DtI.LJ(this).getString(R.string.__res_0x7f11b4ee), (String) (null == true ? 1 : 0), (String) (null == true ? 1 : 0), UnifyAIGCEditLoadingRetryState.RETRY, (AigcClickType) (null == true ? 1 : 0), (AICreationTaskInfo) (null == true ? 1 : 0), (Function0) (null == true ? 1 : 0), (C416920GGh) (null == true ? 1 : 0), 2009));
    }

    public static void n1(InfiniAICreationNewComponent infiniAICreationNewComponent, SynRequestStatus synRequestStatus) {
        AICreationEditModel aiCreationEditModel;
        AICreationEditModel aiCreationEditModel2;
        AICreationEditModel aiCreationEditModel3;
        if (infiniAICreationNewComponent.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            infiniAICreationNewComponent.A = synRequestStatus;
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aigc_unify: updateUIOnRequestState status=");
            sb.append(synRequestStatus);
            C1G59.LJII(c1776250wDM, "InfiniAICreationNewComponent", StringBuilderCache.release(sb));
            int i = C0GK6.LIZ[synRequestStatus.ordinal()];
            int aigcType = -1;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        MapModeKtxKt.runOnUiThread(infiniAICreationNewComponent, 0L, new ALambdaS534S0200000_9(infiniAICreationNewComponent, synRequestStatus, 77));
                        String stickerId = infiniAICreationNewComponent.getStickerId();
                        EditPageSlideEffectMobModel editPageSlideEffectMobModelB0 = infiniAICreationNewComponent.B0();
                        if (editPageSlideEffectMobModelB0 != null && (aiCreationEditModel3 = editPageSlideEffectMobModelB0.getAiCreationEditModel()) != null) {
                            aigcType = aiCreationEditModel3.getAigcType();
                        }
                        C0GKC.LIZ(false, stickerId, aigcType, infiniAICreationNewComponent.I, infiniAICreationNewComponent.N0(), synRequestStatus.getErrorCode());
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                MapModeKtxKt.runOnUiThread(infiniAICreationNewComponent, 0L, new ALambdaS534S0200000_9(infiniAICreationNewComponent, synRequestStatus, 76));
                String stickerId2 = infiniAICreationNewComponent.getStickerId();
                EditPageSlideEffectMobModel editPageSlideEffectMobModelB02 = infiniAICreationNewComponent.B0();
                if (editPageSlideEffectMobModelB02 != null && (aiCreationEditModel2 = editPageSlideEffectMobModelB02.getAiCreationEditModel()) != null) {
                    aigcType = aiCreationEditModel2.getAigcType();
                }
                C0GKC.LIZ(true, stickerId2, aigcType, infiniAICreationNewComponent.I, infiniAICreationNewComponent.N0(), synRequestStatus.getErrorCode());
                return;
            }
            MapModeKtxKt.runOnUiThread(infiniAICreationNewComponent, 0L, new ALambdaS840S0100000_9(infiniAICreationNewComponent, 370));
            String stickerId3 = infiniAICreationNewComponent.getStickerId();
            EditPageSlideEffectMobModel editPageSlideEffectMobModelB03 = infiniAICreationNewComponent.B0();
            if (editPageSlideEffectMobModelB03 != null && (aiCreationEditModel = editPageSlideEffectMobModelB03.getAiCreationEditModel()) != null) {
                aigcType = aiCreationEditModel.getAigcType();
            }
            C0GKC.LIZIZ(infiniAICreationNewComponent.N0(), stickerId3, aigcType, infiniAICreationNewComponent.I);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x0189, code lost:
    
        if (r3 >= 2) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x016d -> B:60:0x0186). Please report as a decompilation issue!!! */
    @Override // X.InterfaceC418310GLq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Uu0(java.lang.String r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent.Uu0(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x062b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x068e  */
    /* JADX WARN: Type inference failed for: r7v12, types: [com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$aigcFusionAiProcess$2$callback$1] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$aigcSyncLoraAiProcess$2$callback$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object X0(boolean r36, kotlin.coroutines.Continuation<? super X.C0GK4> r37) {
        /*
            Method dump skipped, instructions count: 1726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent.X0(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public InfiniAICreationNewComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer, C418320GLr initData) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.a = diContainer;
        this.b = initData;
        this.c = new C694510R5y<>();
        this.d = new C692300Qyv<>(Boolean.FALSE);
        this.e = new C692300Qyv<>(null);
        this.f = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC756950Tfu.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0GK7.class);
        this.j = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        C680170QfM.LIZIZ(diContainer, EditSlideSlipBottomStickerApi.class);
        C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.k = C680170QfM.LIZIZ(diContainer, C0GKB.class);
        this.l = C680170QfM.LIZIZ(diContainer, C0SH7.class);
        this.f13278m = C680170QfM.LIZIZ(diContainer, InfiniMusicPanelComponentApi.class);
        this.n = C680170QfM.LIZIZ(diContainer, InfiniMusicPreloadApi.class);
        this.o = C680170QfM.LIZIZ(diContainer, C0UCM.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC417940GKf.class);
        this.q = new MutableLiveData<>();
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 357));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 358));
        this.f13279t = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 361));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 363));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 359));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 366));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 372));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 360));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 369));
        this.E = initData.LIZ.getEffect();
        this.F = new ALambdaS840S0100000_9(this, 364);
        this.H = new CompositeDisposable();
        this.I = -1L;
        this.f13277J = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 362));
        this.K = new C679470QeE(AreaType.EDITOR_BOTTOM, PermanentType.DISABLE, AreaPriority.DEFAULT);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V0(java.lang.String r17, java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent.V0(java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h1(String str, List list, List list2) {
        Integer numValueOf;
        int i;
        MutableLiveData mutableLiveDataDg0;
        C723090SHw c723090SHw;
        AVMusic aVMusic;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String effectId;
        String strLJIIJ;
        String strLJJ;
        String extra;
        String imagePath;
        String string;
        AigcLoraCoverImgModel aigcLoraCoverImgModel;
        String imagePath2;
        String effectId2;
        String imagePath3 = str;
        if (getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePacksForImage resultPaths: ");
        sb.append(list.size());
        sb.append(" downloadPaths: ");
        if (list2 != null) {
            numValueOf = Integer.valueOf(list2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1G59.LJIILJJIL(c1776250wDM, "InfiniAICreationNewComponent-aigc_unify", StringBuilderCache.release(sb));
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
        boolean z = true;
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            editPageSlideEffectMobModel.setAICreationProp(false);
            AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel != null) {
                aiCreationEditModel.setRawMediaList(list2);
            }
            AICreationEditModel aiCreationEditModel2 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel2 != null) {
                aiCreationEditModel2.setAigcGenerateResourceType(AigcMediaEnum.LivePhoto.getValue());
            }
            C0GKB c0gkbX0 = x0();
            if (c0gkbX0 != null && c0gkbX0.ym0() && this.D != null) {
                String effectListString = editPageSlideEffectMobModel.getEffectListString();
                if (effectListString == null || effectListString.length() == 0) {
                    Effect effect = this.D;
                    if (effect != null) {
                        effectId2 = effect.getEffectId();
                    } else {
                        effectId2 = null;
                    }
                    editPageSlideEffectMobModel.setEffectListString(effectId2);
                }
                if (editPageSlideEffectMobModel.getEffect() == null) {
                    editPageSlideEffectMobModel.setEffect(this.D);
                }
            }
            RecordPropModel recordPropModel = getCreationData().getRecordPropModel();
            recordPropModel.setPropId(editPageSlideEffectMobModel.getEffectListString());
            RecordSegmentStickerModel[] recordSegmentStickerModelArr = new RecordSegmentStickerModel[1];
            String effectListString2 = editPageSlideEffectMobModel.getEffectListString();
            Effect effect2 = editPageSlideEffectMobModel.getEffect();
            if (effect2 != null) {
                effectId = effect2.getEffectId();
            } else {
                effectId = null;
            }
            Effect effect3 = editPageSlideEffectMobModel.getEffect();
            if (effect3 != null) {
                strLJIIJ = C418540GMn.LJIIJ(effect3);
            } else {
                strLJIIJ = null;
            }
            Effect effect4 = editPageSlideEffectMobModel.getEffect();
            if (effect4 != null) {
                strLJJ = C418540GMn.LJJ(effect4);
            } else {
                strLJJ = null;
            }
            Effect effect5 = editPageSlideEffectMobModel.getEffect();
            if (effect5 != null) {
                extra = effect5.getExtra();
            } else {
                extra = null;
            }
            recordSegmentStickerModelArr[0] = new RecordSegmentStickerModel(effectListString2, effectId, strLJIIJ, strLJJ, Float.valueOf(C699860RQn.LIZ(-1.0f, extra)), null, null);
            recordPropModel.setRecordStickerModel(new RecordStickerModel(CollectionsKt__CollectionsKt.mutableListOf(recordSegmentStickerModelArr)));
            PublishModel publishModel = getCreationData().getPublishModel();
            if (imagePath3 == null) {
                imagePath = ((AIGenerationLivePhotoInfo) list.get(0)).getImagePath();
            } else {
                imagePath = imagePath3;
            }
            publishModel.setCoverImagePath(imagePath);
            CoverImgModel coverImgModel = getCreationData().getPublishModel().getCoverImgModel();
            if (coverImgModel != null && (aigcLoraCoverImgModel = coverImgModel.getAigcLoraCoverImgModel()) != null) {
                if (imagePath3 == null) {
                    imagePath2 = ((AIGenerationLivePhotoInfo) list.get(0)).getImagePath();
                } else {
                    imagePath2 = imagePath3;
                }
                aigcLoraCoverImgModel.setAigcResultImg(imagePath2);
            }
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
            if (infiniPackData2 != null) {
                if (imagePath3 == null) {
                    imagePath3 = ((AIGenerationLivePhotoInfo) list.get(0)).getImagePath();
                }
                infiniPackData2.setCoverUrl(imagePath3);
            }
            getCreationData().setShootModel(new InfiniShootModel(new ShootModel(new ArrayList(), null, 0, null, null, new ArrayList(), null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null), "", new ExtraMentionUserModel(), null, null, 0, null, false, false, null, null, false, null, 0, 0, -1.0f, null, false, null, 0, false, null, null, null, null, null));
            getCreationData().getEditReportModel().setEnterMethod("aigc_edit_sync");
            getCreationData().getEditReportModel().setContentSource("upload");
            getCreationData().getEditContextModel().setDisableAddThumbnail(Boolean.TRUE);
            StickerInfo stickerInfo = getCreationData().getStickerInfo();
            Effect effect6 = editPageSlideEffectMobModel.getEffect();
            if (effect6 != null) {
                string = Integer.valueOf(effect6.getProvider()).toString();
            } else {
                string = null;
            }
            stickerInfo.setPropProvider(string);
        }
        ((MultiModeAIGCEditUpdateHelper) this.f13277J.getValue()).LJII(list);
        C0GKB c0gkbX02 = x0();
        if (c0gkbX02 == null || !c0gkbX02.ym0()) {
            z = false;
        }
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updatePacks isAppliedPostEffect = ");
        sb2.append(z);
        C1G59.LJIILJJIL(aIGCSyncEffect, "aigc_sync", StringBuilderCache.release(sb2));
        if (!z) {
            C0SH7 c0sh7F0 = F0();
            if (c0sh7F0 != null && (mutableLiveDataDg0 = c0sh7F0.dg0()) != null && (c723090SHw = (C723090SHw) mutableLiveDataDg0.getValue()) != null && (aVMusic = c723090SHw.LIZ) != null) {
                i = aVMusic.duration;
            } else {
                i = 30000;
            }
            W0(i / 1000);
        }
        if (T0()) {
            Boolean value = this.q.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                this.q.postValue(bool);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k1(java.lang.String r36, java.util.List<java.lang.String> r37, java.util.List<java.lang.String> r38) {
        /*
            Method dump skipped, instructions count: 841
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent.k1(java.lang.String, java.util.List, java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v3, types: [com.ss.android.ugc.aweme.base.model.UrlModel, com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra, com.ss.android.ugc.aweme.services.composer.feature.camera.features.Ratio, com.ss.android.ugc.aweme.shootmode.CameraShootMode, com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData, com.ss.ugc.aweme.creative.AspectRatioData, com.ss.ugc.aweme.creative.ShootPic2VideoInfo, dmt.av.video.SingleImageCoverBitmapData, java.lang.Boolean, java.lang.Integer, java.lang.String, java.util.ArrayList] */
    public final void g1(String str, List list, List list2) {
        boolean z;
        int iIntValue;
        MutableLiveData mutableLiveDataDg0;
        C723090SHw c723090SHw;
        AVMusic aVMusic;
        Integer numValueOf;
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        InterfaceC741680SwN interfaceC741680SwNR52;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String effectId;
        String strLJIIJ;
        String strLJJ;
        String extra;
        String str2;
        String string;
        Effect effect;
        String taskId;
        int aigcType;
        Effect backupEffect;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        String strLJJI;
        AigcLoraCoverImgModel aigcLoraCoverImgModel;
        String str3;
        String effectId2;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiE0;
        InterfaceC741680SwN interfaceC741680SwNR53;
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData2;
        String effectListString;
        InterfaceC741680SwN interfaceC741680SwNR54;
        InfiniPackData data2;
        InfiniEditEffectData editPageEffectData3;
        String mStickerID;
        String str4 = str;
        if (getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        C0GKB c0gkbX0 = x0();
        boolean zIsPlaying = false;
        if (c0gkbX0 != null && c0gkbX0.ym0()) {
            z = true;
        } else {
            z = false;
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePacksForImage resultPaths: ");
        sb.append(list.size());
        sb.append(" downloadPaths: ");
        sb.append(list2.size());
        C1G59.LJIILJJIL(c1776250wDM, "InfiniAICreationNewComponent-aigc_unify", StringBuilderCache.release(sb));
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            editPageSlideEffectMobModel.setAICreationProp(false);
            AICreationEditModel aiCreationEditModel2 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel2 != null) {
                aiCreationEditModel2.setRawMediaList(list2);
            }
            C0GKB c0gkbX02 = x0();
            if (c0gkbX02 != null && c0gkbX02.ym0() && this.D != null) {
                String effectListString2 = editPageSlideEffectMobModel.getEffectListString();
                if (effectListString2 == null || effectListString2.length() == 0) {
                    Effect effect2 = this.D;
                    if (effect2 != null) {
                        effectId2 = effect2.getEffectId();
                    } else {
                        effectId2 = null;
                    }
                    editPageSlideEffectMobModel.setEffectListString(effectId2);
                }
                if (editPageSlideEffectMobModel.getEffect() == null) {
                    editPageSlideEffectMobModel.setEffect(this.D);
                }
                InfiniWindowsPreviewApi infiniWindowsPreviewApiE02 = E0();
                if ((infiniWindowsPreviewApiE02 == null || (interfaceC741680SwNR54 = infiniWindowsPreviewApiE02.r5()) == null || (data2 = interfaceC741680SwNR54.getData()) == null || (editPageEffectData3 = data2.getEditPageEffectData()) == null || (mStickerID = editPageEffectData3.getMStickerID()) == null || mStickerID.length() == 0) && (infiniWindowsPreviewApiE0 = E0()) != null && (interfaceC741680SwNR53 = infiniWindowsPreviewApiE0.r5()) != null && (data = interfaceC741680SwNR53.getData()) != null && (editPageEffectData2 = data.getEditPageEffectData()) != null) {
                    Effect effect3 = this.D;
                    if ((effect3 == null || (effectListString = effect3.getEffectId()) == null) && (effectListString = editPageSlideEffectMobModel.getEffectListString()) == null) {
                        effectListString = "";
                    }
                    editPageEffectData2.setMStickerID(effectListString);
                }
            }
            RecordPropModel recordPropModel = getCreationData().getRecordPropModel();
            recordPropModel.setPropId(editPageSlideEffectMobModel.getEffectListString());
            RecordSegmentStickerModel[] recordSegmentStickerModelArr = new RecordSegmentStickerModel[1];
            String effectListString3 = editPageSlideEffectMobModel.getEffectListString();
            Effect effect4 = editPageSlideEffectMobModel.getEffect();
            if (effect4 != null) {
                effectId = effect4.getEffectId();
            } else {
                effectId = null;
            }
            Effect effect5 = editPageSlideEffectMobModel.getEffect();
            if (effect5 != null) {
                strLJIIJ = C418540GMn.LJIIJ(effect5);
            } else {
                strLJIIJ = null;
            }
            Effect effect6 = editPageSlideEffectMobModel.getEffect();
            if (effect6 != null) {
                strLJJ = C418540GMn.LJJ(effect6);
            } else {
                strLJJ = null;
            }
            Effect effect7 = editPageSlideEffectMobModel.getEffect();
            if (effect7 != null) {
                extra = effect7.getExtra();
            } else {
                extra = null;
            }
            Object obj = null;
            recordSegmentStickerModelArr[0] = new RecordSegmentStickerModel(effectListString3, effectId, strLJIIJ, strLJJ, Float.valueOf(C699860RQn.LIZ(-1.0f, extra)), null, null);
            recordPropModel.setRecordStickerModel(new RecordStickerModel(CollectionsKt__CollectionsKt.mutableListOf(recordSegmentStickerModelArr)));
            PublishModel publishModel = getCreationData().getPublishModel();
            if (str4 == null) {
                str2 = (String) list.get(0);
            } else {
                str2 = str4;
            }
            publishModel.setCoverImagePath(str2);
            CoverImgModel coverImgModel = getCreationData().getPublishModel().getCoverImgModel();
            if (coverImgModel != null && (aigcLoraCoverImgModel = coverImgModel.getAigcLoraCoverImgModel()) != null) {
                if (str4 == null) {
                    str3 = (String) list.get(0);
                } else {
                    str3 = str4;
                }
                aigcLoraCoverImgModel.setAigcResultImg(str3);
            }
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) getCreationData().getEditorData().getPackData());
            if (infiniPackData2 != null) {
                if (str4 == null) {
                    str4 = (String) list.get(0);
                }
                infiniPackData2.setCoverUrl(str4);
                if (CreationReviewerExtKt.LJIIJJI(getCreationData(), true) && ((effect = editPageSlideEffectMobModel.getEffect()) == null || (strLJJI = C418540GMn.LJJI(effect)) == null || strLJJI.length() == 0)) {
                    CreationData creationData = getCreationData();
                    AICreationEditModel aiCreationEditModel3 = B0().getAiCreationEditModel();
                    if (aiCreationEditModel3 != null && (aiCreationQueueInfo = aiCreationEditModel3.getAiCreationQueueInfo()) != null) {
                        taskId = aiCreationQueueInfo.getTaskId();
                    } else {
                        taskId = null;
                    }
                    String str5 = (String) list.get(0);
                    AICreationEditModel aiCreationEditModel4 = B0().getAiCreationEditModel();
                    if (aiCreationEditModel4 != null) {
                        aigcType = aiCreationEditModel4.getAigcType();
                    } else {
                        aigcType = -1;
                    }
                    EditPageSlideEffectMobModel editPageSlideEffectMobModelB0 = B0();
                    if (editPageSlideEffectMobModelB0 == null || (backupEffect = editPageSlideEffectMobModelB0.getEffect()) == null) {
                        EditPageSlideEffectMobModel editPageSlideEffectMobModelB02 = B0();
                        if (editPageSlideEffectMobModelB02 != null && (aiCreationEditModel = editPageSlideEffectMobModelB02.getAiCreationEditModel()) != null) {
                            backupEffect = aiCreationEditModel.getBackupEffect();
                        } else {
                            backupEffect = null;
                        }
                    }
                    obj = null;
                    CreationReviewerExtKt.d0(creationData, new AigcLivePhotoInfo(-1, taskId, null, 0, backupEffect, 0, 0, false, str5, null, aigcType, "lora", true, false, false, null, null));
                }
            }
            ?? r16 = obj;
            getCreationData().setShootModel(new InfiniShootModel(new ShootModel(new ArrayList(), r16, 0, r16, r16, new ArrayList(), r16, r16, new ArrayList(), r16, r16, r16, r16, new ArrayList(), new ArrayList(), r16, r16, r16, r16, r16, r16), "", new ExtraMentionUserModel(), r16, r16, 0, r16, false, false, r16, r16, false, r16, 0, 0, -1.0f, r16, false, r16, 0, false, r16, r16, r16, r16, r16));
            getCreationData().getEditReportModel().setEnterMethod("aigc_edit_sync");
            getCreationData().getEditReportModel().setContentSource("upload");
            getCreationData().getEditContextModel().setDisableAddThumbnail(Boolean.TRUE);
            StickerInfo stickerInfo = getCreationData().getStickerInfo();
            Effect effect8 = editPageSlideEffectMobModel.getEffect();
            if (effect8 != null) {
                string = Integer.valueOf(effect8.getProvider()).toString();
            } else {
                string = null;
            }
            stickerInfo.setPropProvider(string);
        }
        if (!list.isEmpty()) {
            C2268221DjV.LIZ().LJIJ();
            CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS534S0200000_9(this, (InfiniAICreationNewComponent) list, (List<String>) 75));
        }
        String str6 = (String) list.get(0);
        TEImageFactory.ImageInfo imageInfo = TEImageFactory.getImageInfo(C2274291DtI.LJ(this).getContentResolver(), str6);
        ClipComposer clipComposer = new ClipComposer();
        clipComposer.setFileUrl(str6);
        clipComposer.setFileUri(str6);
        clipComposer.setOriginWidth(imageInfo.getWidth());
        clipComposer.setOriginHeight(imageInfo.getHeight());
        clipComposer.setOriginMimeType(imageInfo.getMimeType());
        clipComposer.setOriginOrientation(imageInfo.getRotation());
        clipComposer.setFastImport(true);
        clipComposer.setFrom(InfiniResourceFrom.UPLOAD);
        clipComposer.setType(InfiniResourceMode.IMAGE);
        InfiniWindowsPreviewApi infiniWindowsPreviewApiE03 = E0();
        if (infiniWindowsPreviewApiE03 != null) {
            PackEditorRuntime editor2 = infiniWindowsPreviewApiE03.r5().getEditor();
            editor2.LJIIJ().LJJJJL(CollectionsKt__CollectionsKt.arrayListOf(ClipGenericTemplateDecoration.class));
            ThreadUtilsKt.runOnMainThread(new ALambdaS130S0400000_9(infiniWindowsPreviewApiE03, clipComposer, editor2.LJIIJ().LJJLIIIIJ().LJIILIIL(), editor2, 6));
        }
        if (list.size() > 1) {
            InfiniComposer infiniComposerInfini = CreationDslKt.infini(new ALambdaS482S0200000_9(list, (List<AigcMedia>) this, (InfiniAICreationNewComponent) 212));
            Pair<Integer, Integer> pairLIZIZ = C2276561Dwx.LIZIZ(getCreationData());
            InterfaceC756950Tfu interfaceC756950TfuVd0 = vd0();
            if (interfaceC756950TfuVd0 != null) {
                InterfaceC741680SwN[] interfaceC741680SwNArr = new InterfaceC741680SwN[1];
                InfiniWindowsPreviewApi infiniWindowsPreviewApiE04 = E0();
                if (infiniWindowsPreviewApiE04 != null) {
                    interfaceC741680SwNR52 = infiniWindowsPreviewApiE04.r5();
                } else {
                    interfaceC741680SwNR52 = null;
                }
                Intrinsics.checkNotNull(interfaceC741680SwNR52);
                interfaceC741680SwNArr[0] = interfaceC741680SwNR52;
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(interfaceC741680SwNArr);
                List<PackComposer> packs = infiniComposerInfini.getPacks();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packs, 10));
                Iterator<T> it = packs.iterator();
                while (it.hasNext()) {
                    arrayList.add(interfaceC756950TfuVd0.LJIILIIL((PackComposer) it.next(), pairLIZIZ));
                }
                listMutableListOf.addAll(arrayList);
                InfiniWindowsPreviewApi infiniWindowsPreviewApiE05 = E0();
                if (infiniWindowsPreviewApiE05 != null) {
                    InfiniWindowsPreviewApi.PackFrom packFrom = InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE;
                    InfiniWindowsPreviewApi infiniWindowsPreviewApiE06 = E0();
                    if (infiniWindowsPreviewApiE06 != null) {
                        zIsPlaying = infiniWindowsPreviewApiE06.isPlaying();
                    }
                    infiniWindowsPreviewApiE05.K81(packFrom, true, zIsPlaying, new ALambdaS482S0200000_9(listMutableListOf, (List<InterfaceC741680SwN>) interfaceC756950TfuVd0, (InterfaceC756950Tfu) 211));
                }
            }
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiE07 = E0();
        if (infiniWindowsPreviewApiE07 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiE07.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null) {
            iNLEMainTrackEditorRuntimeLJIIJ.LJJJLL("aigc_sync");
        }
        C1G59.LJIILJJIL(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "aigc_sync", "updatePacks isAppliedPostEffect = " + z);
        if (!z) {
            C0SH7 c0sh7F0 = F0();
            if (c0sh7F0 != null && (mutableLiveDataDg0 = c0sh7F0.dg0()) != null && (c723090SHw = (C723090SHw) mutableLiveDataDg0.getValue()) != null && (aVMusic = c723090SHw.LIZ) != null && (numValueOf = Integer.valueOf(aVMusic.duration)) != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 30000;
            }
            W0(iIntValue / 1000);
        }
        if (T0()) {
            Boolean value = this.q.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                this.q.postValue(bool);
            }
        }
    }

    public final void t0(boolean z, String str, Function0 function0, Function1 function1) {
        int i;
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("applyGenerateEffectChallenge ");
        sb.append(str);
        C1G59.LJIILJJIL(aIGCSyncEffect, "aigc_sync", StringBuilderCache.release(sb));
        if (!z && this.D != null) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS534S0200000_9(this, (InfiniAICreationNewComponent) function1, (Function1<? super Effect, Unit>) 72));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (T0()) {
            i = 5;
        } else {
            i = 3;
        }
        AICreationEffectDownloader.LIZ.LIZJ(str, new ALambdaS2S1201100_9(this, (InfiniAICreationNewComponent) str, (String) i, (int) jCurrentTimeMillis, (long) function1, (Function1<? super Effect, Unit>) 0), new ALambdaS2S1201100_9(this, (InfiniAICreationNewComponent) str, (String) i, (int) jCurrentTimeMillis, (long) function0, (Function0<Unit>) 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s0(java.lang.String r16, java.lang.String r17, java.lang.String r18, kotlin.coroutines.Continuation r19) {
        /*
            r15 = this;
            r3 = r19
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$aigcSyncLoraGenerateImage$1
            if (r0 == 0) goto L8a
            r14 = r3
            com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$aigcSyncLoraGenerateImage$1 r14 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$aigcSyncLoraGenerateImage$1) r14
            int r2 = r14.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L8a
            int r2 = r2 - r1
            r14.label = r2
        L14:
            java.lang.Object r3 = r14.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            r1 = 1
            if (r0 == 0) goto L25
            if (r0 != r1) goto L90
            kotlin.ResultKt.throwOnFailure(r3)
        L24:
            return r3
        L25:
            kotlin.ResultKt.throwOnFailure(r3)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0GDy r0 = r0.LJJJI()
            X.0GHA r3 = r0.LIZIZ()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r15.D
            if (r0 == 0) goto L88
            java.lang.String r5 = X.C418540GMn.LJIJ(r0)
        L3c:
            java.lang.String r6 = r15.getStickerId()
            boolean r0 = r15.T0()
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            kotlin.Lazy r0 = r15.w
            java.lang.Object r9 = r0.getValue()
            com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt r9 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt) r9
            boolean r0 = r15.N0()
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r15.B0()
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
            if (r0 == 0) goto L68
            java.lang.String r12 = r0.getPublishModelId()
            if (r12 != 0) goto L72
        L68:
            java.lang.String r12 = X.C0GJP.LIZLLL()
            if (r12 != 0) goto L72
            java.lang.String r12 = X.C0GJP.LIZIZ()
        L72:
            kotlin.jvm.internal.ALambdaS893S0100000_9 r13 = new kotlin.jvm.internal.ALambdaS893S0100000_9
            r0 = 829(0x33d, float:1.162E-42)
            r13.<init>(r15, r0)
            r14.label = r1
            r11 = r18
            r7 = r17
            r4 = r16
            java.lang.Object r3 = r3.LJIILL(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            if (r3 != r2) goto L24
            return r2
        L88:
            r5 = 0
            goto L3c
        L8a:
            com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$aigcSyncLoraGenerateImage$1 r14 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$aigcSyncLoraGenerateImage$1
            r14.<init>(r15, r3)
            goto L14
        L90:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent.s0(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void i1(final int i, final AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum, final List<AigcMedia> list, final List<String> list2, final String str) {
        String effectListString;
        String creationId = getCreationData().getEditContextModel().getCreationId();
        Intrinsics.checkNotNull(creationId);
        Effect effect = B0().getEffect();
        if ((effect == null || (effectListString = effect.getEffectId()) == null) && (effectListString = B0().getEffectListString()) == null) {
            effectListString = "";
        }
        C0GHL.LIZ(creationId, effectListString);
        ThreadUtilsKt.runOnMainThread(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$updatePacksForNew$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                List listEmptyList;
                String path;
                String path2;
                List<String> listEmptyList2;
                Object next;
                String path3;
                Object next2;
                int i2 = i;
                if ((i2 != 2 && i2 != 1) || ((Boolean) this.x.getValue()).booleanValue()) {
                    AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum2 = aiGenerationTaskMediaEnum;
                    String path4 = null;
                    if (aiGenerationTaskMediaEnum2 == AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto) {
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((AigcMedia) next).getType(), "image")) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        AigcMedia aigcMedia = (AigcMedia) next;
                        if (aigcMedia != null) {
                            path3 = aigcMedia.getPath();
                        } else {
                            path3 = null;
                        }
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next2 = it2.next();
                                if (Intrinsics.areEqual(((AigcMedia) next2).getType(), UGCMonitor.TYPE_VIDEO)) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        AigcMedia aigcMedia2 = (AigcMedia) next2;
                        if (aigcMedia2 != null) {
                            path4 = aigcMedia2.getPath();
                        }
                        AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo = new AIGenerationLivePhotoInfo(path3, path4, null, null, null);
                        Lazy lazy = AlbumLivePhotoRepo.LIZ;
                        LivePhotoModel livePhotoModel = new LivePhotoModel(false, AlbumLivePhotoRepo.LIZJ, "", 0, 0, "", 0, 0, false, 0);
                        C691240QxD.LIZ();
                        C429440Glv.LIZ(livePhotoModel, new ALambdaS42S1300000_9(this, (InfiniAICreationNewComponent) aIGenerationLivePhotoInfo, (AIGenerationLivePhotoInfo) list2, (List<String>) str, (String) 9), new ALambdaS79S1300000_9(this, (InfiniAICreationNewComponent) aIGenerationLivePhotoInfo, (AIGenerationLivePhotoInfo) list2, (List<String>) str, (String) 4));
                    } else if (aiGenerationTaskMediaEnum2 == AiGenerationTaskMediaEnum.AiGenerationTaskMediaVideo) {
                        InfiniAICreationNewComponent infiniAICreationNewComponent = this;
                        AigcMedia aigcMedia3 = (AigcMedia) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                        if (aigcMedia3 == null || (path2 = aigcMedia3.getPath()) == null) {
                            path2 = "";
                        }
                        String str2 = str;
                        if (str2 == null || (listEmptyList2 = CollectionsKt__CollectionsJVMKt.listOf(str2)) == null) {
                            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        infiniAICreationNewComponent.k1(path2, listEmptyList2, list2);
                    } else if (list.size() > 1) {
                        InfiniAICreationNewComponent infiniAICreationNewComponent2 = this;
                        List<AigcMedia> list3 = list;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                        Iterator<T> it3 = list3.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(((AigcMedia) it3.next()).getPath());
                        }
                        List<String> list4 = list2;
                        KProperty<Object>[] kPropertyArr = InfiniAICreationNewComponent.L;
                        infiniAICreationNewComponent2.g1(null, arrayList, list4);
                    } else {
                        InfiniAICreationNewComponent infiniAICreationNewComponent3 = this;
                        AigcMedia aigcMedia4 = (AigcMedia) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                        if (aigcMedia4 == null || (path = aigcMedia4.getPath()) == null || (listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(path)) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        List<String> list5 = list2;
                        KProperty<Object>[] kPropertyArr2 = InfiniAICreationNewComponent.L;
                        infiniAICreationNewComponent3.g1(null, listEmptyList, list5);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1(int r18, com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum r19, java.util.List<com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia> r20, java.util.List<java.lang.String> r21, java.lang.String r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent.m1(int, com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum, java.util.List, java.util.List, java.lang.String, java.lang.String):void");
    }

    public final void c1(final List<AigcMedia> list, final int i, final AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum, final List<String> list2, final String str, final String str2, AICreationTaskInfo aICreationTaskInfo) {
        Pair pair;
        List<AigcMedia> listLIZIZ;
        List<UGCFusionPostProcessResource> listEmptyList;
        List<UGCFusionPostProcessResource> listEmptyList2;
        Effect effectLIZ;
        AIGCUgcFusionToolsData fusionToolsData;
        AIGCUgcFusionToolsData fusionToolsData2;
        Effect effect = null;
        if (CreationReviewerExtKt.w(getCreationData())) {
            AICreationEditModel aiCreationEditModel = this.b.LIZ.getAiCreationEditModel();
            if (aiCreationEditModel == null || (fusionToolsData2 = aiCreationEditModel.getFusionToolsData()) == null || (listEmptyList2 = fusionToolsData2.getPostProcessResources()) == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            AICreationEditModel aiCreationEditModel2 = this.b.LIZ.getAiCreationEditModel();
            if (aiCreationEditModel2 != null && (fusionToolsData = aiCreationEditModel2.getFusionToolsData()) != null) {
                effectLIZ = C0GJI.LIZ(fusionToolsData);
            } else {
                effectLIZ = null;
            }
            pair = new Pair(listEmptyList2, effectLIZ);
        } else {
            pair = null;
        }
        C0U8H c0u8h = (C0U8H) this.a.LJIILIIL(null, C0U8H.class);
        if (c0u8h != null) {
            AICreationEditModel aiCreationEditModel3 = this.b.LIZ.getAiCreationEditModel();
            if (aiCreationEditModel3 == null || (listLIZIZ = aiCreationEditModel3.getAigcInputResource()) == null) {
                listLIZIZ = C0GJW.LIZIZ(getCreationData());
            }
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            AiGenerationTaskMediaEnum aiGenerationTaskMediaEnumLJIIJ = UnifyAIGCEffectConfig.LJIIJ(getCreationData());
            Function1<Effect, Unit> function1 = new Function1<Effect, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$showUgcFusionSlideBottomView$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Effect effect2) {
                    InfiniAICreationNewComponent infiniAICreationNewComponent = this.this$0;
                    int i2 = i;
                    AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum2 = aiGenerationTaskMediaEnum;
                    List<AigcMedia> list3 = list;
                    List<String> list4 = list2;
                    String str3 = str;
                    String str4 = str2;
                    if (str4 == null) {
                        str4 = "";
                    }
                    infiniAICreationNewComponent.m1(i2, aiGenerationTaskMediaEnum2, list3, list4, str3, str4);
                    return Unit.INSTANCE;
                }
            };
            if (pair == null || (listEmptyList = (List) pair.getFirst()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (pair != null) {
                effect = (Effect) pair.getSecond();
            }
            c0u8h.E9(listLIZIZ, aiGenerationTaskMediaEnumLJIIJ, list, function1, listEmptyList, effect, aICreationTaskInfo, null);
        }
    }
}
