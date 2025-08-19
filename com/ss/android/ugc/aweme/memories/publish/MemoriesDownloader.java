package com.ss.android.ugc.aweme.memories.publish;

import X.C0L8C;
import X.C1387700m6f;
import X.C1FMJ;
import X.C2317371Fga;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.exception.DownloadHttpException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.memories.publish.MemoriesDownloader;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MementoExtKt;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class MemoriesDownloader {
    public static final ReentrantLock LIZJ = new ReentrantLock();
    public static final String LIZLLL;
    public static final ConcurrentHashMap<Memento, Integer> LJ;
    public C0L8C LIZ;
    public Memento LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C2317371Fga.LIZ).getAbsolutePath());
        sb.append("/memories_cache");
        LIZLLL = StringBuilderCache.release(sb);
        LJ = new ConcurrentHashMap<>();
    }

    public static final class Companion {
        public static void LIZ(Memento memento) {
            Intrinsics.checkNotNullParameter(memento, "memento");
            Integer num = MemoriesDownloader.LJ.get(memento);
            if (num != null) {
                DownloadServiceManager.INSTANCE.getDownloadService().pause(num.intValue());
            }
        }

        public static void LIZIZ(Memento memento) {
            Intrinsics.checkNotNullParameter(memento, "memento");
            if (!NetworkUtils.isWifi(C2317371Fga.LIZ) || !MementoExtKt.isAweme(memento)) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesDownloader$Companion$preDownloadAweme$1(memento, null), 2, null);
        }
    }

    public final Object LIZIZ(Memento memento, Continuation<? super String> continuation) {
        String aid;
        ImageUrlStruct imageUrlStruct;
        List<String> list;
        String str;
        ImageUrlStruct imageUrlStruct2;
        String str2;
        Aweme playerAweme;
        String aid2;
        Video video;
        UrlModel downloadAddr;
        List<String> urlList;
        String str3;
        Video video2;
        UrlModel downloadAddr2;
        String uri;
        this.LIZIZ = memento;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoriesDownloader memento.itemType ");
        sb.append(memento.getItemType());
        C1387700m6f.LJI(StringBuilderCache.release(sb));
        int itemType = memento.getItemType();
        if (itemType != 2) {
            if (itemType != 3 || (playerAweme = memento.getPlayerAweme()) == null || (aid2 = playerAweme.getAid()) == null || (video = playerAweme.getVideo()) == null || (downloadAddr = video.getDownloadAddr()) == null || (urlList = downloadAddr.getUrlList()) == null || (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null || (video2 = playerAweme.getVideo()) == null || (downloadAddr2 = video2.getDownloadAddr()) == null || (uri = downloadAddr2.getUri()) == null) {
                return null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MemoriesDownloader start download video Uri: ");
            sb2.append(uri);
            sb2.append(". sourceId: ");
            sb2.append(aid2);
            C1387700m6f.LJI(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(Md5Utils.hexDigest(uri));
            sb3.append(".mp4");
            return LIZ(aid2, str3, StringBuilderCache.release(sb3), LIZLLL, continuation);
        }
        Aweme playerAweme2 = memento.getPlayerAweme();
        if (playerAweme2 == null || (aid = playerAweme2.getAid()) == null || (imageUrlStruct = memento.getImageUrlStruct()) == null || (list = imageUrlStruct.urlList) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (imageUrlStruct2 = memento.getImageUrlStruct()) == null || (str2 = imageUrlStruct2.uri) == null) {
            return null;
        }
        String strHexDigest = Md5Utils.hexDigest(str2);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("MemoriesDownloader start download image Uri: ");
        sb4.append(str2);
        sb4.append(". sourceId: ");
        sb4.append(aid);
        sb4.append('-');
        sb4.append(strHexDigest);
        C1387700m6f.LJI(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(aid);
        sb5.append('-');
        sb5.append(strHexDigest);
        String strRelease = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(Md5Utils.hexDigest(str2));
        sb6.append(".jpg");
        return LIZ(strRelease, str, StringBuilderCache.release(sb6), LIZLLL, continuation);
    }

    public final void LIZJ(String str, String str2, String str3) {
        ReentrantLock reentrantLock = LIZJ;
        reentrantLock.lock();
        AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(str);
        absDownloadTaskWith.name(str2);
        absDownloadTaskWith.retryCount(3);
        absDownloadTaskWith.LJJIJIIJIL = 3;
        absDownloadTaskWith.savePath(str3);
        C0L8C c0l8c = this.LIZ;
        Memento memento = null;
        if (c0l8c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadListener");
            c0l8c = null;
        }
        absDownloadTaskWith.subThreadListener(c0l8c);
        absDownloadTaskWith.autoRemoveListener(true);
        absDownloadTaskWith.monitorScene("memories_generator");
        int iDownload = absDownloadTaskWith.download();
        ConcurrentHashMap<Memento, Integer> concurrentHashMap = LJ;
        Memento memento2 = this.LIZIZ;
        if (memento2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("memento");
        } else {
            memento = memento2;
        }
        concurrentHashMap.put(memento, Integer.valueOf(iDownload));
        reentrantLock.unlock();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0L8C] */
    public final Object LIZ(final String str, final String str2, final String str3, final String str4, Continuation<? super String> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        this.LIZ = new AbsDownloadListener() { // from class: X.0L8C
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
                String strRelease;
                super.onSuccessed(downloadInfo);
                if (StringsKt__StringsJVMKt.endsWith$default(str4, "/", false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str4);
                    sb.append(str3);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str4);
                    sb2.append(File.separator);
                    sb2.append(str3);
                    strRelease = StringBuilderCache.release(sb2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("MemoriesDownloader download success. sourceId: ");
                sb3.append(str);
                sb3.append(", ");
                sb3.append(strRelease);
                C1387700m6f.LJI(StringBuilderCache.release(sb3));
                ConcurrentHashMap<Memento, Integer> concurrentHashMap = MemoriesDownloader.LJ;
                Memento memento = this.LIZIZ;
                if (memento == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("memento");
                    memento = null;
                }
                concurrentHashMap.remove(memento);
                Memento memento2 = this.LIZIZ;
                if (memento2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("memento");
                    memento2 = null;
                }
                if (MementoExtKt.isVideo(memento2)) {
                    if (VEUtils.getVideoFileInfo(strRelease) == null) {
                        try {
                            Result.m1866constructorimpl(Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strRelease))));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.pu.MemoriesDownloader$downloadFile$2$1", "osuc3", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        C1387700m6f.LJI("MemoriesDownloader VE get_video_info is null");
                        Continuation<String> continuation2 = safeContinuation;
                        Result.m1866constructorimpl(null);
                        continuation2.resumeWith(null);
                        return;
                    }
                    C1387700m6f.LJI("MemoriesDownloader success");
                    Continuation<String> continuation3 = safeContinuation;
                    Result.m1866constructorimpl(strRelease);
                    continuation3.resumeWith(strRelease);
                    return;
                }
                C1387700m6f.LJI("MemoriesDownloader success");
                Continuation<String> continuation4 = safeContinuation;
                Result.m1866constructorimpl(strRelease);
                continuation4.resumeWith(strRelease);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String message;
                super.onFailed(downloadInfo, baseException);
                ConcurrentHashMap<Memento, Integer> concurrentHashMap = MemoriesDownloader.LJ;
                Memento memento = this.LIZIZ;
                if (memento == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("memento");
                    memento = null;
                }
                concurrentHashMap.remove(memento);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MemoriesDownloader download failed. sourceId: ");
                sb.append(str);
                sb.append(". error:");
                if (baseException != null) {
                    message = baseException.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                C1387700m6f.LIZ(StringBuilderCache.release(sb));
                Continuation<String> continuation2 = safeContinuation;
                Result.m1866constructorimpl(null);
                continuation2.resumeWith(null);
            }
        };
        LocalVideoPlayerManager localVideoPlayerManagerLIZLLL = LocalVideoPlayerManager.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str4);
        sb.append(str3);
        if (!localVideoPlayerManagerLIZLLL.LJIIJJI(str, StringBuilderCache.release(sb), new C1FMJ() { // from class: X.0LMA
            @Override // X.C1FMJ
            public final void onFailed() {
                this.LIZ.LIZJ(str2, str3, str4);
            }

            @Override // X.C1FMJ
            public final void onSuccess(String filePath) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                File file = new File(filePath);
                DownloadInfo downloadInfo = new DownloadInfo();
                DownloadInfo.Builder builder = new DownloadInfo.Builder();
                downloadInfo.setCurBytes(file.length());
                downloadInfo.setTotalBytes(file.length());
                String separator = File.separator;
                Intrinsics.checkNotNullExpressionValue(separator, "separator");
                C0L8C c0l8c = null;
                String strSubstringAfterLast$default = StringsKt__StringsKt.substringAfterLast$default(filePath, separator, (String) null, 2, (Object) null);
                String strSubstringBeforeLast$default = StringsKt__StringsKt.substringBeforeLast$default(filePath, separator, (String) null, 2, (Object) null);
                C0L8C c0l8c2 = this.LIZ.LIZ;
                if (c0l8c2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadListener");
                } else {
                    c0l8c = c0l8c2;
                }
                builder.name(strSubstringAfterLast$default);
                builder.savePath(strSubstringBeforeLast$default);
                c0l8c.onSuccessed(builder.build());
            }
        })) {
            if (NetworkUtils.isNetworkAvailable(C2317371Fga.LIZ)) {
                LIZJ(str2, str3, str4);
            } else {
                C0L8C c0l8c = this.LIZ;
                if (c0l8c == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadListener");
                    c0l8c = null;
                }
                c0l8c.onFailed(null, new DownloadHttpException(1049, -1, "network is not available"));
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
