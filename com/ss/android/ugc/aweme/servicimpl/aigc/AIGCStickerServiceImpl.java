package com.ss.android.ugc.aweme.servicimpl.aigc;

import X.C0GE0;
import X.C0HQ8;
import X.C0JX2;
import X.C1FZZ;
import X.C1G59;
import X.C2268221DjV;
import X.C2313031FZa;
import X.C2313071FZe;
import X.C2313081FZf;
import X.InterfaceC21600519Yq;
import X.InterfaceC2313101FZh;
import X.InterfaceC535770Kt2;
import X.InterfaceC701520RWx;
import Y.AActionS601S0100000_42;
import Y.AConsumerS137S0100000_50;
import android.app.Activity;
import android.content.Intent;
import bytekn.foundation.logger.Log;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.AIGCStickerTaskProgressMockValue;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeServiceImpl;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.servicimpl.aigc.AIGCDownloader;
import com.ss.android.ugc.aweme.servicimpl.aigc.AIGCStickerRequestApi;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncAIEffectUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS106S1300000_50;
import kotlin.jvm.internal.ALambdaS130S1200000_50;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS174S1200000_50;
import kotlin.jvm.internal.ALambdaS224S1100000_50;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes47.dex */
public final class AIGCStickerServiceImpl implements C0JX2 {
    public static final AIGCStickerServiceImpl LIZ = new AIGCStickerServiceImpl();
    public static final CompositeDisposable LIZIZ = new CompositeDisposable();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(523));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(441));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(738));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(522));

    @Override // X.C0JX2
    public final String getCurrentAIGCTaskId() {
        return C2313031FZa.LJ();
    }

    @Override // X.C0JX2
    public final void dispose() {
        CompositeDisposable compositeDisposable = LIZIZ;
        if (!compositeDisposable.isDisposed()) {
            compositeDisposable.dispose();
        }
    }

    @Override // X.C0JX2
    public final InterfaceC21600519Yq getAigcStickerMobService() {
        return (InterfaceC21600519Yq) LIZLLL.getValue();
    }

    @Override // X.C0JX2
    public final InterfaceC535770Kt2 getLoadingActivityService() {
        return (InterfaceC535770Kt2) LIZJ.getValue();
    }

    @Override // X.C0JX2
    public final void initConnection() {
        if (!AvOutsideServiceImpl.LIZ().abTestService().abAsyncAIGCSticker()) {
            return;
        }
        C1FZZ c1fzz = C1FZZ.a;
        WsChannelBridgeService wsChannelBridgeServiceCreateWsChannelBridgeServicebyMonsterPlugin = WsChannelBridgeServiceImpl.createWsChannelBridgeServicebyMonsterPlugin(false);
        C1FZZ.b = wsChannelBridgeServiceCreateWsChannelBridgeServicebyMonsterPlugin;
        if (wsChannelBridgeServiceCreateWsChannelBridgeServicebyMonsterPlugin != null) {
            wsChannelBridgeServiceCreateWsChannelBridgeServicebyMonsterPlugin.registerDataReceiveListenerForTargetData(new PsmIdentifier(20010, 2), c1fzz);
        }
        WsChannelBridgeService wsChannelBridgeService = C1FZZ.b;
        if (wsChannelBridgeService != null) {
            wsChannelBridgeService.registerConnectStateListener(c1fzz);
        }
    }

    @Override // X.C0JX2
    public final String getAIGCDraftId(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return C2313031FZa.LIZIZ(taskId);
    }

    @Override // X.C0JX2
    public final int getAIGCTaskStatus(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return C2313031FZa.LIZJ(taskId);
    }

    public static void LIZ(String str) {
        if (C0HQ8.LJIILL(str)) {
            C1G59.LJIILIIL(C0GE0.LIZIZ, "clear aigc file");
            C0HQ8.LJII(str);
        }
    }

    public static void LIZJ(AIGCStickerModel aIGCStickerModel) {
        Keva keva = C2313031FZa.LIZ;
        C2313031FZa.LJII(aIGCStickerModel.getTaskId(), -1);
        AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
        AsyncAIEffectUtils.LJ(aIGCStickerModel, null);
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            validTopActivity = ActivityStack.getResumedActivity();
        }
        if (validTopActivity != null) {
            C2268221DjV.LIZ().LJJLIIIJJI();
            AIGCDraftServiceImpl.LIZ.buildDraft(validTopActivity, aIGCStickerModel, null, null, null);
        }
    }

    @Override // X.C0JX2
    public final String getAIGCTaskIdBy(String draftId) {
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Keva keva = C2313031FZa.LIZ;
        Keva keva2 = C2313031FZa.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigc_sticker_draft_to_task_");
        sb.append(draftId);
        sb.append('_');
        sb.append(C2313031FZa.LJFF());
        String string = keva2.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.C0JX2
    public final int getAIGCTaskProgress(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Keva keva = C2313031FZa.LIZ;
        Keva keva2 = C2313031FZa.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigc_sticker_task_progress_");
        sb.append(taskId);
        sb.append('_');
        sb.append(C2313031FZa.LJFF());
        return keva2.getInt(StringBuilderCache.release(sb), 0);
    }

    @Override // X.C0JX2
    public final void setAIGCTaskStatus(String taskId, int i) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        C2313031FZa.LJII(taskId, i);
    }

    @Override // X.C0JX2
    public final Disposable calculateProgress(final String taskId, final Function1<? super Integer, Unit> progressCallback) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        final int aIGCTaskProgress = getAIGCTaskProgress(taskId);
        long jIntValue = ((Number) AIGCStickerTaskProgressMockValue.LIZ.getValue()).intValue();
        final Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aigc.AIGCStickerServiceImpl.calculateProgress.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                progressCallback.invoke(Integer.valueOf(num.intValue()));
                return Unit.INSTANCE;
            }
        };
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aigc.AIGCStickerServiceImpl.calculateProgress.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                progressCallback.invoke(99);
                return Unit.INSTANCE;
            }
        };
        final double d = 100.0d / jIntValue;
        Disposable disposableSubscribe = Observable.interval(1L, TimeUnit.SECONDS).take(jIntValue).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS137S0100000_50((Function1) new Function1<Long, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aigc.AIGCStickerServiceImpl$mockProgress$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                int iMin = Math.min(99, (int) (aIGCTaskProgress + (l.longValue() * d)));
                Keva keva = C2313031FZa.LIZ;
                C2313031FZa.LJI(iMin, taskId);
                function1.invoke(Integer.valueOf(iMin));
                return Unit.INSTANCE;
            }
        }, 42), new AConsumerS137S0100000_50((Function1) new ALambdaS144S1100000_19(taskId, (String) function0, (Function0<Unit>) 26), 42), new AActionS601S0100000_42(function0, 8));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // X.C0JX2
    public final void queryAIGCTask(String str, Function1<? super Boolean, Unit> callback) {
        AwemeDraft awemeDraftQueryDraft;
        AwemeDraftModel awemeDraftModelLJJIJ;
        AIGCStickerModel aigcStickerModel;
        Long createdTime;
        AIGCStickerModel aigcStickerModel2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!AvOutsideServiceImpl.LIZ().abTestService().abAsyncAIGCSticker()) {
            callback.invoke(Boolean.FALSE);
            return;
        }
        if (str == null) {
            callback.invoke(Boolean.FALSE);
            return;
        }
        int iLIZJ = C2313031FZa.LIZJ(str);
        if (iLIZJ != -1) {
            if (iLIZJ != 1) {
                if (iLIZJ != 3) {
                    if (iLIZJ != 4) {
                        C0GE0 c0ge0 = C0GE0.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("query task status: ");
                        sb.append(C2313031FZa.LIZJ(str));
                        C1G59.LJIILIIL(c0ge0, StringBuilderCache.release(sb));
                        callback.invoke(Boolean.FALSE);
                        return;
                    }
                } else {
                    C1G59.LJIILIIL(C0GE0.LIZIZ, "query task status: COMPLETE");
                    callback.invoke(Boolean.TRUE);
                    return;
                }
            } else {
                AIGCStickerModel aIGCStickerModel = null;
                IAVDraftService iAVDraftServiceDraftService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService();
                if (iAVDraftServiceDraftService != null) {
                    awemeDraftQueryDraft = iAVDraftServiceDraftService.queryDraft(1, C2313031FZa.LIZIZ(str));
                    if (awemeDraftQueryDraft != null && (awemeDraftModelLJJIJ = awemeDraftQueryDraft.LJJIJ()) != null && (aigcStickerModel = awemeDraftModelLJJIJ.getAigcStickerModel()) != null && (createdTime = aigcStickerModel.getCreatedTime()) != null) {
                        long jLongValue = createdTime.longValue();
                        if (jLongValue > 0 && System.currentTimeMillis() - jLongValue > ((Number) LJ.getValue()).longValue()) {
                            C1G59.LJIILIIL(C0GE0.LIZIZ, "aigc task time exceed");
                            InterfaceC21600519Yq aigcStickerMobService = LIZ.getAigcStickerMobService();
                            AwemeDraftModel awemeDraftModelLJJIJ2 = awemeDraftQueryDraft.LJJIJ();
                            if (awemeDraftModelLJJIJ2 != null && (aigcStickerModel2 = awemeDraftModelLJJIJ2.getAigcStickerModel()) != null) {
                                aigcStickerModel2.setErrorCode(-100000);
                                aigcStickerModel2.setErrorMsg("aigc task time exceed");
                                aIGCStickerModel = aigcStickerModel2;
                            }
                            aigcStickerMobService.LIZJ(true, 2, aIGCStickerModel);
                            LIZJ(new AIGCStickerModel(str, -1, C2313031FZa.LIZIZ(str), null, null, -100000, "aigc task time exceed", null, null, null, null, null));
                            C2313031FZa.LIZ(str);
                            callback.invoke(Boolean.FALSE);
                            return;
                        }
                    }
                } else {
                    awemeDraftQueryDraft = null;
                }
                C1G59.LJIILIIL(C0GE0.LIZIZ, "start query task");
                LIZIZ.add(((AIGCStickerRequestApi.InterfaceC0367AIGCStickerRequestApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), AIGCStickerRequestApi.InterfaceC0367AIGCStickerRequestApi.class, 1404, null)).queryCompileResult(str, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS130S1200000_50(str, (String) awemeDraftQueryDraft, (AwemeDraft) callback, (Function1<? super Boolean, Unit>) 5), 42), new AConsumerS137S0100000_50((Function1) new ALambdaS522S0200000_50(awemeDraftQueryDraft, (AwemeDraft) callback, (Function1<? super Boolean, Unit>) 49), 42)));
                return;
            }
        }
        C0GE0 c0ge02 = C0GE0.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("query task status: ");
        sb2.append(C2313031FZa.LIZJ(str));
        C1G59.LJIILIIL(c0ge02, StringBuilderCache.release(sb2));
        C2313031FZa.LIZ(str);
        callback.invoke(Boolean.FALSE);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.android.ugc.aweme.servicimpl.aigc.AIGCStickerServiceImpl$download$1] */
    public static void LIZIZ(final String taskId, Video video, final boolean z, final Function1 function1) {
        String str;
        String uri;
        String str2;
        List<String> urlList;
        UrlModel cover;
        List<String> urlList2;
        List<String> listEmptyList;
        List<String> listEmptyList2;
        List<String> urlList3;
        List<String> urlList4;
        final AIGCDownloader aIGCDownloader = (AIGCDownloader) LJFF.getValue();
        final ?? r2 = new InterfaceC2313101FZh() { // from class: com.ss.android.ugc.aweme.servicimpl.aigc.AIGCStickerServiceImpl$download$1
            @Override // X.InterfaceC2313101FZh
            public final void LIZ(AIGCStickerModel errorModel, String dir) {
                Function1<Boolean, Unit> function12;
                Intrinsics.checkNotNullParameter(errorModel, "errorModel");
                Intrinsics.checkNotNullParameter(dir, "dir");
                C1G59.LJIILIIL(C0GE0.LIZIZ, "download failed");
                AIGCStickerServiceImpl aIGCStickerServiceImpl = AIGCStickerServiceImpl.LIZ;
                AIGCStickerServiceImpl.LIZJ(errorModel);
                AIGCStickerServiceImpl.LIZ(dir);
                if (z && (function12 = function1) != null) {
                    function12.invoke(Boolean.FALSE);
                }
            }

            @Override // X.InterfaceC2313101FZh
            public final void LIZIZ(final AIGCStickerModel aigcModel, final String dir) {
                Intrinsics.checkNotNullParameter(aigcModel, "aigcModel");
                Intrinsics.checkNotNullParameter(dir, "dir");
                final Activity validTopActivity = ActivityStack.getValidTopActivity();
                if (validTopActivity == null) {
                    validTopActivity = ActivityStack.getResumedActivity();
                }
                if (validTopActivity == null) {
                    return;
                }
                Keva keva = C2313031FZa.LIZ;
                C2313031FZa.LJII(taskId, 3);
                if (z) {
                    C1G59.LJIILIIL(C0GE0.LIZIZ, "query task download success");
                    C2268221DjV.LIZ().LJJLIIIJJI();
                    AIGCDraftServiceImpl aIGCDraftServiceImpl = AIGCDraftServiceImpl.LIZ;
                    AIGCStickerModel aIGCStickerModelLIZ = C2313071FZe.LIZ(aigcModel);
                    aIGCStickerModelLIZ.setFinalGenerator("generate_feed_card");
                    aIGCDraftServiceImpl.buildDraft(validTopActivity, aIGCStickerModelLIZ, null, new ALambdaS137S1000000_50(dir, 46), null);
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                        return;
                    }
                    return;
                }
                if (C2268221DjV.LIZ().LJIILLIIL().isRecording()) {
                    AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
                    AsyncAIEffectUtils.LJ(aigcModel, new InterfaceC701520RWx() { // from class: X.1FZg
                        @Override // X.InterfaceC701520RWx
                        public final void LIZ(boolean z2) {
                            C1G59.LJIILIIL(C0GE0.LIZIZ, "download success，record jump to edit");
                            if (z2) {
                                C2268221DjV.LIZ().LJJLIIIJJI();
                                AIGCDraftServiceImpl aIGCDraftServiceImpl2 = AIGCDraftServiceImpl.LIZ;
                                Activity activity = validTopActivity;
                                AIGCStickerModel aIGCStickerModel = aigcModel;
                                aIGCDraftServiceImpl2.buildDraft(activity, aIGCStickerModel, null, new ALambdaS106S1300000_50(aIGCDraftServiceImpl2, aIGCStickerModel, dir, activity, 2), null);
                                return;
                            }
                            C2268221DjV.LIZ().LJJLIIIJJI();
                            AIGCDraftServiceImpl aIGCDraftServiceImpl3 = AIGCDraftServiceImpl.LIZ;
                            Activity activity2 = validTopActivity;
                            AIGCStickerModel aIGCStickerModel2 = aigcModel;
                            aIGCDraftServiceImpl3.buildDraft(activity2, aIGCStickerModel2, null, new ALambdaS174S1200000_50(aIGCDraftServiceImpl3, aIGCStickerModel2, dir, 18), null);
                        }
                    });
                } else {
                    if (!C2313071FZe.LJ(aigcModel)) {
                        return;
                    }
                    C1G59.LJIILIIL(C0GE0.LIZIZ, "download success， inner push");
                    C2268221DjV.LIZ().LJJLIIIJJI();
                    AIGCDraftServiceImpl aIGCDraftServiceImpl2 = AIGCDraftServiceImpl.LIZ;
                    AIGCStickerModel aIGCStickerModelLIZ2 = C2313071FZe.LIZ(aigcModel);
                    aIGCStickerModelLIZ2.setFinalGenerator("generate_push");
                    aIGCDraftServiceImpl2.buildDraft(validTopActivity, aIGCStickerModelLIZ2, null, new ALambdaS106S1300000_50(aIGCDraftServiceImpl2, validTopActivity, aigcModel, dir, 3), null);
                }
            }
        };
        aIGCDownloader.getClass();
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        VideoUrlModel playAddr = video.getPlayAddr();
        String uri2 = null;
        if (playAddr != null && (urlList4 = playAddr.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList4);
        } else {
            str = null;
        }
        VideoUrlModel playAddr2 = video.getPlayAddr();
        if (playAddr2 != null) {
            uri = playAddr2.getUri();
        } else {
            uri = null;
        }
        UrlModel cover2 = video.getCover();
        if (cover2 != null && (urlList3 = cover2.getUrlList()) != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList3);
        } else {
            str2 = null;
        }
        UrlModel cover3 = video.getCover();
        if (cover3 != null) {
            uri2 = cover3.getUri();
        }
        if (str != null && uri != null && str2 != null && uri2 != null) {
            VideoUrlModel playAddr3 = video.getPlayAddr();
            if (playAddr3 != null && (urlList = playAddr3.getUrlList()) != null && (!urlList.isEmpty()) && (cover = video.getCover()) != null && (urlList2 = cover.getUrlList()) != null && (!urlList2.isEmpty())) {
                if (urlList.size() > 1) {
                    listEmptyList = urlList.subList(1, urlList.size());
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (urlList2.size() > 1) {
                    listEmptyList2 = urlList2.subList(1, urlList2.size());
                } else {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("videoUrlList=");
                sb.append((String) CollectionsKt___CollectionsKt.first((List) urlList));
                log.d("syzzzz", StringBuilderCache.release(sb));
                String strHexDigest = Md5Utils.hexDigest(uri);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(AIGCDownloader.LIZIZ);
                sb2.append(strHexDigest);
                sb2.append('/');
                String strRelease = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strHexDigest);
                sb3.append(".mp4");
                String strRelease2 = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(Md5Utils.hexDigest(uri2));
                sb4.append(".png");
                final C2313081FZf c2313081FZf = new C2313081FZf(taskId, strRelease, strRelease2, str, listEmptyList, StringBuilderCache.release(sb4), str2, listEmptyList2, jCurrentTimeMillis);
                AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(c2313081FZf.LIZLLL);
                absDownloadTaskWith.name(c2313081FZf.LIZJ);
                absDownloadTaskWith.retryCount(3);
                absDownloadTaskWith.LJJIJIIJIL = 3;
                absDownloadTaskWith.savePath(c2313081FZf.LIZIZ);
                absDownloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.1FZb
                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onProgress(DownloadInfo downloadInfo) {
                        super.onProgress(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onStart(DownloadInfo downloadInfo) {
                        super.onStart(downloadInfo);
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(c2313081FZf.LIZIZ);
                        sb5.append(c2313081FZf.LIZJ);
                        if (new File(StringBuilderCache.release(sb5)).length() == 0) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("aigc video download file size == 0: ");
                            sb6.append(c2313081FZf.LIZLLL);
                            CreativeMonitorExperiment.LIZLLL(new Exception(StringBuilderCache.release(sb6)), 2, null);
                            InterfaceC21600519Yq interfaceC21600519YqLIZ = aIGCDownloader.LIZ();
                            C2313081FZf c2313081FZf2 = c2313081FZf;
                            interfaceC21600519YqLIZ.LJII(c2313081FZf2.LIZ, c2313081FZf2.LJIIIIZZ, false, -100001, "download success but file size is 0");
                            return;
                        }
                        final AIGCDownloader aIGCDownloader2 = aIGCDownloader;
                        final C2313081FZf c2313081FZf3 = c2313081FZf;
                        final InterfaceC2313101FZh interfaceC2313101FZh = r2;
                        aIGCDownloader2.getClass();
                        AbsDownloadTask absDownloadTaskWith2 = DownloadServiceManager.INSTANCE.getDownloadService().with(c2313081FZf3.LJI);
                        absDownloadTaskWith2.name(c2313081FZf3.LJFF);
                        absDownloadTaskWith2.retryCount(3);
                        absDownloadTaskWith2.LJJIJIIJIL = 3;
                        absDownloadTaskWith2.savePath(c2313081FZf3.LIZIZ);
                        absDownloadTaskWith2.subThreadListener(new AbsDownloadListener() { // from class: X.1FZc
                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onProgress(DownloadInfo downloadInfo2) {
                                super.onProgress(downloadInfo2);
                            }

                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onStart(DownloadInfo downloadInfo2) {
                                super.onStart(downloadInfo2);
                            }

                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onSuccessed(DownloadInfo downloadInfo2) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append(c2313081FZf3.LIZIZ);
                                sb7.append(c2313081FZf3.LJFF);
                                if (new File(StringBuilderCache.release(sb7)).length() == 0) {
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("aigc image download file size == 0: ");
                                    sb8.append(c2313081FZf3.LJI);
                                    CreativeMonitorExperiment.LIZLLL(new Exception(StringBuilderCache.release(sb8)), 2, null);
                                    InterfaceC21600519Yq interfaceC21600519YqLIZ2 = aIGCDownloader2.LIZ();
                                    C2313081FZf c2313081FZf4 = c2313081FZf3;
                                    interfaceC21600519YqLIZ2.LJII(c2313081FZf4.LIZ, c2313081FZf4.LJIIIIZZ, false, -100001, "download success but file size is 0");
                                    return;
                                }
                                String str3 = c2313081FZf3.LIZ;
                                String strLIZIZ = C2313031FZa.LIZIZ(str3);
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append(c2313081FZf3.LIZIZ);
                                sb9.append(c2313081FZf3.LIZJ);
                                String strRelease3 = StringBuilderCache.release(sb9);
                                StringBuilder sb10 = StringBuilderCache.get();
                                sb10.append(c2313081FZf3.LIZIZ);
                                sb10.append(c2313081FZf3.LJFF);
                                AIGCStickerModel aIGCStickerModel = new AIGCStickerModel(str3, 3, strLIZIZ, strRelease3, StringBuilderCache.release(sb10), null, null, null, null, null, null, null);
                                InterfaceC21600519Yq interfaceC21600519YqLIZ3 = aIGCDownloader2.LIZ();
                                C2313081FZf c2313081FZf5 = c2313081FZf3;
                                interfaceC21600519YqLIZ3.LJII(c2313081FZf5.LIZ, c2313081FZf5.LJIIIIZZ, true, null, null);
                                InterfaceC2313101FZh interfaceC2313101FZh2 = interfaceC2313101FZh;
                                AIGCDownloader aIGCDownloader3 = aIGCDownloader2;
                                String strSubstring = c2313081FZf3.LIZIZ;
                                aIGCDownloader3.getClass();
                                if (StringsKt__StringsJVMKt.endsWith$default(strSubstring, "/", false, 2, null)) {
                                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                }
                                interfaceC2313101FZh2.LIZIZ(aIGCStickerModel, strSubstring);
                            }

                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onFailed(DownloadInfo downloadInfo2, BaseException baseException) {
                                String message;
                                String message2;
                                super.onFailed(downloadInfo2, baseException);
                                InterfaceC21600519Yq interfaceC21600519YqLIZ2 = aIGCDownloader2.LIZ();
                                C2313081FZf c2313081FZf4 = c2313081FZf3;
                                String str3 = c2313081FZf4.LIZ;
                                long j = c2313081FZf4.LJIIIIZZ;
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("download image failed, error:");
                                if (baseException != null) {
                                    message = baseException.getMessage();
                                } else {
                                    message = null;
                                }
                                sb7.append(message);
                                interfaceC21600519YqLIZ2.LJII(str3, j, false, -100002, StringBuilderCache.release(sb7));
                                String str4 = c2313081FZf3.LIZ;
                                String strLIZIZ = C2313031FZa.LIZIZ(str4);
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("download image failed, error:");
                                if (baseException != null) {
                                    message2 = baseException.getMessage();
                                } else {
                                    message2 = null;
                                }
                                sb8.append(message2);
                                AIGCStickerModel aIGCStickerModel = new AIGCStickerModel(str4, -1, strLIZIZ, null, null, -100006, StringBuilderCache.release(sb8), null, null, null, null, null);
                                InterfaceC2313101FZh interfaceC2313101FZh2 = interfaceC2313101FZh;
                                AIGCDownloader aIGCDownloader3 = aIGCDownloader2;
                                String strSubstring = c2313081FZf3.LIZIZ;
                                aIGCDownloader3.getClass();
                                if (StringsKt__StringsJVMKt.endsWith$default(strSubstring, "/", false, 2, null)) {
                                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                }
                                interfaceC2313101FZh2.LIZ(aIGCStickerModel, strSubstring);
                            }
                        });
                        absDownloadTaskWith2.autoRemoveListener(true);
                        absDownloadTaskWith2.monitorScene("aigc_sticker");
                        absDownloadTaskWith2.download();
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        String message;
                        InterfaceC21600519Yq interfaceC21600519YqLIZ = aIGCDownloader.LIZ();
                        C2313081FZf c2313081FZf2 = c2313081FZf;
                        String str3 = c2313081FZf2.LIZ;
                        long j = c2313081FZf2.LJIIIIZZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("download video failed, error:");
                        String message2 = null;
                        if (baseException != null) {
                            message = baseException.getMessage();
                        } else {
                            message = null;
                        }
                        sb5.append(message);
                        interfaceC21600519YqLIZ.LJII(str3, j, false, -100002, StringBuilderCache.release(sb5));
                        String str4 = c2313081FZf.LIZ;
                        String strLIZIZ = C2313031FZa.LIZIZ(str4);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("download video failed, error:");
                        if (baseException != null) {
                            message2 = baseException.getMessage();
                        }
                        sb6.append(message2);
                        r2.LIZ(new AIGCStickerModel(str4, -1, strLIZIZ, null, null, -100007, StringBuilderCache.release(sb6), null, null, null, null, null), c2313081FZf.LIZIZ);
                    }
                });
                absDownloadTaskWith.autoRemoveListener(true);
                absDownloadTaskWith.monitorScene("aigc_sticker");
                absDownloadTaskWith.download();
                return;
            }
            return;
        }
        aIGCDownloader.LIZ().LJII(taskId, jCurrentTimeMillis, false, -100014, "aigc task download file, but data invalid");
    }

    @Override // X.C0JX2
    public final void startAIGCTask(String taskId, Intent intent, String srcPath, String str) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        C0GE0 c0ge0 = C0GE0.LIZIZ;
        C1G59.LJIILIIL(c0ge0, "startAIGCTask");
        if (C2313031FZa.LIZJ(taskId) >= 1) {
            return;
        }
        String strLJ = C2313031FZa.LJ();
        if (strLJ != null && C2313031FZa.LIZJ(strLJ) == 1) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set taskId: ");
        sb.append(taskId);
        C1G59.LJIILIIL(c0ge0, StringBuilderCache.release(sb));
        Keva keva = C2313031FZa.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("aigc_sticker_task_id_");
        sb2.append(C2313031FZa.LJFF());
        keva.storeString(StringBuilderCache.release(sb2), taskId);
        C2313031FZa.LJII(taskId, 1);
        String userId = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Intrinsics.checkNotNullParameter(userId, "userId");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("aigc_sticker_task_user_id_");
        sb3.append(taskId);
        sb3.append('_');
        sb3.append(C2313031FZa.LJFF());
        keva.storeString(StringBuilderCache.release(sb3), userId);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("aigc_sticker_task_draft_");
        sb4.append(taskId);
        sb4.append('_');
        sb4.append(C2313031FZa.LJFF());
        keva.storeString(StringBuilderCache.release(sb4), string);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("aigc_sticker_draft_to_task_");
        sb5.append(string);
        sb5.append('_');
        sb5.append(C2313031FZa.LJFF());
        keva.storeString(StringBuilderCache.release(sb5), taskId);
        String stringExtra = intent.getStringExtra("sticker_id");
        String stringExtra2 = intent.getStringExtra("prop_selected_from");
        getAigcStickerMobService().LIZIZ(stringExtra, taskId, 0, null);
        AIGCStickerModel aIGCStickerModel = new AIGCStickerModel(taskId, 1, string, srcPath, srcPath, null, null, stringExtra2, Long.valueOf(System.currentTimeMillis()), stringExtra, null, str);
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            validTopActivity = ActivityStack.getResumedActivity();
        }
        if (validTopActivity == null) {
            LIZJ(new AIGCStickerModel(taskId, -1, aIGCStickerModel.getDraftId(), null, null, -100009, "start aigc task, no valid top activity", null, null, null, null, null));
            return;
        }
        C2268221DjV.LIZ().LJJLIIIJJI();
        AIGCDraftServiceImpl.LIZ.buildDraft(validTopActivity, aIGCStickerModel, intent, null, new ALambdaS224S1100000_50(taskId, aIGCStickerModel, 7));
        C1G59.LJIILIIL(c0ge0, "build draft");
        AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
        AsyncAIEffectUtils.LIZIZ = "";
        AsyncAIEffectUtils.LIZJ = "";
    }
}
