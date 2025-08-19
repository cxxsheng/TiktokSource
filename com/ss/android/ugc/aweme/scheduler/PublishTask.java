package com.ss.android.ugc.aweme.scheduler;

import X.C0GHI;
import X.C0LC6;
import X.C0S7X;
import X.C0TQH;
import X.C0TQJ;
import X.C0TTE;
import X.C0TTN;
import X.C0TTO;
import X.C0TTP;
import X.C0TTQ;
import X.C0TTR;
import X.C0TTS;
import X.C0TTT;
import X.C0TTU;
import X.C0TTZ;
import X.C1382910lyw;
import X.C1FEY;
import X.C1G59;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import X.C545560LLb;
import X.C745200T4x;
import X.C745450T5w;
import X.C748950TJi;
import X.ExecutorC703230RbS;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNet;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.autoretry.AutoRetryMob;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController;
import com.ss.android.ugc.aweme.publish.PublishFailAuthKeyInvalidErrorCodeSetting;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseException;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishStage;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.android.ugc.aweme.wavepublish.WavePublisherFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS0S1000001_18;
import kotlin.jvm.internal.ALambdaS122S0101000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS50S1300000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class PublishTask implements Runnable {
    public CallbackRunnable _d_p;
    public final PublishModel a;
    public final C0TTZ b;
    public final Executor c;
    public C0TTS d;
    public final C0TTT e;
    public C0TQJ f;
    public final List<PublishCallback> g;
    public final ExecutorC703230RbS h;
    public boolean i;
    public int j;
    public int k;
    public volatile ExecutorService l;

    @Override // java.lang.Runnable
    public void run() {
        this.e.LIZ("task run");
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
            this.e.LIZ("publisher create failed, do not publish");
            return;
        }
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishTask start PublishId:");
        sb.append(this.d.LIZLLL);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        BaseShortVideoContext editModel = this.d.LIZIZ.getEditModel();
        if (editModel instanceof VideoPublishEditModel) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("publishtask  start mEncodedAudioOutputFile=   ");
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) editModel;
            sb2.append(videoPublishEditModel.mEncodedAudioOutputFile);
            c545560LLb.LJIIJ(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("PublishTask start isImageGroup:");
            sb3.append(videoPublishEditModel.isImageEditMode());
            c545560LLb.LJIIJ(StringBuilderCache.release(sb3));
            AutoRetryMob.LJI(this.d.LIZIZ);
            AsyncCompileController asyncCompileController = AsyncCompileController.LIZ;
            String creationIdKey = this.d.LIZIZ.getCreationId();
            synchronized (asyncCompileController) {
                Intrinsics.checkNotNullParameter(creationIdKey, "creationIdKey");
                if (!videoPublishEditModel.isFromAppletPublish.booleanValue() && !videoPublishEditModel.isImageEditMode()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("publishStart creationIdKey:");
                    sb4.append(creationIdKey);
                    AsyncCompileController.LJII(StringBuilderCache.release(sb4));
                    Map<String, WaveNet> map = AsyncCompileController.LIZIZ;
                    if (map.containsKey(creationIdKey)) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("publishStart twice creationIdKey:");
                        sb5.append(creationIdKey);
                        AsyncCompileController.LJIIIIZZ(StringBuilderCache.release(sb5));
                    } else {
                        WaveNet waveNetLJFF = AsyncCompileController.LJFF(creationIdKey);
                        waveNetLJFF.LJII();
                        map.put(creationIdKey, waveNetLJFF);
                    }
                }
            }
        }
        C0TQJ c0tqj = this.f;
        if (c0tqj != null) {
            c0tqj.LIZJ(new AnonymousClass1());
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.scheduler.PublishTask$run$1, reason: invalid class name */
    public static final class AnonymousClass1 implements PublishCallback {
        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public String getTag() {
            return "publishTask callback";
        }

        public AnonymousClass1() {
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onNoClickProgress(int i, PublishModel publishModel) {
            PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
        }

        public final boolean isRunning(C0TTO c0tto, String str) {
            if (c0tto instanceof C0TTQ) {
                return true;
            }
            PublishTask.this.LJ(c0tto, str);
            return false;
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onProgress(final int i, final PublishModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            final PublishTask publishTask = PublishTask.this;
            publishTask.c.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.scheduler.PublishTask$run$1$onProgress$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PublishTask.AnonymousClass1 anonymousClass1 = this.a;
                    C0TTO c0tto = publishTask.d.LJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("progress:");
                    sb.append(i);
                    sb.append(" on no running");
                    if (!anonymousClass1.isRunning(c0tto, StringBuilderCache.release(sb))) {
                        return;
                    }
                    PublishTask publishTask2 = publishTask;
                    int i2 = i;
                    publishTask2.j = i2;
                    publishTask2.LIZJ(new ALambdaS122S0101000_18(i2, model, 1));
                }
            });
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onStageUpdateV2(String currentStage, float f) {
            Intrinsics.checkNotNullParameter(currentStage, "currentStage");
            PublishTask.this.LIZJ(new ALambdaS0S1000001_18(currentStage, f, 1));
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onFinish(final EndResult result, final PublishModel model) {
            boolean z;
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(model, "model");
            AutoRetryMob.LJFF(result, model);
            BaseShortVideoContext editModel = PublishTask.this.d.LIZIZ.getEditModel();
            C545560LLb c545560LLb = C545560LLb.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ParallelPublishCallback onFinish cid:");
            sb.append(model.getCreationId());
            sb.append(' ');
            sb.append(result);
            c545560LLb.LJIIJ(StringBuilderCache.release(sb));
            boolean z2 = editModel instanceof VideoPublishEditModel;
            if (z2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mEncodedAudioOutputFile=   onFinish");
                sb2.append(((VideoPublishEditModel) editModel).mEncodedAudioOutputFile);
                c545560LLb.LJIIJ(StringBuilderCache.release(sb2));
            }
            String str = "";
            if (result instanceof C502410JgK) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("publishtask PublishCallback  onFinish=success publishid=");
                sb3.append(PublishTask.this.d.LIZLLL);
                c545560LLb.LJIIJ(StringBuilderCache.release(sb3));
                C0TTE c0tte = C0TTE.LIZ;
                boolean zLJ = c0tte.LJ(PublishTask.this.d);
                if (z2) {
                    AsyncCompileController asyncCompileController = AsyncCompileController.LIZ;
                    VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) editModel;
                    String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
                    if (creationId != null) {
                        str = creationId;
                    }
                    asyncCompileController.LJIIIZ(str, videoPublishEditModel, (C502410JgK) result);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("mPublishRecordList  remove=");
                sb4.append(zLJ);
                sb4.append(" mPublishRecordList.size=");
                sb4.append(c0tte.LIZJ());
                StringBuilderCache.release(sb4);
            } else if (result instanceof C520050KKy) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("publishtask PublishCallback  onFinish=Failed publishid=");
                sb5.append(PublishTask.this.d.LIZLLL);
                c545560LLb.LJIIJ(StringBuilderCache.release(sb5));
                ArrayList<String> arrayList = PublishFailAuthKeyInvalidErrorCodeSetting.LIZ;
                C520050KKy c520050KKy = (C520050KKy) result;
                if (PublishFailAuthKeyInvalidErrorCodeSetting.LIZ(c520050KKy.LIZ.LIZ)) {
                    C1382910lyw.LIZLLL();
                }
                C0TTE c0tte2 = C0TTE.LIZ;
                boolean zLJ2 = c0tte2.LJ(PublishTask.this.d);
                Lazy lazy = AutoRetryController.LIZ;
                String creationId2 = model.getCreationId();
                C0LC6 c0lc6 = c520050KKy.LIZ;
                Throwable th = c0lc6.LIZLLL;
                if (((th instanceof SynthetiseException) || (th instanceof ApiServerException) || Intrinsics.areEqual(c0lc6.LIZ, "777004") || Intrinsics.areEqual(c520050KKy.LIZ.LIZJ, PublishNodeTag.COMPILE.toString()) || Intrinsics.areEqual(c520050KKy.LIZ.LIZJ, PublishNodeTag.CREATE_AWEME.toString()) || Intrinsics.areEqual(c520050KKy.LIZ.LIZJ, PublishNodeTag.RED_PACKET_SEND.toString())) && !C0TTU.LIZ(c520050KKy)) {
                    z = true;
                } else {
                    z = false;
                }
                AutoRetryController.LJII(creationId2, z, c520050KKy.LIZ);
                AsyncCompileController asyncCompileController2 = AsyncCompileController.LIZ;
                String creationId3 = editModel.getEditContextModel().getCreationId();
                if (creationId3 != null) {
                    str = creationId3;
                }
                asyncCompileController2.LIZ(str);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("mPublishRecordList  remove=");
                sb6.append(zLJ2);
                sb6.append(" mPublishRecordList.size=");
                sb6.append(c0tte2.LIZJ());
                StringBuilderCache.release(sb6);
            } else {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("publishtask PublishCallback  onFinish=Failed publishid=");
                sb7.append(PublishTask.this.d.LIZLLL);
                c545560LLb.LJIIJ(StringBuilderCache.release(sb7));
                C0TTE.LIZ.LJ(PublishTask.this.d);
                AsyncCompileController asyncCompileController3 = AsyncCompileController.LIZ;
                String creationId4 = editModel.getEditContextModel().getCreationId();
                if (creationId4 != null) {
                    str = creationId4;
                }
                asyncCompileController3.LIZ(str);
            }
            final PublishTask publishTask = PublishTask.this;
            publishTask.c.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.scheduler.PublishTask$run$1$onFinish$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0TTT c0ttt = publishTask.e;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("publishTask publish finish cid:");
                    sb8.append(model.getCreationId());
                    sb8.append(" pid:");
                    sb8.append(publishTask.d.LIZLLL);
                    c0ttt.LIZ(StringBuilderCache.release(sb8));
                    publishTask.d.LIZ(result, model);
                    publishTask.LIZJ(new ALambdaS491S0200000_18(result, model, 29));
                    if (!(result instanceof C519560KJb)) {
                        publishTask.g.clear();
                    }
                }
            });
        }

        @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
        public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
            Intrinsics.checkNotNullParameter(stage, "stage");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(model, "model");
            if (Intrinsics.areEqual(stage, PublishStage.COMPILE_SUCCESS.getStage())) {
                PublishTask publishTask = PublishTask.this;
                boolean z = obj instanceof SynthetiseResult;
                publishTask.getClass();
                if (publishTask.d.LIZIZ.getPrePublishType() == 0) {
                    PublishTask publishTask2 = PublishTask.this;
                    C745450T5w.LIZ(model, publishTask2.d.LIZLLL, publishTask2);
                }
            }
            PublishTask.this.LIZJ(new ALambdaS50S1300000_18(stage, state, model, obj, 2));
        }
    }

    public final void LIZJ(final Function1<? super PublishCallback, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (this.g.isEmpty()) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        List<PublishCallback> callbackList = this.g;
        Intrinsics.checkNotNullExpressionValue(callbackList, "callbackList");
        arrayList.addAll(callbackList);
        this.h.execute(new Runnable() { // from class: X.037N
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                List<PublishCallback> list = arrayList;
                Function1<PublishCallback, Unit> function1 = action;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    function1.invoke(it.next());
                }
            }
        });
    }

    public final synchronized void LIZLLL(PublishCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishTask removeCallback ");
        sb.append(callback.getClass().getName());
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        this.g.remove(callback);
    }

    public final synchronized void LIZ(final PublishCallback callback) {
        Object next;
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<PublishCallback> callbackList = this.g;
        Intrinsics.checkNotNullExpressionValue(callbackList, "callbackList");
        Iterator<T> it = callbackList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((PublishCallback) next).getTag(), callback.getTag())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        PublishCallback publishCallback = (PublishCallback) next;
        if (publishCallback != null) {
            this.g.remove(publishCallback);
        }
        this.g.add(callback);
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishTask addCallback publishId:");
        sb.append(this.d.LIZLLL);
        sb.append(" creationId:");
        sb.append(this.d.LIZIZ.getCreationId());
        sb.append(' ');
        sb.append(callback.getTag());
        sb.append(" callbackList.size=");
        sb.append(this.g.size());
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        if ((this.d.LJ instanceof C0TTQ) && this.j > 0) {
            this.h.execute(new Runnable() { // from class: X.0TTV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PublishCallback publishCallback2 = callback;
                    PublishTask publishTask = this;
                    publishCallback2.onProgress(publishTask.j, publishTask.d.LIZIZ);
                }
            });
        }
    }

    public final void LJ(C0TTO state, String msg) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if ((state instanceof C0TTR) && Intrinsics.areEqual(((C0TTR) state).LIZ, C519560KJb.LIZ)) {
            return;
        }
        C0TTT c0ttt = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(", require cancel, but state:");
        sb.append(state);
        String msg2 = StringBuilderCache.release(sb);
        c0ttt.getClass();
        Intrinsics.checkNotNullParameter(msg2, "msg");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(c0ttt.LIZ);
        sb2.append(" | ");
        sb2.append(msg2);
        C1G59.LJI(c0ghi, StringBuilderCache.release(sb2));
    }

    public final void LIZIZ(String cause, String str) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        if (this.i) {
            C545560LLb.LIZJ.LJIIJ("publishtask  isCancel=true return");
            return;
        }
        this.i = true;
        CreativeMonitorExperiment.LJII("publish_service_cancel", AFLambdaS375S0000000_18.get$arr$(40));
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        c545560LLb.LJIIJ("publishtask  invoke real cancel");
        if (!(this.d.LJ instanceof C0TTP) && !(this.d.LJ instanceof C0TTN)) {
            C0TQJ c0tqj = this.f;
            if (c0tqj != null) {
                c0tqj.LIZ(new C745200T4x(cause, str));
            }
        } else {
            LIZJ(new ALambdaS902S0100000_18(this, 85));
            LIZJ(new ALambdaS902S0100000_18(this, 86));
        }
        this.d.LIZIZ(new C0TTR(C519560KJb.LIZ, null));
        c545560LLb.LJIIJ("publishtask  after real cancel");
        if (this.d.LIZIZ.isPreTask() && this.d.LIZIZ.getPrePublishType() == 0 && (this.d.LIZIZ.getEditModel() instanceof VideoPublishEditModel)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShortVideoPublishCallback delete.sTmpDir=");
            String str2 = C1FEY.LIZIZ;
            sb.append(str2);
            c545560LLb.LJIIJ(StringBuilderCache.release(sb));
            String str3 = C0S7X.LIZ;
            if (FileUtils.LIZJ(str2)) {
                FileUtils.LJIJ(str2);
            }
        }
    }

    public PublishTask(C0TQH from, PublishModel publishModel, boolean z, WavePublisherFactory publisherFactory, Executor executor) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        Intrinsics.checkNotNullParameter(publisherFactory, "publisherFactory");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.a = publishModel;
        this.b = publisherFactory;
        this.c = executor;
        this.d = new C0TTS(from, publishModel, this, z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishScheduler");
        sb.append("-PublishTask-");
        sb.append(this.d.LIZLLL);
        sb.append("-cid:");
        sb.append(this.d.LIZIZ.getCreationId());
        C0TTT c0ttt = new C0TTT(StringBuilderCache.release(sb));
        this.e = c0ttt;
        this.g = Collections.synchronizedList(new ArrayList());
        this.h = ExecutorC703230RbS.b;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("publishtask  init  publishid=");
        sb2.append(this.d.LIZLLL);
        c0ttt.LIZ(StringBuilderCache.release(sb2));
    }
}
