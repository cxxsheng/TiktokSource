package com.ss.android.ugc.aweme.shortvideo.edit;

import X.AbstractActivityC706820RhF;
import X.AbstractC716790RxK;
import X.C02OG;
import X.C02OH;
import X.C02ZU;
import X.C0CY2;
import X.C0GR3;
import X.C0GR4;
import X.C0GX3;
import X.C0GYL;
import X.C0LKS;
import X.C0QNU;
import X.C0QZ9;
import X.C0R3N;
import X.C0R3O;
import X.C0R3P;
import X.C0RIN;
import X.C0RYK;
import X.C0S0W;
import X.C0S0Y;
import X.C0S1H;
import X.C0S3S;
import X.C0S8H;
import X.C0SFV;
import X.C0T36;
import X.C0T4C;
import X.C0T5V;
import X.C0T70;
import X.C0TDB;
import X.C0TJT;
import X.C0TKI;
import X.C0TQ4;
import X.C0TRM;
import X.C1114490f00;
import X.C1115770f24;
import X.C1149770fuu;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1278880jH9;
import X.C1289670jYY;
import X.C1375530ln2;
import X.C1379300lt7;
import X.C16YV;
import X.C1776250wDM;
import X.C192338106j;
import X.C1AO0;
import X.C1DRD;
import X.C1FTD;
import X.C1G59;
import X.C1IUS;
import X.C20844016ah;
import X.C2268221DjV;
import X.C2273661DsH;
import X.C2274291DtI;
import X.C2311121FRr;
import X.C2317371Fga;
import X.C2319361Fjn;
import X.C410370FwG;
import X.C425370GfM;
import X.C427660Gj3;
import X.C428320Gk7;
import X.C500380Jd3;
import X.C542920LAx;
import X.C550301yU;
import X.C683250QkK;
import X.C690300Qvh;
import X.C697120RFz;
import X.C697600RHv;
import X.C697650RIa;
import X.C701330RWe;
import X.C701690RXo;
import X.C702800Ral;
import X.C706770RhA;
import X.C709050Rkq;
import X.C709060Rkr;
import X.C709120Rkx;
import X.C709130Rky;
import X.C709150Rl0;
import X.C709160Rl1;
import X.C709180Rl3;
import X.C709200Rl5;
import X.C709360RlL;
import X.C709370RlM;
import X.C709380RlN;
import X.C709510Rla;
import X.C709700Rlt;
import X.C712410RqG;
import X.C713640RsF;
import X.C715230Ruo;
import X.C715310Ruw;
import X.C715870Rvq;
import X.C716270RwU;
import X.C716280RwV;
import X.C720450S7s;
import X.C721230SAs;
import X.C739500Ssr;
import X.C744790T3i;
import X.C744800T3j;
import X.C745360T5n;
import X.C747830TFa;
import X.C748930TJg;
import X.C750130TNw;
import X.C756630TfO;
import X.C757470Tgk;
import X.InterfaceC1366860lZ3;
import X.InterfaceC2200101Awv;
import X.InterfaceC500130Jce;
import X.InterfaceC709100Rkv;
import X.InterfaceC709650Rlo;
import X.InterfaceC709770Rm0;
import X.InterfaceC716300RwX;
import X.InterfaceC720580S8f;
import X.InterfaceC744940T3x;
import X.InterfaceC765020Tsv;
import Y.ACListenerS544S0100000_17;
import Y.ACallableS403S0100000_16;
import Y.ACallableS404S0100000_17;
import Y.AConsumerS104S0100000_17;
import Y.AContinuationS666S0100000_17;
import Y.AFunctionS450S0100000_17;
import Y.AObjectS111S0000000_17;
import Y.AObjectS155S0100000_17;
import Y.AObjectS189S0200000_17;
import Y.AObjectS22S0210000_17;
import Y.AObjectS26S0000000_17;
import Y.AObjectS287S0100000_17;
import Y.AObjectS308S0100000_17;
import Y.AObjectS329S0200000_17;
import Y.AObjectS496S0100000_16;
import Y.AObjectS497S0100000_17;
import Y.AObserverS247S0100000_17;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.transition.AutoTransition;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.davinci.AdvancedEditorViewModel;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.EditTextStickerViewModel;
import com.ss.android.ugc.aweme.editframe.btc.EditByteBenchHelper;
import com.ss.android.ugc.aweme.effect.EditEffectVideoModel;
import com.ss.android.ugc.aweme.effect.EffectDataConfig;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.familiar.FamiliarDraftBegForStayStyleHelper;
import com.ss.android.ugc.aweme.familiar.FamiliarVideoEditUtil;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.images.HDRInfo;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageFilterInfo;
import com.ss.android.ugc.aweme.images.ImageStickerInfo;
import com.ss.android.ugc.aweme.images.OriginalImageInfo;
import com.ss.android.ugc.aweme.images.PreviewImageInfo;
import com.ss.android.ugc.aweme.infoSticker.StickerChallengeManager;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.EditMemoryTrimConfig;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;
import com.ss.android.ugc.aweme.property.performance.BrightnessKt;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.session.log.SessionEvent;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationDataTemporarySaver;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.model.ImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordScene;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import com.ss.android.ugc.aweme.shortvideo.recordsticker.RecordGrootModel;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.ui.AudioFocusManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.text.DMTEditStickerMgr;
import com.ss.android.ugc.aweme.sticker.text.DMTEditTextStickerMgr;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.StoryPublishPermissionChecker;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.CompileProbe;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.NextStepType;
import com.ss.android.ugc.gamora.editor.corner.EditCornerViewModel;
import com.ss.android.ugc.gamora.editor.gesture.EditGestureViewModel;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import com.ss.android.ugc.gamora.editor.story.EnhanceAddTextViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import com.ss.android.ugc.gamora.editor.utils.EditSaveLocalHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.edgeai.EdgeAiWrapper;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.android.ugc.tools.performance.ALSComponentMonitor;
import com.ss.android.ugc.tools.utils.EnterOldEditPageMarker;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.runtime.VEMem;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.EditStageVideoSceneParams;
import com.ss.ugc.aweme.creative.ImageBeatModel;
import com.ss.ugc.aweme.creative.RecordModel;
import com.ss.ugc.aweme.creative.SearchParams;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import com.ss.ugc.aweme.live.LiveModel;
import com.xiaomi.camera.sdk.BuildConfig;
import dmt.av.video.CompileProbeViewModel;
import dmt.av.video.router.CreativeRouterBlockManager;
import dmt.av.video.task.ModelFetcherTask;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS37S0301000_17;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes10.dex */
public class VEVideoPublishEditActivity extends AbstractActivityC706820RhF implements InterfaceC720580S8f, C0GX3, InterfaceC1366860lZ3, InterfaceC2200101Awv, C0R3O, C0R3P {
    public static boolean P0;
    public static String V0;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public StickerChallengeManager E;
    public C0SFV F;
    public boolean H;
    public boolean H0;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC716300RwX f12406J;
    public EditToolbarViewModel K;
    public EditCornerViewModel L;
    public CompileProbeViewModel M;
    public EditRootScene N;

    /* renamed from: O, reason: collision with root package name */
    public AiMusicUriFrameViewModel f12407O;
    public EditMusicViewModel P;
    public View R;

    /* renamed from: X, reason: collision with root package name */
    public C744800T3j f12408X;

    /* renamed from: Y, reason: collision with root package name */
    public EditPerfMobHelper f12409Y;
    public C0R3P j;
    public ViewGroup k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public int f12410m;
    public AVMusic n;
    public boolean o;
    public boolean p;
    public boolean q;
    public VideoPublishEditModel r;
    public VideoPublishEditModel s;

