package com.ss.android.ugc.aweme.checkpoint;

import X.AbstractC751550TTi;
import X.C0BSQ;
import X.C0GGK;
import X.C0R5C;
import X.C0RXF;
import X.C0RXU;
import X.C0RXV;
import X.C0TQ4;
import X.C0TS2;
import X.C1255250if2;
import X.C1760400vnn;
import X.C19818512Zg;
import X.C1DRD;
import X.C2260271DSc;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C416000GCt;
import X.C420420GTt;
import X.C420520GUd;
import X.C426320Ggt;
import X.C427270GiQ;
import X.C427880GjP;
import X.C430240GnD;
import X.C620802Nn;
import X.C695070R8c;
import X.C701690RXo;
import X.C739390Ssg;
import X.C750130TNw;
import X.C751200TRz;
import X.C751210TSa;
import X.C751560TTj;
import X.C756240Tel;
import X.C756580TfJ;
import X.InterfaceC2260331DSi;
import X.InterfaceC428000Gjb;
import X.InterfaceC497690JWy;
import X.InterfaceC701680RXn;
import X.InterfaceC765020Tsv;
import Y.ACListenerS251S0200000_18;
import Y.ACListenerS7S0300000_6;
import Y.AConsumerS105S0100000_18;
import Y.AFunctionS451S0100000_18;
import Y.AOSubscribeS767S0100000_16;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.common.base.Optional;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.external.ui.RecordServiceImpl;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IAVInitializer;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.services.composer.flow.FlowEditor;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.external.draft.model.CreationSaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.RecordScene;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.reaction.ReactionParams;
import com.ss.android.ugc.aweme.shortvideo.ui.creationflow.RecordStage;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.service.InfiniDraftMobService;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import com.ss.ugc.aweme.creative.ContextModel;
import com.ss.ugc.aweme.poi.POIModel;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS114S0101000_9;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS162S0110000_4;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS4S0111000_9;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS75S0110000_4;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;

/* loaded from: classes11.dex */
public final class CheckPointServiceImpl implements InterfaceC701680RXn, IInnerPushHandler {
    public WeakReference<Activity> activityRef;
    public volatile boolean hasChecked;
    public volatile boolean isPushShowing;
    public boolean isRestoringToRecord;
    public volatile boolean needRestore;
    public volatile Pair<? extends AwemeDraft, ? extends RecordScene> restoreInfo;
    public volatile int restoreScene = 3;
    public final ReentrantReadWriteLock checkPointLock = new ReentrantReadWriteLock();

    public final boolean filterAlreadyInDraftBox(String str) {
        return false;
    }

    @Override // X.InterfaceC701680RXn
    public boolean getNeedRestoreImmediately() {
        return this.needRestore;
    }

    @Override // X.InterfaceC701680RXn
    public boolean getIsRestoringAndClear() {
        boolean z = this.isRestoringToRecord;
        this.isRestoringToRecord = false;
        return z;
    }

    @Override // X.InterfaceC701680RXn
    public void clearCheckPoint() {
        DraftMonitorLog.LIZ("PublishSharedPref saveCheckPoint unknown for clearCheckPoint");
        C0RXV.LJI(3);
    }

    private final boolean isPoiOrderRate() {
        RecordScene second;
        POIModel pOIModel;
        Pair<? extends AwemeDraft, ? extends RecordScene> pair = this.restoreInfo;
        if (pair != null && (second = pair.getSecond()) != null && (pOIModel = second.poiModel) != null) {
            return !TextUtils.isEmpty(pOIModel.getPoiRatingId());
        }
        return false;
    }

