package com.ss.android.ugc.aweme.scheduler;

import X.C0LC6;
import X.C0TQH;
import X.C0TQJ;
import X.C0TTE;
import X.C0TTO;
import X.C0TTQ;
import X.C0TTS;
import X.C0TTU;
import X.C0TTW;
import X.C0TTX;
import X.C0TTZ;
import X.C0TYO;
import X.C1382910lyw;
import X.C1783510wP4;
import X.C2268221DjV;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import X.C748950TJi;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNet;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.autoretry.AutoRetryMob;
import com.ss.android.ugc.aweme.autoretry.RetryFakeCreationData;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$InfiniPublishExpOptMixedMaterialsCompilePathIndependentSwitch;
import com.ss.android.ugc.aweme.publish.PublishFailAuthKeyInvalidErrorCodeSetting;
import com.ss.android.ugc.aweme.scheduler.InfiniPublishTask;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseException;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.android.ugc.aweme.wavepublish.WavePublisherFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS0S1000001_18;
import kotlin.jvm.internal.ALambdaS122S0101000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS50S1300000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPublishTask extends PublishTask {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f11977m = 0;
    public CallbackRunnable _d_p;

    @Override // com.ss.android.ugc.aweme.scheduler.PublishTask, java.lang.Runnable
    public final void run() {
        CreationData creationData;
        CreationData creationDataLJII;
        C0TTW.LIZ("task run");
        AwemeDraft draft = this.a.getDraft();
        if (this.a.getEditModel() instanceof RetryFakeCreationData) {
            if (draft != null && (creationDataLJII = C2268221DjV.LIZ().LJIJI().LJII(draft, new DraftLoadFrom(25, false))) != null) {
                creationDataLJII.getPublishMobData().setRetryPublish(true);
                this.a.setEditModel(creationDataLJII);
                PublishModel publishModel = this.a;
                String creationId = creationDataLJII.getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = "";
                }
                publishModel.setCreationId(creationId);
                PublishModel publishModel2 = this.a;
                publishModel2.setEditModel(creationDataLJII);
                String creationId2 = creationDataLJII.getEditContextModel().getCreationId();
                if (creationId2 == null) {
                    creationId2 = "";
                }
                publishModel2.setCreationId(creationId2);
            } else {
                C0TTE.LIZ.LJ(this.d);
                this.c.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.scheduler.InfiniPublishTask$processWhenResetByDraftFailed$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C520050KKy c520050KKy = new C520050KKy(new C0LC6("", "InfiniPublishTask", "reset_by_draft", null, true));
                        InfiniPublishTask infiniPublishTask = this.a;
                        infiniPublishTask.d.LIZ(c520050KKy, infiniPublishTask.a);
                        InfiniPublishTask infiniPublishTask2 = this.a;
                        infiniPublishTask2.LIZJ(new ALambdaS491S0200000_18(c520050KKy, infiniPublishTask2, 26));
                        this.a.g.clear();
                    }
                });
                return;
            }
        } else if (draft != null) {
            BaseShortVideoContext editModel = this.a.getEditModel();
            if (!(editModel instanceof CreationData) || (creationData = (CreationData) editModel) == null) {
                creationData = new CreationData();
            }
            C2268221DjV.LIZ().LJIJI().LJ(draft, creationData, null);
            PublishModel publishModel3 = this.a;
            publishModel3.setEditModel(creationData);
            String creationId3 = creationData.getEditContextModel().getCreationId();
            if (creationId3 == null) {
                creationId3 = "";
            }
            publishModel3.setCreationId(creationId3);
        }
        int prePublishType = this.d.LIZIZ.getPrePublishType();
        if (prePublishType != 1) {
            if (prePublishType != 2) {
                this.d.LIZIZ.getEditModel().getPublishSafeModel().setPublishTaskStartTime(Long.valueOf(System.currentTimeMillis()));
                C748950TJi.LIZIZ.LIZIZ(this.d.LIZIZ.getCreationId(), true);
            } else {
                this.d.LIZIZ.getEditModel().getPublishSafeModel().setPrePublishTaskStartTime(Long.valueOf(System.currentTimeMillis()));
            }
        } else {
            this.d.LIZIZ.getEditModel().getPublishSafeModel().setPreSyntheticTaskStartTime(Long.valueOf(System.currentTimeMillis()));
        }
        this.d.LIZIZ(new C0TTQ(this.a));
        C0TTZ c0ttz = this.b;
        C0TTS c0tts = this.d;
        this.f = c0ttz.LIZ(c0tts, c0tts.LIZLLL);
        this.a.getEditModel().getPublishModel().setEditPageSaveLocal(false);
        if (this.f == null) {
            C0TTW.LIZ("publisher create failed, do not publish");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishTask start PublishId:");
        sb.append(this.d.LIZLLL);
        C0TTW.LIZ(StringBuilderCache.release(sb));
        BaseShortVideoContext editModel2 = this.d.LIZIZ.getEditModel();
        Intrinsics.checkNotNull(editModel2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.CreationData");
        if (CreationReviewerExtKt.g((CreationData) editModel2)) {
            AsyncCompileController asyncCompileController = AsyncCompileController.LIZ;
            String creationIdKey = this.d.LIZIZ.getCreationId();
            synchronized (asyncCompileController) {
                Intrinsics.checkNotNullParameter(creationIdKey, "creationIdKey");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("publishStart creationIdKey:");
                sb2.append(creationIdKey);
                AsyncCompileController.LJII(StringBuilderCache.release(sb2));
                Map<String, WaveNet> map = AsyncCompileController.LIZIZ;
                if (map.containsKey(creationIdKey)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("publishStart twice creationIdKey:");
                    sb3.append(creationIdKey);
                    AsyncCompileController.LJIIIIZZ(StringBuilderCache.release(sb3));
                } else {
                    WaveNet waveNetLJ = AsyncCompileController.LJ(creationIdKey);
                    waveNetLJ.LJII();
                    map.put(creationIdKey, waveNetLJ);
                }
            }
        }
        C0TQJ c0tqj = this.f;
        if (c0tqj != null) {
            c0tqj.LIZJ(new AnonymousClass1());
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.scheduler.InfiniPublishTask$run$1, reason: invalid class name */
    public static final class AnonymousClass1 implements PublishCallback {
        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public String getTag() {
            return "publishTask callback";
        }

        public AnonymousClass1() {
        }

        public final boolean isRunning(C0TTO c0tto, String str) {
            if (c0tto instanceof C0TTQ) {
                return true;
            }
            InfiniPublishTask.this.LJ(c0tto, str);
            return false;
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onNoClickProgress(final int i, PublishModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            final InfiniPublishTask infiniPublishTask = InfiniPublishTask.this;
            infiniPublishTask.c.execute(new Runnable() { // from class: X.0TTY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    infiniPublishTask.k = i;
                }
            });
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onProgress(final int i, final PublishModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            final InfiniPublishTask infiniPublishTask = InfiniPublishTask.this;
            infiniPublishTask.c.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.scheduler.InfiniPublishTask$run$1$onProgress$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InfiniPublishTask.AnonymousClass1 anonymousClass1 = this.a;
                    C0TTO c0tto = infiniPublishTask.d.LJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("progress:");
                    sb.append(i);
                    sb.append(" on no running");
                    if (!anonymousClass1.isRunning(c0tto, StringBuilderCache.release(sb))) {
                        return;
                    }
                    InfiniPublishTask infiniPublishTask2 = infiniPublishTask;
                    int i2 = i;
                    infiniPublishTask2.j = i2;
                    infiniPublishTask2.LIZJ(new ALambdaS122S0101000_18(i2, model, 0));
                }
            });
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onStageUpdateV2(String currentStage, float f) {
            Intrinsics.checkNotNullParameter(currentStage, "currentStage");
            InfiniPublishTask.this.LIZJ(new ALambdaS0S1000001_18(currentStage, f, 0));
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onFinish(final EndResult result, final PublishModel model) {
            EditContextModel editContextModel;
            String creationId;
            boolean z;
            EditContextModel editContextModel2;
            String creationId2;
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(model, "model");
            AutoRetryMob.LJFF(result, model);
            if (result instanceof C502410JgK) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("publishtask PublishCallback  onFinish=success publishid=");
                sb.append(InfiniPublishTask.this.d.LIZLLL);
                C0TTW.LIZ(StringBuilderCache.release(sb));
                C0TTE c0tte = C0TTE.LIZ;
                boolean zLJ = c0tte.LJ(InfiniPublishTask.this.d);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mPublishRecordList  remove=");
                sb2.append(zLJ);
                sb2.append(" mPublishRecordList.size=");
                sb2.append(c0tte.LIZJ());
                C0TTW.LIZ(StringBuilderCache.release(sb2));
                BaseShortVideoContext editModel = InfiniPublishTask.this.d.LIZIZ.getEditModel();
                Intrinsics.checkNotNull(editModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.CreationData");
                CreationData creationData = (CreationData) editModel;
                String creationId3 = creationData.getEditContextModel().getCreationId();
                Intrinsics.checkNotNull(creationId3);
                AsyncCompileController.LIZ.LJI(creationId3, creationData, (C502410JgK) result);
            } else {
                String str = "";
                if (result instanceof C520050KKy) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("publishtask PublishCallback  onFinish=Failed publishid=");
                    sb3.append(InfiniPublishTask.this.d.LIZLLL);
                    C0TTW.LIZ(StringBuilderCache.release(sb3));
                    ArrayList<String> arrayList = PublishFailAuthKeyInvalidErrorCodeSetting.LIZ;
                    C520050KKy c520050KKy = (C520050KKy) result;
                    if (PublishFailAuthKeyInvalidErrorCodeSetting.LIZ(c520050KKy.LIZ.LIZ)) {
                        C1382910lyw.LIZLLL();
                    }
                    C0TTE.LIZ.LJ(InfiniPublishTask.this.d);
                    BaseShortVideoContext editModel2 = InfiniPublishTask.this.d.LIZIZ.getEditModel();
                    if ((editModel2 instanceof CreationData) && editModel2 != null && (editContextModel2 = editModel2.getEditContextModel()) != null && (creationId2 = editContextModel2.getCreationId()) != null) {
                        str = creationId2;
                    }
                    Lazy lazy = AutoRetryController.LIZ;
                    C0LC6 c0lc6 = c520050KKy.LIZ;
                    Throwable th = c0lc6.LIZLLL;
                    if (((th instanceof SynthetiseException) || (th instanceof ApiServerException) || Intrinsics.areEqual(c0lc6.LIZ, "777004") || Intrinsics.areEqual(c520050KKy.LIZ.LIZJ, PublishNodeTag.COMPILE.toString()) || Intrinsics.areEqual(c520050KKy.LIZ.LIZJ, PublishNodeTag.PRE_UPLOAD_IMAGE_COMPILE_TASK.toString()) || Intrinsics.areEqual(c520050KKy.LIZ.LIZJ, PublishNodeTag.PRE_UPLOAD_VIDEO_COMPILE_TASK.toString()) || Intrinsics.areEqual(c520050KKy.LIZ.LIZJ, PublishNodeTag.PRE_UPLOAD_LOW_VERSION_COMPILE_TASK.toString()) || Intrinsics.areEqual(c520050KKy.LIZ.LIZJ, PublishNodeTag.NORMAL_IMAGE_COMPILE_TASK.toString()) || Intrinsics.areEqual(c520050KKy.LIZ.LIZJ, PublishNodeTag.NORMAL_VIDEO_COMPILE_TASK.toString()) || Intrinsics.areEqual(c520050KKy.LIZ.LIZJ, PublishNodeTag.NORMAL_LOW_VERSION_COMPILE_TASK.toString()) || Intrinsics.areEqual(c520050KKy.LIZ.LIZJ, PublishNodeTag.CREATE_AWEME.toString()) || Intrinsics.areEqual(c520050KKy.LIZ.LIZJ, PublishNodeTag.RED_PACKET_SEND.toString())) && !C0TTU.LIZ(c520050KKy)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    AutoRetryController.LJII(str, z, c520050KKy.LIZ);
                    AsyncCompileController.LIZ.LIZ(str);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("publishtask PublishCallback  onFinish=Failed publishid=");
                    sb4.append(InfiniPublishTask.this.d.LIZLLL);
                    C0TTW.LIZ(StringBuilderCache.release(sb4));
                    C0TTE.LIZ.LJ(InfiniPublishTask.this.d);
                    BaseShortVideoContext editModel3 = InfiniPublishTask.this.d.LIZIZ.getEditModel();
                    if ((editModel3 instanceof CreationData) && editModel3 != null && (editContextModel = editModel3.getEditContextModel()) != null && (creationId = editContextModel.getCreationId()) != null) {
                        str = creationId;
                    }
                    AsyncCompileController.LIZ.LIZ(str);
                }
            }
            final InfiniPublishTask infiniPublishTask = InfiniPublishTask.this;
            infiniPublishTask.c.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.scheduler.InfiniPublishTask$run$1$onFinish$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("publishTask publish finish cid:");
                    sb5.append(model.getCreationId());
                    sb5.append(" pid:");
                    sb5.append(infiniPublishTask.d.LIZLLL);
                    C0TTW.LIZ(StringBuilderCache.release(sb5));
                    infiniPublishTask.d.LIZ(result, model);
                    infiniPublishTask.LIZJ(new ALambdaS491S0200000_18(result, model, 27));
                    if (!(result instanceof C519560KJb)) {
                        infiniPublishTask.g.clear();
                    }
                }
            });
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
            Intrinsics.checkNotNullParameter(stage, "stage");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(model, "model");
            InfiniPublishTask.this.LIZJ(new ALambdaS50S1300000_18(stage, state, model, obj, 1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniPublishTask(C0TQH from, PublishModel publishModel, boolean z, WavePublisherFactory publisherFactory, Executor executor) {
        super(from, publishModel, z, publisherFactory, executor);
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        Intrinsics.checkNotNullParameter(publisherFactory, "publisherFactory");
        Intrinsics.checkNotNullParameter(executor, "executor");
        BaseShortVideoContext editModel = publishModel.getEditModel();
        if (InfiniPublishExpOptExperiments$InfiniPublishExpOptMixedMaterialsCompilePathIndependentSwitch.LIZ() && (editModel instanceof CreationData)) {
            Lazy<ExecutorService> lazy = WavePublisherFactory.LIZ;
            CreationData creationData = (CreationData) editModel;
            if (!C0TYO.LIZIZ(creationData)) {
                C1783510wP4 c1783510wP4 = C0TTX.LIZ;
                C1783510wP4 c1783510wP42 = C0TTX.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InfiniPublishTask");
                sb.append('-');
                sb.append("copy CreationData");
                c1783510wP42.LJIIJ(StringBuilderCache.release(sb));
                publishModel.setEditModel(CreationDataDraftExtKt.LIZ(creationData));
                publishModel.setPreEditModel(editModel);
            }
        }
    }
}
