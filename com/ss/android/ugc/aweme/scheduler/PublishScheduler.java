package com.ss.android.ugc.aweme.scheduler;

import O.O;
import X.AbstractC751550TTi;
import X.C03I7;
import X.C0GHI;
import X.C0M8M;
import X.C0S7X;
import X.C0TF3;
import X.C0TLZ;
import X.C0TQH;
import X.C0TTE;
import X.C0TTH;
import X.C0TTN;
import X.C0TTO;
import X.C0TTP;
import X.C0TTQ;
import X.C0TTS;
import X.C1255250if2;
import X.C1783510wP4;
import X.C1853500yDx;
import X.C19391710n2;
import X.C19512111Fk;
import X.C1FEY;
import X.C1G59;
import X.C2252541CzJ;
import X.C2268221DjV;
import X.C2325508x8;
import X.C428310Gk6;
import X.C526550KeA;
import X.C545560LLb;
import X.C745450T5w;
import X.C748050TFw;
import X.C748350THa;
import X.C748950TJi;
import X.C749650TMa;
import X.C749690TMe;
import X.C751560TTj;
import X.C756240Tel;
import X.C756260Ten;
import X.C765500Tth;
import Y.AObjectS309S0100000_18;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.PublishStartRecord;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.composer.ComposerPublishCallback;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.initializer.PublishStartTriggerCallback;
import com.ss.android.ugc.aweme.interaction.api.clonex.ICloneXService;
import com.ss.android.ugc.aweme.interaction.clonex.CloneXServiceImpl;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.mix.publish.AddCompilationHelperService;
import com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService;
import com.ss.android.ugc.aweme.pitaya.PublishPitayaHelper;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.publish.PublishFailOpt;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.ICallbackService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.publish.IOuterToolsService;
import com.ss.android.ugc.aweme.settings.StartCacheTaskParallelRunBugFixExperiments;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.callback.MobPublishCallback;
import com.ss.android.ugc.aweme.shortvideo.callback.ShortVideoPublishCallback;
import com.ss.android.ugc.aweme.shortvideo.callback.SyncOpenPublishCallback;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PreStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishAweme;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.PublishSafeNoticeUtils;
import com.ss.android.ugc.aweme.videoquality.publish.VideoQualityPublishCallback;
import com.ss.android.ugc.aweme.wavepublish.WavePublisherFactory;
import com.ss.android.ugc.aweme.wavepublish.infini.callbacks.InfiniPublishEndingTaskCallback;
import com.ss.android.ugc.aweme.wavepublish.infini.callbacks.InfiniVideoQualityPublishCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.creation.BizData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS39S2100000_18;
import kotlin.jvm.internal.ALambdaS62S0010000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishScheduler {
    public static final ExecutorService EXECUTOR;
    public static final WavePublisherFactory PUBLISHER_FACTORY;
    public static final ParallelPublishCallback parallelPublishCallback;
    public static volatile PublishTask prestartPublishTask;
    public static final C0TTH saveLocalExecutor;
    public static final PublishScheduler INSTANCE = new PublishScheduler();
    public static final boolean ENABLE_ALL_SCHEDULE_ALOG = SettingsManager.getInstance().getBooleanValue("enable_all_schedule_alog", false);

    @JvmStatic
    public static final void deletePrePublishTaskDraftDB(PublishTask publishTask, boolean z) {
    }

    @JvmStatic
    public static final PublishTask getPrestartPublishTask() {
        return prestartPublishTask;
    }

    @JvmStatic
    public static final PublishModel getPublishModel() {
        return getPublishModel(null);
    }

    @JvmStatic
    public static final int getPublishTaskListSize() {
        return C0TTE.LIZ.LIZJ();
    }

    @JvmStatic
    public static final boolean isPublishing() {
        return isPublishing(null, true);
    }

    @JvmStatic
    public static final int nextPublishTaskSize() {
        return C0TTE.LIZ.LIZJ();
    }

    @JvmStatic
    public static final void startCacheTask() {
        startCacheTask(false);
    }

    @JvmStatic
    public static final PublishTask cancelPrePublish() {
        return cancelPrePublish(null, null);
    }

    @JvmStatic
    public static final synchronized ArrayList<String> getPublishingDraftKey() {
        return C0TTE.LIZ.LIZIZ();
    }

    @JvmStatic
    public static final boolean nextPublishTaskExist() {
        if (C0TTE.LIZ.LIZJ() > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void cancelPublish() {
        C545560LLb.LIZJ.LJIIJ("PublishScheduler cancelPublish");
        C0TTE c0tte = C0TTE.LIZ;
        ExecutorService EXECUTOR2 = EXECUTOR;
        Intrinsics.checkNotNullExpressionValue(EXECUTOR2, "EXECUTOR");
        synchronized (c0tte) {
            EXECUTOR2.execute(new Runnable() { // from class: X.0TTF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<C0TTS> list = C0TTE.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(list, "access$getMPublishRecordList$p(...)");
                    for (C0TTS c0tts : list) {
                        C545560LLb c545560LLb = C545560LLb.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PublishTaskList taskCancelPublish ");
                        sb.append(c0tts.LIZLLL);
                        sb.append(" state=");
                        sb.append(c0tts.LJ);
                        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
                        if (c0tts.LJ instanceof C0TTQ) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("ParallelPublish cancelPublish id=");
                            sb2.append(c0tts.LIZLLL);
                            c545560LLb.LJIIJ(StringBuilderCache.release(sb2));
                            PublishTask publishTask = c0tts.LJI;
                            if (publishTask != null) {
                                publishTask.LIZIZ("parallel_publish", null);
                            }
                        }
                    }
                }
            });
        }
    }

    @JvmStatic
    public static final synchronized boolean isEnterPublish() {
        C545560LLb.LIZJ.LJIIJ("PublishScheduler isEnterPublish");
        Lazy lazy = AutoRetryController.LIZ;
        AutoRetryController.LIZJ = true;
        return true;
    }

    @JvmStatic
    public static final List<PublishAweme> getAllPublishPreviewAweme() {
        ArrayList arrayList;
        synchronized (C0TTE.LIZ) {
            arrayList = new ArrayList();
            List<C0TTS> mPublishRecordList = C0TTE.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(mPublishRecordList, "mPublishRecordList");
            for (C0TTS c0tts : mPublishRecordList) {
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String getCurrentPublishCreationId() {
        /*
            X.0TTE r3 = X.C0TTE.LIZ
            monitor-enter(r3)
            java.util.List<X.0TTS> r1 = X.C0TTE.LIZIZ     // Catch: java.lang.Throwable -> L36
            java.lang.String r0 = "mPublishRecordList"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L36
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Throwable -> L36
        Le:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L36
            if (r0 == 0) goto L32
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L36
            r0 = r1
            X.0TTS r0 = (X.C0TTS) r0     // Catch: java.lang.Throwable -> L36
            X.0TTO r0 = r0.LJ     // Catch: java.lang.Throwable -> L36
            boolean r0 = r0 instanceof X.C0TTQ     // Catch: java.lang.Throwable -> L36
            if (r0 == 0) goto Le
        L21:
            X.0TTS r1 = (X.C0TTS) r1     // Catch: java.lang.Throwable -> L36
            if (r1 == 0) goto L2f
            com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r0 = r1.LIZIZ     // Catch: java.lang.Throwable -> L36
            if (r0 == 0) goto L2f
            java.lang.String r0 = r0.getCreationId()     // Catch: java.lang.Throwable -> L36
            if (r0 != 0) goto L34
        L2f:
            java.lang.String r0 = ""
            goto L34
        L32:
            r1 = 0
            goto L21
        L34:
            monitor-exit(r3)
            return r0
        L36:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.scheduler.PublishScheduler.getCurrentPublishCreationId():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String getCurrentPublishId() {
        /*
            X.0TTE r3 = X.C0TTE.LIZ
            monitor-enter(r3)
            java.util.List<X.0TTS> r1 = X.C0TTE.LIZIZ     // Catch: java.lang.Throwable -> L30
            java.lang.String r0 = "mPublishRecordList"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L30
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Throwable -> L30
        Le:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L2c
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L30
            r0 = r1
            X.0TTS r0 = (X.C0TTS) r0     // Catch: java.lang.Throwable -> L30
            X.0TTO r0 = r0.LJ     // Catch: java.lang.Throwable -> L30
            boolean r0 = r0 instanceof X.C0TTQ     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto Le
        L21:
            X.0TTS r1 = (X.C0TTS) r1     // Catch: java.lang.Throwable -> L30
            if (r1 == 0) goto L29
            java.lang.String r0 = r1.LIZLLL     // Catch: java.lang.Throwable -> L30
            if (r0 != 0) goto L2e
        L29:
            java.lang.String r0 = ""
            goto L2e
        L2c:
            r1 = 0
            goto L21
        L2e:
            monitor-exit(r3)
            return r0
        L30:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.scheduler.PublishScheduler.getCurrentPublishId():java.lang.String");
    }

    @JvmStatic
    public static final String getFirstNotPreviewPublishId() {
        Object next;
        List<C0TTS> mPublishRecordList = C0TTE.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(mPublishRecordList, "mPublishRecordList");
        Iterator<T> it = mPublishRecordList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C0TTS) next).LJI != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0TTS c0tts = (C0TTS) next;
        if (c0tts == null) {
            return null;
        }
        return c0tts.LIZLLL;
    }

    @JvmStatic
    public static final String getLastPublishTaskId() {
        PublishTask publishTask = prestartPublishTask;
        if (publishTask != null) {
            return publishTask.d.LIZLLL;
        }
        synchronized (C0TTE.LIZ) {
            List<C0TTS> list = C0TTE.LIZIZ;
            if (list.size() > 0) {
                return list.get(list.size() - 1).LIZLLL;
            }
            return "";
        }
    }

    @JvmStatic
    public static final boolean nextNormalTaskExist() {
        C0TTE c0tte = C0TTE.LIZ;
        ArrayList arrayList = new ArrayList();
        List<C0TTS> mPublishRecordList = C0TTE.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(mPublishRecordList, "mPublishRecordList");
        Iterator<T> it = mPublishRecordList.iterator();
        while (it.hasNext()) {
            PublishTask publishTask = ((C0TTS) it.next()).LJI;
            if (publishTask != null) {
                Intrinsics.checkNotNull(publishTask);
                arrayList.add(publishTask);
            }
        }
        if (arrayList.size() > 0) {
            return true;
        }
        return false;
    }

    static {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "PublishScheduler";
        EXECUTOR = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        PUBLISHER_FACTORY = new WavePublisherFactory();
        parallelPublishCallback = new ParallelPublishCallback();
        saveLocalExecutor = C526550KeA.LIZIZ.LIZ().LIZ;
    }

    @JvmStatic
    public static final List<PublishModel> getAllPublishModel() {
        ArrayList arrayList;
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAllPublishModel size=");
        C0TTE c0tte = C0TTE.LIZ;
        sb.append(c0tte.LIZJ());
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        synchronized (c0tte) {
            arrayList = new ArrayList();
            List<C0TTS> mPublishRecordList = C0TTE.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(mPublishRecordList, "mPublishRecordList");
            Iterator<T> it = mPublishRecordList.iterator();
            while (it.hasNext()) {
                arrayList.add(((C0TTS) it.next()).LIZIZ);
            }
            C545560LLb c545560LLb2 = C545560LLb.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getAllPublishModel size=");
            sb2.append(arrayList.size());
            c545560LLb2.LJIIJ(StringBuilderCache.release(sb2));
        }
        return arrayList;
    }

    @JvmStatic
    public static final boolean isPublishing(String str) {
        return isPublishing(str, true);
    }

    @JvmStatic
    public static final void reportError(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        reportError(msg, true);
    }

    @JvmStatic
    public static final PublishTask cancelPrePublish(String str) {
        return cancelPrePublish(str, null);
    }

    @JvmStatic
    public static final Bitmap getCover(PublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        return getCover(publishModel.getEditModel(), 90, 110);
    }

    public final void log(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishScheduler | ");
        sb.append(msg);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final synchronized String addEditAwemeTask(Bundle bundle) {
        String strAddNormalEditAwemeTask;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (CreativeLoginDSLKt.LJIIIIZZ() && PublishFailOpt.LIZ().getNoLoginOpt()) {
            return "";
        }
        PublishModel publishModelLIZIZ = C749690TMe.LIZIZ(bundle);
        if (publishModelLIZIZ.getEditModel() instanceof CreationData) {
            strAddNormalEditAwemeTask = INSTANCE.addInfiniEditAwemeTask(publishModelLIZIZ);
        } else {
            strAddNormalEditAwemeTask = INSTANCE.addNormalEditAwemeTask(publishModelLIZIZ);
        }
        return strAddNormalEditAwemeTask;
    }

    private final String addInfiniEditAwemeTask(PublishModel publishModel) {
        C0TQH c0tqh = new C0TQH(PreStartPublishServiceFrom.NOT_START, RealStartPublishServiceFrom.EDIT_AWEME);
        boolean z = ENABLE_ALL_SCHEDULE_ALOG;
        WavePublisherFactory wavePublisherFactory = PUBLISHER_FACTORY;
        ExecutorService EXECUTOR2 = EXECUTOR;
        Intrinsics.checkNotNullExpressionValue(EXECUTOR2, "EXECUTOR");
        InfiniPublishTask infiniPublishTask = new InfiniPublishTask(c0tqh, publishModel, z, wavePublisherFactory, EXECUTOR2);
        infiniPublishTask.LIZ(new InfiniPublishEndingTaskCallback());
        infiniPublishTask.LIZ(new MobPublishCallback());
        infiniPublishTask.LIZ(parallelPublishCallback);
        infiniPublishTask.l = EXECUTOR2;
        C0TTE.LIZ.LIZ(infiniPublishTask.d);
        return infiniPublishTask.d.LIZLLL;
    }

    private final String addNormalEditAwemeTask(PublishModel publishModel) {
        C0TQH c0tqh = new C0TQH(PreStartPublishServiceFrom.NOT_START, RealStartPublishServiceFrom.EDIT_AWEME);
        boolean z = ENABLE_ALL_SCHEDULE_ALOG;
        WavePublisherFactory wavePublisherFactory = PUBLISHER_FACTORY;
        ExecutorService EXECUTOR2 = EXECUTOR;
        Intrinsics.checkNotNullExpressionValue(EXECUTOR2, "EXECUTOR");
        PublishTask publishTask = new PublishTask(c0tqh, publishModel, z, wavePublisherFactory, EXECUTOR2);
        publishTask.LIZ(new ShortVideoPublishCallback());
        publishTask.LIZ(new MobPublishCallback());
        publishTask.LIZ(parallelPublishCallback);
        publishTask.l = EXECUTOR2;
        C0TTE.LIZ.LIZ(publishTask.d);
        return publishTask.d.LIZLLL;
    }

    @JvmStatic
    public static final int getNoClickPublishProgress(String str) {
        Integer numValueOf;
        C0TTS c0tts;
        if (str == null) {
            return -1;
        }
        synchronized (C0TTE.LIZ) {
            List<C0TTS> mPublishRecordList = C0TTE.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(mPublishRecordList, "mPublishRecordList");
            Iterator<T> it = mPublishRecordList.iterator();
            do {
                numValueOf = null;
                if (!it.hasNext()) {
                    return -1;
                }
                c0tts = (C0TTS) it.next();
            } while (!Intrinsics.areEqual(c0tts.LIZLLL, str));
            PublishTask publishTask = c0tts.LJI;
            if (publishTask != null) {
                numValueOf = Integer.valueOf(publishTask.k);
            }
            if (numValueOf == null) {
                return -1;
            }
            return numValueOf.intValue();
        }
    }

    @JvmStatic
    public static final C0TTO getState(String publishId) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        synchronized (C0TTE.LIZ) {
            List<C0TTS> mPublishRecordList = C0TTE.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(mPublishRecordList, "mPublishRecordList");
            for (C0TTS c0tts : mPublishRecordList) {
                if (Intrinsics.areEqual(c0tts.LIZLLL, publishId)) {
                    return c0tts.LJ;
                }
            }
            return null;
        }
    }

    @JvmStatic
    public static final PublishModel getPublishModel(String str) {
        synchronized (C0TTE.LIZ) {
            List<C0TTS> mPublishRecordList = C0TTE.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(mPublishRecordList, "mPublishRecordList");
            for (C0TTS c0tts : mPublishRecordList) {
                if (Intrinsics.areEqual(c0tts.LIZLLL, str)) {
                    return c0tts.LIZIZ;
                }
            }
            List<C0TTS> list = C0TTE.LIZIZ;
            if (list.size() > 0) {
                return list.get(list.size() - 1).LIZIZ;
            }
            return null;
        }
    }

    @JvmStatic
    public static final synchronized void startCacheTask(boolean z) {
        C0TTO c0tto;
        PublishTask publishTask;
        C0TTH c0tth = saveLocalExecutor;
        if (c0tth.LIZJ(new ALambdaS62S0010000_18(z, 1))) {
            return;
        }
        if (AutoRetryController.LJIIIZ(z)) {
            return;
        }
        C0TTE c0tte = C0TTE.LIZ;
        if (c0tte.LIZJ() > 0) {
            if (c0tte.LJFF()) {
                C545560LLb.LIZJ.LJIIJ("PublishSchedule startCacheTask taskIsRunning");
                return;
            }
            C0TTS c0ttsLIZLLL = c0tte.LIZLLL();
            String str = null;
            if (c0ttsLIZLLL != null && c0ttsLIZLLL.LJI == null) {
                C0TQH c0tqh = c0ttsLIZLLL.LIZ;
                PublishModel publishModel = c0ttsLIZLLL.LIZIZ;
                boolean z2 = ENABLE_ALL_SCHEDULE_ALOG;
                WavePublisherFactory wavePublisherFactory = PUBLISHER_FACTORY;
                ExecutorService EXECUTOR2 = EXECUTOR;
                Intrinsics.checkNotNullExpressionValue(EXECUTOR2, "EXECUTOR");
                PublishTask publishTask2 = new PublishTask(c0tqh, publishModel, z2, wavePublisherFactory, EXECUTOR2);
                publishTask2.d = c0ttsLIZLLL;
                C545560LLb c545560LLb = C545560LLb.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ParallelPublish startCacheTask new task  id=");
                sb.append(c0ttsLIZLLL.LIZLLL);
                c545560LLb.LJIIJ(StringBuilderCache.release(sb));
                publishTask2.l = EXECUTOR2;
                c0ttsLIZLLL.LJI = publishTask2;
            } else if (((Boolean) StartCacheTaskParallelRunBugFixExperiments.LIZ.getValue()).booleanValue()) {
                if (c0ttsLIZLLL == null) {
                    c0tto = null;
                } else {
                    c0tto = c0ttsLIZLLL.LJ;
                }
                if (Intrinsics.areEqual(c0tto, C0TTN.LIZ)) {
                    C545560LLb.LIZJ.LJIIJ("ParallelPublish startCacheTask: 重复启动任务拦截");
                    return;
                }
            }
            if (((Boolean) StartCacheTaskParallelRunBugFixExperiments.LIZ.getValue()).booleanValue() && c0ttsLIZLLL != null) {
                c0ttsLIZLLL.LIZIZ(C0TTN.LIZ);
            }
            C545560LLb c545560LLb2 = C545560LLb.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ParallelPublish startCacheTask execute task id=");
            if (c0ttsLIZLLL != null) {
                str = c0ttsLIZLLL.LIZLLL;
            }
            sb2.append(str);
            c545560LLb2.LJIIJ(StringBuilderCache.release(sb2));
            if (c0ttsLIZLLL != null && (publishTask = c0ttsLIZLLL.LJI) != null) {
                EXECUTOR.execute(publishTask);
            }
        } else {
            c0tth.LIZIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0070  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String startXiguaPublish(android.os.Bundle r9) {
        /*
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r6 = X.C749690TMe.LIZIZ(r9)
            com.ss.android.ugc.aweme.scheduler.PublishTask r4 = new com.ss.android.ugc.aweme.scheduler.PublishTask
            X.0TQH r5 = new X.0TQH
            com.ss.android.ugc.aweme.shortvideo.publish.PreStartPublishServiceFrom r1 = com.ss.android.ugc.aweme.shortvideo.publish.PreStartPublishServiceFrom.NOT_START
            com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom r0 = com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom.XIGUA
            r5.<init>(r1, r0)
            boolean r7 = com.ss.android.ugc.aweme.scheduler.PublishScheduler.ENABLE_ALL_SCHEDULE_ALOG
            com.ss.android.ugc.aweme.wavepublish.WavePublisherFactory r8 = com.ss.android.ugc.aweme.scheduler.PublishScheduler.PUBLISHER_FACTORY
            java.util.concurrent.ExecutorService r9 = com.ss.android.ugc.aweme.scheduler.PublishScheduler.EXECUTOR
            java.lang.String r0 = "EXECUTOR"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            r4.<init>(r5, r6, r7, r8, r9)
            com.ss.android.ugc.aweme.shortvideo.callback.XiguaShortVideoPublishCallback r0 = new com.ss.android.ugc.aweme.shortvideo.callback.XiguaShortVideoPublishCallback
            r0.<init>()
            r4.LIZ(r0)
            com.ss.android.ugc.aweme.scheduler.ForegroundPublishCallback r1 = new com.ss.android.ugc.aweme.scheduler.ForegroundPublishCallback
            X.0TTS r0 = r4.d
            r1.<init>(r0)
            r4.LIZ(r1)
            X.0GHI r2 = X.C0GHI.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ParallelPublish  PublishScheduler  NewPublishTask id="
            r1.append(r0)
            X.0TTS r0 = r4.d
            java.lang.String r0 = r0.LIZLLL
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJIILIIL(r2, r0)
            r4.l = r9
            boolean r0 = r6.isRetry()
            if (r0 == 0) goto L70
            X.0TTE r3 = X.C0TTE.LIZ
            int r0 = r3.LIZJ()
            if (r0 <= 0) goto L70
            X.0TTS r2 = r4.d
            monitor-enter(r3)
            java.lang.String r0 = "record"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)     // Catch: java.lang.Throwable -> L6d
            java.util.List<X.0TTS> r1 = X.C0TTE.LIZIZ     // Catch: java.lang.Throwable -> L6d
            r0 = 1
            r1.add(r0, r2)     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r3)
            goto L77
        L6d:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L70:
            X.0TTE r1 = X.C0TTE.LIZ
            X.0TTS r0 = r4.d
            r1.LIZ(r0)
        L77:
            r9.execute(r4)
            X.0LLb r2 = X.C545560LLb.LIZJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "PublishScheduler | startXiguaPublish creationId:"
            r1.append(r0)
            java.lang.String r0 = r6.getCreationId()
            r1.append(r0)
            java.lang.String r0 = " publishId:"
            r1.append(r0)
            X.0TTS r0 = r4.d
            java.lang.String r0 = r0.LIZLLL
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LJIIJ(r0)
            X.0TTS r0 = r4.d
            java.lang.String r0 = r0.LIZLLL
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.scheduler.PublishScheduler.startXiguaPublish(android.os.Bundle):java.lang.String");
    }

    @JvmStatic
    public static final void tryMobLastExitAppInfo(Context context) {
        String netId;
        PublishStartRecord publishStartRecord;
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJFF = C749650TMa.LJFF();
        if (strLJFF != null && strLJFF.length() != 0) {
            C748050TFw c748050TFw = C748050TFw.LIZ;
            try {
                publishStartRecord = (PublishStartRecord) C2325508x8.LIZ(C748050TFw.LIZIZ.getString(O.C("PUBLISH_START_RECORD-", C2268221DjV.LIZ().getAccountService().getCurrentUserID()), ""), PublishStartRecord.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pub27", "gpubstrec", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (publishStartRecord == null) {
                netId = "null_record";
            } else if (!Intrinsics.areEqual(publishStartRecord.getCreationId(), strLJFF)) {
                netId = "creation_id_no_same";
            } else {
                netId = publishStartRecord.getNetId();
            }
            AbstractC751550TTi abstractC751550TTiLIZ = C1255250if2.LIZ(context);
            if (abstractC751550TTiLIZ instanceof C756240Tel) {
                CreativeMonitorExperiment.LJII("app_last_exit_on_publish_lost", new ALambdaS39S2100000_18(strLJFF, netId, abstractC751550TTiLIZ, 2));
            } else {
                if (abstractC751550TTiLIZ instanceof C751560TTj) {
                    CreativeMonitorExperiment.LJII("app_last_exit_on_publish_lost", new ALambdaS39S2100000_18(strLJFF, netId, abstractC751550TTiLIZ, 3));
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final List<PublishCallback> getAllPublishCallback(PublishModel publishModel) {
        boolean z;
        ICloneXService iCloneXServiceLIZ;
        PublishCallback publishCallbackCreatePublishTaskCallback;
        EditContextModel editContextModel = publishModel.getEditModel().getEditContextModel();
        boolean z2 = true;
        if (editContextModel != null && editContextModel.getActivityVideoType() == 96) {
            z = true;
        } else {
            z = false;
        }
        IPublishService iPublishServiceLJJJJIZL = C2268221DjV.LIZ().LJJJJIZL();
        if (z || !C2268221DjV.LIZ().LJLIIIL().LIZIZ(publishModel.getEditModel())) {
            z2 = false;
        }
        iPublishServiceLJJJJIZL.getClass();
        ArrayList arrayList = new ArrayList();
        if (z2) {
            arrayList.add(IOpenplatformService.LIZ.getInstance().LJIIIIZZ());
        }
        arrayList.add(IOpenplatformService.LIZ.getInstance().LIZJ());
        AwemePaasTargetUtilsKt.call(new AObjectS309S0100000_18(arrayList, 0));
        arrayList.add(new PublishStartTriggerCallback());
        arrayList.add(FamiliarTabService.INSTANCE.createPromotePublishCallback());
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICloneXService.class, false);
        if (serviceFromMap != null) {
            iCloneXServiceLIZ = (ICloneXService) serviceFromMap;
        } else {
            iCloneXServiceLIZ = CloneXServiceImpl.LIZ();
        }
        arrayList.add(iCloneXServiceLIZ.createPublishCallback());
        arrayList.add(AddCompilationHelperService.LIZLLL().LIZIZ());
        arrayList.add(LiveOuterService.LLLLLLIL().LLFII());
        IExternalService.Companion companion = IExternalService.Companion;
        arrayList.addAll(companion.getOrDefault().publishService().getOtherPublishCallback(publishModel));
        arrayList.addAll(PhotosService.LIZIZ.LJJIJLIJ(publishModel));
        arrayList.add(C748950TJi.LIZIZ.getPublishCallback());
        arrayList.add(C19512111Fk.LIZIZ.createPublishCallback());
        arrayList.add(C1853500yDx.LIZIZ.LJI());
        arrayList.add(new ComposerPublishCallback());
        PublishCallback publishCallbackLJ = C19391710n2.LIZIZ.LJ();
        if (publishCallbackLJ != null) {
            arrayList.add(publishCallbackLJ);
        }
        IOuterToolsService iOuterToolsService = (IOuterToolsService) ServiceManagerExt.getOrNull(IOuterToolsService.class);
        if (iOuterToolsService != null && (publishCallbackCreatePublishTaskCallback = iOuterToolsService.createPublishTaskCallback()) != null) {
            arrayList.add(publishCallbackCreatePublishTaskCallback);
        }
        Object objLJIIJ = C2252541CzJ.LIZIZ.LJIIJ();
        if (objLJIIJ != null) {
            arrayList.add(objLJIIJ);
        }
        if (companion.getOrDefault().abTestService().enableXBizLocalCheck()) {
            arrayList.add(companion.getOrDefault().draftService().getXBizFragmentPublishMonitor());
        }
        return arrayList;
    }

    @JvmStatic
    public static final String getCoverFilePath(Object obj) {
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        String draftDirFilePath;
        String coverUrl;
        String validVideoCoverPath;
        List<EditVideoSegment> videoList;
        EditVideoSegment editVideoSegment;
        String videoPath;
        String strFirstPath;
        ImageAlbumData imageAlbumData;
        List<ImageEditBean> imageAlbumItems;
        ImageEditBean imageEditBean;
        String videoCoverPath;
        String coverPath;
        String str;
        String str2;
        if (obj == null) {
            INSTANCE.log("PublishScheduler: publishEditModel is null");
            return "";
        }
        if (obj instanceof VideoPublishEditModel) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) obj;
            Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
            if (!videoPublishEditModel.isImageEditMode() || (validVideoCoverPath = videoPublishEditModel.getVideoCoverPath()) == null || !FileUtils.LIZJ(validVideoCoverPath)) {
                if (videoPublishEditModel.isMvThemeVideoType() && (str2 = videoPublishEditModel.mvCreateVideoData.videoCoverImgPath) != null && FileUtils.LIZJ(str2)) {
                    return str2;
                }
                if (videoPublishEditModel.isMultiVideoEdit() && (str = videoPublishEditModel.multiEditVideoRecordData.coverImagePath) != null && FileUtils.LIZJ(str)) {
                    return str;
                }
                if (videoPublishEditModel.isVideoImageMixFastImport() && (coverPath = videoPublishEditModel.getVideoImageMixFastImportData().getCoverPath()) != null && FileUtils.LIZJ(coverPath)) {
                    return coverPath;
                }
                if (videoPublishEditModel.isStaticImageVideo() && (videoCoverPath = videoPublishEditModel.getVideoCoverPath()) != null && FileUtils.LIZJ(videoCoverPath)) {
                    return videoCoverPath;
                }
                validVideoCoverPath = videoPublishEditModel.getValidVideoCoverPath();
                if (validVideoCoverPath == null) {
                    if (videoPublishEditModel.getEditContextModel().isSkipEditExtractCover()) {
                        if (videoPublishEditModel.isImageEditMode() && (imageAlbumData = videoPublishEditModel.getImageAlbumData()) != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null && imageAlbumItems.size() == 1 && (imageEditBean = (ImageEditBean) CollectionsKt___CollectionsKt.firstOrNull((List) imageAlbumItems)) != null && FileUtils.LIZJ(imageEditBean.getEditPath())) {
                            return imageEditBean.getEditPath();
                        }
                        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
                        if (canvasVideoData != null && (strFirstPath = canvasVideoData.firstPath()) != null && FileUtils.LIZJ(strFirstPath)) {
                            return strFirstPath;
                        }
                    }
                    EditPreviewInfo previewInfo = videoPublishEditModel.getPreviewInfo();
                    if (previewInfo == null || (videoList = previewInfo.getVideoList()) == null || (editVideoSegment = (EditVideoSegment) CollectionsKt___CollectionsKt.firstOrNull((List) videoList)) == null || (videoPath = editVideoSegment.getVideoPath()) == null) {
                        return "";
                    }
                    return videoPath;
                }
            }
            return validVideoCoverPath;
        }
        if (obj instanceof CreationData) {
            CreationData creationData = (CreationData) obj;
            Intrinsics.checkNotNullParameter(creationData, "<this>");
            String coverImagePath = creationData.getPublishModel().getCoverImagePath();
            if (coverImagePath != null && coverImagePath.length() > 0) {
                return coverImagePath;
            }
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
            if (infiniPackData != null && (coverUrl = infiniPackData.getCoverUrl()) != null && coverUrl.length() > 0) {
                return coverUrl;
            }
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
            if (infiniPackData2 != null && (originDataList = infiniPackData2.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null && infiniClipOriginalData.getType() == InfiniResourceMode.IMAGE && (draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath()) != null && draftDirFilePath.length() > 0) {
                return draftDirFilePath;
            }
        }
        return "";
    }

    @JvmStatic
    public static final PublishTask cancelPrePublish(String str, String str2) {
        return INSTANCE.syncCancelPrePublish(str, str2);
    }

    private final synchronized PublishTask syncCancelPrePublish(String str, String str2) {
        return realCancelPrePublish(str, str2);
    }

    @JvmStatic
    public static final boolean isPublishing(String str, boolean z) {
        if (C0TTE.LIZ.LJFF() || AutoRetryController.LIZLLL()) {
            return true;
        }
        if (z && prestartPublishTask != null) {
            return true;
        }
        return false;
    }

    private final synchronized void syncPrestartOnePublsihTask(PreStartPublishServiceFrom preStartPublishServiceFrom, PublishModel publishModel) {
        if (!PublishSafeNoticeUtils.LIZIZ(publishModel)) {
            return;
        }
        if (publishModel.getEditModel() instanceof CreationData) {
            realPreStartOneInfiniPublishTask(preStartPublishServiceFrom, publishModel);
        } else {
            realPrestartOnePublsihTask(preStartPublishServiceFrom, publishModel);
        }
    }

    @JvmStatic
    public static final void addCallback(final PublishCallback callback, final String publishId) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishScheduler | addCallback call ");
        sb.append(publishId);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        EXECUTOR.execute(new Runnable() { // from class: X.0TTL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PublishScheduler.addCallback$addCallbackCurrentThread(callback, publishId);
            }
        });
    }

    private final PublishTask realCancelPrePublish(String str, final String str2) {
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishScheduler cancelPrePublish publishid=");
        sb.append(str);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        final PublishTask publishTask = prestartPublishTask;
        prestartPublishTask = null;
        EXECUTOR.execute(new Runnable() { // from class: X.0TTM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PublishTask publishTask2 = publishTask;
                if (publishTask2 != null) {
                    publishTask2.LIZIZ("prepublish_cancel", str2);
                }
            }
        });
        return publishTask;
    }

    @JvmStatic
    public static final void removeCallback(final PublishCallback callback, final String publishId) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishScheduler | removeCallback call ");
        sb.append(publishId);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        EXECUTOR.execute(new Runnable() { // from class: X.0TTG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PublishTask publishTask = PublishScheduler.prestartPublishTask;
                if (publishTask != null) {
                    publishTask.LIZLLL(callback);
                }
                C0TTE c0tte = C0TTE.LIZ;
                String publishId2 = publishId;
                final PublishCallback callback2 = callback;
                ExecutorService executorService = PublishScheduler.EXECUTOR;
                Intrinsics.checkNotNullExpressionValue(executorService, "access$getEXECUTOR$p(...)");
                synchronized (c0tte) {
                    Intrinsics.checkNotNullParameter(publishId2, "publishId");
                    Intrinsics.checkNotNullParameter(callback2, "callback");
                    List<C0TTS> mPublishRecordList = C0TTE.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(mPublishRecordList, "mPublishRecordList");
                    for (final C0TTS c0tts : mPublishRecordList) {
                        if (Intrinsics.areEqual(c0tts.LIZLLL, publishId2)) {
                            executorService.execute(new Runnable() { // from class: X.0TTK
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    PublishTask publishTask2 = c0tts.LJI;
                                    if (publishTask2 != null) {
                                        publishTask2.LIZLLL(callback2);
                                    }
                                }
                            });
                        }
                    }
                }
            }
        });
    }

    public static final void addCallback$addCallbackCurrentThread(final PublishCallback callback, String publishId) {
        String str;
        PublishTask publishTask;
        C0TTS c0tts;
        PublishTask publishTask2 = prestartPublishTask;
        if (publishTask2 != null && (c0tts = publishTask2.d) != null) {
            str = c0tts.LIZLLL;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, publishId)) {
            EXECUTOR.execute(new Runnable() { // from class: X.0TTJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PublishTask publishTask3 = PublishScheduler.prestartPublishTask;
                    if (publishTask3 != null) {
                        publishTask3.LIZ(callback);
                    }
                }
            });
        }
        synchronized (C0TTE.LIZ) {
            Intrinsics.checkNotNullParameter(publishId, "publishId");
            Intrinsics.checkNotNullParameter(callback, "callback");
            List<C0TTS> mPublishRecordList = C0TTE.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(mPublishRecordList, "mPublishRecordList");
            for (C0TTS c0tts2 : mPublishRecordList) {
                if (Intrinsics.areEqual(c0tts2.LIZLLL, publishId) && (publishTask = c0tts2.LJI) != null) {
                    publishTask.LIZ(callback);
                }
            }
        }
    }

    @JvmStatic
    public static final void reportError(String msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishScheduler | ");
        sb.append(msg);
        C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
        if (z && SettingsManager.getInstance().getBooleanValue("enable_debug_error_crash_report", false)) {
            Throwable th = new Throwable();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PublishScheduler|");
            sb2.append(msg);
            String strRelease = StringBuilderCache.release(sb2);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, strRelease);
            return;
        }
        Throwable th2 = new Throwable();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("PublishScheduler|");
        sb3.append(msg);
        String strRelease2 = StringBuilderCache.release(sb3);
        CreativeMonitorExperiment creativeMonitorExperiment2 = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(th2, strRelease2);
    }

    @JvmStatic
    public static final void cancelAndRemovePublish(String creationId, boolean z) {
        boolean z2;
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishScheduler cancelAndRemovePublish creationId:");
        sb.append(creationId);
        sb.append(" isStartNext:");
        sb.append(z);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PublishScheduler cancelAndRemovePublish creationId:");
        sb2.append(creationId);
        sb2.append(" isStartNext:");
        sb2.append(z);
        C03I7.LIZ(StringBuilderCache.release(sb2));
        if (creationId != null && creationId.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            C0TTE c0tte = C0TTE.LIZ;
            ExecutorService EXECUTOR2 = EXECUTOR;
            Intrinsics.checkNotNullExpressionValue(EXECUTOR2, "EXECUTOR");
            synchronized (c0tte) {
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                final ArrayList arrayList = new ArrayList();
                List<C0TTS> mPublishRecordList = C0TTE.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(mPublishRecordList, "mPublishRecordList");
                for (C0TTS c0tts : mPublishRecordList) {
                    if (Intrinsics.areEqual(c0tts.LIZIZ.getCreationId(), creationId) && ((c0tts.LJ instanceof C0TTQ) || (c0tts.LJ instanceof C0TTP) || (c0tts.LJ instanceof C0TTN))) {
                        C545560LLb c545560LLb2 = C545560LLb.LIZJ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ParallelPublish cancelAndRemoveTask id=");
                        sb3.append(c0tts.LIZLLL);
                        c545560LLb2.LJIIJ(StringBuilderCache.release(sb3));
                        Intrinsics.checkNotNull(c0tts);
                        arrayList.add(c0tts);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C0TTE.LIZIZ.remove((C0TTS) it.next());
                }
                if (z) {
                    startCacheTask(false);
                }
                EXECUTOR2.execute(new Runnable() { // from class: X.0TTI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator<T> it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            PublishTask publishTask = ((C0TTS) it2.next()).LJI;
                            if (publishTask != null) {
                                publishTask.LIZIZ("manual_cancel", null);
                            }
                        }
                    }
                });
            }
            return;
        }
        if (z) {
            startCacheTask(false);
        }
    }

    private final void getComposePublishCallback(PublishTask publishTask, PublishModel publishModel) {
        BizData bizData;
        VideoPublishEditModel videoPublishEditModel;
        Creation creation;
        Callback callback;
        PublishCallback publishCallback;
        PublishCallback publishCallback2;
        BizDataCompat bizDataCompat;
        VideoPublishEditModel videoPublishEditModel2;
        Creation creation2;
        BizData bizData2;
        CreationData creationData;
        Creation creation3;
        Callback callback2;
        PublishCallback publishCallback3;
        PublishCallback publishCallback4;
        BizDataCompat bizDataCompat2;
        CreationData creationData2;
        Creation creation4;
        String callbackBusinessId = null;
        if (publishModel.getEditModel() instanceof CreationData) {
            ICallbackService iCallbackServiceCallbackService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().callbackService();
            BaseShortVideoContext editModel = publishModel.getEditModel();
            if ((editModel instanceof CreationData) && (creationData2 = (CreationData) editModel) != null && (creation4 = creationData2.getCreation()) != null) {
                bizData2 = creation4.getBizData();
            } else {
                bizData2 = null;
            }
            if ((bizData2 instanceof BizDataCompat) && (bizDataCompat2 = (BizDataCompat) bizData2) != null) {
                callbackBusinessId = bizDataCompat2.getCallbackBusinessId();
            }
            Callback callback3 = iCallbackServiceCallbackService.getCallback(callbackBusinessId);
            if (callback3 != null && (publishCallback4 = callback3.getPublishCallback()) != null) {
                C545560LLb.LIZJ.LJIIJ("getComposePublishCallback -- ");
                publishTask.LIZ(publishCallback4);
            }
            BaseShortVideoContext editModel2 = publishModel.getEditModel();
            if ((editModel2 instanceof CreationData) && (creationData = (CreationData) editModel2) != null && (creation3 = creationData.getCreation()) != null && (callback2 = creation3.getCallback()) != null && (publishCallback3 = callback2.getPublishCallback()) != null) {
                C545560LLb.LIZJ.LJIIJ("getComposePublishCallback -- ");
                publishTask.LIZ(publishCallback3);
                return;
            }
            return;
        }
        if (!(publishModel.getEditModel() instanceof VideoPublishEditModel)) {
            return;
        }
        ICallbackService iCallbackServiceCallbackService2 = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().callbackService();
        BaseShortVideoContext editModel3 = publishModel.getEditModel();
        if ((editModel3 instanceof VideoPublishEditModel) && (videoPublishEditModel2 = (VideoPublishEditModel) editModel3) != null && (creation2 = videoPublishEditModel2.getCreation()) != null) {
            bizData = creation2.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null) {
            callbackBusinessId = bizDataCompat.getCallbackBusinessId();
        }
        Callback callback4 = iCallbackServiceCallbackService2.getCallback(callbackBusinessId);
        if (callback4 != null && (publishCallback2 = callback4.getPublishCallback()) != null) {
            C545560LLb.LIZJ.LJIIJ("getComposePublishCallback -- ");
            publishTask.LIZ(publishCallback2);
        }
        BaseShortVideoContext editModel4 = publishModel.getEditModel();
        if (!(editModel4 instanceof VideoPublishEditModel) || (videoPublishEditModel = (VideoPublishEditModel) editModel4) == null || (creation = videoPublishEditModel.getCreation()) == null || (callback = creation.getCallback()) == null || (publishCallback = callback.getPublishCallback()) == null) {
            return;
        }
        C545560LLb.LIZJ.LJIIJ("getComposePublishCallback -- ");
        publishTask.LIZ(publishCallback);
    }

    @Deprecated(message = "不维护")
    @JvmStatic
    public static final void prestartOnePublsihTask(PreStartPublishServiceFrom from, Bundle bundle) {
        String str;
        C0TTS c0tts;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (getPublishTaskListSize() == 0) {
            PublishModel publishModelLIZIZ = C749690TMe.LIZIZ(bundle);
            publishModelLIZIZ.setPreTask(true);
            C0TQH c0tqh = new C0TQH(from, RealStartPublishServiceFrom.NOT_START);
            boolean z = ENABLE_ALL_SCHEDULE_ALOG;
            WavePublisherFactory wavePublisherFactory = PUBLISHER_FACTORY;
            ExecutorService EXECUTOR2 = EXECUTOR;
            Intrinsics.checkNotNullExpressionValue(EXECUTOR2, "EXECUTOR");
            prestartPublishTask = new PublishTask(c0tqh, publishModelLIZIZ, z, wavePublisherFactory, EXECUTOR2);
            PublishTask publishTask = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask);
            publishTask.LIZ(new SyncOpenPublishCallback());
            PublishTask publishTask2 = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask2);
            publishTask2.LIZ(new VideoQualityPublishCallback());
            PublishTask publishTask3 = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask3);
            publishTask3.LIZ(new ShortVideoPublishCallback());
            PublishTask publishTask4 = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask4);
            publishTask4.LIZ(new MobPublishCallback());
            PublishTask publishTask5 = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask5);
            publishTask5.LIZ(parallelPublishCallback);
            PublishTask publishTask6 = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask6);
            PublishTask publishTask7 = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask7);
            publishTask6.LIZ(new ForegroundPublishCallback(publishTask7.d));
            for (PublishCallback publishCallback : INSTANCE.getAllPublishCallback(publishModelLIZIZ)) {
                PublishTask publishTask8 = prestartPublishTask;
                Intrinsics.checkNotNull(publishTask8);
                publishTask8.LIZ(publishCallback);
            }
            PublishScheduler publishScheduler = INSTANCE;
            PublishTask publishTask9 = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask9);
            publishScheduler.getComposePublishCallback(publishTask9, publishModelLIZIZ);
            PublishTask publishTask10 = prestartPublishTask;
            if (publishTask10 != null) {
                publishTask10.l = EXECUTOR;
            }
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ParallelPublish  PublishScheduler  prestartOnePublsihTask id=");
            PublishTask publishTask11 = prestartPublishTask;
            if (publishTask11 != null && (c0tts = publishTask11.d) != null) {
                str = c0tts.LIZLLL;
            } else {
                str = null;
            }
            sb.append(str);
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
            PublishTask publishTask12 = prestartPublishTask;
            if (publishTask12 != null) {
                EXECUTOR.execute(publishTask12);
            }
        }
    }

    private final void realPreStartOneInfiniPublishTask(PreStartPublishServiceFrom preStartPublishServiceFrom, PublishModel publishModel) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String str;
        Boolean boolValueOf3;
        C0TTS c0tts;
        if (getPublishTaskListSize() == 0) {
            C0TLZ c0tlz = new C1783510wP4() { // from class: X.0TLZ
                {
                    C740490SuS c740490SuS = C740490SuS.LIZIZ;
                }
            };
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prestartOnePublsihTask, getPublishTaskListSize()==0，isImageEditModel:");
            AwemeDraft draft = publishModel.getDraft();
            Boolean boolValueOf4 = null;
            if (draft != null) {
                boolValueOf = Boolean.valueOf(draft.LLJILJILJ());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append("，can start one preUpload task, ready ====>");
            c0tlz.LJIIJ(StringBuilderCache.release(sb));
            C0TQH c0tqh = new C0TQH(preStartPublishServiceFrom, RealStartPublishServiceFrom.NOT_START);
            boolean z = ENABLE_ALL_SCHEDULE_ALOG;
            WavePublisherFactory wavePublisherFactory = PUBLISHER_FACTORY;
            ExecutorService EXECUTOR2 = EXECUTOR;
            Intrinsics.checkNotNullExpressionValue(EXECUTOR2, "EXECUTOR");
            prestartPublishTask = new InfiniPublishTask(c0tqh, publishModel, z, wavePublisherFactory, EXECUTOR2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("prestartOnePublsihTask, getPublishTaskListSize()==0，isImageEditModel:");
            AwemeDraft draft2 = publishModel.getDraft();
            if (draft2 != null) {
                boolValueOf2 = Boolean.valueOf(draft2.LLJILJILJ());
            } else {
                boolValueOf2 = null;
            }
            sb2.append(boolValueOf2);
            sb2.append("，Build prestartPublishTask success ====>");
            c0tlz.LJIIJ(StringBuilderCache.release(sb2));
            PublishTask publishTask = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask);
            publishTask.LIZ(new InfiniPublishEndingTaskCallback());
            publishTask.LIZ(new SyncOpenPublishCallback());
            publishTask.LIZ(new InfiniVideoQualityPublishCallback());
            publishTask.LIZ(new MobPublishCallback());
            publishTask.LIZ(parallelPublishCallback);
            publishTask.LIZ(new ForegroundPublishCallback(publishTask.d));
            PublishScheduler publishScheduler = INSTANCE;
            PublishTask publishTask2 = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask2);
            publishScheduler.getComposePublishCallback(publishTask2, publishModel);
            Iterator<T> it = publishScheduler.getAllPublishCallback(publishModel).iterator();
            while (it.hasNext()) {
                publishTask.LIZ((PublishCallback) it.next());
            }
            ExecutorService executorService = EXECUTOR;
            publishTask.l = executorService;
            C0TLZ c0tlz2 = new C1783510wP4() { // from class: X.0TLZ
                {
                    C740490SuS c740490SuS = C740490SuS.LIZIZ;
                }
            };
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ParallelPublish  PublishScheduler  prestartOnePublsihTask id=");
            PublishTask publishTask3 = prestartPublishTask;
            if (publishTask3 != null && (c0tts = publishTask3.d) != null) {
                str = c0tts.LIZLLL;
            } else {
                str = null;
            }
            sb3.append(str);
            c0tlz2.LJIIJ(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("prestartOnePublsihTask, getPublishTaskListSize()==0，isImageEditModel:");
            AwemeDraft draft3 = publishModel.getDraft();
            if (draft3 != null) {
                boolValueOf3 = Boolean.valueOf(draft3.LLJILJILJ());
            } else {
                boolValueOf3 = null;
            }
            sb4.append(boolValueOf3);
            sb4.append("，add all callback success ====>");
            c0tlz2.LJIIJ(StringBuilderCache.release(sb4));
            executorService.execute(publishTask);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("prestartOnePublsihTask, getPublishTaskListSize()==0，isImageEditModel:");
            AwemeDraft draft4 = publishModel.getDraft();
            if (draft4 != null) {
                boolValueOf4 = Boolean.valueOf(draft4.LLJILJILJ());
            }
            sb5.append(boolValueOf4);
            sb5.append("，prestartPublishTask execute success ====>");
            c0tlz2.LJIIJ(StringBuilderCache.release(sb5));
        }
    }

    private final void realPrestartOnePublsihTask(PreStartPublishServiceFrom preStartPublishServiceFrom, PublishModel publishModel) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String str;
        Boolean boolValueOf3;
        C0TTS c0tts;
        if (getPublishTaskListSize() == 0) {
            C545560LLb c545560LLb = C545560LLb.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prestartOnePublsihTask, getPublishTaskListSize()==0，isImageEditModel:");
            AwemeDraft draft = publishModel.getDraft();
            Boolean boolValueOf4 = null;
            if (draft != null) {
                boolValueOf = Boolean.valueOf(draft.LLJILJILJ());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append("，can start one preUpload task, ready ====>");
            c545560LLb.LJIIJ(StringBuilderCache.release(sb));
            C0TQH c0tqh = new C0TQH(preStartPublishServiceFrom, RealStartPublishServiceFrom.NOT_START);
            boolean z = ENABLE_ALL_SCHEDULE_ALOG;
            WavePublisherFactory wavePublisherFactory = PUBLISHER_FACTORY;
            ExecutorService EXECUTOR2 = EXECUTOR;
            Intrinsics.checkNotNullExpressionValue(EXECUTOR2, "EXECUTOR");
            prestartPublishTask = new PublishTask(c0tqh, publishModel, z, wavePublisherFactory, EXECUTOR2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("prestartOnePublsihTask, getPublishTaskListSize()==0，isImageEditModel:");
            AwemeDraft draft2 = publishModel.getDraft();
            if (draft2 != null) {
                boolValueOf2 = Boolean.valueOf(draft2.LLJILJILJ());
            } else {
                boolValueOf2 = null;
            }
            sb2.append(boolValueOf2);
            sb2.append("，Build prestartPublishTask success ====>");
            c545560LLb.LJIIJ(StringBuilderCache.release(sb2));
            PublishTask publishTask = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask);
            publishTask.LIZ(new SyncOpenPublishCallback());
            PublishTask publishTask2 = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask2);
            publishTask2.LIZ(new VideoQualityPublishCallback());
            PublishTask publishTask3 = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask3);
            publishTask3.LIZ(new ShortVideoPublishCallback());
            PublishTask publishTask4 = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask4);
            publishTask4.LIZ(new MobPublishCallback());
            PublishTask publishTask5 = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask5);
            publishTask5.LIZ(parallelPublishCallback);
            PublishTask publishTask6 = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask6);
            PublishTask publishTask7 = prestartPublishTask;
            Intrinsics.checkNotNull(publishTask7);
            publishTask6.LIZ(new ForegroundPublishCallback(publishTask7.d));
            for (PublishCallback publishCallback : getAllPublishCallback(publishModel)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("prestartOnePublsihTask prestartPublishTask:");
                sb3.append(prestartPublishTask);
                sb3.append(" it:");
                sb3.append(publishCallback);
                String strRelease = StringBuilderCache.release(sb3);
                C545560LLb.LIZJ.LJIIJ(strRelease);
                if (prestartPublishTask != null && publishCallback != null) {
                    PublishTask publishTask8 = prestartPublishTask;
                    Intrinsics.checkNotNull(publishTask8);
                    publishTask8.LIZ(publishCallback);
                } else {
                    Throwable th = new Throwable(strRelease);
                    CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                    CrashlyticsWrapper.logException(th);
                }
            }
            PublishTask publishTask9 = prestartPublishTask;
            if (publishTask9 != null) {
                INSTANCE.getComposePublishCallback(publishTask9, publishModel);
            }
            PublishTask publishTask10 = prestartPublishTask;
            if (publishTask10 != null) {
                publishTask10.l = EXECUTOR;
            }
            C545560LLb c545560LLb2 = C545560LLb.LIZJ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("ParallelPublish  PublishScheduler  prestartOnePublsihTask id=");
            PublishTask publishTask11 = prestartPublishTask;
            if (publishTask11 != null && (c0tts = publishTask11.d) != null) {
                str = c0tts.LIZLLL;
            } else {
                str = null;
            }
            sb4.append(str);
            c545560LLb2.LJIIJ(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("prestartOnePublsihTask, getPublishTaskListSize()==0，isImageEditModel:");
            AwemeDraft draft3 = publishModel.getDraft();
            if (draft3 != null) {
                boolValueOf3 = Boolean.valueOf(draft3.LLJILJILJ());
            } else {
                boolValueOf3 = null;
            }
            sb5.append(boolValueOf3);
            sb5.append("，add all callback success ====>");
            c545560LLb2.LJIIJ(StringBuilderCache.release(sb5));
            PublishTask publishTask12 = prestartPublishTask;
            if (publishTask12 != null) {
                EXECUTOR.execute(publishTask12);
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("prestartOnePublsihTask, getPublishTaskListSize()==0，isImageEditModel:");
            AwemeDraft draft4 = publishModel.getDraft();
            if (draft4 != null) {
                boolValueOf4 = Boolean.valueOf(draft4.LLJILJILJ());
            }
            sb6.append(boolValueOf4);
            sb6.append("，prestartPublishTask execute success ====>");
            c545560LLb2.LJIIJ(StringBuilderCache.release(sb6));
        }
    }

    @JvmStatic
    public static final String addPublishTask(RealStartPublishServiceFrom from, Bundle bundle, AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        return addPublishTask(from, bundle, awemeDraft, false);
    }

    @JvmStatic
    public static final void prestartOnePublsihTask(PreStartPublishServiceFrom from, PublishModel publishModel, String str) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        C0TF3 c0tf3 = PrePublishHelper.LIZ;
        C0TF3 c0tf32 = PrePublishHelper.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prestartOnePublsihTask: publishData=");
        sb.append(publishModel.getEditModel().hashCode());
        c0tf32.LIZJ(StringBuilderCache.release(sb));
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("prestartOnePublsihTask, isImageEditModel:");
        AwemeDraft draft = publishModel.getDraft();
        if (draft != null) {
            boolValueOf = Boolean.valueOf(draft.LLJILJILJ());
        } else {
            boolValueOf = null;
        }
        sb2.append(boolValueOf);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb2));
        PublishPitayaHelper.LIZ("prestartOnePublsihTask");
        C748350THa c748350THa = C748350THa.LIZJ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("start prePublish success ==>  scene: ");
        sb3.append(str);
        sb3.append(" prePublishType: ");
        sb3.append(publishModel.getPrePublishType());
        sb3.append(" publishType: ");
        sb3.append(publishModel.getPublishType());
        c748350THa.LJIIJ(StringBuilderCache.release(sb3));
        INSTANCE.syncPrestartOnePublsihTask(from, publishModel);
    }

    @JvmStatic
    public static final synchronized String startPreStartTask(final RealStartPublishServiceFrom from, Bundle bundle, AwemeDraft draft) {
        C0TTS c0tts;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(draft, "draft");
        PublishTask publishTask = prestartPublishTask;
        String str = null;
        if (publishTask != null) {
            if (bundle.containsKey("extra_infini_publish_args") && !(publishTask.d.LIZIZ.getEditModel() instanceof CreationData)) {
                C545560LLb.LIZJ.LJIIJ("ParallelPublish startPreStartTask cancel error pre start task 1");
                cancelPrePublish(null, null);
                CreativeMonitorExperiment.LJII("cancel_error_pre_publish_1", new ALambdaS893S0100000_9(publishTask.d.LIZIZ.getEditModel(), 302));
                return "";
            }
            if (bundle.containsKey("extra_video_publish_args") && !(publishTask.d.LIZIZ.getEditModel() instanceof VideoPublishEditModel)) {
                C545560LLb.LIZJ.LJIIJ("ParallelPublish startPreStartTask cancel error pre start task 2");
                cancelPrePublish(null, null);
                CreativeMonitorExperiment.LJII("cancel_error_pre_publish_2", new ALambdaS893S0100000_9(publishTask.d.LIZIZ.getEditModel(), 303));
                return "";
            }
        }
        if (prestartPublishTask != null) {
            final PublishTask publishTask2 = prestartPublishTask;
            prestartPublishTask = null;
            C545560LLb c545560LLb = C545560LLb.LIZJ;
            c545560LLb.LJIIJ("mPublishRecordList  add task  PublishScheduler 297");
            C0TTE c0tte = C0TTE.LIZ;
            Intrinsics.checkNotNull(publishTask2);
            c0tte.LIZ(publishTask2.d);
            final PublishModel publishModelLIZIZ = C749690TMe.LIZIZ(bundle);
            publishModelLIZIZ.setPreTask(true);
            publishModelLIZIZ.setDraft(draft);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ParallelPublish startPreStartTask execute task id=");
            PublishTask publishTask3 = prestartPublishTask;
            if (publishTask3 != null && (c0tts = publishTask3.d) != null) {
                str = c0tts.LIZLLL;
            }
            sb.append(str);
            sb.append(" draft=");
            sb.append(draft.LJJIJIIJI());
            c545560LLb.LJIIJ(StringBuilderCache.release(sb));
            EXECUTOR.execute(new Runnable() { // from class: X.0TQI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PublishModel publishModel = publishModelLIZIZ;
                    PublishTask publishTask4 = publishTask2;
                    RealStartPublishServiceFrom realStartFrom = from;
                    C0TTS c0tts2 = publishTask4.d;
                    C0TQH c0tqh = c0tts2.LIZ;
                    PreStartPublishServiceFrom preStartFrom = c0tqh.LIZ;
                    c0tqh.getClass();
                    Intrinsics.checkNotNullParameter(preStartFrom, "preStartFrom");
                    Intrinsics.checkNotNullParameter(realStartFrom, "realStartFrom");
                    C0TQH c0tqh2 = new C0TQH(preStartFrom, realStartFrom);
                    c0tts2.getClass();
                    c0tts2.LIZ = c0tqh2;
                    C0TTS c0tts3 = publishTask4.d;
                    c0tts3.getClass();
                    Intrinsics.checkNotNullParameter(publishModel, "<set-?>");
                    c0tts3.LIZIZ = publishModel;
                    PublishTask publishTask5 = publishTask2;
                    publishTask5.getClass();
                    C545560LLb c545560LLb2 = C545560LLb.LIZJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PublishTask reStart PublishId:");
                    sb2.append(publishTask5.d.LIZLLL);
                    c545560LLb2.LJIIJ(StringBuilderCache.release(sb2));
                    publishTask5.d.LIZIZ.getEditModel().getPublishSafeModel().setPublishTaskStartTime(Long.valueOf(System.currentTimeMillis()));
                    C0TQJ c0tqj = publishTask5.f;
                    if (c0tqj != null) {
                        c0tqj.reStart();
                    }
                }
            });
            if (publishModelLIZIZ.getEditModel() instanceof VideoPublishEditModel) {
                C745450T5w.LIZ(publishModelLIZIZ, publishTask2.d.LIZLLL, publishTask2);
            }
            return publishTask2.d.LIZLLL;
        }
        return "";
    }

    @JvmStatic
    public static final Bitmap getCover(Object obj, int i, int i2) {
        InfiniPackData infiniPackData;
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        String draftDirFilePath;
        List<EditVideoSegment> videoList;
        EditVideoSegment editVideoSegment;
        String videoPath;
        String strFirstPath;
        ImageAlbumData imageAlbumData;
        List<ImageEditBean> imageAlbumItems;
        ImageEditBean imageEditBean;
        String videoCoverPath;
        String coverPath;
        String str;
        String str2;
        String videoCoverPath2;
        if (obj == null) {
            INSTANCE.log("PublishScheduler: publishEditModel is null");
            return null;
        }
        String str3 = "";
        if (obj instanceof VideoPublishEditModel) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) obj;
            Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
            if (videoPublishEditModel.isImageEditMode() && (videoCoverPath2 = videoPublishEditModel.getVideoCoverPath()) != null && FileUtils.LIZJ(videoCoverPath2)) {
                return C0M8M.LIZ(i, i2, videoCoverPath2);
            }
            if (videoPublishEditModel.isMvThemeVideoType() && (str2 = videoPublishEditModel.mvCreateVideoData.videoCoverImgPath) != null && FileUtils.LIZJ(str2)) {
                return C0M8M.LIZ(i, i2, str2);
            }
            if (videoPublishEditModel.isMultiVideoEdit() && (str = videoPublishEditModel.multiEditVideoRecordData.coverImagePath) != null && FileUtils.LIZJ(str)) {
                return C0M8M.LIZ(i, i2, str);
            }
            if (videoPublishEditModel.isVideoImageMixFastImport() && (coverPath = videoPublishEditModel.getVideoImageMixFastImportData().getCoverPath()) != null && FileUtils.LIZJ(coverPath)) {
                return C0M8M.LIZ(i, i2, coverPath);
            }
            if (videoPublishEditModel.isStaticImageVideo() && (videoCoverPath = videoPublishEditModel.getVideoCoverPath()) != null && FileUtils.LIZJ(videoCoverPath)) {
                return C0M8M.LIZ(i, i2, videoCoverPath);
            }
            String validVideoCoverPath = videoPublishEditModel.getValidVideoCoverPath();
            if (validVideoCoverPath != null) {
                return C0M8M.LIZ(i, i2, validVideoCoverPath);
            }
            if (videoPublishEditModel.getEditContextModel().isSkipEditExtractCover()) {
                if (videoPublishEditModel.isImageEditMode() && (imageAlbumData = videoPublishEditModel.getImageAlbumData()) != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null && imageAlbumItems.size() == 1 && (imageEditBean = (ImageEditBean) CollectionsKt___CollectionsKt.firstOrNull((List) imageAlbumItems)) != null && FileUtils.LIZJ(imageEditBean.getEditPath())) {
                    return C0M8M.LIZ(i, i2, imageEditBean.getEditPath());
                }
                CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
                if (canvasVideoData != null && (strFirstPath = canvasVideoData.firstPath()) != null && FileUtils.LIZJ(strFirstPath)) {
                    return C0M8M.LIZ(i, i2, strFirstPath);
                }
            }
            EditPreviewInfo previewInfo = videoPublishEditModel.getPreviewInfo();
            if (previewInfo != null && (videoList = previewInfo.getVideoList()) != null && (editVideoSegment = (EditVideoSegment) CollectionsKt___CollectionsKt.firstOrNull((List) videoList)) != null && (videoPath = editVideoSegment.getVideoPath()) != null) {
                str3 = videoPath;
            }
            if (C756260Ten.LIZIZ == null) {
                C756260Ten.LIZIZ = new C756260Ten();
            }
            C756260Ten.LIZIZ.getClass();
            return ThumbnailUtils.extractThumbnail(ThumbnailUtils.createVideoThumbnail(str3, 1), i, i2, 2);
        }
        if (!(obj instanceof CreationData)) {
            return null;
        }
        CreationData creationData = (CreationData) obj;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String coverImagePath = creationData.getPublishModel().getCoverImagePath();
        if ((coverImagePath != null && coverImagePath.length() > 0) || ((infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) != null && (coverImagePath = infiniPackData.getCoverUrl()) != null && coverImagePath.length() > 0)) {
            str3 = coverImagePath;
        } else {
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
            if (infiniPackData2 != null && (originDataList = infiniPackData2.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null && infiniClipOriginalData.getType() == InfiniResourceMode.IMAGE && (draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath()) != null && draftDirFilePath.length() > 0) {
                str3 = draftDirFilePath;
            }
        }
        if (TextUtils.isEmpty(str3)) {
            return null;
        }
        return C0M8M.LIZ(i, i2, str3);
    }

    @JvmStatic
    public static final synchronized String addPublishTask(RealStartPublishServiceFrom from, Bundle bundle, AwemeDraft awemeDraft, boolean z) {
        String strAddNormalPublishTask;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        if (CreativeLoginDSLKt.LJIIIIZZ() && PublishFailOpt.LIZ().getNoLoginOpt()) {
            return "";
        }
        C545560LLb.LIZJ.LJIIJ("PublishScheduler addPublishTask");
        PublishModel publishModelLIZIZ = C749690TMe.LIZIZ(bundle);
        if (publishModelLIZIZ.getEditModel() instanceof CreationData) {
            strAddNormalPublishTask = INSTANCE.addInfiniPublishTask(from, publishModelLIZIZ, awemeDraft, z);
        } else {
            strAddNormalPublishTask = INSTANCE.addNormalPublishTask(from, publishModelLIZIZ, awemeDraft, z);
        }
        return strAddNormalPublishTask;
    }

    private final String addInfiniPublishTask(RealStartPublishServiceFrom realStartPublishServiceFrom, PublishModel publishModel, AwemeDraft awemeDraft, boolean z) {
        publishModel.setDraft(awemeDraft);
        C0TQH c0tqh = new C0TQH(PreStartPublishServiceFrom.NOT_START, realStartPublishServiceFrom);
        boolean z2 = ENABLE_ALL_SCHEDULE_ALOG;
        WavePublisherFactory wavePublisherFactory = PUBLISHER_FACTORY;
        ExecutorService EXECUTOR2 = EXECUTOR;
        Intrinsics.checkNotNullExpressionValue(EXECUTOR2, "EXECUTOR");
        InfiniPublishTask infiniPublishTask = new InfiniPublishTask(c0tqh, publishModel, z2, wavePublisherFactory, EXECUTOR2);
        infiniPublishTask.LIZ(new SyncOpenPublishCallback());
        infiniPublishTask.LIZ(new InfiniVideoQualityPublishCallback());
        infiniPublishTask.LIZ(new InfiniPublishEndingTaskCallback());
        infiniPublishTask.LIZ(new MobPublishCallback());
        infiniPublishTask.LIZ(parallelPublishCallback);
        infiniPublishTask.LIZ(new ForegroundPublishCallback(infiniPublishTask.d));
        getComposePublishCallback(infiniPublishTask, publishModel);
        Iterator<T> it = getAllPublishCallback(publishModel).iterator();
        while (it.hasNext()) {
            infiniPublishTask.LIZ((PublishCallback) it.next());
        }
        infiniPublishTask.l = EXECUTOR;
        if (z) {
            C0TTE c0tte = C0TTE.LIZ;
            C0TTS record = infiniPublishTask.d;
            synchronized (c0tte) {
                Intrinsics.checkNotNullParameter(record, "record");
                C0TTE.LIZIZ.add(0, record);
            }
        } else {
            C0TTE.LIZ.LIZ(infiniPublishTask.d);
        }
        return infiniPublishTask.d.LIZLLL;
    }

    private final String addNormalPublishTask(RealStartPublishServiceFrom realStartPublishServiceFrom, PublishModel publishModel, AwemeDraft awemeDraft, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addNormalPublishTask insertFirst: ");
        sb.append(z);
        C03I7.LIZ(StringBuilderCache.release(sb));
        if (publishModel.getEditModel() instanceof VideoPublishEditModel) {
            C545560LLb c545560LLb = C545560LLb.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ShortVideoPublishCallback delete.sTmpDir=");
            String str = C1FEY.LIZIZ;
            sb2.append(str);
            c545560LLb.LJIIJ(StringBuilderCache.release(sb2));
            String str2 = C0S7X.LIZ;
            if (FileUtils.LIZJ(str)) {
                FileUtils.LJIJ(str);
            }
        }
        publishModel.setDraft(awemeDraft);
        AwemeDraft draft = publishModel.getDraft();
        if (draft != null) {
            VideoPublishEditModel videoPublishEditModelLJJJI = C2268221DjV.LIZ().LJIIZILJ().LJJJI(draft, (VideoPublishEditModel) publishModel.getEditModel(), "PublishTask");
            if (C2268221DjV.LIZ().LJIIZILJ().LJJJJ(videoPublishEditModelLJJJI, false)) {
                C2268221DjV.LIZ().LJIIZILJ().LJJJJI(C765500Tth.LIZIZ(), videoPublishEditModelLJJJI);
            }
            publishModel.setEditModel(C428310Gk6.LIZ(videoPublishEditModelLJJJI));
            String creationId = videoPublishEditModelLJJJI.getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = "";
            }
            publishModel.setCreationId(creationId);
            C545560LLb c545560LLb2 = C545560LLb.LIZJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("PublishScheduler addPublishTask editModel=");
            sb3.append(publishModel.getEditModel());
            c545560LLb2.LJIIJ(StringBuilderCache.release(sb3));
        }
        C0TQH c0tqh = new C0TQH(PreStartPublishServiceFrom.NOT_START, realStartPublishServiceFrom);
        boolean z2 = ENABLE_ALL_SCHEDULE_ALOG;
        WavePublisherFactory wavePublisherFactory = PUBLISHER_FACTORY;
        ExecutorService EXECUTOR2 = EXECUTOR;
        Intrinsics.checkNotNullExpressionValue(EXECUTOR2, "EXECUTOR");
        PublishTask publishTask = new PublishTask(c0tqh, publishModel, z2, wavePublisherFactory, EXECUTOR2);
        publishTask.LIZ(new SyncOpenPublishCallback());
        publishTask.LIZ(new VideoQualityPublishCallback());
        publishTask.LIZ(new ShortVideoPublishCallback());
        publishTask.LIZ(new MobPublishCallback());
        publishTask.LIZ(parallelPublishCallback);
        publishTask.LIZ(new ForegroundPublishCallback(publishTask.d));
        getComposePublishCallback(publishTask, publishModel);
        Iterator<T> it = getAllPublishCallback(publishModel).iterator();
        while (it.hasNext()) {
            publishTask.LIZ((PublishCallback) it.next());
        }
        publishTask.l = EXECUTOR;
        C545560LLb c545560LLb3 = C545560LLb.LIZJ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("ParallelPublish  PublishScheduler  addPublishTask id=");
        sb4.append(publishTask.d.LIZLLL);
        c545560LLb3.LJIIJ(StringBuilderCache.release(sb4));
        if (z) {
            C0TTE c0tte = C0TTE.LIZ;
            C0TTS record = publishTask.d;
            synchronized (c0tte) {
                Intrinsics.checkNotNullParameter(record, "record");
                C0TTE.LIZIZ.add(0, record);
            }
            if (publishModel.getEditModel() instanceof VideoPublishEditModel) {
                C745450T5w.LIZ(publishModel, publishTask.d.LIZLLL, publishTask);
            }
        } else {
            C0TTE.LIZ.LIZ(publishTask.d);
            if (publishModel.getEditModel() instanceof VideoPublishEditModel) {
                C745450T5w.LIZ(publishModel, publishTask.d.LIZLLL, publishTask);
            }
        }
        return publishTask.d.LIZLLL;
    }
}
