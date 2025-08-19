package com.ss.android.ugc.aweme.aigc;

import X.C084C;
import X.C0GF1;
import X.C0GF5;
import X.C0GFD;
import X.C0GGY;
import X.C0GH8;
import X.C0GHA;
import X.C0GOO;
import X.C0GPW;
import X.C0TQB;
import X.C0TQG;
import X.C1G59;
import X.C2268221DjV;
import X.C416580GEz;
import X.C765500Tth;
import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl;
import com.ss.android.ugc.aweme.aigc.detector.ImageDetectorProcessor;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface;
import com.ss.android.ugc.aweme.aigc.net.AigcType;
import com.ss.android.ugc.aweme.aigc.net.base.AIGCCommonTimeOutInterceptor;
import com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AIReportRecordViewedRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS1S0211000_9;
import kotlin.jvm.internal.ALambdaS39S0210000_9;
import kotlin.jvm.internal.ALambdaS39S2000000_9;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class AigcAbilityServiceImpl implements C0GHA {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(69));

    @Override // X.C0GHA
    public final void LJIIZILJ() {
        C0GOO.a.LIZ();
        C1G59.LJIILJJIL(C0GGY.LIZIZ, "AIGCEditLoadingWsService", "init ws");
    }

    @Override // X.C0GHA
    public final Object getAiPortraitModelList(Continuation<? super AiPortraitModelListResponse> continuation) {
        return AigcLoraBusinessServerImpl.LIZJ(continuation);
    }

    @Override // X.C0GHA
    public final void removeInterceptor(String str) {
        TypeIntrinsics.asMutableMap(C0GOO.e).remove(str);
    }

    @Override // X.C0GHA
    public final List<AIGenerationLivePhotoInfo> LJI(List<String> list) throws NumberFormatException {
        AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo;
        AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo2;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Regex regex = new Regex("live_photo_(image|video)_([0-9]+)\\.(png|mp4)");
        for (String str : list) {
            String name = new File(str).getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            MatchResult matchResultMatchEntire = regex.matchEntire(name);
            if (matchResultMatchEntire != null) {
                String str2 = matchResultMatchEntire.getGroupValues().get(1);
                int i = Integer.parseInt(matchResultMatchEntire.getGroupValues().get(2));
                if (Intrinsics.areEqual(str2, "image")) {
                    if (linkedHashMap.containsKey(Integer.valueOf(i))) {
                        Integer numValueOf = Integer.valueOf(i);
                        AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo3 = (AIGenerationLivePhotoInfo) linkedHashMap.get(Integer.valueOf(i));
                        if (aIGenerationLivePhotoInfo3 == null || (aIGenerationLivePhotoInfo = aIGenerationLivePhotoInfo3.copy(str, aIGenerationLivePhotoInfo3.videoPath, aIGenerationLivePhotoInfo3.watermarkPath, aIGenerationLivePhotoInfo3.coverPath, aIGenerationLivePhotoInfo3.saveLocalMedias)) == null) {
                            aIGenerationLivePhotoInfo = new AIGenerationLivePhotoInfo(str, "", null, null, null);
                        }
                        linkedHashMap.put(numValueOf, aIGenerationLivePhotoInfo);
                    } else {
                        linkedHashMap.put(Integer.valueOf(i), new AIGenerationLivePhotoInfo(str, "", null, null, null));
                    }
                } else if (Intrinsics.areEqual(str2, UGCMonitor.TYPE_VIDEO)) {
                    if (linkedHashMap.containsKey(Integer.valueOf(i))) {
                        Integer numValueOf2 = Integer.valueOf(i);
                        AIGenerationLivePhotoInfo aIGenerationLivePhotoInfo4 = (AIGenerationLivePhotoInfo) linkedHashMap.get(Integer.valueOf(i));
                        if (aIGenerationLivePhotoInfo4 == null || (aIGenerationLivePhotoInfo2 = aIGenerationLivePhotoInfo4.copy(aIGenerationLivePhotoInfo4.imagePath, str, aIGenerationLivePhotoInfo4.watermarkPath, aIGenerationLivePhotoInfo4.coverPath, aIGenerationLivePhotoInfo4.saveLocalMedias)) == null) {
                            aIGenerationLivePhotoInfo2 = new AIGenerationLivePhotoInfo("", str, null, null, null);
                        }
                        linkedHashMap.put(numValueOf2, aIGenerationLivePhotoInfo2);
                    } else {
                        linkedHashMap.put(Integer.valueOf(i), new AIGenerationLivePhotoInfo("", str, null, null, null));
                    }
                }
            }
        }
        return CollectionsKt___CollectionsKt.toList(linkedHashMap.values());
    }

    @Override // X.C0GHA
    public final Object LJIILIIL(String str, Continuation<? super C084C> continuation) {
        return AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LIZ.LJIIIZ(new AIReportRecordViewedRequest(str), continuation);
    }

    @Override // X.C0GHA
    public final void LIZ(Function1<? super AigcProcessResponse, Unit> function1, Function1<? super AigcProcessTaskInfoResponse, Unit> function12) {
        C0GOO.a.LIZ();
        C0GOO.c = function1;
        C0GOO.d = function12;
        System.currentTimeMillis();
        C1G59.LJIILJJIL(C0GGY.LIZIZ, "AIGCEditLoadingWsService", "init connect");
    }

    @Override // X.C0GHA
    public final void LJII(String str, Function2<? super AigcProcessResponse, ? super AigcProcessTaskInfoResponse, Boolean> interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        C0GOO.a.LIZ();
        if (str != null) {
            C0GOO.e.put(str, interceptor);
            C0GGY c0ggy = C0GGY.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setInterceptor taskId: ");
            sb.append(str);
            C1G59.LJIILJJIL(c0ggy, "AIGCEditLoadingWsService", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C0GHA
    public final void LJFF(AICreationEditModel aICreationEditModel, String str, String str2) {
        C0TQB.LIZJ("delete_draft", aICreationEditModel, str, str2);
    }

    @Override // X.C0GHA
    public final void LIZJ(LifecycleOwner lifecycleOwner, String imagePath, Function1<? super List<C0GF1>, Unit> result) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(result, "result");
        ImageDetectorProcessor.LIZ(lifecycleOwner, imagePath, result);
    }

    @Override // X.C0GHA
    public final C0GFD LIZLLL(C0GPW scene, String taskId, String str, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return new C0GFD(scene, 30000L, 60000L, taskId, str, "", map);
    }

    @Override // X.C0GHA
    public final void LJIIIIZZ(AigcProcessRequest aigcProcess, C0GFD config, Function1<? super AigcProcessResponse, Unit> callbackSuccess, Function1<? super String, Unit> callbackError) {
        Intrinsics.checkNotNullParameter(aigcProcess, "aigcProcess");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callbackSuccess, "callbackSuccess");
        Intrinsics.checkNotNullParameter(callbackError, "callbackError");
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.LIZ.getValue(), null, null, new AigcAbilityServiceImpl$aigcProcess$3(aigcProcess, config, this, callbackError, callbackSuccess, null), 3, null);
    }

    @Override // X.C0GHA
    public final void LJIILLIIL(C0GFD config, List<String> filePath, Function1<? super List<String>, Unit> callbackSuccess, Function1<? super String, Unit> callbackError) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(callbackSuccess, "callbackSuccess");
        Intrinsics.checkNotNullParameter(callbackError, "callbackError");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C416580GEz(CoroutineExceptionHandler.Key, callbackError))), null, null, new AigcAbilityServiceImpl$uploadFileToTos$2(config, callbackError, this, filePath, callbackSuccess, System.currentTimeMillis(), null), 3, null);
    }

    @Override // X.C0GHA
    public final Object LJIIJJI(C0GFD c0gfd, List list, List list2, String str, Continuation continuation) {
        return CoroutineScopeKt.coroutineScope(new AigcAbilityServiceImpl$downloadUrls$2(list, list2, c0gfd, this, str, 3, null), continuation);
    }

    @Override // X.C0GHA
    public final void LJIIJ(Activity activity, String creationId, Effect effect, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AigcAbilityServiceImpl$popTopNotice$1(str, activity, creationId, effect, str2, null), 3, null);
    }

    @Override // X.C0GHA
    public final void LJIILJJIL(int i, String from, String str, boolean z, boolean z2) {
        IExternalService orNull;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        Intrinsics.checkNotNullParameter(from, "from");
        if (str == null) {
            return;
        }
        if (!z) {
            if (Intrinsics.areEqual(from, "publish") && (orNull = IExternalService.Companion.getOrNull()) != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
                iAICreationQueueServiceAiCreationQueueService.updateTaskInfo(new ALambdaS60S1000000_9(str, 3));
            }
            LJIIL(str, null, Integer.valueOf(i), false, false, null, z2, null);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AigcAbilityServiceImpl$cancelOrNoticeTaskWhenExitCreation$1(str, null), 3, null);
    }

    @Override // X.C0GHA
    public final void LIZIZ(final C0GFD config, String input, final int i, final Function1<? super C0GF5, Unit> callbackSuccess, final Function1<? super String, Unit> callbackError) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(callbackSuccess, "callbackSuccess");
        Intrinsics.checkNotNullParameter(callbackError, "callbackError");
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigcSyncPictureToPicture start TimeOut:");
        sb.append(config.LIZ());
        sb.append(' ');
        sb.append(input);
        C1G59.LJIILIIL(aigcCore, StringBuilderCache.release(sb));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C0GH8 c0gh8 = new C0GH8(0);
        c0gh8.LIZ = true;
        c0gh8.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new AIGCCommonTimeOutInterceptor(null));
        ((AigcCoreNetInterface) CreativeNetworkFactory.LIZ("https://aweme-aigc.zijieapi.com", AigcCoreNetInterface.class, 1888, c0gh8)).aigcCommonGenerate(AigcType.AIGC_COMMON.getValue(), input, config.LIZLLL().LIZ, config.LJFF(), config.LIZJ()).timeout(config.LIZ(), TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C0GF5>() { // from class: X.0GF3
            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                ToolsLogBusiness.AigcCore aigcCore2 = ToolsLogBusiness.AigcCore.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("aigcSyncPictureToPicture onComplete scene:");
                sb2.append(config.LIZLLL().LIZ);
                C1G59.LJIILIIL(aigcCore2, StringBuilderCache.release(sb2));
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ToolsLogBusiness.AigcCore aigcCore2 = ToolsLogBusiness.AigcCore.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("aigcSyncPictureToPicture onError scene:");
                sb2.append(config.LIZLLL().LIZ);
                sb2.append(" error:");
                sb2.append(e.getMessage());
                C1G59.LJIILIIL(aigcCore2, StringBuilderCache.release(sb2));
                Function1<String, Unit> function1 = callbackError;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("error ");
                sb3.append(e.getMessage());
                function1.invoke(StringBuilderCache.release(sb3));
                AigcAbilityServiceImpl aigcAbilityServiceImpl = this;
                C0GFD c0gfd = config;
                int i2 = i;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("error ");
                sb4.append(e.getMessage());
                linkedHashMap.put("error_msg", StringBuilderCache.release(sb4));
                aigcAbilityServiceImpl.getClass();
                CreativeMonitorExperiment.LJII("tools_aigc_core_pic_to_pic", new ALambdaS1S0211000_9(i2, c0gfd, false, linkedHashMap, 0));
            }

            @Override // io.reactivex.Observer
            public final void onNext(C0GF5 c0gf5) {
                String strLIZ;
                C0GF5 response = c0gf5;
                Intrinsics.checkNotNullParameter(response, "response");
                ToolsLogBusiness.AigcCore aigcCore2 = ToolsLogBusiness.AigcCore.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("aigcSyncPictureToPicture onNext scene:");
                sb2.append(config.LIZLLL().LIZ);
                sb2.append(' ');
                sb2.append(response);
                C1G59.LJIILIIL(aigcCore2, StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("aigcSyncPictureToPicture onNext scene:");
                sb3.append(config.LIZLLL().LIZ);
                sb3.append(" logID:");
                C0GF4 c0gf4LIZ = response.LIZ();
                if (c0gf4LIZ != null) {
                    strLIZ = c0gf4LIZ.LIZ();
                } else {
                    strLIZ = null;
                }
                sb3.append(strLIZ);
                C1G59.LJIILIIL(aigcCore2, StringBuilderCache.release(sb3));
                callbackSuccess.invoke(response);
                AigcAbilityServiceImpl aigcAbilityServiceImpl = this;
                C0GFD c0gfd = config;
                int i2 = i;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                aigcAbilityServiceImpl.getClass();
                CreativeMonitorExperiment.LJII("tools_aigc_core_pic_to_pic", new ALambdaS1S0211000_9(i2, c0gfd, true, linkedHashMap, 0));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00cf  */
    @Override // X.C0GHA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(X.C0GFD r9, com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest r10, boolean r11, boolean r12, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse> r13) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl.LJ(X.0GFD, com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.C0GHA
    public final void LJIIIZ(final C0GFD config, final String url, final String fileName, final String savePath, List<String> backupUrls, int i, final Function0<Unit> callbackSuccess, final Function1<? super String, Unit> callbackError) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(backupUrls, "backupUrls");
        Intrinsics.checkNotNullParameter(callbackSuccess, "callbackSuccess");
        Intrinsics.checkNotNullParameter(callbackError, "callbackError");
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aigc_unify: AigcCoreDownload downloadUrl begin ");
        sb.append(url);
        sb.append(' ');
        sb.append(fileName);
        sb.append(' ');
        sb.append(savePath);
        ToolsLogUtil.i(aigcCore, StringBuilderCache.release(sb));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (!new File(savePath).exists()) {
            new File(savePath).mkdirs();
        }
        if (url.length() != 0 && savePath.length() != 0) {
            AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(url);
            absDownloadTaskWith.LIZJ(backupUrls);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("StaticResource/img/AIGC-effect aid/");
            sb2.append(C765500Tth.LIZ());
            sb2.append('/');
            sb2.append(C765500Tth.LIZJ());
            sb2.append("/Android");
            absDownloadTaskWith.LJIIIIZZ = CollectionsKt__CollectionsJVMKt.listOf(new HttpHeader("x-security-argus", StringBuilderCache.release(sb2)));
            absDownloadTaskWith.name(fileName);
            absDownloadTaskWith.retryCount(i);
            absDownloadTaskWith.savePath(savePath);
            absDownloadTaskWith.monitorScene("tools_aigc_core_download_result");
            absDownloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: com.ss.android.ugc.aweme.aigc.net.AigcCoreDownload$downloadUrl$1
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onProgress(DownloadInfo downloadInfo) {
                    Integer numValueOf;
                    super.onProgress(downloadInfo);
                    ToolsLogBusiness.AigcCore aigcCore2 = ToolsLogBusiness.AigcCore.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("aigc_unify: AigcCoreDownload downloadUrl progress ");
                    if (downloadInfo != null) {
                        numValueOf = Integer.valueOf(downloadInfo.getDownloadProcess());
                    } else {
                        numValueOf = null;
                    }
                    sb3.append(numValueOf);
                    ToolsLogUtil.i(aigcCore2, StringBuilderCache.release(sb3));
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onStart(DownloadInfo downloadInfo) {
                    super.onStart(downloadInfo);
                    ToolsLogBusiness.AigcCore aigcCore2 = ToolsLogBusiness.AigcCore.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("aigc_unify: AigcCoreDownload downloadUrl onStart ");
                    sb3.append(url);
                    sb3.append(' ');
                    sb3.append(fileName);
                    sb3.append(' ');
                    sb3.append(savePath);
                    ToolsLogUtil.i(aigcCore2, StringBuilderCache.release(sb3));
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    super.onSuccessed(downloadInfo);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(savePath);
                    sb3.append(fileName);
                    String strRelease = StringBuilderCache.release(sb3);
                    if (new File(strRelease).length() == 0 && downloadInfo != null) {
                        String str = url;
                        String str2 = savePath;
                        String str3 = fileName;
                        if (Intrinsics.areEqual(downloadInfo.getUrl(), str) && StringExtKt.isNotNullOrEmpty(downloadInfo.getName())) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(str2);
                            sb4.append(downloadInfo.getName());
                            if (new File(StringBuilderCache.release(sb4)).length() > 0) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(str2);
                                sb5.append(downloadInfo.getName());
                                FileUtils.copyFile(StringBuilderCache.release(sb5), str2, str3);
                                ToolsLogBusiness.AigcCore aigcCore2 = ToolsLogBusiness.AigcCore.INSTANCE;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("aigc_unify: copy file when size is 0: ");
                                sb6.append(strRelease);
                                sb6.append(" url: ");
                                sb6.append(str);
                                ToolsLogUtil.i(aigcCore2, StringBuilderCache.release(sb6));
                            }
                        }
                    }
                    if (new File(strRelease).length() == 0) {
                        ToolsLogBusiness.AigcCore aigcCore3 = ToolsLogBusiness.AigcCore.INSTANCE;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("aigc_unify: AigcCoreDownload downloadUrl success but file size is 0: ");
                        sb7.append(strRelease);
                        sb7.append(" url: ");
                        sb7.append(url);
                        ToolsLogUtil.i(aigcCore3, StringBuilderCache.release(sb7));
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("aigc video download file size == 0: ");
                        sb8.append(strRelease);
                        CreativeMonitorExperiment.LIZLLL(new Exception(StringBuilderCache.release(sb8)), 2, null);
                        C0GFD c0gfd = config;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        linkedHashMap.put("error_msg", "download success but file size is 0");
                        linkedHashMap.put("error_code", -100004);
                        CreativeMonitorExperiment.LJII("tools_aigc_core_pic_download_url", new ALambdaS39S0210000_9(c0gfd, (C0GFD) false, (boolean) linkedHashMap, (Map<String, ? extends Object>) 0));
                        callbackError.invoke("error download success but file size is 0");
                        return;
                    }
                    ToolsLogBusiness.AigcCore aigcCore4 = ToolsLogBusiness.AigcCore.INSTANCE;
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("aigc_unify: AigcCoreDownload downloadUrl success: ");
                    sb9.append(fileName);
                    ToolsLogUtil.i(aigcCore4, StringBuilderCache.release(sb9));
                    String strLJIIIIZZ = C0TQG.LJIIIIZZ(strRelease);
                    if (strLJIIIIZZ != null) {
                        C2268221DjV.LIZ().LJIJ();
                        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS39S2000000_9(strLJIIIIZZ, strRelease, 0));
                    }
                    callbackSuccess.invoke();
                    C0GFD c0gfd2 = config;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    CreativeMonitorExperiment.LJII("tools_aigc_core_pic_download_url", new ALambdaS39S0210000_9(c0gfd2, (C0GFD) true, (boolean) linkedHashMap2, (Map<String, ? extends Object>) 0));
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    String message;
                    String errorMessage;
                    int errorCode;
                    super.onFailed(downloadInfo, baseException);
                    ToolsLogBusiness.AigcCore aigcCore2 = ToolsLogBusiness.AigcCore.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("aigc_unify: AigcCoreDownload downloadUrl fail ");
                    String message2 = null;
                    if (baseException != null) {
                        message = baseException.getMessage();
                    } else {
                        message = null;
                    }
                    sb3.append(message);
                    ToolsLogUtil.i(aigcCore2, StringBuilderCache.release(sb3));
                    Function1<String, Unit> function1 = callbackError;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("error ");
                    if (baseException != null) {
                        errorMessage = baseException.getErrorMessage();
                    } else {
                        errorMessage = null;
                    }
                    sb4.append(errorMessage);
                    function1.invoke(StringBuilderCache.release(sb4));
                    C0GFD c0gfd = config;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("error ");
                    if (baseException != null) {
                        message2 = baseException.getMessage();
                    }
                    sb5.append(message2);
                    linkedHashMap.put("error_msg", StringBuilderCache.release(sb5));
                    if (baseException != null) {
                        errorCode = baseException.getErrorCode();
                    } else {
                        errorCode = -1;
                    }
                    linkedHashMap.put("error_code", Integer.valueOf(errorCode));
                    CreativeMonitorExperiment.LJII("tools_aigc_core_pic_download_url", new ALambdaS39S0210000_9(c0gfd, (C0GFD) false, (boolean) linkedHashMap, (Map<String, ? extends Object>) 0));
                }
            });
            absDownloadTaskWith.autoRemoveListener(true);
            absDownloadTaskWith.download();
            return;
        }
        callbackError.invoke("download params error");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009f A[PHI: r0
      0x009f: PHI (r0v12 java.lang.String) = (r0v2 java.lang.String), (r0v13 java.lang.String) binds: [B:32:0x0084, B:28:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0GHA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(java.lang.String r21, com.ss.android.ugc.effectmanager.effect.model.Effect r22, java.lang.Integer r23, boolean r24, boolean r25, java.lang.String r26, boolean r27, java.lang.Integer r28) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl.LJIIL(java.lang.String, com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.Integer, boolean, boolean, java.lang.String, boolean, java.lang.Integer):void");
    }

    @Override // X.C0GHA
    public final Object LJIILL(String str, String str2, String str3, String str4, Boolean bool, LoraUgcPrompt loraUgcPrompt, Boolean bool2, String str5, String str6, Function1 function1, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.LIZ.getValue(), null, null, new AigcAbilityServiceImpl$aigcSyncLoraGenerateImage$2$1(loraUgcPrompt, str2, str3, str4, bool, bool2, str5, str6, function1, safeContinuation, this, str, null), 3, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
