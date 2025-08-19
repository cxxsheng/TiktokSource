package com.ss.android.ugc.aweme.poi.bridge.helper;

import X.C519890KKi;
import X.C520400KMh;
import X.C520490KMq;
import X.C520610KNc;
import X.C520620KNd;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.poi.data.PoiCommentImage;
import com.ss.android.ugc.aweme.poi.model.UrlStruct;
import com.ss.android.ugc.aweme.poi.utils.LifeRateVideoStruct;
import com.ss.android.ugc.aweme.poi.utils.LifeVideoResponse;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS17S1400000_12;
import kotlin.jvm.internal.ALambdaS44S1300000_12;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS9S3100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class PoiImageDownloadHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ() {
        String path;
        StringBuilder sb = StringBuilderCache.get();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir != null) {
            path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getPath();
        } else {
            path = null;
        }
        sb.append(path);
        sb.append(File.separator);
        sb.append("poiComment");
        return StringBuilderCache.release(sb);
    }

    public static String LJ() {
        String path;
        StringBuilder sb = StringBuilderCache.get();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null) {
            path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getPath();
        } else {
            path = null;
        }
        sb.append(path);
        String str = File.separator;
        sb.append(str);
        sb.append("poi");
        sb.append(str);
        sb.append("poi_comment_image");
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJ());
        sb.append(File.separator);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("poi_comment_temp_material");
        sb.append(str2);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZ(List instances) {
        Intrinsics.checkNotNullParameter(instances, "instances");
        try {
            Iterator it = instances.iterator();
            while (it.hasNext()) {
                C519890KKi c519890KKi = (C519890KKi) it.next();
                String str = c519890KKi.LIZ;
                if (str != null && str.length() != 0 && c519890KKi.LIZJ >= 1) {
                    if (c519890KKi.LIZIZ && !FileHelper.LIZ(c519890KKi.LIZ)) {
                        return false;
                    }
                }
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.h.poi33", "chimres2", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static String LJFF(String str) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        String path = null;
        C520620KNd c520620KNd = (C520620KNd) SettingsManager.getInstance().getValueSafely("poi_comment_settings", C520620KNd.class, null);
        if (c520620KNd != null && c520620KNd.LJIIIIZZ() == 1) {
            strRelease = LIZJ();
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext());
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null) {
                path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getPath();
            }
            sb2.append(path);
            sb2.append(File.separator);
            sb2.append("poiComment");
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("poi_comment_material");
        sb.append(str2);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static Object LIZIZ(String str, final String str2, final String str3, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(str, "y+2X0bfqfIqkZDbYHfFiN/8XI5L6pbEB5cybYyNe2ydy6rP54k3mNQ==");
        absDownloadTaskWith.savePath(str2);
        absDownloadTaskWith.name(str3);
        absDownloadTaskWith.monitorScene("PoiImageDownloadHelper");
        absDownloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0KKx
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                CancellableContinuation<C520030KKw> cancellableContinuation = cancellableContinuationImpl;
                C520030KKw c520030KKw = new C520030KKw(downloadInfo, (String) null, 6);
                Result.m1866constructorimpl(c520030KKw);
                cancellableContinuation.resumeWith(c520030KKw);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(File.separator);
                sb.append(str3);
                File file = new File(StringBuilderCache.release(sb));
                if (file.exists()) {
                    CancellableContinuation<C520030KKw> cancellableContinuation = cancellableContinuationImpl;
                    C520030KKw c520030KKw = new C520030KKw(downloadInfo, file.getAbsolutePath(), 4);
                    Result.m1866constructorimpl(c520030KKw);
                    cancellableContinuation.resumeWith(c520030KKw);
                }
                CancellableContinuation<C520030KKw> cancellableContinuation2 = cancellableContinuationImpl;
                C520030KKw c520030KKw2 = new C520030KKw(downloadInfo, new BaseException(201, "图片下载失败"), (String) null);
                Result.m1866constructorimpl(c520030KKw2);
                cancellableContinuation2.resumeWith(c520030KKw2);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                CancellableContinuation<C520030KKw> cancellableContinuation = cancellableContinuationImpl;
                C520030KKw c520030KKw = new C520030KKw(downloadInfo, baseException, (String) null);
                Result.m1866constructorimpl(c520030KKw);
                cancellableContinuation.resumeWith(c520030KKw);
            }
        });
        absDownloadTaskWith.download();
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static void LJII(String id, String str, String str2, Function1 handleResult) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(handleResult, "handleResult");
        PoiContentSetting.LIZ.getClass();
        if (PoiContentSetting.LIZIZ()) {
            ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS9S3100000_12(id, str, str2, (String) handleResult, (Function1<? super Boolean, Unit>) 2));
        } else {
            handleResult.invoke(Boolean.TRUE);
        }
    }

    public static void LJIIJJI(final AVPublishInfo aVPublishInfo, final String str, final List needDownloadImageList, final Function1 function1) {
        Intrinsics.checkNotNullParameter(needDownloadImageList, "needDownloadImageList");
        if (str != null && str.length() != 0 && aVPublishInfo != null) {
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            Iterator it = needDownloadImageList.iterator();
            while (it.hasNext()) {
                final PoiCommentImage poiCommentImage = (PoiCommentImage) it.next();
                final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper$startDownloadImages$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        Function1<Integer, Unit> function13;
                        if (bool.booleanValue()) {
                            intRef2.element++;
                        }
                        Ref.IntRef intRef3 = intRef;
                        int i = intRef3.element + 1;
                        intRef3.element = i;
                        if (i == needDownloadImageList.size() && (function13 = function1) != null) {
                            function13.invoke(Integer.valueOf(intRef2.element));
                        }
                        return Unit.INSTANCE;
                    }
                };
                StringBuilder sb = StringBuilderCache.get();
                sb.append(poiCommentImage.getIndex());
                sb.append(".png");
                final String strRelease = StringBuilderCache.release(sb);
                final String strLIZLLL = LIZLLL(str);
                AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(poiCommentImage.getUrl(), "y+2X0bfqfIqkZDbYHfFiN/8XI5L6pbEB5cybYyNe2ydy6rP54k3mNQ==");
                absDownloadTaskWith.savePath(strLIZLLL);
                absDownloadTaskWith.name(strRelease);
                absDownloadTaskWith.monitorScene("PoiImageDownloadHelper");
                absDownloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper$downloadImage$1
                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onCanceled(DownloadInfo downloadInfo) {
                        PoiImageDownloadHelper.LJII(poiCommentImage.getId(), "", aVPublishInfo.getCreationId(), new ALambdaS44S1300000_12(poiCommentImage, (PoiCommentImage) aVPublishInfo, (AVPublishInfo) str, (String) function12, (Function1<? super Boolean, Unit>) 14));
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strLIZLLL);
                        sb2.append(File.separator);
                        sb2.append(strRelease);
                        File file = new File(StringBuilderCache.release(sb2));
                        PoiImageDownloadHelper.LJII(poiCommentImage.getId(), file.getAbsolutePath(), aVPublishInfo.getCreationId(), new ALambdaS17S1400000_12(file, (File) poiCommentImage, (PoiCommentImage) aVPublishInfo, (AVPublishInfo) str, (String) function12, (Function1<? super Boolean, Unit>) 2));
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        PoiImageDownloadHelper.LJII(poiCommentImage.getId(), "", aVPublishInfo.getCreationId(), new ALambdaS44S1300000_12(poiCommentImage, (PoiCommentImage) aVPublishInfo, (AVPublishInfo) str, (String) function12, (Function1<? super Boolean, Unit>) 15));
                    }
                });
                absDownloadTaskWith.download();
            }
            return;
        }
        if (function1 != null) {
            function1.invoke(0);
        }
    }

    public static void LJIIIIZZ(String id, int i, AVPublishInfo publishInfo, String containerId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        List<C520490KMq> imageList = publishInfo.getImageList();
        ALambdaS63S1000000_12 aLambdaS63S1000000_12 = new ALambdaS63S1000000_12(id, 114);
        Intrinsics.checkNotNullParameter(imageList, "<this>");
        Iterator<C520490KMq> it = imageList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (((Boolean) aLambdaS63S1000000_12.invoke(it.next())).booleanValue()) {
                it.remove();
                break;
            }
        }
        Map paramsMap = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("id", id), TuplesKt.to("index", Integer.valueOf(i)), TuplesKt.to("container_id", containerId));
        try {
            Event event = new Event("poiFileDownloadFail", System.currentTimeMillis(), new DefaultXReadableMapImpl(new JSONObject(paramsMap)));
            event.setContainerID(containerId);
            Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
            if (!C520610KNc.LIZJ()) {
                C520400KMh.LJ(paramsMap, false);
            }
            EventCenter.enqueueEvent(event);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi33", "sendowfae", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIIL(String id, String imagePath, String str, AVPublishInfo publishInfo, LifeVideoResponse lifeVideoResponse) {
        String videoId;
        Object next;
        String videoId2;
        int duration;
        String str2;
        LifeRateVideoStruct playInfo;
        LifeRateVideoStruct playInfo2;
        UrlStruct cover;
        List<String> urlList;
        LifeRateVideoStruct playInfo3;
        LifeRateVideoStruct playInfo4;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        Iterator<T> it = publishInfo.getImageList().iterator();
        while (true) {
            videoId = null;
            if (it.hasNext()) {
                next = it.next();
                if (TextUtils.equals(((C520490KMq) next).LIZIZ, id)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C520490KMq c520490KMq = (C520490KMq) next;
        if (c520490KMq != null) {
            c520490KMq.LIZJ = imagePath;
            c520490KMq.LIZLLL = imagePath;
            c520490KMq.LJ = str;
            if (lifeVideoResponse != null && (playInfo4 = lifeVideoResponse.getPlayInfo()) != null) {
                videoId2 = playInfo4.getVideoId();
            } else {
                videoId2 = null;
            }
            c520490KMq.LJIIL = videoId2;
            if (lifeVideoResponse != null && (playInfo3 = lifeVideoResponse.getPlayInfo()) != null) {
                duration = playInfo3.getDuration();
            } else {
                duration = 0;
            }
            c520490KMq.LJIILIIL = Integer.valueOf(duration);
            if (lifeVideoResponse != null && (playInfo2 = lifeVideoResponse.getPlayInfo()) != null && (cover = playInfo2.getCover()) != null && (urlList = cover.getUrlList()) != null) {
                str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                str2 = null;
            }
            c520490KMq.LJIILLIIL = str2;
            if (lifeVideoResponse != null && (playInfo = lifeVideoResponse.getPlayInfo()) != null) {
                videoId = playInfo.getVideoId();
            }
            c520490KMq.LJIIL = videoId;
        }
    }

    public static void LJIIIZ(int i, String path, String str, String id, String uri, String containerId, String str2) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("id", id);
        linkedHashMap.put("vid", str2);
        linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        PoiContentSetting.LIZ.getClass();
        if (!PoiContentSetting.LIZLLL()) {
            linkedHashMap.put("base64", str);
        }
        linkedHashMap.put("index", Integer.valueOf(i));
        linkedHashMap.put("uri", uri);
        linkedHashMap.put("container_id", containerId);
        try {
            Event event = new Event("poiFileDownloadSuccess", System.currentTimeMillis(), new DefaultXReadableMapImpl(new JSONObject(linkedHashMap)));
            event.setContainerID(containerId);
            if (!C520610KNc.LIZJ()) {
                C520400KMh.LJ(linkedHashMap, true);
            }
            EventCenter.enqueueEvent(event);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi33", "sendowsue", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