    /* renamed from: t, reason: collision with root package name */
    public long f12411t;
    public long u;
    public VideoPublishEditModel x;
    public ObjectContainer y;
    public boolean z;
    public boolean v = true;
    public boolean w = true;
    public final List<C0GR3> G = new ArrayList();
    public final C192338106j I = new C192338106j();
    public boolean Q = true;
    public boolean S = false;
    public boolean T = false;
    public final CompositeDisposable U = new CompositeDisposable();
    public final C709050Rkq V = new InterfaceC500130Jce() { // from class: X.0Rkq
        @Override // X.InterfaceC500130Jce
        public final void LIZ(int i, boolean z, int i2) {
            boolean z2 = VEVideoPublishEditActivity.P0;
            if (i == C2268221DjV.LIZ().getAccountService().getAccountLogoutConstant() && z) {
                CreativeMonitorExperiment.LJII("logout_in_ai_upload", new AObjectS111S0000000_17(3));
                C2268221DjV.LIZ().LJLJLLL().LJJJJJL().LJ();
            }
        }
    };
    public final C683250QkK W = new C683250QkK();
    public final Intent Z = new Intent();
    public boolean L0 = false;

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 c0gr4) {
    }

    @Override // X.C0GX3
    public final void X(C0GR4 c0gr4) {
    }

    @Override // X.InterfaceC720580S8f
    public final boolean isRecording() {
        return this.q;
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final boolean isRegisterEventBus() {
        return this.L0;
    }

    @Override // X.AbstractActivityC706820RhF
    public final boolean j4() {
        return this.Q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x089d  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x04eb A[EDGE_INSN: B:388:0x04eb->B:193:0x04eb BREAK  A[LOOP:13: B:181:0x04b2->B:392:0x04b2], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v2, types: [X.0SFV] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r41, int r42, android.content.Intent r43) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        Creation creation;
        EditFrameStageModel editFrameStageModel;
        MvCreateVideoData mvCreateVideoData;
        String string;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        this.f12411t = System.currentTimeMillis();
        super.onCreate(bundle);
        C0QNU.LIZ("old_edit_page");
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_edit_first_frame", new AObjectS308S0100000_17(this, 20));
        AVPerformance.a.step("av_video_edit_first_frame", "VEVideoPublishEditActivity#onCreateStart");
        IExternalService.Companion companion = IExternalService.Companion;
        companion.getOrDefault().storyService().avPerformanceLog(1, "stream-edit", "activityCreate");
        if (!companion.isInjected()) {
            C427660Gj3.LIZ(this.r, "VEVideoPublishEditActivity_NotInjected");
            DraftMonitorLog.LIZJ(N4(), "isInjected", this.r, "video_edit", "ACTIVITY_CREATE");
            finish();
            return;
        }
        if (!C0LKS.LIZ()) {
            C427660Gj3.LIZ(this.r, "VEVideoPublishEditActivity_PrivacyCheck");
            C1G59.LJI(C1776250wDM.LIZIZ, "VideoPublishEditActivity app privacy check failed");
            new AObjectS497S0100000_17(this, 2);
            DraftMonitorLog.LIZJ(N4(), "privacyCheckNotPassed", this.r, "video_edit", "ACTIVITY_CREATE");
            finish();
            return;
        }
        Lazy lazy = DraftMonitorLog.LJ;
        DraftMonitorLog.LJIIL(System.currentTimeMillis());
        if (C2268221DjV.LIZ() == null || C2268221DjV.LIZ() == null) {
            InterfaceC765020Tsv interfaceC765020Tsv = C2317371Fga.LJJIII;
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VEVideoPublishEditActivity Client.getAPI() == null new");
            sb.append(interfaceC765020Tsv);
            sb.append("");
            C1G59.LJI(c1776250wDM, StringBuilderCache.release(sb));
        }
        C1149770fuu.LIZ = C0TRM.LJIJI();
        AVPerformanceMonitor.a.LJFF("video_edit");
        BrightnessKt.LIZLLL(this);
        DMTEditStickerMgr.LIZ();
        DMTEditTextStickerMgr.LIZ();
        DMTEditTextStickerMgr.LIZIZ();
        String musicId = null;
        if (getIntent() == null) {
            C427660Gj3.LIZ(this.r, "VEVideoPublishEditActivity_NullIntent");
            DraftMonitorLog.LIZJ(getIntent(), null, this.r, "video_edit", "ACTIVITY_CREATE");
            finish();
        }
        new AObjectS26S0000000_17(1);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Intent intent = getIntent();
            Intent intent2 = this.Z;
            largeTransaction.getClass();
            LargeTransaction.LIZLLL(this, intent, intent2, bundle, true);
        }
        N4().setExtrasClassLoader(getClassLoader());
        this.A = N4().getBooleanExtra("extra_is_from_image_collection", false);
        this.B = N4().getBooleanExtra("extra_is_from_image_edit_page", false);
        this.C = N4().getBooleanExtra("extra_is_images_force_landing_video_editing_page", false);
        this.D = N4().getBooleanExtra("extra_is_first_from_image_collection", true);
        this.u = System.currentTimeMillis();
        if (this.B) {
            this.s = C428320Gk7.LIZ();
            EventBus.getDefault().post(new C0QZ9());
        }
        companion.getOrDefault().recommendFrameService().init();
        EventBus.getDefault().post(new Object() { // from class: X.0RQV
        });
        if (this.B && !this.D) {
            this.r = null;
            C427660Gj3.LIZ(null, "VEVideoPublishEditActivity_NullModel");
            DraftMonitorLog.LIZJ(N4(), null, this.r, "video_edit", "ACTIVITY_CREATE");
            finish();
            return;
        }
        C0S8H c0s8h = C0S8H.LIZ;
        Intent intentN4 = N4();
        c0s8h.getClass();
        C709060Rkr c709060RkrLIZJ = C0S8H.LIZJ(this, intentN4);
        SessionEvent.LIZ(N4(), "tools_intent_enter_edit");
        VideoPublishEditModel videoPublishEditModel = c709060RkrLIZJ.LIZ;
        this.r = videoPublishEditModel;
        if (videoPublishEditModel.metadataMap == null) {
            videoPublishEditModel.metadataMap = C0TRM.LJFF();
        } else {
            this.r.metadataMap.putAll(C0TRM.LJFF());
        }
        this.o = c709060RkrLIZJ.LIZIZ;
        this.f12410m = c709060RkrLIZJ.LIZJ;
        this.n = c709060RkrLIZJ.LIZLLL;
        this.r.setIsImageEditMode(false);
        this.r.setImageAlbumData(null);
        if (this.B && this.D) {
            if (!this.C || C701690RXo.LJ().LIZ == null) {
                C701690RXo.LJ().LJI(null, true);
                this.r.setMusicPath(null);
            }
            this.r.setFromImageEditingActivity(true);
        }
        if (this.C) {
            this.r.setIsImageEditModeForceLandingMv(true);
        }
        if (this.r.getCreation() != null) {
            creation = this.r.getCreation();
        } else {
            creation = IntentExtKt.getComposerCreationData(N4());
        }
        if (creation != null) {
            VideoComposer oldEditor = creation.getOldEditor();
            EditComposerCompat editor = creation.getEditor();
            if (oldEditor == null) {
                if (editor != null) {
                    ComposerExt.LJIIJ(editor, this.r);
                }
            } else {
                ComposerExt.LJIIJJI(oldEditor, this.r, getIntent());
            }
            PublishComposer publish = creation.getPublish();
            if (publish != null) {
                ComposerExt.LJIIL(publish, this.r);
            }
            BizData bizData = creation.getBizData();
            if (bizData instanceof BizDataCompat) {
                if (oldEditor == null || oldEditor.getMusic() == null) {
                    if (editor != null && editor.getMusic() != null) {
                        musicId = editor.getMusic().getMusicId();
                    }
                } else {
                    musicId = oldEditor.getMusic().getId();
                }
                ComposerExt.LJIIIIZZ((BizDataCompat) bizData, this.r, musicId);
            } else if (bizData != null) {
                ComposerExt.LJIIIZ(bizData, this.r);
            }
        }
        if (this.r.editUiConfig == null && N4().hasExtra("extra_ui_config")) {
            if (this.r.getEditContextModel() == null || (string = this.r.getEditContextModel().getCreationId()) == null) {
                string = UUID.randomUUID().toString();
            }
            this.r.editUiConfig = C1IUS.LIZ((EditUiConfig) N4().getSerializableExtra("extra_ui_config"), string);
        }
        if (!CreativeRouterBlockManager.LIZ("VEVideoPublishEditActivity", this.r.getEditReportModel().getShootWay())) {
            finish();
            return;
        }
        this.r.containsHDRVideo = N4().getBooleanExtra("source_is_hdr", false);
        VideoPublishEditModel videoPublishEditModel2 = this.r;
        Intrinsics.checkNotNullParameter(videoPublishEditModel2, "<this>");
        String creationId = videoPublishEditModel2.getEditContextModel().getCreationId();
        if (creationId == null || creationId.length() == 0) {
            Throwable th = new Throwable();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("video edit page creation id is null shoot way : ");
            sb2.append(videoPublishEditModel2.getEditReportModel().getShootWay());
            String strRelease = StringBuilderCache.release(sb2);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, strRelease);
            videoPublishEditModel2.getEditContextModel().setCreationId(C500380Jd3.LIZ());
        }
        try {
            String creationId2 = this.r.getEditContextModel().getCreationId();
            if (creationId2 != null) {
                StoryPublishPermissionChecker.LIZLLL(creationId2);
                Lazy lazy2 = CreationDataTemporarySaver.LIZ;
                CreationDataTemporarySaver.LIZIZ = creationId2;
                CreationDataTemporarySaver.LIZ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.vev", "com_ss_android_ugc_aweme_shortvideo_edit_VEVideoPublishEditActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
        }
        if ((this.B || ((mvCreateVideoData = this.r.mvCreateVideoData) != null && mvCreateVideoData.isSlideshowMode)) && !this.r.isKtvMode()) {
            this.r.setVideoEditorType(2);
            Keva.getRepo("last_published_aweme_type").storeInt("aweme_type", 61);
            this.r.setDraftType(17);
        }
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        this.E = new StickerChallengeManager(this, this.r);
        if (!this.r.isPreviewInfoValid()) {
            C427660Gj3.LIZ(this.r, "VEVideoPublishEditActivity_PreviewInfoInvalid");
            C1G59.LJI(C1776250wDM.LIZIZ, "VideoPublishEditActivity finish because of null EditPreviewInfo");
            finish();
            DraftMonitorLog.LIZJ(N4(), "isPreviewInfoInValid", this.r, "video_edit", "ACTIVITY_CREATE");
            return;
        }
        VideoPublishEditModel model = this.r;
        Intrinsics.checkNotNullParameter(model, "model");
        this.f12409Y = new EditPerfMobHelper(getIntent(), model);
        AVPerformance aVPerformance = AVPerformance.a;
        aVPerformance.step("av_video_edit_first_frame", "VEVideoPublishEditActivity#bindComponentsStart");
        C690300Qvh.LIZ(this, AFLambdaS373S0000000_17.get$arr$(34));
        C2274291DtI.LIZ(this, new ALambdaS901S0100000_17(this, BuildConfig.VERSION_CODE));
        AlsDSLKt.LIZ(this, new ALambdaS900S0100000_16(this, 470));
        aVPerformance.step("av_video_edit_first_frame", "VEVideoPublishEditActivity#bindComponentsEnd");
        EventBus eventBus = EventBus.getDefault();
        if (!eventBus.isRegistered(this)) {
            eventBus.register(this);
            this.L0 = true;
        }
        C697600RHv.LIZ = true;
        getWindow().setSharedElementReenterTransition(new AutoTransition());
        getWindow().setSharedElementExitTransition(new AutoTransition());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 128);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d019e);
        LJLLLL(true);
        this.p = true;
        final boolean zIsPreviewInfoValid = this.r.isPreviewInfoValid();
        CreativeMonitorExperiment.LJII("video_publish_edit_model_preview_invalid", new Function1() { // from class: X.0GpV
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                VEVideoPublishEditActivity vEVideoPublishEditActivity = this.a;
                boolean z = zIsPreviewInfoValid;
                EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
                eventMapBuilder.appendParam("shoot_way", vEVideoPublishEditActivity.r.getEditReportModel().getShootWay());
                eventMapBuilder.appendParam("is_draft", vEVideoPublishEditActivity.r.fromDraft() ? 1 : 0);
                eventMapBuilder.appendParam("creation_id", vEVideoPublishEditActivity.r.getEditContextModel().getCreationId());
                eventMapBuilder.appendParam("status", !z ? 1 : 0);
                return null;
            }
        });
        if (zIsPreviewInfoValid) {
            EdgeAiWrapper.Companion.LIZ(this, this.r.getEditContextModel().getCreationId());
            if (this.r.isMvThemeVideoType()) {
                V0 = "MV";
            } else {
                V0 = "VEVideoPublishEditActivity";
            }
            this.K = (EditToolbarViewModel) C1AO0.LIZ(this).LIZ(EditToolbarViewModel.class);
            C1AO0.LIZ(this).LIZ(EnhanceAddTextViewModel.class);
            C1AO0.LIZ(this).LIZ(EditTextStickerViewModel.class);
            this.L = (EditCornerViewModel) C1AO0.LIZ(this).LIZ(EditCornerViewModel.class);
            C1AO0.LIZ(this).LIZ(EditGestureViewModel.class);
            this.M = (CompileProbeViewModel) ViewModelProviders.of(this).get(CompileProbeViewModel.class);
            this.f12407O = (AiMusicUriFrameViewModel) C1AO0.LIZ(this).LIZ(AiMusicUriFrameViewModel.class);
            this.P = (EditMusicViewModel) C1AO0.LIZ(this).LIZ(EditMusicViewModel.class);
            this.y = AlsDSLKt.LIZJ(this).LJFF();
            if (CukaieManifest.LIZJ()) {
                ObjectContainer objectContainer = this.y;
                for (C550301yU c550301yU : objectContainer.LIZLLL.keySet()) {
                    objectContainer.LJII(c550301yU.LIZIZ, c550301yU.LIZ);
                }
                for (C02OG c02og : objectContainer.LJI.keySet()) {
                    final C709360RlL c709360RlL = objectContainer.LJIIL;
                    Class<?> cls = c02og.a;
                    c709360RlL.getClass();
                    C02OG c02og2 = new C02OG(cls);
                    List<AbstractC716790RxK<?>> list = c709360RlL.LIZ.LJI.get(c02og2);
                    C550301yU c550301yU2 = new C550301yU(null, c02og2);
                    ArrayList arrayList = new ArrayList();
                    for (final AbstractC716790RxK<?> abstractC716790RxK : list) {
                        arrayList.add(c709360RlL.LIZ.LJ(c550301yU2, new InterfaceC709650Rlo() { // from class: X.0RlI
                            @Override // X.InterfaceC709650Rlo
                            public final C710110RmY provide() {
                                C709360RlL c709360RlL2 = c709360RlL;
                                AbstractC716790RxK abstractC716790RxK2 = abstractC716790RxK;
                                ObjectContainer objectContainer2 = c709360RlL2.LIZ;
                                return new C710110RmY(objectContainer2, abstractC716790RxK2, objectContainer2.LJIILLIIL);
                            }
                        }));
                    }
                    Collections.unmodifiableList(arrayList);
                }
                for (C02OH c02oh : objectContainer.LJII.keySet()) {
                    final C709380RlN c709380RlN = objectContainer.LJIIJJI;
                    Class<?> cls2 = c02oh.a;
                    c709380RlN.getClass();
                    C02OH c02oh2 = new C02OH(cls2);
                    Set<AbstractC716790RxK<?>> set = c709380RlN.LIZ.LJII.get(c02oh2);
                    C550301yU c550301yU3 = new C550301yU(null, c02oh2);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (final AbstractC716790RxK<?> abstractC716790RxK2 : set) {
                        linkedHashSet.add(c709380RlN.LIZ.LJ(c550301yU3, new InterfaceC709650Rlo() { // from class: X.0RlJ
                            @Override // X.InterfaceC709650Rlo
                            public final C710110RmY provide() {
                                C709380RlN c709380RlN2 = c709380RlN;
                                AbstractC716790RxK abstractC716790RxK3 = abstractC716790RxK2;
                                ObjectContainer objectContainer2 = c709380RlN2.LIZ;
                                return new C710110RmY(objectContainer2, abstractC716790RxK3, objectContainer2.LJIILLIIL);
                            }
                        }));
                    }
                    Collections.unmodifiableSet(linkedHashSet);
                }
                for (C02ZU c02zu : objectContainer.LJFF.keySet()) {
                    final C709370RlM c709370RlM = objectContainer.LJIIJ;
                    Class<?> cls3 = c02zu.a;
                    Class<?> cls4 = c02zu.b;
                    c709370RlM.getClass();
                    C02ZU c02zu2 = new C02ZU(cls3, cls4);
                    Map<?, AbstractC716790RxK<?>> map = c709370RlM.LIZ.LJFF.get(c02zu2);
                    C550301yU c550301yU4 = new C550301yU(null, c02zu2);
                    HashMap map2 = new HashMap();
                    for (final Map.Entry<?, AbstractC716790RxK<?>> entry : map.entrySet()) {
                        map2.put(entry.getKey(), c709370RlM.LIZ.LJ(c550301yU4, new InterfaceC709650Rlo() { // from class: X.0RlH
                            @Override // X.InterfaceC709650Rlo
                            public final C710110RmY provide() {
                                C709370RlM c709370RlM2 = c709370RlM;
                                Map.Entry entry2 = entry;
                                ObjectContainer objectContainer2 = c709370RlM2.LIZ;
                                AbstractC716790RxK abstractC716790RxK3 = (AbstractC716790RxK) entry2.getValue();
                                C709350RlK c709350RlK = c709370RlM2.LIZ.LJIILLIIL;
                                objectContainer2.getClass();
                                return new C710110RmY(objectContainer2, abstractC716790RxK3, c709350RlK);
                            }
                        }));
                    }
                    Collections.unmodifiableMap(map2);
                }
            }
            this.F = (C0SFV) this.y.LJII(null, C0SFV.class);
            this.f12406J = (InterfaceC716300RwX) this.y.LJII(null, InterfaceC716300RwX.class);
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.hg__res_0x7f0a3464);
            this.l = viewGroup;
            viewGroup.addView(this.f12406J.Qs());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("VEVideoPublishEditActivity filter_id_list:");
            sb3.append(this.r.mCurFilterIds);
            sb3.append(" prop_list:");
            sb3.append(this.r.getStickers());
            sb3.append(" effect_list:");
            sb3.append(this.r.getEditEffectList());
            String strRelease2 = StringBuilderCache.release(sb3);
            C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
            C1G59.LJIILIIL(c1776250wDM2, strRelease2);
            this.z = N4().getBooleanExtra("enter_record_from_other_platform", false);
            EditRootScene editRootScene = new EditRootScene(this.y);
            this.N = editRootScene;
            StickerChallengeManager stickerChallengeManager = this.E;
            Intrinsics.checkNotNullParameter(stickerChallengeManager, "stickerChallengeManager");
            editRootScene.T = stickerChallengeManager;
            C2273661DsH c2273661DsH = new C2273661DsH(this, EditRootScene.class);
            c2273661DsH.LIZJ = R.id.hhk;
            c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0Rks
                @Override // X.InterfaceC709770Rm0
                public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                    VEVideoPublishEditActivity vEVideoPublishEditActivity = this.LIZ;
                    boolean z = VEVideoPublishEditActivity.P0;
                    vEVideoPublishEditActivity.getClass();
                    if (TextUtils.equals(EditRootScene.class.getName(), str)) {
                        return vEVideoPublishEditActivity.N;
                    }
                    return null;
                }
            };
            c2273661DsH.LIZLLL = false;
            c2273661DsH.LIZ();
            this.k = (ViewGroup) findViewById(R.id.r6y);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0603d9);
            this.k.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            this.l.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            this.f12406J.Ll().observe(this, new AObserverS247S0100000_17(this, 4));
            this.f12406J.f2().observe(this, new AObserverS247S0100000_17(this, 12));
            this.f12406J.aB().observe(this, new AObserverS247S0100000_17(this, 13));
            this.f12406J.hw().observe(this, new AObserverS247S0100000_17(this, 14));
            this.f12406J.SH().observe(this, new AObserverS247S0100000_17(this, 15));
            this.f12406J.K31().observe(this, new AObserverS247S0100000_17(this, 16));
            this.f12406J.ax0().observe(this, new AObserverS247S0100000_17(this, 17));
            this.f12406J.si0().observe(this, new AObserverS247S0100000_17(this, 18));
            this.f12406J.PX().observe(this, new AObserverS247S0100000_17(this, 19));
            this.f12406J.F10().observe(this, new AObjectS287S0100000_17(this, 26));
            this.f12406J.kM0().observe(this, new AObserverS247S0100000_17(this, 5));
            this.f12406J.Xf1().observe(this, new AObserverS247S0100000_17(this, 6));
            this.f12406J.W41().observe(this, new AObserverS247S0100000_17(this, 7));
            this.f12406J.T71().observe(this, new AObserverS247S0100000_17(this, 9));
            this.f12406J.Oz().observe(this, new AObserverS247S0100000_17(this, 10));
            this.f12406J.kD0().observe(this, new AObserverS247S0100000_17(this, 11));
            this.f12406J.wF0().observe(this, new AObserverS247S0100000_17(this, 20));
            this.f12406J.Ll().observe(this, new AObjectS155S0100000_17(this, 13));
            if (this.r.fromDraft() && this.r.getNewVersion() != 3) {
                C1G59.LJIJ(c1776250wDM2, "enter ve_edit_page with old version draft");
            }
            int iLJFF = BrightnessKt.LJFF(this);
            VideoPublishEditModel model2 = this.r;
            Intent intentN42 = N4();
            C0SFV c0sfv = (C0SFV) this.y.LJII(null, C0SFV.class);
            Intrinsics.checkNotNullParameter(model2, "model");
            Observable.just(model2).observeOn(Schedulers.io()).map(new AFunctionS450S0100000_17(new ALambdaS901S0100000_17(model2, 128), 1)).subscribe(new AConsumerS104S0100000_17(new ALambdaS37S0301000_17(iLJFF, model2, intentN42, c0sfv, 2), 7));
            if (this.r.getSmartVideoType() == 3) {
                VideoPublishEditModel model3 = this.r;
                Intrinsics.checkNotNullParameter(model3, "model");
                CreativeMonitorExperiment.LJII("shoot", new ALambdaS896S0100000_12(model3, 818));
            }
            getLifecycle().addObserver(new AudioFocusManager(this));
            if (C701690RXo.LJ().LIZ != null) {
                this.r.mCurMusicLength = C701690RXo.LJ().LIZ.getDuration();
            }
            C16YV.LIZIZ(N4().getExtras(), this.r);
            if (VideoPublishEditModelExt.LJIILIIL(this.r) && this.r.hasSubtitle()) {
                VideoPublishEditModel videoPublishEditModel3 = this.r;
                videoPublishEditModel3.mSubtitleMusicChangeChecker.getData(videoPublishEditModel3);
            }
            if (!this.r.supportCutVideo()) {
                Task.callInBackground(new ACallableS403S0100000_16(this, 6)).continueWith(new AContinuationS666S0100000_17(this, 1), Task.UI_THREAD_EXECUTOR);
            }
            C2268221DjV.LIZ().getAccountService().registerLoginOrLogoutListener(this.V);
            this.r.getEditReportModel().recordLoginStatus(CreativeLoginDSLKt.LJFF());
            Intent intent3 = N4();
            VideoPublishEditModel model4 = this.r;
            Intrinsics.checkNotNullParameter(intent3, "intent");
            Intrinsics.checkNotNullParameter(model4, "model");
            if (VideoPublishEditModelExt.LJJIIZI(model4)) {
                CreativeMonitorExperiment.LJII("enter_music_replace_page", new ALambdaS91S1200000_9(intent3, intent3.getStringExtra("key_change_ban_music_aweme_id"), model4, 24));
            }
            if (N4().getBooleanExtra("extra_record_data_error", false)) {
                C1DRD c1drd = new C1DRD();
                c1drd.LIZ.LIZIZ = getString(R.string.__res_0x7f11b739);
                c1drd.LIZ.LIZ = getString(R.string.__res_0x7f11b737);
                c1drd.LIZ(getString(R.string.__res_0x7f110cca), null);
                c1drd.LIZIZ(getString(R.string.__res_0x7f11b738), new ACListenerS544S0100000_17(this, 3));
                CreativeStyleDialogFactory.LIZ(this, 1405, c1drd).show();
            }
            if (this.r.fromDraft()) {
                this.K.al1("");
                this.P.rf1(this.r.getAdvanceEditorModel());
            }
            this.K.p.observe(this, new AObserverS247S0100000_17(this, 8));
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("CutSameRootFragment");
            if (fragmentFindFragmentByTag != null) {
                FragmentManager childFragmentManager = fragmentFindFragmentByTag.getChildFragmentManager();
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                Fragment fragmentFindFragmentByTag2 = childFragmentManager.findFragmentByTag("CutSameTemplateFragment");
                Fragment fragmentFindFragmentByTag3 = childFragmentManager.findFragmentByTag("CutSameMaterialFragment");
                Fragment fragmentFindFragmentByTag4 = childFragmentManager.findFragmentByTag("CutSameTextFragment");
                if (fragmentFindFragmentByTag2 != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag2);
                }
                if (fragmentFindFragmentByTag3 != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag3);
                }
                if (fragmentFindFragmentByTag4 != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag4);
                }
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentByTag);
                fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
            }
            VideoPublishEditModel videoPublishEditModel4 = this.r;
            if (videoPublishEditModel4 != null) {
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null) {
                    orNull.publishService().loadPrivacySettingFromKeva(videoPublishEditModel4);
                }
                this.H0 = C2268221DjV.LIZ().getAccountService().getCurUser().isHideSearch();
                VideoPublishEditModel videoPublishEditModel5 = new VideoPublishEditModel();
                if (videoPublishEditModel4.mEffectList != null) {
                    ArrayList<EffectPointModel> arrayList2 = new ArrayList<>();
                    videoPublishEditModel5.mEffectList = arrayList2;
                    if (videoPublishEditModel4.mEffectList.size() > 0) {
                        Iterator<EffectPointModel> it = videoPublishEditModel4.mEffectList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            EffectPointModel effectPointModelM830clone = it.next().m830clone();
                            Intrinsics.checkNotNullExpressionValue(effectPointModelM830clone, "clone(...)");
                            arrayList2.add(effectPointModelM830clone);
                        }
                    }
                }
                videoPublishEditModel5.setFilterModel(videoPublishEditModel4.getFilterModel().dataSnapshot());
                videoPublishEditModel5.autoEnhanceOn = videoPublishEditModel4.autoEnhanceOn;
                if (videoPublishEditModel4.veAudioEffectParam != null) {
                    AudioEffectParam audioEffectParam = new AudioEffectParam("", 0, 0, "", "", 0, 0, null, null, 0, "", "");
                    videoPublishEditModel5.veAudioEffectParam = audioEffectParam;
                    AudioEffectParam audioEffectParam2 = videoPublishEditModel4.veAudioEffectParam;
                    Intrinsics.checkNotNull(audioEffectParam2);
                    audioEffectParam.setUploadId(audioEffectParam2.getUploadId());
                    AudioEffectParam audioEffectParam3 = videoPublishEditModel4.veAudioEffectParam;
                    Intrinsics.checkNotNull(audioEffectParam3);
                    audioEffectParam.setTrackType(audioEffectParam3.getTrackType());
                    AudioEffectParam audioEffectParam4 = videoPublishEditModel4.veAudioEffectParam;
                    Intrinsics.checkNotNull(audioEffectParam4);
                    audioEffectParam.setSeqIn(audioEffectParam4.getSeqIn());
                    AudioEffectParam audioEffectParam5 = videoPublishEditModel4.veAudioEffectParam;
                    Intrinsics.checkNotNull(audioEffectParam5);
                    audioEffectParam.setSeqOut(audioEffectParam5.getSeqOut());
                }
                if (videoPublishEditModel4.getSmartVideoModel() != null) {
                    videoPublishEditModel5.setSmartVideoModel(videoPublishEditModel4.getSmartVideoModel().dataSnapshot());
                }
                EditMusicModel editMusicModel = new EditMusicModel();
                editMusicModel.setVoiceVolumeDisable(videoPublishEditModel4.getEditMusicModel().getVoiceVolumeDisable());
                videoPublishEditModel5.setEditMusicModel(editMusicModel);
                videoPublishEditModel5.musicId = videoPublishEditModel4.musicId;
                videoPublishEditModel5.voiceVolume = videoPublishEditModel4.voiceVolume;
                videoPublishEditModel5.musicVolume = videoPublishEditModel4.musicVolume;
                videoPublishEditModel5.mMusicStart = videoPublishEditModel4.mMusicStart;
                videoPublishEditModel5.mMusicEnd = videoPublishEditModel4.mMusicEnd;
                BeautyModel beautyModel = new BeautyModel(null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, new ArrayList(), 0, 0, -1, new ArrayList(), null);
                beautyModel.setEditPageBeautyInfo(videoPublishEditModel4.getBeautyModel().getEditPageBeautyInfo());
                videoPublishEditModel5.setBeautyModel(beautyModel);
                if (videoPublishEditModel4.getPreviewInfo() != null) {
                    ArrayList arrayList3 = new ArrayList();
                    if (!C410370FwG.LIZ(videoPublishEditModel4.getPreviewInfo().getVideoList())) {
                        Iterator<EditVideoSegment> it2 = videoPublishEditModel4.getPreviewInfo().getVideoList().iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(it2.next());
                        }
                    }
                    EditPreviewInfo editPreviewInfo = new EditPreviewInfo(arrayList3, 0, 0, 0L, 0L, "");
                    editPreviewInfo.setPreviewVideoLength(videoPublishEditModel4.getPreviewInfo().getPreviewVideoLength());
                    videoPublishEditModel5.setPreviewInfo(editPreviewInfo);
                }
                if (videoPublishEditModel4.infoStickerModel != null) {
                    InfoStickerModel infoStickerModel = new InfoStickerModel();
                    infoStickerModel.infoStickerDraftDir = videoPublishEditModel4.infoStickerModel.getNotEmptyInfoStickerIds();
                    ArrayList arrayList4 = new ArrayList();
                    infoStickerModel.stickers = arrayList4;
                    StickerItemModel stickerItemModelLJIJJ = VideoPublishEditModelExt.LJIJJ(videoPublishEditModel4.infoStickerModel.stickers);
                    if (stickerItemModelLJIJJ != null) {
                        arrayList4.add(stickerItemModelLJIJJ);
                    }
                    videoPublishEditModel5.infoStickerModel = infoStickerModel;
                }
                EditPermissionModel editPermissionModel = new EditPermissionModel();
                String str = C0TDB.LJIILIIL(videoPublishEditModel5).LIZ;
                AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.OLD_ASSIGN_ORIGIN_MODEL;
                C1FTD c1ftd = new C1FTD(awemePermissionModifierTag, str);
                EditPermissionModel editPermissionModel2 = videoPublishEditModel4.getEditPermissionModel();
                Intrinsics.checkNotNullExpressionValue(editPermissionModel2, "getEditPermissionModel(...)");
                AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.OLD_ASSIGN_ORIGIN_MODEL;
                C748930TJg.LJIIJ(C748930TJg.LJ(new C745360T5n(awemePermissionDependScene, str), editPermissionModel2), c1ftd, editPermissionModel);
                C747830TFa.LIZIZ(editPermissionModel, str);
                C1FTD c1ftd2 = new C1FTD(awemePermissionModifierTag, str);
                EditPermissionModel editPermissionModel3 = videoPublishEditModel4.getEditPermissionModel();
                Intrinsics.checkNotNullExpressionValue(editPermissionModel3, "getEditPermissionModel(...)");
                C748930TJg.LJII(c1ftd2, editPermissionModel, CollectionsKt___CollectionsKt.toMutableList((Collection) C748930TJg.LIZIZ(new C745360T5n(awemePermissionDependScene, str), editPermissionModel3)));
                videoPublishEditModel5.setEditPermissionModel(editPermissionModel, awemePermissionModifierTag);
                CanvasVideoData canvasVideoData = videoPublishEditModel4.canvasVideoData;
                if (canvasVideoData != null && canvasVideoData.getUniqueImageTemplateId() != null) {
                    CanvasVideoData canvasVideoData2 = videoPublishEditModel4.canvasVideoData;
                    List<CanvasSegment> sourceInfo = canvasVideoData2 != null ? canvasVideoData2.getSourceInfo() : null;
                    CanvasVideoData canvasVideoData3 = videoPublishEditModel4.canvasVideoData;
                    CanvasVideoData canvasVideoData4 = new CanvasVideoData(sourceInfo, canvasVideoData3 != null ? canvasVideoData3.getBackground() : null, null, null, false, null);
                    CanvasVideoData canvasVideoData5 = videoPublishEditModel4.canvasVideoData;
                    Intrinsics.checkNotNull(canvasVideoData5);
                    canvasVideoData4.setUniqueImageTemplateId(canvasVideoData5.getUniqueImageTemplateId());
                    videoPublishEditModel5.canvasVideoData = canvasVideoData4;
                }
                this.x = videoPublishEditModel5;
                EditRootScene editRootScene2 = this.N;
                if (editRootScene2 != null) {
                    editRootScene2.C1 = new AObjectS329S0200000_17(this, videoPublishEditModel4, 0);
                }
            }
            EditReportModel editReportModel = this.r.getEditReportModel();
            long j = this.f12411t;
            if (editReportModel != null && (editFrameStageModel = editReportModel.getEditFrameStageModel()) != null) {
                editFrameStageModel.setActivityCreateTime(j);
            }
            new ModelFetcherTask().run();
            new AObjectS497S0100000_17(this, 7);
            if (bundle != null) {
                EditEffectVideoModel editEffectVideoModel = (EditEffectVideoModel) ViewModelProviders.of(this).get(EditEffectVideoModel.class);
                if (editEffectVideoModel.a == null) {
                    editEffectVideoModel.a = new EffectDataConfig(this);
                }
            }
            if (this.r.isRealDraft() || this.r.isFromCrash()) {
                int i = this.f12410m;
                boolean z = this.A;
                AVMusic aVMusic = this.n;
                boolean z2 = this.S;
                Intent intentN43 = N4();
                InterfaceC716300RwX interfaceC716300RwX = this.f12406J;
                StickerChallengeManager stickerChallengeManager2 = this.E;
                VideoPublishEditModel videoPublishEditModel6 = this.r;
                C709180Rl3 c709180Rl3 = new C709180Rl3(i, z, aVMusic, z2, intentN43, interfaceC716300RwX, stickerChallengeManager2, videoPublishEditModel6.mWorkspace);
                InterfaceC744940T3x publishEditModel = L4(videoPublishEditModel6);
                C721230SAs.LJII = c709180Rl3;
                EditMusicViewModel mEditMusicViewModel = this.P;
                Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
                Intrinsics.checkNotNullParameter(mEditMusicViewModel, "mEditMusicViewModel");
                mEditMusicViewModel.Zk1(publishEditModel.Vq().isAdvancedEditDraft());
            }
            C0RYK.LIZ(this.r.getMainBusinessContext(), this.r.getEditContextModel(), this.r.getEditReportModel());
            C0TKI.LIZIZ(this.r, AnchorStage.START_EDIT, this.r.getAnchorNoteModel().getLastFieldMapIsNullOrEmpty() ? "add" : "lose", null);
            C2268221DjV.LIZ().LJIIZILJ().LJJJJJL();
            C2268221DjV.LIZ().LJLIIIL().LJIIJ(this, this.k, this.r);
            if ("im_ecommerce_story".equals(this.r.getEditReportModel().getShootWay())) {
                BcmParams bcmParams = new BcmParams();
                bcmParams.put("is_gift", 1);
                BcmSDK.setPageParams(PageFinder.via(this), "page_show", bcmParams);
            }
            C427660Gj3.LIZ(this.r, "VEVideoPublishEditActivity_OnCreate");
            EditByteBenchHelper.LIZLLL(this.r);
            DraftMonitorLog.LIZJ(N4(), null, this.r, "video_edit", "ACTIVITY_CREATE");
            EffectPlatformExtension.LJ("edit");
            if (bundle != null && bundle.getBoolean("EditPageRestart", false)) {
                Lazy lazy3 = EnterOldEditPageMarker.LIZ;
                EnterOldEditPageMarker.LIZJ("EditPageRestart", new IllegalAccessException("EditPageRestart"));
            }
            Lazy lazy4 = EnterOldEditPageMarker.LIZ;
            EnterOldEditPageMarker.LJ(this.r);
            return;
        }
        C427660Gj3.LIZ(this.r, "VEVideoPublishEditActivity_PreviewInfoInvalid_2");
        new AObjectS26S0000000_17(0);
        C1G59.LJI(C1776250wDM.LIZIZ, "VideoEditPage finish because of null EditPreviewInfo");
        finish();
        DraftMonitorLog.LIZJ(N4(), "isPreviewInfoInValid", this.r, "video_edit", "ACTIVITY_CREATE");
    }

    @Override // X.AbstractActivityC706820RhF
    public final void o4() {
        this.f12406J.TE();
    }

    @Override // X.InterfaceC2200101Awv
    public final void w1() {
        EditRootScene editRootScene = this.N;
        if (editRootScene != null) {
            editRootScene.getClass();
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity
    public final int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.uikit_transparent);
    }

    @Override // X.InterfaceC2200101Awv
    public final void LJLJLJ() {
        if (getEditor() != null && getEditor().getState() == VEEditor.VEState.STARTED) {
            this.N.LLLIIL().Hz();
        }
    }

    public final C712410RqG M4() {
        C0S1H editor = getEditor();
        if (editor instanceof C1114490f00) {
            return ((C1114490f00) editor).LLJJIJI();
        }
        return null;
    }

    public final Intent N4() {
        if (EnableLargeTransaction.LIZ() && EnableLargeTransactionNotReplaceIntent.LIZ() && this.Z.getExtras() != null) {
            return this.Z;
        }
        return getIntent();
    }

    public final void X4() {
        this.f12406J.EA0();
        C0S8H c0s8h = C0S8H.LIZ;
        C720450S7s c720450S7s = new C720450S7s(this);
        c0s8h.getClass();
        C0S8H.LIZ(c720450S7s);
    }

    public final void d5() {
        e5(R.string.__res_0x7f110819, R.string.__res_0x7f110cca, R.string.__res_0x7f114fc2, new ACListenerS544S0100000_17(this, 4));
    }

    public final C0S1H getEditor() {
        InterfaceC716300RwX interfaceC716300RwX = this.f12406J;
        if (interfaceC716300RwX == null) {
            return null;
        }
        return (C0S1H) interfaceC716300RwX.Ll().getValue();
    }

    static {
        NLE.LIZ.LIZIZ(false);
        NLE.LIZLLL(LogLevel.LEVEL_DEBUG);
        NLE.LJ(new C1115770f24());
        NLE.LJFF(C715230Ruo.LIZ);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameJni");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.vev", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
        }
        BtmSDK.INSTANCE.registerPageClass(VEVideoPublishEditActivity.class, "a1128.b0612", true);
        P0 = true;
        V0 = "VEVideoPublishEditActivity";
    }

    public final boolean V4() {
        boolean z;
        VideoPublishEditModel videoPublishEditModel = this.r;
        VideoPublishEditModel videoPublishEditModel2 = this.x;
        EditRootScene editRootScene = this.N;
        if (editRootScene != null && editRootScene.LLLLLIL()) {
            z = true;
        } else {
            z = false;
        }
        return VideoPublishEditModelExt.LJJIFFI(videoPublishEditModel, videoPublishEditModel2, z, this.H0, (C0S3S) C697650RIa.LIZ(this).LIZJ(C0S3S.class));
    }

    public final void Y4() {
        AVMusic aVMusic;
        if (this.B) {
            aVMusic = C709120Rkx.LIZ;
        } else {
            aVMusic = null;
            if (VideoPublishEditModelExtKt.LJJZZI(this.r)) {
                if (this.r.getEditMusicModel().getPresetMusicSource() == 0) {
                    aVMusic = this.n;
                }
            } else if (!this.r.isUploadSmartVideo() || !this.r.hasSmartVideoHotMusic) {
                aVMusic = this.n;
            }
        }
        C701690RXo.LJ().LJI(aVMusic, C701690RXo.LJ().LIZJ);
    }

    public final void h5() {
        boolean zLLLLLIL;
        EditRootScene editRootScene = this.N;
        if (editRootScene == null) {
            zLLLLLIL = false;
        } else {
            zLLLLLIL = editRootScene.LLLLLIL();
        }
        boolean zLJJIFFI = VideoPublishEditModelExt.LJJIFFI(this.r, this.x, zLLLLLIL, this.H0, (C0S3S) C697650RIa.LIZ(this).LIZJ(C0S3S.class));
        EditRootScene editRootScene2 = this.N;
        if ((editRootScene2 != null && editRootScene2.LLLLJ()) || zLJJIFFI) {
            this.r.setIsRemoteVideoHasEdit(true);
        }
        this.r.setHasModelEdited(this.N.LLLLLILLIL());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = EditorMobHelper.LJI;
        if (j > 0) {
            EditorMobHelper.LJII += jCurrentTimeMillis - j;
        }
        C697600RHv.LIZ = false;
        C2311121FRr.LIZ(this.r, "tool_video_edit", "on_pause");
        AVPerformanceMonitor.LJIL("tool_video_edit");
        VEMem.getInstance().uploadVirtualMemSize(3);
    }

    public final void v4() {
        if (VideoPublishEditModelExtKt.LJJLIIJ(this.r) && !this.r.isRealDraft()) {
            ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZJ(this.r.getEditContextModel().getCreationId());
        }
    }

    public final void w4() {
        ShareContext shareContext;
        if (N4().hasExtra("extra_share_context") && (shareContext = (ShareContext) N4().getSerializableExtra("extra_share_context")) != null && ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZ(shareContext) && shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_EDIT) {
            ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZLLL(this, shareContext);
        }
    }

    public final boolean U4() {
        if (!Lists.notEmpty(this.r.mEffectList)) {
            VideoPublishEditModel videoPublishEditModel = this.r;
            if (videoPublishEditModel.mTimeEffect == null && !videoPublishEditModel.isChangeMultiEditData() && !this.N.ne() && !this.r.hasInfoStickers()) {
                if ("im_album".equals(this.r.getEditReportModel().getShootWay())) {
                    if (TextUtils.isEmpty(this.r.getFilterModel().getEditFilterId()) && !VideoPublishEditModelExt.LJJIII(this.x, this.r) && !(!TextUtils.equals(this.x.musicId, this.r.musicId))) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
        AVScreenAdaptPresenter.AdaptMODE adaptMODE;
        ViewGroup.LayoutParams layoutParams;
        if (this.F.getCanvasVideoHeight() <= 0 || this.F.getCanvasVideoWidth() <= 0) {
            Throwable th = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "edit page modifyDisplayView failed");
        }
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        View view = this.R;
        int canvasVideoWidth = this.F.getCanvasVideoWidth();
        int canvasVideoHeight = this.F.getCanvasVideoHeight();
        if (VideoPublishEditModelExtKt.LJIIJ(this.r)) {
            adaptMODE = AVScreenAdaptPresenter.AdaptMODE.SINGLE_IMAGE;
        } else {
            adaptMODE = AVScreenAdaptPresenter.AdaptMODE.NONE;
        }
        aVScreenAdaptPresenter.LJIILL(view, canvasVideoWidth, canvasVideoHeight, adaptMODE, VideoPublishEditModelExtKt.LJLJJLL(this.r));
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        VideoPublishEditModel videoPublishEditModel = this.r;
        View surfaceView = this.R;
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        if (videoPublishEditModel != null && (layoutParams = surfaceView.getLayoutParams()) != null) {
            EditStageVideoSceneParams editStageVideoSceneParamsLIZJ = VideoQualityWatchDog.LIZJ(videoPublishEditModel);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(layoutParams.width);
            sb.append('*');
            sb.append(layoutParams.height);
            editStageVideoSceneParamsLIZJ.setRuntimeSurfaceResolution(StringBuilderCache.release(sb));
        }
        this.f12406J.LQ();
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_edit_first_frame", new AObjectS111S0000000_17(1));
        super.onStart();
        if (this.v) {
            this.v = false;
            DraftMonitorLog.LIZJ(N4(), null, this.r, "video_edit", "ACTIVITY_START");
        }
        C702800Ral.LIZIZ(this.r.getEditReportModel());
        AVPerformance.a.step("av_video_edit_first_frame", "VEVideoPublishEditActivity#onStartStart");
        if (!TextUtils.isEmpty(this.r.getMusicPath())) {
            VideoPublishEditModel videoPublishEditModel = this.r;
            if (videoPublishEditModel.mCurMusicLength <= 0) {
                videoPublishEditModel.mCurMusicLength = C2268221DjV.LIZ().LJLJLLL().LJJJJZI(C701690RXo.LJ().LIZ, this.r.getMusicPath());
            }
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        UploadSpeedProbe.LIZ();
        ALSComponentMonitor.LIZIZ("edit");
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.vev", "com_ss_android_ugc_aweme_shortvideo_edit_VEVideoPublishEditActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.edi.vev", "com_ss_android_ugc_aweme_shortvideo_edit_VEVideoPublishEditActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, android.app.Activity
    public final void finish() {
        if (!IExternalService.Companion.isInjected()) {
            super.finish();
            return;
        }
        LJLLLL(false);
        if (this.r != null) {
            EventBus eventBus = EventBus.getDefault();
            CommerceModel commerceModel = this.r.getCommerceModel();
            VideoPublishEditModel videoPublishEditModel = this.r;
            boolean z = videoPublishEditModel.needCleanMusicWhenBackToRecord;
            CommentVideoModel commentVideoModel = videoPublishEditModel.commentVideoModel;
            int privateType = videoPublishEditModel.getPrivateType();
            List listLIZIZ = C748930TJg.LIZIZ(new C745360T5n(AwemePermissionDependScene.OLD_EDIT_BACK_RECORD, C0TDB.LJIILIIL(this.r).LIZ), this.r.getEditPermissionModel());
            int allowRecommend = this.r.getEditPermissionModel().getAllowRecommend();
            boolean zIsQuickSaveLocal = this.r.getEditReportModel().isQuickSaveLocal();
            VideoPublishEditModel videoPublishEditModel2 = this.r;
            eventBus.post(new C0RIN(commerceModel, z, commentVideoModel, privateType, listLIZIZ, allowRecommend, zIsQuickSaveLocal, videoPublishEditModel2.nearbyModel, videoPublishEditModel2.getAnchorNoteModel()));
        }
        if (N4() != null && N4().getSerializableExtra("micro_app_info") != null) {
            MicroAppModel microAppModel = (MicroAppModel) N4().getSerializableExtra("micro_app_info");
            if (N4().getBooleanExtra("is_direct_enter_edit_mini_app", false) && microAppModel.isCanMoveMiniAppToFront()) {
                ((C2319361Fjn) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMiniAppService()).LIZ(microAppModel.getAppId(), microAppModel.getSchema());
            }
        }
        super.finish();
        if (this.s != null) {
            overridePendingTransition(0, 0);
        } else {
            overridePendingTransition(0, R.anim.bottom_out);
        }
        VideoPublishEditModel videoPublishEditModel3 = this.r;
        if (videoPublishEditModel3 != null) {
            List<String> list = VideoPublishEditModelExtKt.LIZ;
            if (videoPublishEditModel3.getEditContextModel().getShootMode() == 15 || videoPublishEditModel3.getEditContextModel().getShootMode() == 2 || videoPublishEditModel3.getEditContextModel().getShootMode() == 26) {
                overridePendingTransition(0, 0);
            }
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EditorMobHelper.LIZIZ();
        C2268221DjV.LIZ().getAccountService().unregisterLoginOrLogoutListener(this.V);
        IExternalService.Companion companion = IExternalService.Companion;
        companion.getOrDefault().recommendFrameService().unRegisterRecommendFrameUploadListener();
        C2268221DjV.LIZ().LJLJLLL().LJJ(null);
        C2268221DjV.LIZ().LJLJLLL().LJJJJJL().LJ();
        if (this.r != null) {
            C2268221DjV.LIZ().getPoiService().LJIIIIZZ(null, null, true, this.r.getEditContextModel().getCreationId());
        }
        LJLLLL(false);
        C0T36.LJIIIIZZ().getClass();
        if (getEditor() != null) {
            SubtitleExtentionsKt.LJFF(getEditor());
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIIJJI("video_edit");
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZ(this);
        }
        CompositeDisposable compositeDisposable = this.U;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        IExternalService orNull = companion.getOrNull();
        if (orNull != null && orNull.publishService() != null) {
            orNull.publishService().startCacheTask();
        }
        C721230SAs.LJII = null;
        C1379300lt7.LIZ.clear();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_edit_first_frame", new AObjectS111S0000000_17(2));
        C1G59.LIZJ(C1776250wDM.LIZIZ, "VEVideoPublishEditActivity onResume");
        super.onResume();
        if (this.w) {
            this.w = false;
            DraftMonitorLog.LIZJ(N4(), null, this.r, "video_edit", "ACTIVITY_RESUME");
        }
        C702800Ral.LIZ(this.r.getEditReportModel());
        AVPerformance.a.step("av_video_edit_first_frame", "VEVideoPublishEditActivity#onResumeStart");
        VideoPublishEditModel videoPublishEditModel = this.r;
        videoPublishEditModel.isCurrentPublishCompileFinish = false;
        C697600RHv.LIZ = true;
        EditorMobHelper.LJIIIIZZ(videoPublishEditModel);
        IAVPublishService iAVPublishServicePublishService = AVExternalServiceImpl.LIZ().publishService();
        String creationId = this.r.getEditContextModel().getCreationId();
        String enterFrom = this.r.getEditReportModel().getEnterFrom();
        String shootWay = this.r.getEditReportModel().getShootWay();
        CommerceModel commerceModel = this.r.getCommerceModel();
        VideoPublishEditModel videoPublishEditModel2 = this.r;
        iAVPublishServicePublishService.anchorMonitoringMob(creationId, enterFrom, shootWay, commerceModel, videoPublishEditModel2.microAppModel, videoPublishEditModel2.getPOIModel(), this.r.getEditReportModel().getNonCommerceAnchor(), "start_edit");
        this.H = false;
        this.Q = true;
        VEMem.getInstance().uploadVirtualMemSize(2);
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            orNull.publishService().setTasksStatusByPublishParallelType();
        }
        long longExtra = N4().getLongExtra("extra_start_enter_edit_page", 0L);
        String stringExtra = N4().getStringExtra("extra_start_enter_edit_reason");
        if (stringExtra != null) {
            switch (stringExtra.hashCode()) {
                case -1175864530:
                    if (stringExtra.equals("stop_record")) {
                        this.W.LIZ(System.currentTimeMillis() - longExtra, "finish_fast_record", true);
                        break;
                    }
                    break;
                case -778038150:
                    if (stringExtra.equals("take_photo")) {
                        this.W.LIZ(System.currentTimeMillis() - longExtra, "click_take_picture", true);
                        break;
                    }
                    break;
                case -777079990:
                    if (stringExtra.equals("click_next")) {
                        this.W.LIZ(System.currentTimeMillis() - longExtra, "click_record_next", true);
                        break;
                    }
                    break;
            }
        }
        AdvancedEditorViewModel advancedEditorViewModel = AdvancedEditorViewModel.get(this);
        if (advancedEditorViewModel != null && advancedEditorViewModel.isShowState()) {
            advancedEditorViewModel.setShownState(false);
        }
        C2311121FRr.LIZ(this.r, "tool_video_edit", "on_resume");
        C2311121FRr.LIZLLL(this.r, "tool_video_edit");
        if (this.r.getEditReportModel().getDraftId() > 0) {
            DraftMonitorLog.LJIILL(this.r.getEditContextModel().getCreationId(), "E");
        }
    }

    @Override // X.C0R3O
    public final void LLLLZ(C0R3P c0r3p) {
        this.j = c0r3p;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(C0QZ9 c0qz9) {
        finish();
    }

    @Override // X.InterfaceC1366860lZ3
    public final boolean LJJZ(Effect effect) {
        return C739500Ssr.LJ(effect);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(C697120RFz c697120RFz) {
        finish();
        overridePendingTransition(0, 0);
    }

    public static InterfaceC744940T3x L4(VideoPublishEditModel videoPublishEditModel) {
        return C2268221DjV.LIZ().LJJIIJ().LJJJI(videoPublishEditModel, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(C709160Rl1 c709160Rl1) {
        C1G59.LIZJ(C1776250wDM.LIZIZ, "syz-tc21, receive RedPacketAfterPaid");
        throw null;
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
        int iLJIILIIL;
        EditCornerViewModel editCornerViewModel = this.L;
        if (z) {
            iLJIILIIL = C706770RhA.LJIILIIL(this);
        } else {
            iLJIILIIL = 0;
        }
        editCornerViewModel.Zk1(iLJIILIIL);
    }

    public final void E4(boolean z) {
        EditorMobHelper.LJ(this.r, "direct_quit", V4(), true);
        F4(z, false);
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 c0gr3) {
        if (((ArrayList) this.G).contains(c0gr3)) {
            ((ArrayList) this.G).remove(c0gr3);
        }
    }

    @Override // X.C0GX3
    public final void LJJLIL(C0GR3 c0gr3) {
        if (!((ArrayList) this.G).contains(c0gr3)) {
            ((ArrayList) this.G).add(c0gr3);
        }
    }

    @Override // X.C0GX3
    public final void LJL(C0GR3 c0gr3) {
        if (!((ArrayList) this.G).contains(c0gr3)) {
            ((ArrayList) this.G).add(0, c0gr3);
        }
    }

    @Override // X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        this.q = z;
        if (z) {
            if (this.r != null) {
                C701690RXo.LJ().LJIIJ = this.r.fromDraft();
                return;
            }
            return;
        }
        C701690RXo.LJ().LJIIJ = false;
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onAdvancedEditChangedRotation(C0CY2 c0cy2) {
        String str = c0cy2.LIZ;
        C0S1H editor = getEditor();
        C712410RqG c712410RqGM4 = M4();
        if (!TextUtils.isEmpty(str) && editor != null && c712410RqGM4 != null) {
            editor.LLFII(str);
            c712410RqGM4.LIZ.LIZJ();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(C0TJT c0tjt) throws NumberFormatException {
        VideoPublishEditModelExt.LJIILL(this.r, c0tjt);
        this.f12409Y.getClass();
        this.r.enterEditPrePage = "video_publish";
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.remove("android:fragments");
        bundle.putBoolean("EditPageRestart", true);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            N4();
            largeTransaction.getClass();
            LargeTransaction.LJIIL(this, bundle);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (EditMemoryTrimConfig.LIZ()) {
            C2317371Fga.LIZJ.getClass();
            C1278880jH9.LIZ();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        super.attachBaseContext(context);
        if (!IExternalService.Companion.isInjected()) {
            finish();
        } else {
            C709150Rl0.LIZ = true;
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ASVEPerformance EditorSceneLazyInit : ");
            sb.append(C709150Rl0.LIZ);
            C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent;
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            C0R3P c0r3p = this.j;
            if (c0r3p != null) {
                return c0r3p.LLLL(motionEvent, this);
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        C0R3P c0r3p2 = this.j;
        if (c0r3p2 != null) {
            zDispatchTouchEvent = c0r3p2.LLLL(motionEvent, this);
        } else {
            zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        }
        OperateMonitor.LIZJ(motionEvent);
        return zDispatchTouchEvent;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.vev", "INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_edit_VEVideoPublishEditActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(C709130Rky c709130Rky) {
        if (this.r.getEditContextModel().getCreationId() != null && this.r.getEditContextModel().getCreationId().equals(c709130Rky.LIZ)) {
            long j = c709130Rky.LIZIZ;
            if (j != 0) {
                long j2 = this.N.W;
                if (j2 != 0 && j2 != j) {
                    return;
                }
            }
            EditRootScene editRootScene = this.N;
            int i = c709130Rky.LIZJ;
            boolean z = c709130Rky.LIZLLL;
            Pair pair = (Pair) editRootScene.LLLIILIL().Xf().getValue();
            if (pair != null && ((Boolean) pair.getFirst()).booleanValue()) {
                editRootScene.LLLIILIL().Cp0(i, false);
                ((EditSaveLocalHelper) editRootScene.I.getValue()).LIZLLL(i, z);
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.onWindowFocusChanged(z);
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        super.onWindowFocusChanged(z);
    }

    public final void Z4(C744800T3j c744800T3j) {
        boolean z;
        C744800T3j c744800T3j2;
        VideoEditPageMobHelper.LLIIIILZ(U4() ? 1 : 0, this.r);
        C0S0Y c0s0y = FamiliarDraftBegForStayStyleHelper.LIZ;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(FamiliarDraftBegForStayStyleHelper.LIZIZ(new AObjectS189S0200000_17(this, arrayList2, 1)));
        arrayList.add(FamiliarDraftBegForStayStyleHelper.LIZJ(new AObjectS189S0200000_17(this, arrayList2, 2)));
        VideoPublishEditModel videoPublishEditModel = this.r;
        if (videoPublishEditModel != null && videoPublishEditModel.isKtvMode() && this.r.isRealDraft()) {
            z = true;
        } else {
            z = false;
        }
        if (VideoPublishEditModelExtKt.LJLI(this.r)) {
            C2268221DjV.LIZ().LJJLL();
            if (!C0TQ4.LIZ.LJI() && !z && !VideoPublishEditModelExtKt.LJ(this.r)) {
                arrayList.add(FamiliarDraftBegForStayStyleHelper.LIZ(new AObjectS22S0210000_17(this, arrayList2, 1)));
            }
        }
        C0S0W c0s0w = new C0S0W(arrayList, null);
        DuxMultiStylePrompt.Style style = DuxMultiStylePrompt.Style.ACTION_SHEET;
        if (c744800T3j == null && (c744800T3j2 = this.f12408X) != null) {
            c744800T3j = c744800T3j2;
        }
        C716280RwV c716280RwVLIZ = C744790T3i.LIZ(c744800T3j);
        if (c716280RwVLIZ == null) {
            DuxMultiStylePrompt.Style style2 = DuxMultiStylePrompt.Style.ALERT_DIALOG;
            Intrinsics.checkNotNullParameter(style2, "style");
            arrayList2.add(C716270RwU.LIZJ(this, style2, c0s0w, null, null));
        } else {
            arrayList2.add(C716270RwU.LIZ(this, c0s0w, c716280RwVLIZ, null));
        }
        ((DuxMultiStylePrompt) arrayList2.get(0)).LJ(new AObjectS308S0100000_17(this, 0));
        ((DuxMultiStylePrompt) arrayList2.get(0)).LJFF(0, 0);
    }

    public final boolean b5(Boolean bool) {
        boolean z;
        String string;
        if (C701330RWe.LJJIJLIJ(this.r.getEditReportModel().getShootWay())) {
            return true;
        }
        boolean zU4 = U4();
        if (this.r.getSmartVideoType() == 3) {
            z = true;
        } else {
            z = false;
        }
        if (!zU4 && !z) {
            return true;
        }
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ(getString(R.string.__res_0x7f110cca), null);
        c1drd.LIZIZ(getString(R.string.__res_0x7f111f11), new ACListenerS544S0100000_17(this, 11));
        if ("im_album".equals(this.r.getEditReportModel().getShootWay())) {
            VideoPublishEditModel videoPublishEditModel = this.r;
            if (videoPublishEditModel.isIMForceConvertToImage && videoPublishEditModel.isCanvasPhoto()) {
                string = getString(R.string.__res_0x7f118c78);
            } else {
                string = getString(R.string.__res_0x7f118c79);
            }
            c1drd.LIZ.LIZ = string;
            c1drd.LIZIZ(getString(R.string.__res_0x7f113616), new ACListenerS544S0100000_17(this, 12));
        } else if (bool.booleanValue()) {
            c1drd.LIZ.LIZIZ = getString(R.string.__res_0x7f11768f);
            c1drd.LIZ.LIZ = getString(R.string.__res_0x7f11768e);
        } else {
            c1drd.LIZ.LIZ = getString(R.string.__res_0x7f11b77f);
        }
        CreativeStyleDialogFactory.LIZ(this, 1218, c1drd).show();
        return false;
    }

    @Override // X.C0R3N
    public final boolean LLLL(MotionEvent motionEvent, C0R3N c0r3n) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void r4(int i, int i2) {
        this.f12406J.TX0(i);
        this.f12406J.iy(i2);
    }

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
        int iLJIILJJIL = AVScreenAdaptPresenter.LIZ.LJIILJJIL(this);
        EditCornerViewModel editCornerViewModel = this.L;
        if (!z) {
            iLJIILJJIL = 0;
        }
        editCornerViewModel.Yk1(iLJIILJJIL);
        this.f12406J.Ci(z, z2);
    }

    public static void f5(Context context, Intent intent) {
        intent.setClass(context, VEVideoPublishEditActivity.class);
        if (!intent.hasExtra("NLE")) {
            C715310Ruw.LJ("startVideoEditActivity", new AObjectS497S0100000_17(intent, 6));
        }
        Lazy lazy = EnterOldEditPageMarker.LIZ;
        EnterOldEditPageMarker.LIZIZ("VEVideoPublishEditActivity#startVideoEditActivity", new IllegalAccessException("VEVideoPublishEditActivity#startVideoEditActivity"));
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIIIZZ(context, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static void g5(Activity activity, Intent intent) {
        intent.setClass(activity, VEVideoPublishEditActivity.class);
        int intExtra = intent.getIntExtra("extra_request_code", 1002);
        if (!intent.hasExtra("NLE")) {
            C715310Ruw.LJ("startVideoEditActivityForResult", new AObjectS497S0100000_17(intent, 3));
        }
        Lazy lazy = EnterOldEditPageMarker.LIZ;
        EnterOldEditPageMarker.LIZIZ("VEVideoPublishEditActivity#startVideoEditActivityForResult", new IllegalAccessException("VEVideoPublishEditActivity#startVideoEditActivityForResult"));
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LJIIJ(intExtra, activity, intent, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, intExtra);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!this.T && (i == 25 || i == 24)) {
            this.T = true;
            VideoPublishEditModel mModel = this.r;
            Intrinsics.checkNotNullParameter(mModel, "mModel");
            CreativeMonitorExperiment.LJII(MobUtilsKt.LJJL(mModel, "edit_volume"), new ALambdaS893S0100000_9(mModel, 520));
        }
        Iterator it = ((ArrayList) this.G).iterator();
        while (it.hasNext()) {
            if (((C0GR3) it.next()).onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        if (i == 4) {
            Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.r6y);
            if (fragmentFindFragmentById != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                fragmentTransactionBeginTransaction.commit();
                return true;
            }
            this.f12406J.Lq(true, this.f12408X);
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    public final boolean B4(boolean z, C744800T3j c744800T3j) {
        boolean z2;
        boolean z3 = false;
        if (!VideoPublishEditModelExt.LJJIJIL(this.r) && ((!this.r.isQuickShareToEditPage() && (this.r.isVideoForwardStory() || this.r.isVideoSelfStory())) || (!this.N.ne() && !this.r.hasInfoStickers() && (!this.r.isCanvas() || C542920LAx.LIZ(this.r.canvasVideoData))))) {
            z2 = false;
        } else {
            z2 = true;
        }
        VideoPublishEditModel model = this.r;
        FamiliarVideoEditUtil familiarVideoEditUtil = FamiliarVideoEditUtil.LIZJ;
        Intrinsics.checkNotNullParameter(model, "model");
        if (Lists.notEmpty(model.mEffectList) || model.mTimeEffect != null || model.isChangeMultiEditData() || model.isSimpleRedPacketHasPaid() || z2) {
            z3 = true;
        }
        VideoPublishEditModel model2 = this.r;
        Intrinsics.checkNotNullParameter(model2, "model");
        C715870Rvq c715870Rvq = new C715870Rvq(model2);
        c715870Rvq.LIZIZ = z;
        c715870Rvq.LIZJ = z3;
        c715870Rvq.LIZLLL = new AObjectS496S0100000_16(this, 1);
        new AObjectS496S0100000_16(this, 2);
        c715870Rvq.LJ = new AObjectS497S0100000_17(this, 4);
        c715870Rvq.LJI = new AObjectS497S0100000_17(this, 5);
        if (c744800T3j == null) {
            c715870Rvq.LJII = this.f12408X;
        } else {
            c715870Rvq.LJII = c744800T3j;
        }
        EditRootScene editRootScene = this.N;
        editRootScene.getClass();
        return ((InterfaceC709100Rkv) editRootScene.r.getValue()).Yw0(c715870Rvq);
    }

    public final void F4(boolean z, boolean z2) {
        if (!z && this.r.fromDraft()) {
            if (!this.p) {
                CreativeStyleToastFactory.LIZJ(getApplicationContext(), getApplicationContext().getString(R.string.__res_0x7f113079));
                return;
            }
            VideoPublishEditModel videoPublishEditModel = this.r;
            RecordScene recordScene = new RecordScene();
            recordScene.musicPath = videoPublishEditModel.getMusicPath();
            recordScene.musicStart = videoPublishEditModel.mMusicStart;
            recordScene.faceBeauty = videoPublishEditModel.getBeautyModel().getFaceBeauty();
            recordScene.videoSegments = ShortVideoContext.LJLLL(videoPublishEditModel.mVideoSegmentsDesc);
            recordScene.hardEncode = videoPublishEditModel.mHardEncode;
            recordScene.mp4Path = videoPublishEditModel.videoPath();
            recordScene.maxDuration = (long) videoPublishEditModel.getEditContextModel().getMaxDuration();
            recordScene.ktvParams = videoPublishEditModel.ktvRecordParam;
            recordScene.audioTrack = videoPublishEditModel.audioTrack;
            C701690RXo.LJ().LJIILL = recordScene;
            if (recordScene.LJIIZILJ() && (!VideoPublishEditModelExtKt.LJJZZI(this.r) || this.r.getOriginal() != 1)) {
                if (VideoPublishEditModelExtKt.LJJZZI(this.r)) {
                    c5(R.string.__res_0x7f11b77f, R.string.__res_0x7f110cca, R.string.__res_0x7f111e60);
                    return;
                } else {
                    c5(R.string.__res_0x7f11b77d, R.string.__res_0x7f110cca, R.string.__res_0x7f113616);
                    return;
                }
            }
        }
        H4(z, z2);
    }

    public final void P4(boolean z, boolean z2) {
        String str;
        Map<String, Object> map;
        AVPerformance aVPerformance = AVPerformance.a;
        aVPerformance.step("tool_performance_click_to_publish", "goPublish");
        if (AdvancedEditorViewModel.get(this).isShowState()) {
            return;
        }
        if (z) {
            str = "quick_publish";
        } else {
            str = "next_btn";
        }
        if (this.r.isEditPageIMShare()) {
            str = "send_message";
        }
        EditorMobHelper.LJ(this.r, str, V4(), true);
        EditStickerAdaptApi editStickerAdaptApiBg1 = this.N.Bg1();
        if (editStickerAdaptApiBg1 != null) {
            editStickerAdaptApiBg1.LJJIJLIJ();
        }
        h5();
        ((CompileProbe) this.M.a.getValue()).LIZ();
        aVPerformance.step("tool_performance_click_to_publish", "goPublish2");
        C709200Rl5 c709200Rl5LIZ = C709700Rlt.LIZ(this);
        c709200Rl5LIZ.LIZIZ(this.o, this.z);
        c709200Rl5LIZ.LIZLLL = true;
        c709200Rl5LIZ.LJ = new C709510Rla() { // from class: X.0RlX
            @Override // X.C709510Rla, X.InterfaceC709950RmI
            public final boolean LIZIZ(C709730Rlw c709730Rlw) {
                return false;
            }

            @Override // X.C709510Rla, X.InterfaceC709950RmI
            public final void LIZJ() {
                this.LIZ.H = true;
            }

            @Override // X.C709510Rla, X.InterfaceC709950RmI
            public final Task<Void> LIZ() {
                VEVideoPublishEditActivity vEVideoPublishEditActivity = this.LIZ;
                vEVideoPublishEditActivity.getClass();
                return Task.callInBackground(new ACallableS404S0100000_17(vEVideoPublishEditActivity, 3));
            }

            @Override // X.C709510Rla, X.InterfaceC709950RmI
            public final void LIZLLL(C709730Rlw c709730Rlw) {
                String shootWay;
                boolean booleanExtra = c709730Rlw.LIZJ.getBooleanExtra("return_shoot_page_when_publish_directly", false);
                VEVideoPublishEditActivity vEVideoPublishEditActivity = this.LIZ;
                vEVideoPublishEditActivity.getClass();
                if (booleanExtra && !vEVideoPublishEditActivity.isFinishing() && !vEVideoPublishEditActivity.isDestroyed()) {
                    boolean zCloseVideoRecordPage = C2268221DjV.LIZ().LJIILLIIL().closeVideoRecordPage();
                    C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("publish directly and back to record page, record activity in stack=");
                    sb.append(zCloseVideoRecordPage);
                    C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
                    VideoPublishEditModel model = this.LIZ.r;
                    Intrinsics.checkNotNullParameter(model, "model");
                    Intent intent = new Intent();
                    intent.putExtra("translation_type", 1);
                    intent.putExtra("record_default_tab", 17);
                    intent.putExtra("extra_start_record_time", System.currentTimeMillis());
                    intent.putExtra("restore", 0);
                    intent.putExtra("workspace", model.mWorkspace);
                    model.getEditReportModel().setFlashMobStruct(null);
                    model.getEditReportModel().setFlashMobExtraData(null);
                    C702680RaZ.LJIIIIZZ(intent, model.getEditReportModel());
                    intent.putExtra("creation_id", UUID.randomUUID().toString());
                    EditReportModel editReportModel = model.getEditReportModel();
                    if (editReportModel != null) {
                        shootWay = editReportModel.getShootWay();
                    } else {
                        shootWay = null;
                    }
                    C702250RZs.LIZ(intent, shootWay);
                    C701580RXd.LIZ = null;
                    List<AVChallenge> challenges = model.getChallenges();
                    ChallengeCenter challengeCenter = model.getChallengeCenter();
                    if (challengeCenter != null) {
                        C709540Rld.LIZIZ(model, challengeCenter, IChallengeCenter.Status.EDIT);
                        C709540Rld.LIZIZ(model, challengeCenter, IChallengeCenter.Status.SHOOT);
                    }
                    if (challenges != null) {
                        model.removeChallengeFromTitleAndStruct(challenges);
                    }
                    C701690RXo.LJ().LIZLLL = null;
                    C701690RXo.LJ().LJ = null;
                    C701690RXo.LJ().LJFF = null;
                    intent.putExtra("return_shoot_page_when_publish_directly", true);
                    intent.addFlags(335544320);
                    Parcelable parcelableExtra = c709730Rlw.LIZJ.getParcelableExtra("extra_record_model");
                    if (parcelableExtra != null && (parcelableExtra instanceof RecordModel) && Boolean.TRUE.equals(((RecordModel) parcelableExtra).isFromFragmentRecordPage()) && ToolVideoRecordFragment.LIZ() && ActivityStack.getMainActivity() != null) {
                        C0RZF c0rzfLIZ = C756900Tfp.LIZ();
                        VEVideoPublishEditActivity vEVideoPublishEditActivity2 = this.LIZ;
                        vEVideoPublishEditActivity2.getClass();
                        c0rzfLIZ.LJI(vEVideoPublishEditActivity2, intent);
                    } else {
                        C0RZF c0rzfLIZ2 = C756900Tfp.LIZ();
                        VEVideoPublishEditActivity vEVideoPublishEditActivity3 = this.LIZ;
                        vEVideoPublishEditActivity3.getClass();
                        c0rzfLIZ2.LJIIJJI(vEVideoPublishEditActivity3, intent);
                    }
                    vEVideoPublishEditActivity.overridePendingTransition(0, 0);
                    vEVideoPublishEditActivity.finish();
                }
            }
        };
        VideoPublishEditModel videoPublishEditModel = this.r;
        if (videoPublishEditModel.isSendToMultiUser && (map = videoPublishEditModel.mutiData) != null && (map.get("is_select_publish") instanceof Boolean) && ((Boolean) this.r.mutiData.get("is_select_publish")).booleanValue()) {
            c709200Rl5LIZ.LIZJ(NextStepType.IM_CAMERA_SEND_MEDIA_WITH_PUBLISH);
        } else if (this.r.isSendToMultiUser) {
            c709200Rl5LIZ.LIZJ(NextStepType.IM_CAMERA_SEND_MEDIA_WITHOUT_PUBLISH);
        } else if (z) {
            NextStepType nextStepType = NextStepType.SHORT_CUT_PUBLISH;
            nextStepType.setAsStory(z2);
            c709200Rl5LIZ.LIZJ = nextStepType;
        } else {
            c709200Rl5LIZ.LIZJ(NextStepType.NORMAL_PUBLISH);
        }
        EditRootScene editRootScene = this.N;
        C709700Rlt config = c709200Rl5LIZ.LIZ();
        editRootScene.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        editRootScene.LLLLLZ(config);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0314  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H4(boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity.H4(boolean, boolean):void");
    }

    public static C709060Rkr J4(FragmentActivity fragmentActivity, Intent intent) {
        AVMusic aVMusic;
        ImageAlbumData imageAlbumData;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        boolean booleanExtra = intent.getBooleanExtra("extra_mv_save_original_music", false);
        if (booleanExtra) {
            aVMusic = C701690RXo.LJ().LIZ;
        } else {
            aVMusic = null;
        }
        VideoPublishEditModel videoPublishEditModelLJIIIIZZ = C750130TNw.LJIIIIZZ(intent);
        videoPublishEditModelLJIIIIZZ.setNewVersion(3);
        boolean booleanExtra2 = intent.getBooleanExtra("is_from_sys_share", false);
        int intExtra = intent.getIntExtra("draft_to_edit_from", 0);
        int intExtra2 = intent.getIntExtra("music_start", 0);
        AVMusic aVMusic2 = C701690RXo.LJ().LIZ;
        if (!booleanExtra) {
            aVMusic = aVMusic2;
        }
        if (intent.getBooleanExtra("enter_from_sing_song_and_is_image_beat", false)) {
            ImageBeatModel imageBeatModel = videoPublishEditModelLJIIIIZZ.getEditImportModel().getImageBeatModel();
            if (imageBeatModel == null) {
                imageBeatModel = new ImageBeatModel(3);
            }
            videoPublishEditModelLJIIIIZZ.getEditImportModel().setImageBeatModel(imageBeatModel);
        }
        if (!videoPublishEditModelLJIIIIZZ.fromDraft()) {
            GrootStickerModel grootStickerModel = (GrootStickerModel) intent.getSerializableExtra("groot_sticker_model");
            if (grootStickerModel != null) {
                videoPublishEditModelLJIIIIZZ.grootStickerModel = grootStickerModel;
            }
        } else {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) intent.getParcelableExtra("args");
            if (videoPublishEditModel != null) {
                videoPublishEditModelLJIIIIZZ.grootStickerModel.setGrootModelResultStruct(videoPublishEditModel.grootStickerModel.getGrootModelResultStruct());
                videoPublishEditModelLJIIIIZZ.getEditMusicModel().setUploadPath(videoPublishEditModel.getEditMusicModel().getUploadPath());
            }
        }
        videoPublishEditModelLJIIIIZZ.liveNoticeStruct = (InteractStickerStruct) intent.getSerializableExtra("live_notice_struct");
        if (aVMusic2 != null) {
            videoPublishEditModelLJIIIIZZ.musicId = aVMusic2.getMusicId();
            videoPublishEditModelLJIIIIZZ.previewStartTime = aVMusic2.getPreviewStartTime();
            videoPublishEditModelLJIIIIZZ.getEditMusicModel().setCommerceMusic(aVMusic2.isCommerceMusic());
            videoPublishEditModelLJIIIIZZ.getEditMusicModel().setOriginalSound(aVMusic2.isOriginalSound());
            videoPublishEditModelLJIIIIZZ.mId3Album = aVMusic2.getAlbum();
            videoPublishEditModelLJIIIIZZ.mId3Title = aVMusic2.getName();
            videoPublishEditModelLJIIIIZZ.mId3Author = aVMusic2.getSinger();
            videoPublishEditModelLJIIIIZZ.mMusicType = C2268221DjV.LIZ().LJLJLLL().LIZJ(aVMusic2.getMusicType()) ? 1 : 0;
            videoPublishEditModelLJIIIIZZ.mMusicStart = intExtra2;
        }
        boolean z2 = true;
        if (videoPublishEditModelLJIIIIZZ.getEditContextModel().getRecordMode() == 1 && !videoPublishEditModelLJIIIIZZ.fromDraft()) {
            videoPublishEditModelLJIIIIZZ.setMusicPath(null);
        }
        if (TextUtils.equals(videoPublishEditModelLJIIIIZZ.getEditReportModel().getShootWay(), "others_share")) {
            String stringExtra = intent.getStringExtra("activity_extra_json");
            if (!TextUtils.isEmpty(stringExtra)) {
                videoPublishEditModelLJIIIIZZ.getEditReportModel().setActivityExtraJson(stringExtra);
            }
        }
        if (TextUtils.isEmpty(videoPublishEditModelLJIIIIZZ.getEditContextModel().getLastGidId())) {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && orNull.publishService() != null) {
                EditContextModel editContextModel = videoPublishEditModelLJIIIIZZ.getEditContextModel();
                C2268221DjV.LIZ().LJJJJIZL().getClass();
                editContextModel.setLastGidId(CommonFeedServiceImpl.LJJJ().LJIILIIL().LIZ());
            } else {
                C1G59.LJI(C1776250wDM.LIZIZ, "AsyncService.from(IExternalService.class).ensureReady().publishService() == null");
            }
        }
        if (TextUtils.isEmpty(videoPublishEditModelLJIIIIZZ.getEditContextModel().getLastGroupId())) {
            IExternalService orNull2 = IExternalService.Companion.getOrNull();
            if (orNull2 != null && orNull2.publishService() != null) {
                videoPublishEditModelLJIIIIZZ.getEditContextModel().setLastGroupId(((C20844016ah) C2268221DjV.LIZ().LJJJJIZL()).LIZIZ());
            } else {
                C1G59.LJI(C1776250wDM.LIZIZ, "AsyncService.from(IExternalService.class).ensureReady().publishService() == null");
            }
        }
        if (TextUtils.isEmpty(videoPublishEditModelLJIIIIZZ.getEditContextModel().getOriginalGroupId())) {
            IExternalService orNull3 = IExternalService.Companion.getOrNull();
            if (orNull3 != null && orNull3.publishService() != null) {
                EditContextModel editContextModel2 = videoPublishEditModelLJIIIIZZ.getEditContextModel();
                C2268221DjV.LIZ().LJJJJIZL().getClass();
                editContextModel2.setOriginalGroupId(CommonFeedServiceImpl.LJJJ().LJIILIIL().LIZLLL());
            } else {
                C1G59.LJI(C1776250wDM.LIZIZ, "AsyncService.from(IExternalService.class).ensureReady().publishService() == null");
            }
        }
        if (videoPublishEditModelLJIIIIZZ.getEditContextModel().getOriginalGidDistance() == null || videoPublishEditModelLJIIIIZZ.getEditContextModel().getOriginalGidDistance().intValue() < 0) {
            IExternalService orNull4 = IExternalService.Companion.getOrNull();
            if (orNull4 != null && orNull4.publishService() != null) {
                EditContextModel editContextModel3 = videoPublishEditModelLJIIIIZZ.getEditContextModel();
                C2268221DjV.LIZ().LJJJJIZL().getClass();
                editContextModel3.setOriginalGidDistance(Integer.valueOf(CommonFeedServiceImpl.LJJJ().LJIILIIL().LIZJ()));
            } else {
                C1G59.LJI(C1776250wDM.LIZIZ, "AsyncService.from(IExternalService.class).ensureReady().publishService() == null");
            }
        }
        if (intent.hasExtra("anchor_monitor_model")) {
            videoPublishEditModelLJIIIIZZ.setAnchorNoteModel((AnchorNoteModel) intent.getParcelableExtra("anchor_monitor_model"));
        }
        videoPublishEditModelLJIIIIZZ.pic2VideoSource = intent.getStringExtra("picture_source");
        String stringExtra2 = intent.getStringExtra("extra_festival_external_challenge_id");
        if (!TextUtils.isEmpty(stringExtra2)) {
            new C1375530ln2(fragmentActivity, stringExtra2).LIZ(new AObjectS308S0100000_17(videoPublishEditModelLJIIIIZZ, 24));
        }
        C750130TNw.LJI(videoPublishEditModelLJIIIIZZ);
        LiveModel liveModel = videoPublishEditModelLJIIIIZZ.livePublishModel;
        if (liveModel != null && !TextUtils.isEmpty(liveModel.getPublicMissionParam())) {
            C757470Tgk.LIZJ(videoPublishEditModelLJIIIIZZ.livePublishModel.getPublicMissionParam(), videoPublishEditModelLJIIIIZZ.getPublishModel());
            C757470Tgk.LIZ(videoPublishEditModelLJIIIIZZ, videoPublishEditModelLJIIIIZZ.livePublishModel.getPublicMissionParam());
        }
        if (intent.hasExtra("ktv_record_param")) {
            KtvRecordParam ktvRecordParam = (KtvRecordParam) intent.getSerializableExtra("ktv_record_param");
            List<EditVideoSegment> videoList = videoPublishEditModelLJIIIIZZ.getPreviewInfo().getVideoList();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < videoList.size(); i++) {
                EditVideoSegment editVideoSegment = videoList.get(i);
                arrayList.add(editVideoSegment.getAudioPath());
                arrayList2.add(Integer.valueOf((int) editVideoSegment.getVideoFileInfo().getDuration()));
            }
            ktvRecordParam.setAudioPaths(arrayList);
            ktvRecordParam.setAudioDurations(arrayList2);
            videoPublishEditModelLJIIIIZZ.setKtvRecordParam(ktvRecordParam);
        }
        if (videoPublishEditModelLJIIIIZZ.fromDraft()) {
            videoPublishEditModelLJIIIIZZ.setIsImageEditMode(intent.getBooleanExtra("is_multi_photo_mode", false));
        } else {
            boolean booleanExtra3 = intent.getBooleanExtra("is_multi_photo_mode", false);
            boolean booleanExtra4 = intent.getBooleanExtra("extra_is_images_force_landing_video_editing_page", false);
            String stringExtra3 = intent.getStringExtra("image_filter_id_from_external");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            videoPublishEditModelLJIIIIZZ.setIsImageEditMode(booleanExtra3);
            if (booleanExtra3 || booleanExtra4) {
                ArrayList arrayList3 = (ArrayList) intent.getSerializableExtra("extra_image_path_pair");
                if (videoPublishEditModelLJIIIIZZ.getImageAlbumData() == null) {
                    ArrayList arrayList4 = new ArrayList();
                    if (C410370FwG.LIZ(arrayList3)) {
                        imageAlbumData = new ImageAlbumData(arrayList4, null, null, null);
                    } else {
                        Intrinsics.checkNotNull(arrayList3);
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            Triple triple = (Triple) it.next();
                            String str = (String) triple.getThird();
                            String str2 = (String) triple.getSecond();
                            String str3 = (String) triple.getFirst();
                            int i2 = z ? 1 : 0;
                            z = z ? 1 : 0;
                            arrayList4.add(new ImageEditBean(new OriginalImageInfo(str, i2, z ? 1 : 0, 1.0f, str2, str3), new ImageFilterInfo(stringExtra3, "", "", 0.0f, null, ""), new HDRInfo(z), new ImageStickerInfo(new ArrayList()), z ? 1 : 0, z ? 1 : 0, new ImageAdjustInfo(1.0f, 0.0f, 0.0f, z ? 1 : 0, z, 0.0f, 0.0f), "", new PreviewImageInfo(null, z, null, z, null), null, null, null, null));
                        }
                        imageAlbumData = new ImageAlbumData(arrayList4, null, null, null);
                    }
                    videoPublishEditModelLJIIIIZZ.setImageAlbumData(imageAlbumData);
                }
            }
        }
        videoPublishEditModelLJIIIIZZ.imEntrance = intent.getStringExtra("im_entrance");
        videoPublishEditModelLJIIIIZZ.imFinishActivity = intent.getBooleanExtra("finish_activity", true);
        videoPublishEditModelLJIIIIZZ.shouldSendShareComplete = intent.getBooleanExtra("is_need_share_complete", z);
        videoPublishEditModelLJIIIIZZ.replyAid = intent.getStringExtra("aid");
        videoPublishEditModelLJIIIIZZ.replyUid = intent.getStringExtra("reply_user_uid");
        videoPublishEditModelLJIIIIZZ.replyCid = intent.getStringExtra("reply_comment_id");
        if (intent.hasExtra("smart_scan_params")) {
            videoPublishEditModelLJIIIIZZ.smartScanMobParams = (HashMap) intent.getSerializableExtra("smart_scan_params");
        }
        if (intent.hasExtra("smart_scan_camera_recognition")) {
            videoPublishEditModelLJIIIIZZ.isSmartScan = intent.getBooleanExtra("smart_scan_camera_recognition", z);
        }
        if (intent.hasExtra("smart_scan_record_treated_as_groot_data")) {
            videoPublishEditModelLJIIIIZZ.grootModelResultStructFromSmartScan = (GrootModelResultStruct) intent.getSerializableExtra("smart_scan_record_treated_as_groot_data");
        }
        if (intent.hasExtra("record_groot_data")) {
            RecordGrootModel recordGrootModel = (RecordGrootModel) intent.getSerializableExtra("record_groot_data");
            videoPublishEditModelLJIIIIZZ.recordGrootData = recordGrootModel;
            if (recordGrootModel == null) {
                z2 = false;
            }
            videoPublishEditModelLJIIIIZZ.setHasRecordGrootData(z2);
        }
        if (intent.hasExtra("extra_mv_entrance")) {
            videoPublishEditModelLJIIIIZZ.mvEntrance = intent.getStringExtra("extra_mv_entrance");
        }
        if (intent.hasExtra("mv_mob_data")) {
            videoPublishEditModelLJIIIIZZ.mvMobData = (MvMobData) intent.getSerializableExtra("mv_mob_data");
        }
        if (intent.hasExtra("music_publish_from")) {
            videoPublishEditModelLJIIIIZZ.getEditReportModel().setMusicPublishFrom(intent.getStringExtra("music_publish_from"));
        }
        if (intent.hasExtra("image_template_id")) {
            videoPublishEditModelLJIIIIZZ.setImageTemplateId(intent.getStringExtra("image_template_id"));
        }
        if (intent.hasExtra("image_template")) {
            videoPublishEditModelLJIIIIZZ.setImageTemplateModel((ImageTemplateModel) intent.getSerializableExtra("image_template"));
        }
        if (intent.hasExtra("extra_publish_no_landing_stack")) {
            videoPublishEditModelLJIIIIZZ.getEditReportModel().setPublishNoLandingStack((PublishNoLandingStack) intent.getSerializableExtra("extra_publish_no_landing_stack"));
        }
        return new C709060Rkr(videoPublishEditModelLJIIIIZZ, booleanExtra2, intExtra, aVMusic, intent.getBooleanExtra("extra_from_photo_choose_tab", z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W4(DraftSaveFrom draftSaveFrom, String str) {
        int i;
        boolean z;
        boolean z2;
        String str2;
        String imprPosition;
        boolean z3;
        Object creationMode;
        String str3;
        String str4;
        int iAreEqual;
        Map<String, String> map;
        CreationModel creationModel;
        VideoPublishEditModel mModel = this.r;
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(draftSaveFrom, "draftSaveFrom");
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ(mModel);
        int iIntValue = pairLJJLIIIJ.getFirst().intValue();
        int iIntValue2 = pairLJJLIIIJ.getSecond().intValue();
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", mModel.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("draft_id", mModel.getEditReportModel().getDraftId());
        eventMapBuilderNewBuilder.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(mModel));
        eventMapBuilderNewBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(mModel));
        boolean z4 = false;
        if (iIntValue + iIntValue2 > 1) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_multi_content", i);
        eventMapBuilderNewBuilder.appendParam("last_group_id", mModel.getEditContextModel().getLastGroupId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", mModel.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("prop_list", mModel.getStickers());
        eventMapBuilderNewBuilder.appendParam("ai_upload_entrance", mModel.aiUploadEntrance);
        eventMapBuilderNewBuilder.appendParam("mv_id", MobUtilsKt.LJJJJZI(mModel));
        eventMapBuilderNewBuilder.appendParam("mv_request_id", mModel.getSmartVideoExtra().get("mv_request_id"));
        String enterMethod = mModel.getEditReportModel().getEnterMethod();
        if (!Intrinsics.areEqual(mModel.getEditReportModel().getEnterMethod(), "re_edit_after_delete") && !Intrinsics.areEqual(mModel.getEditReportModel().getEnterMethod(), "click_anchor")) {
            z = false;
        } else {
            z = true;
        }
        C0T70.LIZIZ(eventMapBuilderNewBuilder, "enter_method", enterMethod, z);
        String canvasBaseColorType = mModel.getEditReportModel().getCanvasBaseColorType();
        if (mModel.getEditReportModel().getCanvasBaseColorType() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        C0T70.LIZIZ(eventMapBuilderNewBuilder, "color_type", canvasBaseColorType, z2);
        eventMapBuilderNewBuilder.appendParam("tab_name", VideoPublishEditModelExtKt.LJJJLZIJ(mModel));
        eventMapBuilderNewBuilder.appendParam("music_selected_from", mModel.getMusicOrigin());
        C0GYL c0gyl = DraftSaveFrom.Companion;
        int uniqueCode = draftSaveFrom.getUniqueCode();
        c0gyl.getClass();
        eventMapBuilderNewBuilder.appendParam("save_draft_method", C0GYL.LIZ(uniqueCode));
        VideoPublishEditModelExtKt.LJLLLL(mModel, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("prop_selected_from", mModel.getPropSelectFrom());
        if (Intrinsics.areEqual("prop_card", mModel.getEditReportModel().getShootWay())) {
            eventMapBuilderNewBuilder.appendParam("prop_selected_from", "prop_card");
            eventMapBuilderNewBuilder.appendParam("shoot_entrance", "prop_card");
            eventMapBuilderNewBuilder.appendParam("prop_list", mModel.getEditReportModel().getPropListId());
        }
        C0T4C.LJFF(mModel, eventMapBuilderNewBuilder);
        if (mModel.getEditMusicModel().isPropPageMusic() && !TextUtils.isEmpty(mModel.getMusicPath())) {
            eventMapBuilderNewBuilder.appendParam("is_prop_page_music", 1);
        }
        MobUtilsKt.LJJIJ("diy_type_list", mModel.getDiyTypes(), eventMapBuilderNewBuilder);
        MobUtilsKt.LJJIJ("customized_prop_list", mModel.getCustomizedPropIds(), eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("is_default_prop", mModel.isDefaultProp);
        boolean zAreEqual = Intrinsics.areEqual(mModel.mvEntrance, "music_detail");
        String str5 = ProfileManager.VERSION;
        if (!zAreEqual) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_music_template", str2);
        MobUtilsKt.LJIIIIZZ(mModel.getPropCardPosition(), mModel.getEditReportModel().getShootWay(), eventMapBuilderNewBuilder);
        Integer numValueOf = null;
        C0TRM.LJIILLIIL(null, eventMapBuilderNewBuilder);
        C0TRM.LJIILJJIL(mModel.getEditReportModel().getActivityMobJson(), eventMapBuilderNewBuilder);
        C0T5V.LIZIZ(mModel, eventMapBuilderNewBuilder);
        if (mModel.getQuickSaveType() == 7) {
            eventMapBuilderNewBuilder.appendParam("enter_from", "edit_share_btn");
        }
        StickerInfo stickerInfo = mModel.getStickerInfo();
        String str6 = "";
        if (stickerInfo == null || (imprPosition = stickerInfo.getImprPosition()) == null) {
            imprPosition = "";
        }
        eventMapBuilderNewBuilder.appendParam("prop_impr_position", imprPosition);
        String str7 = mModel.mStickerTabTypes;
        if (str7 != null) {
            str6 = str7;
        }
        eventMapBuilderNewBuilder.appendParam("tab_type", str6);
        eventMapBuilderNewBuilder.appendParam("is_painted", mModel.getEditReportModel().isPainted());
        SearchParams searchParams = mModel.getEditReportModel().getSearchParams();
        if (searchParams != null) {
            eventMapBuilderNewBuilder.appendParam("search_params", searchParams);
        }
        if (!TextUtils.isEmpty(mModel.getEditMusicModel().getSimilarMusicId()) && Intrinsics.areEqual(mModel.musicId, mModel.getEditMusicModel().getSimilarMusicId())) {
            eventMapBuilderNewBuilder.appendParam("is_similar_music", 1);
        } else {
            eventMapBuilderNewBuilder.appendParam("is_similar_music", 0);
        }
        MobUtilsKt.LJJIIZ(mModel, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("music_id", mModel.getPublishMusicId());
        C0TRM.LJIILL(mModel.getEditReportModel().getMusicPublishFrom(), eventMapBuilderNewBuilder);
        for (Map.Entry<String, String> entry : mModel.getEditReportModel().getPassthoughMobParams().entrySet()) {
            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", VideoPublishEditModelExtKt.LJJJLZIJ(mModel));
        VideoPublishEditModelExtKt.LIZIZ(mModel, eventMapBuilderNewBuilder);
        String str8 = mModel.fromPropEffectId;
        if (str8 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        C0T70.LIZIZ(eventMapBuilderNewBuilder, "from_prop_id", str8, z3);
        eventMapBuilderNewBuilder.appendParam("is_minimalism", VideoPublishEditModelExt.LJJLIIIIJ(mModel) ? 1 : 0);
        VideoEditPageMobHelper.LIZJ(mModel.getEditReportModel().getShootEnterFrom(), eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("plus_icon_type", mModel.plusIconType);
        eventMapBuilderNewBuilder.appendParam("shoot_enter_from", mModel.getEditReportModel().getShootEnterFrom());
        SlideImageTemplateModel slideImageTemplateModel = mModel.getSlideImageTemplateModel();
        if (slideImageTemplateModel != null) {
            eventMapBuilderNewBuilder.appendParam("retouch_id", slideImageTemplateModel.getTemplateId());
        }
        MobUtilsKt.LJJIJIIJI(eventMapBuilderNewBuilder, mModel.getSlideGenericTemplateModel(), false);
        if (Intrinsics.areEqual(eventMapBuilderNewBuilder.builder().get("enter_from"), "edit_share_btn")) {
            eventMapBuilderNewBuilder.appendParam("edit_page_share_btn_type", str);
        }
        EditReportModel editReportModel = mModel.getEditReportModel();
        if (editReportModel == null || (creationModel = editReportModel.getCreationModel()) == null || (creationMode = creationModel.getCreationMode()) == null) {
            creationMode = "0";
        }
        eventMapBuilderNewBuilder.appendParam("creation_mode", creationMode);
        MobUtilsKt.LIZ(eventMapBuilderNewBuilder, mModel.getEditPageSlideEffectMobModel());
        eventMapBuilderNewBuilder.appendParam("lv_previous", mModel.getLvPreviousByUpload());
        eventMapBuilderNewBuilder.appendParam(ChargeContentModelExtKt.getChargeMobParam(mModel.getPublishModel().getChargeInfo()));
        EditReportModel editReportModel2 = mModel.getEditReportModel();
        if (editReportModel2 == null || !editReportModel2.getRealFromDraft()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_draft", str3);
        C0TRM.LJIILL(mModel.getEditReportModel().getMusicPublishFrom(), eventMapBuilderNewBuilder);
        for (Map.Entry<String, String> entry2 : mModel.getEditReportModel().getPassthoughMobParams().entrySet()) {
            eventMapBuilderNewBuilder.appendParam(entry2.getKey(), entry2.getValue());
        }
        AVMusic aVMusic = mModel.music;
        if (aVMusic != null) {
            numValueOf = Integer.valueOf(aVMusic.getPresenterDuration());
        }
        eventMapBuilderNewBuilder.appendParam("music_duration", numValueOf);
        eventMapBuilderNewBuilder.appendParam("music_edited_from", mModel.getEditMusicModel().getEditMusicFrom());
        if (!mModel.hasEditStickerTime()) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_time_set", str4);
        eventMapBuilderNewBuilder.appendParam("time_sticker_cnt", mModel.editInfoStickerCount());
        eventMapBuilderNewBuilder.appendParam("time_text_sticker_cnt", mModel.editTextStickerCount());
        EditOriginTextModel originTextModel = mModel.getOriginTextModel();
        if (originTextModel == null || !Intrinsics.areEqual(originTextModel.isAiText(), Boolean.TRUE)) {
            str5 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_text_to_photo", str5);
        EditOriginTextModel originTextModel2 = mModel.getOriginTextModel();
        if (originTextModel2 != null) {
            iAreEqual = Intrinsics.areEqual(originTextModel2.isAiText(), Boolean.TRUE);
        } else {
            iAreEqual = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_sticker_aigc", iAreEqual);
        C425370GfM.LIZ(eventMapBuilderNewBuilder, CreativeBizCoreMobEventName.SAVE_DRAFT, mModel);
        Map<String, Map<String, String>> presetTrackParamsForEvents = mModel.getEditReportModel().getPresetTrackParamsForEvents();
        if (presetTrackParamsForEvents != null && (map = presetTrackParamsForEvents.get("save_draft")) != null) {
            for (Map.Entry<String, String> entry3 : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry3.getKey(), entry3.getValue());
            }
        }
        CreativeMonitorExperiment.LJII("save_draft", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper$mobSaveDraft$6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
        String propSearchParams = mModel.getPropSearchParams();
        if (propSearchParams != null) {
            CreativeMonitorExperiment.LJII("prop_save_draft", new ALambdaS141S1100000_16(mModel, propSearchParams, 26));
        }
        NextStepType nextStepType = NextStepType.SAVE_DRAFT;
        DraftSaveFrom draftSaveFrom2 = DraftSaveFrom.CLICK_SAVE_IN_BEGGING_FOR_STAY_EDIT;
        if (draftSaveFrom == draftSaveFrom2) {
            nextStepType = NextStepType.SAVE_DRAFT_IN_BEGGING_FOR_STAY_EDIT;
            this.r.setSaveDraftFromBegForStay();
        } else {
            this.r.setQuickSaveDraft();
        }
        if (draftSaveFrom == draftSaveFrom2 || draftSaveFrom == DraftSaveFrom.EDIT_CLICK_SAVE) {
            z4 = true;
        }
        EditorMobHelper.LJ(this.r, "save_draft", V4(), z4);
        EditRootScene editRootScene = this.N;
        C709200Rl5 c709200Rl5LIZ = C709700Rlt.LIZ(this);
        c709200Rl5LIZ.LIZIZ(this.o, this.z);
        c709200Rl5LIZ.LIZJ(nextStepType);
        c709200Rl5LIZ.LIZLLL = true;
        c709200Rl5LIZ.LJ = new C713640RsF(this, z4, draftSaveFrom);
        C709700Rlt config = c709200Rl5LIZ.LIZ();
        editRootScene.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        editRootScene.LLLLLZ(config);
    }

    public final void c5(int i, int i2, int i3) {
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = getString(i);
        c1drd.LIZ(getString(i2), null);
        c1drd.LIZIZ(getString(i3), new ACListenerS544S0100000_17(this, 9));
        CreativeStyleDialogFactory.LIZ(this, 1218, c1drd).show();
    }

    public final void e5(int i, int i2, int i3, DialogInterface.OnClickListener onClickListener) {
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = getString(i);
        c1drd.LIZ(getString(i2), new ACListenerS544S0100000_17(this, 5));
        c1drd.LIZIZ(getString(i3), onClickListener);
        CreativeStyleDialogFactory.LIZ(this, 1218, c1drd).show();
    }
}