    public final void commitAbandonCheckPoint() {
        DraftMonitorLog.LIZIZ("checkPointService [resetCheckPoint]");
        ExecutorService executorService = C756580TfJ.LIZ;
        C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0TSw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DraftMonitorLog.LIZ("execute commited abandon checkpoint");
                if (this.a.getNeedRestore()) {
                    DraftMonitorLog.LIZ("needrstore try start abandon checkpoint ");
                    this.a.checkPointLock.writeLock().lock();
                    try {
                        if (this.a.needRestore) {
                            DraftMonitorLog.LIZ("lock acquired need restore start abandon checkpoint");
                            CheckPointServiceImpl checkPointServiceImpl = this.a;
                            checkPointServiceImpl.abandonCheckPoint(checkPointServiceImpl.innerGetCheckPointRecordScene());
                            DraftMonitorLog.LIZ("checkpoint abandoned, set needrestore to false");
                            this.a.needRestore = false;
                        } else {
                            DraftMonitorLog.LIZ("lock acquired and found not needrestore, do nothing");
                        }
                        return;
                    } finally {
                        DraftMonitorLog.LIZ("abandon checkpoint finished, release lock");
                        this.a.checkPointLock.writeLock().unlock();
                    }
                }
                DraftMonitorLog.LIZ("not need restore, do nothing");
            }
        });
    }

    @Override // X.InterfaceC701680RXn
    public AwemeDraft getCheckPointDraftImmediately() {
        DraftMonitorLog.LIZ("start get checkPointDraft");
        Pair<? extends AwemeDraft, ? extends RecordScene> pair = this.restoreInfo;
        if (pair != null) {
            return pair.getFirst();
        }
        return null;
    }

    @Override // X.InterfaceC701680RXn
    public RecordScene getCheckPointRecordSceneImmediately() {
        DraftMonitorLog.LIZ("start get checkPointRecordScene");
        Pair<? extends AwemeDraft, ? extends RecordScene> pair = this.restoreInfo;
        if (pair != null) {
            return pair.getSecond();
        }
        return null;
    }

    private final void ensureRecordScenePrepared() {
        Pair<? extends AwemeDraft, ? extends RecordScene> pair = this.restoreInfo;
        Pair<? extends AwemeDraft, ? extends RecordScene> pairCopy$default = null;
        if (pair != null && pair.getSecond() != null) {
            DraftMonitorLog.LIZ("ensureRecordScenePrepared: pass check");
            return;
        }
        DraftMonitorLog.LIZ("ensureRecordScenePrepared: shoud not reach here! recordscene not prepared");
        DraftMonitorLog.LJIILLIIL(new Exception("CheckPointService RecordScene should have been inited. But now it's null"));
        if (this.restoreInfo == null) {
            this.restoreInfo = new Pair<>(null, C0RXV.LIZ());
            return;
        }
        Pair<? extends AwemeDraft, ? extends RecordScene> pair2 = this.restoreInfo;
        if (pair2 != null) {
            pairCopy$default = Pair.copy$default(pair2, null, C0RXV.LIZ(), 1, null);
        }
        this.restoreInfo = pairCopy$default;
    }

    public final RecordScene innerGetCheckPointRecordScene() {
        Pair<? extends AwemeDraft, ? extends RecordScene> pair = this.restoreInfo;
        if (pair == null) {
            return null;
        }
        if (pair.getSecond() == null) {
            RecordScene recordSceneLIZ = C0RXV.LIZ();
            Intrinsics.checkNotNullExpressionValue(recordSceneLIZ, "getRecordScene(...)");
            this.restoreInfo = Pair.copy$default(pair, null, recordSceneLIZ, 1, null);
            return recordSceneLIZ;
        }
        return pair.getSecond();
    }

    private final void initNeedRestore() {
        if (!this.hasChecked) {
            DraftMonitorLog.LIZ("has not checked, try start check needrestore");
            this.checkPointLock.writeLock().lock();
            try {
                DraftMonitorLog.LIZ("checkpointlock acquired try check need restore");
                if (!this.hasChecked) {
                    DraftMonitorLog.LIZ("checkpointlock acquired start check");
                    check();
                    DraftMonitorLog.LIZ("checkpointlock acquired check finished");
                    this.hasChecked = true;
                }
                return;
            } finally {
                DraftMonitorLog.LIZ("check need restore finished, release lock");
                this.checkPointLock.writeLock().unlock();
            }
        }
        DraftMonitorLog.LIZ("has checked, no need check again");
    }

    @Override // X.InterfaceC701680RXn
    public boolean getNeedRestore() {
        DraftMonitorLog.LIZ("start get needrestore");
        initNeedRestore();
        this.checkPointLock.readLock().lock();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needrestore: ");
            sb.append(this.needRestore);
            DraftMonitorLog.LIZ(StringBuilderCache.release(sb));
            return this.needRestore;
        } finally {
            DraftMonitorLog.LIZ("needrestore info get, release lock");
            this.checkPointLock.readLock().unlock();
        }
    }

    private final void check() {
        RecordScene recordSceneLIZ;
        AwemeDraft awemeDraftLJIL;
        int i = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).getInt("checkpoint_scene", 3);
        AwemeDraft awemeDraft = null;
        if (i != 0) {
            if (i != 1 && i != 2 && i != 4 && i != 5) {
                recordSceneLIZ = null;
            } else {
                try {
                    C427270GiQ.LIZ.getClass();
                    awemeDraftLJIL = ((C751210TSa) C427270GiQ.LIZ()).LJIL("check_point");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.che2.che3", "ch", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (awemeDraftLJIL != null) {
                    awemeDraftLJIL.LJIIIIZZ(awemeDraftLJIL.LJJIII());
                } else {
                    awemeDraftLJIL = null;
                }
                this.needRestore = checkNeedRestoreToEdit(awemeDraftLJIL);
                CreativeMonitorExperiment.LJII("tool_check_point_restore", new ALambdaS4S0111000_9(i, this.needRestore, awemeDraftLJIL, 0));
                recordSceneLIZ = null;
                awemeDraft = awemeDraftLJIL;
            }
        } else {
            recordSceneLIZ = C0RXV.LIZ();
            this.needRestore = checkNeedRestoreToRecord(recordSceneLIZ);
        }
        this.restoreInfo = new Pair<>(awemeDraft, recordSceneLIZ);
        this.restoreScene = i;
        if (!this.needRestore) {
            C0RXV.LJI(3);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check: restoreScene: ");
        sb.append(i);
        sb.append(", needRestore: ");
        sb.append(this.needRestore);
        sb.append(" recordScene: ");
        sb.append(recordSceneLIZ);
        sb.append(" checkPointDraft: ");
        sb.append(awemeDraft);
        DraftMonitorLog.LIZ(StringBuilderCache.release(sb));
    }

    private final void commitOnPushDismissTask(final Context context) {
        ExecutorService executorService = C756580TfJ.LIZ;
        C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0TSx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DraftMonitorLog.LIZ("execute commited pushdismisscallback");
                if (this.a.getNeedRestore()) {
                    DraftMonitorLog.LIZ("needrestore, try call dismisscallback ");
                    this.a.checkPointLock.writeLock().lock();
                    try {
                        if (this.a.needRestore) {
                            DraftMonitorLog.LIZ("lock acquired and needrestore, start call dismisscallback");
                            this.a.getPushDismissCallback(context).invoke();
                            DraftMonitorLog.LIZ("dismisscallback called, set needrestore to false");
                            this.a.needRestore = false;
                        } else {
                            DraftMonitorLog.LIZ("lock acquired and found not needrestore, do nothing");
                        }
                        return;
                    } finally {
                        DraftMonitorLog.LIZ("pushdismiss callback finished, release lock");
                        this.a.checkPointLock.writeLock().unlock();
                    }
                }
                DraftMonitorLog.LIZ("not needrestore, do nothing");
            }
        });
    }

    private final boolean isNeedBlockCheckpoint(CreationData creationData) {
        if (CreationReviewerExtKt.LLZLL(creationData)) {
            DraftMonitorLog.LIZ("block save checkpoint: share story");
            return true;
        }
        if (CreationReviewerExtKt.LJIILL(creationData)) {
            DraftMonitorLog.LIZ("social text not auto save draft");
            return true;
        }
        return false;
    }

    public final void tryStartRestore(final Activity activity) {
        if (activity == null) {
            return;
        }
        IExternalService.Companion.ensureReady().asyncService(activity, "AVDraftServiceImpl#restoreDialog", new IExternalService.ServiceLoadCallback() { // from class: X.0l12
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IAVInitializer iAVInitializer = (IAVInitializer) ServiceManagerExt.getOrNull(IAVInitializer.class);
                if (iAVInitializer != null) {
                    Application applicationLIZIZ = C2268221DjV.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                    iAVInitializer.ensureInitialize(applicationLIZIZ);
                }
                this.LIZ.commitStartRestore(activity, j);
            }
        });
    }

    private final RecordConfig buildRestoreConfig(Long l) {
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.shootWay("direct_shoot");
        builder.restoreType(2);
        builder.isCheckPointContinueEdit(1);
        builder.enterMethod("click_popup");
        builder.creationId(UUID.randomUUID().toString());
        if (l != null) {
            builder.decompressTime(l.longValue());
        }
        return builder.build();
    }

    public final Function0<Unit> getPushDismissCallback(Context context) {
        DraftMonitorLog.LIZ("start get pushdismisscallback");
        if (!CheckPointExitInfoHelper.LIZ.LIZ(context)) {
            DraftMonitorLog.LIZ("last time exit abnormally, save draft when dismiss");
            return new ALambdaS849S0100000_18(this, 8);
        }
        DraftMonitorLog.LIZ("last time exit requested by user, abandon checkpoint when dismiss");
        return new ALambdaS849S0100000_18(this, 9);
    }

    public final void abandonCheckPoint(RecordScene recordScene) {
        String str;
        String str2;
        String str3 = null;
        if (recordScene != null) {
            str = recordScene.creationId;
        } else {
            str = null;
        }
        C420520GUd.LIZJ(str);
        C701690RXo.LJ().getClass();
        C701690RXo.LJFF(recordScene);
        if (recordScene != null) {
            FileUtils.LJIJI(recordScene.duetVideoPath);
            FileUtils.LJIJI(recordScene.duetAudioPath);
            FileUtils.LJIJI(recordScene.mp4Path);
            FileUtils.LJIJI(recordScene.musicPath);
            ReactionParams reactionParams = recordScene.reactionParams;
            if (reactionParams != null) {
                str2 = reactionParams.videoPath;
            } else {
                str2 = null;
            }
            FileUtils.LJIJI(str2);
            ReactionParams reactionParams2 = recordScene.reactionParams;
            if (reactionParams2 != null) {
                str3 = reactionParams2.wavPath;
            }
            FileUtils.LJIJI(str3);
        }
        C0RXV.LIZLLL();
    }

    public final void disposeCheckPointIfNeedRestore(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disposeCheckPointIfNeedRestore withToast: ");
        sb.append(z);
        DraftMonitorLog.LIZ(StringBuilderCache.release(sb));
        if (getNeedRestore()) {
            DraftMonitorLog.LIZ("needrestore, try start dispose checkpoint");
            this.checkPointLock.writeLock().lock();
            try {
                if (this.needRestore) {
                    DraftMonitorLog.LIZ("lock acquired and still needrestore, start dispose");
                    if (this.isPushShowing) {
                        DraftMonitorLog.LIZ("dismissCallback is not null, use dismisscallback");
                        getPushDismissCallback(AppMonitor.INSTANCE.getCurrentActivity()).invoke();
                    } else {
                        DraftMonitorLog.LIZ("try savedraft with login check");
                        trySaveDraftWithLoginCheck(z);
                    }
                    DraftMonitorLog.LIZ("set needrestore to false");
                    this.needRestore = false;
                } else {
                    DraftMonitorLog.LIZ("lock acquired and found not needrestore, do nothing");
                }
                return;
            } finally {
                DraftMonitorLog.LIZ("dispose checkpoint finished, release lock");
                this.checkPointLock.writeLock().unlock();
            }
        }
        DraftMonitorLog.LIZ("not needrestore do nothing");
    }

    public final void trySaveDraftWithLoginCheck(boolean z) {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        new C420420GTt(zIsLogin);
        if (!zIsLogin) {
            DraftMonitorLog.LIZ("not login abandon checkpoint");
            abandonCheckPoint(innerGetCheckPointRecordScene());
        }
        if (zIsLogin) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("login saveDraft withToast: ");
            sb.append(z);
            DraftMonitorLog.LIZ(StringBuilderCache.release(sb));
            saveCheckPointToDraft(AppMonitor.INSTANCE.getCurrentActivity(), false, z);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveCheckPoint$2", f = "CheckPointServiceImpl.kt", i = {}, l = {221}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveCheckPoint$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $creationId;
        public final /* synthetic */ boolean $force;
        public final /* synthetic */ VideoPublishEditModel $model;
        public final /* synthetic */ int $scene;
        public int I$0;
        public int label;
        public final /* synthetic */ CheckPointServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, CheckPointServiceImpl checkPointServiceImpl, String str, VideoPublishEditModel videoPublishEditModel, int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$force = z;
            this.this$0 = checkPointServiceImpl;
            this.$creationId = str;
            this.$model = videoPublishEditModel;
            this.$scene = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$force, this.this$0, this.$creationId, this.$model, this.$scene, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            Object objMo959saveCreationDraft0E7RQCE;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        i = this.I$0;
                        ResultKt.throwOnFailure(obj);
                        objMo959saveCreationDraft0E7RQCE = ((Result) obj).m1875unboximpl();
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    boolean z = this.$force;
                    CheckPointServiceImpl checkPointServiceImpl = this.this$0;
                    String str = this.$creationId;
                    VideoPublishEditModel videoPublishEditModel = this.$model;
                    i = this.$scene;
                    if (!z && checkPointServiceImpl.filterAlreadyInDraftBox(str)) {
                        return Unit.INSTANCE;
                    }
                    C2268221DjV.LIZ().LJJLIIIJL();
                    DraftSaveService draftSaveService = C0GGK.LIZIZ;
                    CreationSaveRequest creationSaveRequestCreationSave = SaveRequestKt.creationSave(DraftSaveFrom.CREATION_TO_CHECKPOINT, new ALambdaS893S0100000_9(videoPublishEditModel, 117));
                    this.I$0 = i;
                    this.label = 1;
                    objMo959saveCreationDraft0E7RQCE = draftSaveService.mo959saveCreationDraft0E7RQCE(videoPublishEditModel, creationSaveRequestCreationSave, this);
                    if (objMo959saveCreationDraft0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (Result.m1873isSuccessimpl(objMo959saveCreationDraft0E7RQCE)) {
                    DraftMonitorLog.LIZ("PublishSharedPref saveCheckPoint for new checkpoint");
                    C0RXV.LJI(i);
                }
                Result.m1866constructorimpl(Result.m1865boximpl(objMo959saveCreationDraft0E7RQCE));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.che2.CheckPointServiceImpl$saveCheckPoint$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveDraft$1", f = "CheckPointServiceImpl.kt", i = {1, 2}, l = {1139, 1267, 1273}, m = "invokeSuspend", n = {"$this$onComplete$iv", "$this$onError$iv"}, s = {"L$0", "L$0"})
    /* renamed from: com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveDraft$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public static final class C2430491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ AwemeDraft $draft;
        public final /* synthetic */ DraftSaveFrom $draftSaveFrom;
        public final /* synthetic */ boolean $fromOriginTextOffline;
        public final /* synthetic */ boolean $withToast;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430491(AwemeDraft awemeDraft, DraftSaveFrom draftSaveFrom, boolean z, boolean z2, Activity activity, Continuation<? super C2430491> continuation) {
            super(2, continuation);
            this.$draft = awemeDraft;
            this.$draftSaveFrom = draftSaveFrom;
            this.$fromOriginTextOffline = z;
            this.$withToast = z2;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2430491(this.$draft, this.$draftSaveFrom, this.$fromOriginTextOffline, this.$withToast, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r13.label
                r8 = 0
                r5 = 3
                r2 = 2
                r7 = 1
                if (r0 == 0) goto L18
                if (r0 == r7) goto L3d
                if (r0 == r2) goto L68
                if (r0 != r5) goto L89
                kotlin.ResultKt.throwOnFailure(r14)
            L15:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L18:
                kotlin.ResultKt.throwOnFailure(r14)
                X.0Tsv r0 = X.C2268221DjV.LIZ()
                r0.LJJLIIIJL()
                com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r6 = X.C0GGK.LIZIZ
                com.ss.android.ugc.aweme.draft.model.AwemeDraft r3 = r13.$draft
                com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r1 = r13.$draftSaveFrom
                r0 = 77
                kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
                kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r0
                com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.visibleSave(r1, r0)
                r13.label = r7
                java.lang.Object r7 = r6.mo961updateDraft0E7RQCE(r3, r0, r13)
                if (r7 != r4) goto L46
                return r4
            L3d:
                kotlin.ResultKt.throwOnFailure(r14)
                kotlin.Result r14 = (kotlin.Result) r14
                java.lang.Object r7 = r14.m1875unboximpl()
            L46:
                kotlinx.coroutines.android.HandlerDispatcher r1 = X.C0MDO.LIZ
                com.ss.android.ugc.aweme.draft.model.AwemeDraft r9 = r13.$draft
                boolean r10 = r13.$fromOriginTextOffline
                boolean r11 = r13.$withToast
                android.app.Activity r12 = r13.$activity
                boolean r0 = kotlin.Result.m1872isFailureimpl(r7)
                if (r0 != 0) goto L6d
                if (r7 == 0) goto L6d
                com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveDraft$1$invokeSuspend$$inlined$onComplete$1 r6 = new com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveDraft$1$invokeSuspend$$inlined$onComplete$1
                r6.<init>(r7, r8, r9, r10, r11, r12)
                r13.L$0 = r7
                r13.label = r2
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r6, r13)
                if (r0 != r4) goto L6d
                return r4
            L68:
                java.lang.Object r7 = r13.L$0
                kotlin.ResultKt.throwOnFailure(r14)
            L6d:
                kotlinx.coroutines.android.HandlerDispatcher r6 = X.C0MDO.LIZ
                boolean r3 = r13.$withToast
                android.app.Activity r2 = r13.$activity
                java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r7)
                if (r1 == 0) goto L15
                com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveDraft$1$invokeSuspend$$inlined$onError$1 r0 = new com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveDraft$1$invokeSuspend$$inlined$onError$1
                r0.<init>(r1, r8, r3, r2)
                r13.L$0 = r7
                r13.label = r5
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r6, r0, r13)
                if (r0 != r4) goto L15
                return r4
            L89:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl.C2430491.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveInfiniCheckPoint$2", f = "CheckPointServiceImpl.kt", i = {}, l = {297}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveInfiniCheckPoint$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public static final class C2430512 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CreationData $creationData;
        public final /* synthetic */ String $creationId;
        public final /* synthetic */ Function0<Unit> $onSaveDone;
        public final /* synthetic */ int $scene;
        public int I$0;
        public Object L$0;
        public Object L$1;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430512(String str, CreationData creationData, int i, Function0<Unit> function0, Continuation<? super C2430512> continuation) {
            super(2, continuation);
            this.$creationId = str;
            this.$creationData = creationData;
            this.$scene = i;
            this.$onSaveDone = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckPointServiceImpl.this.new C2430512(this.$creationId, this.$creationData, this.$scene, this.$onSaveDone, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CreationData creationData;
            int i;
            Function0<Unit> function0;
            Object objMo959saveCreationDraft0E7RQCE;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        i = this.I$0;
                        function0 = (Function0) this.L$1;
                        creationData = (CreationData) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objMo959saveCreationDraft0E7RQCE = ((Result) obj).m1875unboximpl();
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    CheckPointServiceImpl checkPointServiceImpl = CheckPointServiceImpl.this;
                    String str = this.$creationId;
                    creationData = this.$creationData;
                    i = this.$scene;
                    function0 = this.$onSaveDone;
                    if (checkPointServiceImpl.filterAlreadyInDraftBox(str)) {
                        return Unit.INSTANCE;
                    }
                    C2268221DjV.LIZ().LJJLIIIJL();
                    DraftSaveService draftSaveService = C0GGK.LIZIZ;
                    CreationSaveRequest creationSaveRequestCreationSave = SaveRequestKt.creationSave(DraftSaveFrom.CREATION_TO_CHECKPOINT, new ALambdaS893S0100000_9(creationData, 118));
                    this.L$0 = creationData;
                    this.L$1 = function0;
                    this.I$0 = i;
                    this.label = 1;
                    objMo959saveCreationDraft0E7RQCE = draftSaveService.mo959saveCreationDraft0E7RQCE(creationData, creationSaveRequestCreationSave, this);
                    if (objMo959saveCreationDraft0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (Result.m1873isSuccessimpl(objMo959saveCreationDraft0E7RQCE)) {
                    Intrinsics.checkNotNullParameter(creationData, "creationData");
                    CreativeMonitorExperiment.LJII("tool_check_point_save", new ALambdaS114S0101000_9(creationData, i, 4));
                    DraftMonitorLog.LIZ("PublishSharedPref saveCheckPoint for new checkpoint");
                    C0RXV.LJI(i);
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                Result.m1866constructorimpl(Result.m1865boximpl(objMo959saveCreationDraft0E7RQCE));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.che2.CheckPointServiceImpl$saveInfiniCheckPoint$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    private final boolean checkNeedRestoreToRecord(RecordScene recordScene) {
        DraftMonitorLog.LIZ("check need restore to record");
        C701690RXo c701690RXoLJ = C701690RXo.LJ();
        if (recordScene != null && !recordScene.LJIIZILJ()) {
            if (StringUtils.isEmpty(recordScene.duetVideoPath) && StringUtils.isEmpty(recordScene.duetAudioPath)) {
                if (recordScene.recordMode == 1) {
                    FileUtils.LJIJI(recordScene.mp4Path);
                    FileUtils.LJIJI(recordScene.musicPath);
                    c701690RXoLJ.getClass();
                    C701690RXo.LJFF(recordScene);
                    C0RXV.LIZLLL();
                    return false;
                }
                ReactionParams reactionParams = recordScene.reactionParams;
                if (reactionParams != null && !StringUtils.isEmpty(reactionParams.videoPath)) {
                    FileUtils.LJIJI(recordScene.reactionParams.videoPath);
                    FileUtils.LJIJI(recordScene.reactionParams.wavPath);
                    c701690RXoLJ.getClass();
                    C701690RXo.LJFF(recordScene);
                    C0RXV.LIZLLL();
                    return false;
                }
                int i = recordScene.shootMode;
                if (i != 13 && i != 22) {
                    if (i != 15 && !recordScene.isSimpleShootMode) {
                        if (recordScene.multiSegmentPropClipsCount > 0) {
                            c701690RXoLJ.getClass();
                            C701690RXo.LJFF(recordScene);
                            C0RXV.LIZLLL();
                            return false;
                        }
                        if (TextUtils.isEmpty(recordScene.mp4Path)) {
                            return true;
                        }
                    } else {
                        c701690RXoLJ.getClass();
                        C701690RXo.LJFF(recordScene);
                        C0RXV.LIZLLL();
                        return false;
                    }
                } else {
                    c701690RXoLJ.getClass();
                    C701690RXo.LJFF(recordScene);
                    C0RXV.LIZLLL();
                }
            } else {
                FileUtils.LJIJI(recordScene.duetVideoPath);
                FileUtils.LJIJI(recordScene.duetAudioPath);
                c701690RXoLJ.getClass();
                C701690RXo.LJFF(recordScene);
                C0RXV.LIZLLL();
                return false;
            }
        }
        return false;
    }

    private final boolean skipAutoSaveAsConfiguredFlow(CreationData creationData) {
        Creation creation;
        FlowConfig flowConfig;
        FlowEditor flowEditor;
        FlowControl nextFlowControl;
        if (creationData == null || (creation = creationData.getCreation()) == null || (flowConfig = creation.getFlowConfig()) == null || (flowEditor = flowConfig.getFlowEditor()) == null || (nextFlowControl = flowEditor.getNextFlowControl()) == null || !Intrinsics.areEqual(nextFlowControl.getEnable(), Boolean.TRUE)) {
            return false;
        }
        Creation creation2 = creationData.getCreation();
        if (creation2 != null && creation2.getAlbumComposerDraftModel() != null) {
            return false;
        }
        Creation creation3 = creationData.getCreation();
        if (creation3 != null && creation3.getBizDataComposerDraftModel() != null) {
            return false;
        }
        Creation creation4 = creationData.getCreation();
        if (creation4 != null && creation4.getCameraComposerDraftModel() != null) {
            return false;
        }
        Creation creation5 = creationData.getCreation();
        if (creation5 != null && creation5.getDataConfigComposerDraftModel() != null) {
            return false;
        }
        Creation creation6 = creationData.getCreation();
        if (creation6 != null && creation6.getInfiniEditorComposerDraftModel() != null) {
            return false;
        }
        Creation creation7 = creationData.getCreation();
        if (creation7 != null && creation7.getPublishComposerDraftModel() != null) {
            return false;
        }
        Creation creation8 = creationData.getCreation();
        if (creation8 != null && creation8.getFeatureConfigDraftModel() != null) {
            return false;
        }
        Creation creation9 = creationData.getCreation();
        if (creation9 != null && creation9.getFlowConfigDraftModel() != null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean checkNeedRestoreToEdit(com.ss.android.ugc.aweme.draft.model.AwemeDraft r8) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl.checkNeedRestoreToEdit(com.ss.android.ugc.aweme.draft.model.AwemeDraft):boolean");
    }

    private final void updateShortVideoContextByRecordScene(ShortVideoContext shortVideoContext, RecordScene recordScene) {
        if (recordScene != null && !recordScene.LJIIZILJ()) {
            shortVideoContext.x2 = recordScene.shootMode;
        }
    }

    public final void commitStartRestore(final Activity activity, final long j) {
        ExecutorService executorService = C756580TfJ.LIZ;
        C756580TfJ.LIZ.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl.commitStartRestore.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DraftMonitorLog.LIZ("externalservice load, try start restore");
                if (CheckPointServiceImpl.this.getNeedRestore()) {
                    DraftMonitorLog.LIZ("need restore, try restore");
                    CheckPointServiceImpl.this.checkPointLock.writeLock().lock();
                    try {
                        if (CheckPointServiceImpl.this.needRestore) {
                            DraftMonitorLog.LIZ("lock acquired, and need restore, start restore");
                            final CountDownLatch countDownLatch = new CountDownLatch(1);
                            final CheckPointServiceImpl checkPointServiceImpl = CheckPointServiceImpl.this;
                            final Activity activity2 = activity;
                            final long j2 = j;
                            C620802Nn.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl.commitStartRestore.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    checkPointServiceImpl.startRestore(activity2, j2);
                                    countDownLatch.countDown();
                                    return Unit.INSTANCE;
                                }
                            });
                            countDownLatch.await();
                            DraftMonitorLog.LIZ("start restore done, set needrestore to false");
                            CheckPointServiceImpl.this.needRestore = false;
                        } else {
                            DraftMonitorLog.LIZ("lock acquired and found not needrestore, do nothing");
                        }
                        return;
                    } finally {
                        DraftMonitorLog.LIZ("restore finished, release lock");
                        CheckPointServiceImpl.this.checkPointLock.writeLock().unlock();
                    }
                }
                DraftMonitorLog.LIZ("not need restore now, stop restore");
            }
        });
    }

    private final void restoreToRecord(Activity activity, long j) {
        ensureRecordScenePrepared();
        activity.getIntent().putExtra("recordscene_from_checkpoint", true);
        new RecordServiceImpl().startRecord(activity, buildRestoreConfig(Long.valueOf(j)));
    }

    public final void startRestore(Activity activity, long j) {
        AwemeDraft first;
        Pair<? extends AwemeDraft, ? extends RecordScene> pair;
        AwemeDraft first2;
        int i = this.restoreScene;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if ((i == 4 || i == 5) && (pair = this.restoreInfo) != null && (first2 = pair.getFirst()) != null) {
                    ContextModel contextModelLJJIFFI = first2.LJJIFFI();
                    if (contextModelLJJIFFI != null) {
                        contextModelLJJIFFI.setContinueEditScene(1);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start restore. checkPointScene ");
                    sb.append(i);
                    sb.append(", draft: ");
                    sb.append(first2);
                    DraftMonitorLog.LIZ(StringBuilderCache.release(sb));
                    C2268221DjV.LIZ().LJJLL();
                    C0TQ4.LIZ.LIZIZ(activity, first2, new DraftLoadFrom(2, true), null, "click_popup");
                    return;
                }
                return;
            }
            Pair<? extends AwemeDraft, ? extends RecordScene> pair2 = this.restoreInfo;
            if (pair2 != null && (first = pair2.getFirst()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start restore checkPointScene ");
                sb2.append(i);
                sb2.append(", draft: ");
                sb2.append(first);
                DraftMonitorLog.LIZ(StringBuilderCache.release(sb2));
                C701690RXo.LJ().LJI(first.LJJZ(), false);
                C0TS2 c0ts2LIZ = C751200TRz.LIZ(activity, first, false);
                if (c0ts2LIZ == null) {
                    return;
                }
                c0ts2LIZ.LIZIZ = false;
                VideoPublishEditModel videoPublishEditModelLIZJ = C750130TNw.LIZJ(first, null);
                videoPublishEditModelLIZJ.getEditContextModel().setContinueEditScene(1);
                videoPublishEditModelLIZJ.setDraftSaveFrom(-2);
                C751200TRz.LJII(c0ts2LIZ, activity, first, videoPublishEditModelLIZJ, new DraftLoadFrom(2, true), null, "click_popup", System.currentTimeMillis());
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkPointService [startRestore]: checkPointScene = ");
        sb3.append(i);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
        this.isRestoringToRecord = true;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("start restore checkPointScene ");
        sb4.append(i);
        DraftMonitorLog.LIZ(StringBuilderCache.release(sb4));
        restoreToRecord(activity, j);
    }

    public final void commitSaveCheckPointToDraft(final Activity activity, final boolean z, final boolean z2) {
        ExecutorService executorService = C756580TfJ.LIZ;
        C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0TSy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DraftMonitorLog.LIZ("execute commited save checkpoint to draft task");
                if (this.a.getNeedRestore()) {
                    DraftMonitorLog.LIZ("needrestore, try to save checkpoint to draft");
                    this.a.checkPointLock.writeLock().lock();
                    try {
                        if (this.a.needRestore) {
                            DraftMonitorLog.LIZ("lock acquired, and needrestore, save draft");
                            this.a.saveCheckPointToDraft(activity, z, z2);
                            DraftMonitorLog.LIZ("save draft done, set needrestore to false");
                            this.a.needRestore = false;
                        } else {
                            DraftMonitorLog.LIZ("lock acquired, and found not needrestore, do nothing");
                        }
                        return;
                    } finally {
                        DraftMonitorLog.LIZ("save checkpoint to draft finished, release lock");
                        this.a.checkPointLock.writeLock().unlock();
                    }
                }
                DraftMonitorLog.LIZ("not need restore, do nothing");
            }
        });
    }

    private final void saveDraftWithRecordScene(Activity activity, boolean z, boolean z2) {
        RecordScene second;
        ensureRecordScenePrepared();
        Intent recordBasicIntent = new RecordServiceImpl().getRecordBasicIntent(buildRestoreConfig(null));
        recordBasicIntent.putExtra("recordscene_from_checkpoint", true);
        ShortVideoContext shortVideoContextLIZIZ = C0RXU.LIZIZ(recordBasicIntent);
        Intrinsics.checkNotNullExpressionValue(shortVideoContextLIZIZ, "createFromIntent(...)");
        Pair<? extends AwemeDraft, ? extends RecordScene> pair = this.restoreInfo;
        if (pair != null) {
            second = pair.getSecond();
        } else {
            second = null;
        }
        updateShortVideoContextByRecordScene(shortVideoContextLIZIZ, second);
        C0R5C c0r5c = new C0R5C();
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataLJFF = C695070R8c.LJFF(shortVideoContextLIZIZ, C695070R8c.LJ(shortVideoContextLIZIZ), "", null);
        AVMusicWaveBean aVMusicWaveBean = (AVMusicWaveBean) ((Optional) Observable.create(new AOSubscribeS767S0100000_16(shortVideoContextLIZIZ, 1)).blockingFirst()).orNull();
        try {
            String videoPath = multiEditVideoStatusRecordDataLJFF.curMultiEditVideoRecordData.segmentDataList.get(0).videoPath;
            Intrinsics.checkNotNullExpressionValue(videoPath, "videoPath");
            String str = multiEditVideoStatusRecordDataLJFF.curMultiEditVideoRecordData.segmentDataList.get(0).audioPath;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Intent intent = activity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            C0RXF c0rxf = new C0RXF(activity, c0r5c, jCurrentTimeMillis, shortVideoContextLIZIZ, intent, 0, aVMusicWaveBean, multiEditVideoStatusRecordDataLJFF, videoPath, str);
            new RecordStage();
            VideoPublishEditModel videoPublishEditModelLJII = C750130TNw.LJII(RecordStage.LIZIZ(c0rxf, null, null));
            saveDraft(activity, C750130TNw.LIZLLL(videoPublishEditModelLJII), videoPublishEditModelLJII, false, z, z2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.che2.che3", "sadrwrecsce", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("return due to ");
            sb.append(e.getMessage());
            DraftMonitorLog.LIZ(StringBuilderCache.release(sb));
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(e, "");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void saveCheckPointToDraft(android.app.Activity r11, boolean r12, boolean r13) {
        /*
            r10 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "activity: "
            r1.append(r0)
            r4 = r11
            r1.append(r4)
            java.lang.String r0 = " triggerByUser: "
            r1.append(r0)
            r8 = r12
            r1.append(r8)
            java.lang.String r0 = " withToast: "
            r1.append(r0)
            r9 = r13
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZ(r0)
            if (r4 != 0) goto L29
            return
        L29:
            r3 = r10
            int r2 = r3.restoreScene
            if (r2 == 0) goto L85
            r0 = 1
            r5 = 0
            if (r2 == r0) goto L5a
            r0 = 2
            if (r2 == r0) goto L5a
            r0 = 3
            if (r2 == r0) goto L85
            r0 = 4
            if (r2 == r0) goto L47
            r0 = 5
            if (r2 == r0) goto L47
        L3e:
            java.lang.String r0 = "PublishSharedPref reset"
            com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZ(r0)
            X.C0RXV.LIZLLL()
            return
        L47:
            java.lang.String r0 = "saveDraftWithInfiniDraft"
            com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZ(r0)
            kotlin.Pair<? extends com.ss.android.ugc.aweme.draft.model.AwemeDraft, ? extends com.ss.android.ugc.aweme.shortvideo.model.RecordScene> r0 = r3.restoreInfo
            if (r0 == 0) goto L56
            java.lang.Object r5 = r0.getFirst()
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r5 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r5
        L56:
            r3.saveInfiniDraft(r4, r5, r8, r9)
            goto L3e
        L5a:
            kotlin.Pair<? extends com.ss.android.ugc.aweme.draft.model.AwemeDraft, ? extends com.ss.android.ugc.aweme.shortvideo.model.RecordScene> r0 = r3.restoreInfo
            if (r0 == 0) goto L64
            java.lang.Object r5 = r0.getFirst()
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r5 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r5
        L64:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "saveDraftWithCheckPointDraft: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " scene: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZ(r0)
            r6 = 0
            r7 = 0
            r3.saveDraft(r4, r5, r6, r7, r8, r9)
            goto L3e
        L85:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "saveDraftWithRecordScene scene: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.draft.DraftMonitorLog.LIZ(r0)
            r3.saveDraftWithRecordScene(r4, r8, r9)
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl.saveCheckPointToDraft(android.app.Activity, boolean, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r0v42, types: [T, android.app.Dialog] */
    @Override // X.InterfaceC701680RXn
    public Dialog showRestoreWorkPopView(Activity activity, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        AwemeDraft first;
        AwemeDraft first2;
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C2317371Fga.LJIJI.isTeenModeOn()) {
            return null;
        }
        Pair<? extends AwemeDraft, ? extends RecordScene> pair = this.restoreInfo;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        CreativeMonitorExperiment.LJII("continue_popup_show", new ALambdaS143S1100000_18("homepage_hot", first, 3));
        final AbstractC751550TTi result = C1255250if2.LIZ(activity);
        Pair<? extends AwemeDraft, ? extends RecordScene> pair2 = this.restoreInfo;
        if (pair2 != null) {
            first2 = pair2.getFirst();
        } else {
            first2 = null;
        }
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof C756240Tel) {
            CreativeMonitorExperiment.LJII("app_exit_info_on_draft_recover", new ALambdaS491S0200000_18(first2, result, 5));
        } else if (result instanceof C751560TTj) {
            CreativeMonitorExperiment.LJII("app_exit_info_on_draft_recover", new ALambdaS491S0200000_18(first2, result, 6));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.activityRef = new WeakReference<>(activity);
        DraftMonitorLog.LIZIZ("checkPointService [showRestoreWorkDialog] show check point dialog.");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d0bac, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(-1, -2));
        WeakReference weakReference = new WeakReference(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cover));
        ReentrantReadWriteLock checkPointLock = this.checkPointLock;
        final ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(weakReference, (WeakReference<SmartImageView>) 1021);
        Intrinsics.checkNotNullParameter(checkPointLock, "checkPointLock");
        Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.checkpoint.LoadCoverDetailHelper$load$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C427880GjP> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                DraftMonitorLog.LIZ("start try load cover");
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                DraftMonitorLog.LIZ("read lock acquired");
                try {
                    if (C2317371Fga.LJJIII.LJJJJJ().getNeedRestoreImmediately()) {
                        DraftMonitorLog.LIZ("need restore, start load cover");
                        CountDownLatch countDownLatch = new CountDownLatch(1);
                        if (KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).getInt("checkpoint_scene", 3) == 0) {
                            C1760400vnn.LIZ(new ALambdaS482S0200000_9(objectRef2, (Ref.ObjectRef<Bitmap>) countDownLatch, (CountDownLatch) 14));
                        } else {
                            ALambdaS482S0200000_9 aLambdaS482S0200000_9 = new ALambdaS482S0200000_9(objectRef2, (Ref.ObjectRef<Bitmap>) countDownLatch, (CountDownLatch) 15);
                            AwemeDraft checkPointDraftImmediately = C2317371Fga.LJJIII.LJJJJJ().getCheckPointDraftImmediately();
                            if (checkPointDraftImmediately == null) {
                                aLambdaS482S0200000_9.invoke(null);
                            } else {
                                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new LoadCoverDetailHelper$loadCoverDetailFromDraft$1(aLambdaS482S0200000_9, checkPointDraftImmediately, null), 2, null);
                            }
                        }
                        countDownLatch.await();
                    } else {
                        DraftMonitorLog.LIZ("not need restore, cover set null");
                    }
                    DraftMonitorLog.LIZ("coverResult get, release lock");
                    T t2 = objectRef2.element;
                    if (t2 == null) {
                        emitter.tryOnError(new NullPointerException());
                    } else {
                        Intrinsics.checkNotNull(t2);
                        emitter.onSuccess(t2);
                    }
                } catch (Throwable th) {
                    DraftMonitorLog.LIZ("coverResult get, release lock");
                    T t3 = objectRef2.element;
                    if (t3 == null) {
                        emitter.tryOnError(new NullPointerException());
                        throw th;
                    }
                    Intrinsics.checkNotNull(t3);
                    emitter.onSuccess(t3);
                    throw th;
                }
            }
        }).subscribeOn(Schedulers.io()).map(new AFunctionS451S0100000_18(AFLambdaS362S0000000_9.get$arr$(79), 0)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS888S0100000_4((Function1) aLambdaS887S0100000_3, 152), 3), new AConsumerS105S0100000_18((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.checkpoint.LoadCoverDetailHelper$load$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                aLambdaS887S0100000_3.invoke(null);
                return Unit.INSTANCE;
            }
        }, 3));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
        if (isPoiOrderRate()) {
            i = R.string.__res_0x7f1121de;
        } else {
            i = R.string.__res_0x7f1121df;
        }
        textView.setText(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b5b), new ACListenerS7S0300000_6(result, this, objectRef, 22));
        C1DRD c1drd = new C1DRD();
        c1drd.LIZJ(new InterfaceC2260331DSi() { // from class: X.05EG
            @Override // X.InterfaceC2260331DSi
            public final void LIZ(Dialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // X.InterfaceC2260331DSi
            public final void LIZIZ(Context context, FrameLayout parentView) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                parentView.setPadding(0, 0, 0, 0);
                ViewGroup.LayoutParams layoutParams2 = parentView.getLayoutParams();
                if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.setMargins(0, 0, 0, 0);
                }
                parentView.addView(viewInflate, layoutParams);
            }
        });
        c1drd.LIZIZ(C739390Ssg.LIZJ(R.string.__res_0x7f1121e2), new ACListenerS251S0200000_18(result, this, 0));
        c1drd.LIZ(C739390Ssg.LIZJ(R.string.__res_0x7f1121e4), new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$showRestoreWorkPopView$1$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) throws JSONException {
                Activity activity2;
                boolean zIsLogin;
                T t2;
                InterfaceC497690JWy accountService;
                WeakReference<Activity> weakReference2 = this.a.activityRef;
                if (weakReference2 != null && (activity2 = weakReference2.get()) != null) {
                    C0BSQ.LIZ("save_draft", result);
                    C19818512Zg.onEvent(activity2.getApplicationContext(), "protect", "record_off");
                    CheckPointServiceImpl checkPointServiceImpl = this.a;
                    InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                    if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                        zIsLogin = accountService.isLogin();
                    } else {
                        zIsLogin = false;
                    }
                    C420420GTt c420420GTt = new C420420GTt(zIsLogin);
                    T t3 = 0;
                    if (!zIsLogin) {
                        CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(activity2, "homepage_hot", "click_save_draft", 8)), new ALambdaS543S0200000_18(checkPointServiceImpl, activity2, 0));
                        t2 = Unit.INSTANCE;
                    } else {
                        t2 = 0;
                    }
                    c420420GTt.LIZJ = t2;
                    if (zIsLogin) {
                        checkPointServiceImpl.commitSaveCheckPointToDraft(activity2, true, true);
                        t3 = Unit.INSTANCE;
                    }
                    c420420GTt.LIZIZ = t3;
                }
            }
        });
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LJIILL = z;
        c2260271DSc.LJIILLIIL = z;
        if (z) {
            c2260271DSc.LJIJJLI = onCancelListener;
        }
        InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(activity, 1510, c1drd);
        interfaceC428000GjbLIZ.show();
        ?? LIZIZ = interfaceC428000GjbLIZ.LIZIZ();
        objectRef.element = LIZIZ;
        return LIZIZ;
    }

    @Override // X.InterfaceC701680RXn
    public void saveInfiniCheckPoint(final CreationData creationData, final String str, final int i, final Function0<Unit> function0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveCheckPoint in scene = ");
        sb.append(i);
        sb.append(", creationId: ");
        sb.append(str);
        DraftMonitorLog.LIZ(StringBuilderCache.release(sb));
        if (creationData == null || str == null || StringsKt__StringsKt.isBlank(str) || skipAutoSaveAsConfiguredFlow(creationData) || isNeedBlockCheckpoint(creationData)) {
            return;
        }
        ExecutorService executorService = C756580TfJ.LIZ;
        executorService.execute(new Runnable() { // from class: X.0TT1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.disposeCheckPointIfNeedRestore(false);
            }
        });
        if (!C416000GCt.LIZ()) {
            executorService.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl.saveInfiniCheckPoint.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(CheckPointServiceImpl.this, str, creationData, i, function0, null), 3, null);
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveInfiniCheckPoint$3$1", f = "CheckPointServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl$saveInfiniCheckPoint$3$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ CreationData $creationData;
                    public final /* synthetic */ String $creationId;
                    public final /* synthetic */ Function0<Unit> $onSaveDone;
                    public final /* synthetic */ int $scene;
                    public /* synthetic */ Object L$0;
                    public int label;
                    public final /* synthetic */ CheckPointServiceImpl this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(CheckPointServiceImpl checkPointServiceImpl, String str, CreationData creationData, int i, Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = checkPointServiceImpl;
                        this.$creationId = str;
                        this.$creationData = creationData;
                        this.$scene = i;
                        this.$onSaveDone = function0;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$creationId, this.$creationData, this.$scene, this.$onSaveDone, continuation);
                        anonymousClass1.L$0 = obj;
                        return anonymousClass1;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            CheckPointServiceImpl checkPointServiceImpl = this.this$0;
                            String str = this.$creationId;
                            CreationData creationData = this.$creationData;
                            int i = this.$scene;
                            Function0<Unit> function0 = this.$onSaveDone;
                            try {
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.che2.CheckPointServiceImpl$saveInfiniCheckPoint$3$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            if (checkPointServiceImpl.filterAlreadyInDraftBox(str)) {
                                return Unit.INSTANCE;
                            }
                            Unit unit = null;
                            AwemeDraft awemeDraftLIZLLL = CreationDataDraftExtKt.LIZLLL(null, creationData, "check_point");
                            awemeDraftLIZLLL.LLLLLLZ(50);
                            awemeDraftLIZLLL.LJIIIIZZ("check_point");
                            awemeDraftLIZLLL.LLLLLL(creationData.getEditorData().getPackData().get(0).getNleString());
                            C2268221DjV.LIZ().LJJIIZ();
                            DraftServiceOld.LIZ.LJJ(DraftSaveFrom.CREATION_TO_CHECKPOINT, awemeDraftLIZLLL, false, null);
                            CreativeMonitorExperiment.LJII("tool_check_point_save", new ALambdaS114S0101000_9(creationData, i, 4));
                            DraftMonitorLog.LIZ("PublishSharedPref saveCheckPoint for new checkpoint");
                            C0RXV.LJI(i);
                            if (function0 != null) {
                                function0.invoke();
                                unit = Unit.INSTANCE;
                            }
                            Result.m1866constructorimpl(unit);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            });
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C756580TfJ.LIZIZ, null, new C2430512(str, creationData, i, function0, null), 2, null);
        }
    }

    private final void saveInfiniDraft(Activity activity, AwemeDraft awemeDraft, boolean z, boolean z2) {
        DraftSaveFrom draftSaveFrom;
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start saveInfiniDraft draft: ");
        sb.append(awemeDraft);
        DraftMonitorLog.LIZ(StringBuilderCache.release(sb));
        if (awemeDraft != null) {
            if (z) {
                draftSaveFrom = DraftSaveFrom.CHECK_POINT_TO_DRAFT;
            } else {
                draftSaveFrom = DraftSaveFrom.CHECKPOINT_TO_DRAFT_AUTO;
            }
            Intrinsics.checkNotNullParameter(draftSaveFrom, "draftSaveFrom");
            CreativeMonitorExperiment.LJII("save_draft", new ALambdaS482S0200000_9(draftSaveFrom, awemeDraft, 13));
            awemeDraft.LLLLLLZ(0);
            awemeDraft.LJIIIIZZ(awemeDraft.LJJIII());
            ContextModel contextModelLJJIFFI = awemeDraft.LJJIFFI();
            if (contextModelLJJIFFI != null) {
                if (z) {
                    i = 3;
                } else {
                    i = 4;
                }
                contextModelLJJIFFI.setContinueEditScene(i);
            }
            if (Intrinsics.areEqual(awemeDraft.LJ(), "0")) {
                awemeDraft.LJIIJJI(C2317371Fga.LJIJI.getCurrentUserID());
            }
            CreationData creationDataLIZJ = CreationDataDraftExtKt.LIZJ(awemeDraft, draftSaveFrom.name(), null, null);
            if (creationDataLIZJ == null) {
                if (z2 && !C2317371Fga.LJIJI.isTeenModeOn()) {
                    CreativeStyleToastFactory.LIZJ(activity, activity.getString(R.string.__res_0x7f112674));
                }
                DraftSaveFrom draftSaveFrom2 = DraftSaveFrom.CHECK_POINT_TO_DRAFT;
                InfiniDraftMobService.LIZJ(1, awemeDraft, null, draftSaveFrom2, System.currentTimeMillis(), "creation data is null");
                DraftMobService.LJIIJJI(draftSaveFrom2, null, "creationData is null", true, 2);
                return;
            }
            AdvanceEditorModel advanceEditorModel = awemeDraft.LJJIJ().getAdvanceEditorModel();
            if (advanceEditorModel != null) {
                advanceEditorModel.setCheckPointIsFromAdvancedEdit(Boolean.FALSE);
            }
            creationDataLIZJ.getAdvanceEditorModel().setCheckPointIsFromAdvancedEdit(Boolean.FALSE);
            MultiEditVideoStatusRecordData multiEditVideoRecordData = creationDataLIZJ.getShootModel().getMultiEditVideoRecordData();
            if (multiEditVideoRecordData != null) {
                multiEditVideoRecordData.setMultiEditRetake(false);
            }
            if (!C416000GCt.LIZ()) {
                C2268221DjV.LIZ().LJIJI().LIZ(null, new C426320Ggt<>(draftSaveFrom, awemeDraft, creationDataLIZJ, DraftVisibility.VISIBLE), true, null, new ALambdaS75S0110000_4(z2, activity, 1), new ALambdaS162S0110000_4(z2, activity, 0));
            } else {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C756580TfJ.LIZIZ, null, new CheckPointServiceImpl$saveInfiniDraft$1$1(awemeDraft, draftSaveFrom, z2, activity, null), 2, null);
            }
        }
    }

    @Override // X.InterfaceC701680RXn
    public void saveCheckPoint(final VideoPublishEditModel videoPublishEditModel, final String str, final int i, final boolean z) {
        boolean z2;
        FlowConfig flowConfig;
        FlowEditor flowEditor;
        FlowControl nextFlowControl;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkPointService saveCheckPoint in scene = ");
        sb.append(i);
        sb.append(", creationId: ");
        sb.append(str);
        sb.append(", model = null: ");
        if (videoPublishEditModel == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        DraftMonitorLog.LIZ(StringBuilderCache.release(sb));
        if (videoPublishEditModel == null) {
            return;
        }
        Creation creation = videoPublishEditModel.getCreation();
        if (creation != null && (flowConfig = creation.getFlowConfig()) != null && (flowEditor = flowConfig.getFlowEditor()) != null && (nextFlowControl = flowEditor.getNextFlowControl()) != null && Intrinsics.areEqual(nextFlowControl.getEnable(), Boolean.TRUE)) {
            return;
        }
        ExecutorService executorService = C756580TfJ.LIZ;
        executorService.execute(new Runnable() { // from class: X.0TT0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.disposeCheckPointIfNeedRestore(false);
            }
        });
        if (!C416000GCt.LIZ()) {
            executorService.execute(new Runnable() { // from class: X.0GE4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (!z && this.filterAlreadyInDraftBox(str)) {
                            return;
                        }
                        DraftMonitorLog.LIZ("model is not null save new checkpoint in draft db");
                        AwemeDraft awemeDraftLJ = C750130TNw.LJ(videoPublishEditModel, "saveCheckPointForRestore");
                        awemeDraftLJ.LLLLLLZ(50);
                        awemeDraftLJ.LJIIIIZZ("check_point");
                        if (awemeDraftLJ.LJJZ() == null && !videoPublishEditModel.isNormalMvThemeVideoType()) {
                            awemeDraftLJ.LLLLL(null);
                        }
                        C2268221DjV.LIZ().LJJIIZ();
                        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
                        DraftSaveFrom draftSaveFrom = DraftSaveFrom.CREATION_TO_CHECKPOINT;
                        Intrinsics.checkNotNull(awemeDraftLJ);
                        draftServiceOld.LJJ(draftSaveFrom, awemeDraftLJ, false, null);
                        VideoPublishEditModel model = videoPublishEditModel;
                        int i2 = i;
                        Intrinsics.checkNotNullParameter(model, "model");
                        CreativeMonitorExperiment.LJII("tool_check_point_save", new ALambdaS114S0101000_9(model, i2, 3));
                        DraftMonitorLog.LIZ("PublishSharedPref saveCheckPoint for new checkpoint");
                        C0RXV.LJI(i);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.che2.CheckPointServiceImpl$saveCheckPoint$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            });
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C756580TfJ.LIZIZ, null, new AnonymousClass2(z, this, str, videoPublishEditModel, i, null), 2, null);
        }
    }

    private final void saveDraft(final Activity activity, final AwemeDraft awemeDraft, final VideoPublishEditModel videoPublishEditModel, final boolean z, final boolean z2, final boolean z3) {
        final DraftSaveFrom draftSaveFrom;
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start saveDraft draft: ");
        sb.append(awemeDraft);
        DraftMonitorLog.LIZ(StringBuilderCache.release(sb));
        if (awemeDraft == null) {
            return;
        }
        if (z2) {
            draftSaveFrom = DraftSaveFrom.CHECK_POINT_TO_DRAFT;
        } else {
            draftSaveFrom = DraftSaveFrom.CHECKPOINT_TO_DRAFT_AUTO;
        }
        Intrinsics.checkNotNullParameter(draftSaveFrom, "draftSaveFrom");
        CreativeMonitorExperiment.LJII("save_draft", new ALambdaS482S0200000_9(draftSaveFrom, awemeDraft, 13));
        awemeDraft.LLLLLLZ(0);
        ContextModel contextModelLJJIFFI = awemeDraft.LJJIFFI();
        if (contextModelLJJIFFI != null) {
            if (z2) {
                i = 3;
            } else {
                i = 4;
            }
            contextModelLJJIFFI.setContinueEditScene(i);
        }
        awemeDraft.LJIIJ(System.currentTimeMillis());
        if (awemeDraft.LJJZ() == null) {
            awemeDraft.LLLLL(null);
        }
        if (Intrinsics.areEqual(awemeDraft.LJ(), "0")) {
            awemeDraft.LJIIJJI(C2317371Fga.LJIJI.getCurrentUserID());
        }
        if (C416000GCt.LIZ()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C756580TfJ.LIZIZ, null, new C2430491(awemeDraft, draftSaveFrom, z, z3, activity, null), 2, null);
        } else {
            C620802Nn.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.checkpoint.CheckPointServiceImpl.saveDraft.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    DraftSaveFrom draftSaveFrom2 = draftSaveFrom;
                    AwemeDraft awemeDraft2 = awemeDraft;
                    VideoPublishEditModel videoPublishEditModelLIZJ = videoPublishEditModel;
                    if (videoPublishEditModelLIZJ == null) {
                        videoPublishEditModelLIZJ = C750130TNw.LIZJ(awemeDraft, null);
                    }
                    Intrinsics.checkNotNull(videoPublishEditModelLIZJ);
                    C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>(draftSaveFrom2, awemeDraft2, videoPublishEditModelLIZJ, DraftVisibility.VISIBLE);
                    DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
                    boolean z4 = z2;
                    final AwemeDraft awemeDraft3 = awemeDraft;
                    final boolean z5 = z;
                    final boolean z6 = z3;
                    final Activity activity2 = activity;
                    draftServiceOld.LJIJJLI(z4, c426320Ggt, new IDraftSaveCallback() { // from class: X.0GE3
                        @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                        public final void onDraftSaveSuccess() {
                            if ("hotsoon_history_draft".equals(awemeDraft3.LJLZ())) {
                                ((C756630TfO) C2268221DjV.LIZ().getBridgeService()).LIZJ(awemeDraft3.LJJIII());
                            }
                            if (!z5 && z6 && !C2317371Fga.LJIJI.isTeenModeOn()) {
                                Activity activity3 = activity2;
                                CreativeStyleToastFactory.LIZJ(activity3, activity3.getString(R.string.__res_0x7f117741));
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                        public final void onDraftSaveFailed(String str) {
                            if (z6 && !C2317371Fga.LJIJI.isTeenModeOn()) {
                                Activity activity3 = activity2;
                                CreativeStyleToastFactory.LIZJ(activity3, activity3.getString(R.string.__res_0x7f112674));
                            }
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
