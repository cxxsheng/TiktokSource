package com.ss.android.ugc.aweme.shortvideo.reaction.download;

import X.C0G0D;
import X.C0KW4;
import X.C13NO;
import X.C13S7;
import X.C13T6;
import X.C13U1;
import X.C1FMJ;
import X.C20737715ye;
import X.C2236231CXq;
import X.C2259551DPi;
import X.C423330Gc4;
import X.C427330GiW;
import X.C964480b63;
import X.InterfaceC2259561DPj;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feedback.FeedbackServiceProxy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetReactVideoDownloader;
import com.ss.android.ugc.aweme.shortvideo.reaction.download.VideoDownloadPartialResult;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.external.forward.VideoSharePresenter$prepareVideoInfo$1;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class DuetReactVideoDownloader implements DuetReactVideoDownloadService {
    public static volatile DuetReactVideoDownloader LIZJ;
    public Boolean LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(429));

    public static DuetReactVideoDownloader LJFF() {
        if (LIZJ == null) {
            synchronized (DuetReactVideoDownloader.class) {
                if (LIZJ == null) {
                    LIZJ = new DuetReactVideoDownloader();
                }
            }
        }
        return LIZJ;
    }

    public static DuetReactVideoDownloadService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(DuetReactVideoDownloadService.class, false);
        if (serviceFromMap != null) {
            return (DuetReactVideoDownloadService) serviceFromMap;
        }
        return LJFF();
    }

    public static boolean LJII(InterfaceC2259561DPj interfaceC2259561DPj) {
        String from;
        String from2 = null;
        if (interfaceC2259561DPj != null) {
            from = interfaceC2259561DPj.getFrom();
        } else {
            from = null;
        }
        if (!Intrinsics.areEqual(from, "duet")) {
            if (interfaceC2259561DPj != null) {
                from2 = interfaceC2259561DPj.getFrom();
            }
            if (!Intrinsics.areEqual(from2, "DuetMovie")) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static String LJIIIIZZ(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return "";
        }
        String savePath = downloadInfo.getSavePath();
        if (savePath != null && StringsKt__StringsJVMKt.endsWith$default(savePath, "/", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(downloadInfo.getSavePath());
            sb.append(downloadInfo.getName());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(downloadInfo.getSavePath());
        sb2.append(File.separator);
        sb2.append(downloadInfo.getName());
        return StringBuilderCache.release(sb2);
    }

    public final boolean LJIILIIL(InterfaceC2259561DPj interfaceC2259561DPj) {
        String from;
        String from2;
        boolean z = true;
        String str = "";
        if (((IStoryService) this.LIZIZ.getValue()).shareDailyOptimizeOpen()) {
            Boolean bool = this.LIZ;
            if (bool != null) {
                return bool.booleanValue();
            }
            if (interfaceC2259561DPj != null && (from2 = interfaceC2259561DPj.getFrom()) != null) {
                str = from2;
            }
            if (!Intrinsics.areEqual("shareToDaily", str) && !Intrinsics.areEqual("share_memory", str)) {
                z = false;
            } else {
                Intrinsics.areEqual("share_memory", str);
            }
            this.LIZ = Boolean.valueOf(z);
            return z;
        }
        if (interfaceC2259561DPj != null && (from = interfaceC2259561DPj.getFrom()) != null) {
            str = from;
        }
        if (!Intrinsics.areEqual("shareToDaily", str) && !Intrinsics.areEqual("share_memory", str)) {
            return false;
        }
        Intrinsics.areEqual("share_memory", str);
        return true;
    }

    public static List LJIIJ(List list, Video video) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strLIZIZ = C20737715ye.LIZIZ((String) it.next(), video);
            if (strLIZIZ != null) {
                arrayList.add(strLIZIZ);
            }
        }
        return arrayList;
    }

    public static void LJIIL(String str, String str2) {
        String strRelease;
        if (!ABManager.getInstance().getBooleanValue(true, "tools_fix_duet_video_copy_cache_fail", 31744, true)) {
            return;
        }
        if (str != null && StringsKt__StringsJVMKt.endsWith$default(str, "/", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(File.separator);
            sb2.append(str2);
            strRelease = StringBuilderCache.release(sb2);
        }
        File file = new File(strRelease);
        if (file.exists()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                ToolsLogUtil.i(C423330Gc4.LIZIZ, "DuetVideoDownloader: removeExistedFile!");
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.rea16.do.due3", "removeExistedFile", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetReactVideoDownloadService
    public final void LIZLLL(Aweme aweme, String str, String str2, C427330GiW c427330GiW) {
        LIZIZ(null, aweme, str, str2, c427330GiW);
    }

    public final void LJI(List<String> urls, String str, String str2, InterfaceC2259561DPj interfaceC2259561DPj) {
        List<String> listEmptyList;
        final C2259551DPi c2259551DPi;
        Intrinsics.checkNotNullParameter(urls, "urls");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (urls.isEmpty()) {
            return;
        }
        if (urls.size() > 1) {
            listEmptyList = urls.subList(1, urls.size());
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (interfaceC2259561DPj != null) {
            c2259551DPi = new C2259551DPi(urls, interfaceC2259561DPj);
        } else {
            c2259551DPi = null;
        }
        AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.1DRu
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                super.onStart(downloadInfo);
                InterfaceC2259561DPj interfaceC2259561DPj2 = c2259551DPi;
                if (interfaceC2259561DPj2 != null) {
                    interfaceC2259561DPj2.onStart();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                int downloadProcess;
                long curBytes;
                long totalBytes;
                super.onProgress(downloadInfo);
                InterfaceC2259561DPj interfaceC2259561DPj2 = c2259551DPi;
                if (interfaceC2259561DPj2 != null) {
                    if (downloadInfo != null) {
                        downloadProcess = downloadInfo.getDownloadProcess();
                        curBytes = downloadInfo.getCurBytes();
                        totalBytes = downloadInfo.getTotalBytes();
                    } else {
                        downloadProcess = 0;
                        curBytes = 0;
                        totalBytes = 100;
                    }
                    interfaceC2259561DPj2.onProgress(downloadProcess, curBytes, totalBytes);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                String url;
                super.onSuccessed(downloadInfo);
                InterfaceC2259561DPj interfaceC2259561DPj2 = c2259551DPi;
                if (interfaceC2259561DPj2 != null) {
                    if (downloadInfo == null || (url = downloadInfo.getUrl()) == null) {
                        url = "";
                    }
                    this.getClass();
                    interfaceC2259561DPj2.LIZJ(url, 2, null, DuetReactVideoDownloader.LJIIIIZZ(downloadInfo));
                }
                C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DuetVideoDownloader: download success time=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                ToolsLogUtil.i(c423330Gc4, StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String errorMessage;
                String errorMessage2;
                super.onFailed(downloadInfo, baseException);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DuetVideoDownloader: download fail ");
                Integer numValueOf = null;
                if (baseException != null) {
                    errorMessage = baseException.getErrorMessage();
                } else {
                    errorMessage = null;
                }
                sb.append(errorMessage);
                ToolsLogUtil.LIZ(StringBuilderCache.release(sb));
                InterfaceC2259561DPj interfaceC2259561DPj2 = c2259551DPi;
                if (interfaceC2259561DPj2 != null) {
                    if (baseException != null) {
                        errorMessage2 = baseException.getErrorMessage();
                        numValueOf = Integer.valueOf(baseException.getErrorCode());
                    } else {
                        errorMessage2 = null;
                    }
                    interfaceC2259561DPj2.LIZIZ(baseException, numValueOf, errorMessage2);
                }
            }
        };
        DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
        AbsDownloadTask absDownloadTaskWith = downloadServiceManager.getDownloadService().with(urls.get(0));
        absDownloadTaskWith.LIZJ(listEmptyList);
        absDownloadTaskWith.name(str2);
        absDownloadTaskWith.savePath(str);
        absDownloadTaskWith.retryCount(3);
        absDownloadTaskWith.LJJIJIIJIL = 3;
        absDownloadTaskWith.monitorScene("duet_react_video");
        absDownloadTaskWith.autoRemoveListener(downloadServiceManager.isAutoRemoveListener());
        absDownloadTaskWith.setCacheLifeTimeMax(1209600L);
        absDownloadTaskWith.subThreadListener(absDownloadListener);
        absDownloadTaskWith.download();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetReactVideoDownloadService
    public final void LIZ(Aweme aweme, boolean z, String str, String str2, VideoSharePresenter$prepareVideoInfo$1 videoSharePresenter$prepareVideoInfo$1) {
        LJIIJJI(null, aweme, z, str, str2, videoSharePresenter$prepareVideoInfo$1);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetReactVideoDownloadService
    public final void LIZIZ(Video video, Aweme aweme, String str, String str2, InterfaceC2259561DPj interfaceC2259561DPj) {
        boolean booleanValue = false;
        if (LJII(interfaceC2259561DPj)) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "duet_video_partial_downloader", 31744, false);
        }
        LJIIJJI(video, aweme, booleanValue, str, str2, interfaceC2259561DPj);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetReactVideoDownloadService
    public final void LIZJ(String str, String str2, String str3, InterfaceC2259561DPj interfaceC2259561DPj, C964480b63 c964480b63) {
        String str4;
        long jLongValue;
        Long l;
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        final C2259551DPi c2259551DPi = new C2259551DPi(CollectionsKt__CollectionsJVMKt.listOf(str4), interfaceC2259561DPj);
        AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.1DRv
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                super.onStart(downloadInfo);
                InterfaceC2259561DPj interfaceC2259561DPj2 = c2259551DPi;
                if (interfaceC2259561DPj2 != null) {
                    interfaceC2259561DPj2.onStart();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                String url;
                super.onSuccessed(downloadInfo);
                InterfaceC2259561DPj interfaceC2259561DPj2 = c2259551DPi;
                if (interfaceC2259561DPj2 != null) {
                    if (downloadInfo == null || (url = downloadInfo.getUrl()) == null) {
                        url = "";
                    }
                    this.getClass();
                    interfaceC2259561DPj2.LIZJ(url, 2, null, DuetReactVideoDownloader.LJIIIIZZ(downloadInfo));
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                long curBytes;
                long totalBytes;
                Long lValueOf;
                super.onProgress(downloadInfo);
                if (downloadInfo != null) {
                    curBytes = downloadInfo.getCurBytes();
                } else {
                    curBytes = 0;
                }
                if (downloadInfo != null) {
                    totalBytes = downloadInfo.getTotalBytes();
                } else {
                    totalBytes = 100;
                }
                int i = (int) (((curBytes * 1.0f) / totalBytes) * 100);
                if (i < 0 || i > 100) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("progress error, curBytes=");
                    Long lValueOf2 = null;
                    if (downloadInfo != null) {
                        lValueOf = Long.valueOf(downloadInfo.getCurBytes());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    sb.append(",totalBytes=");
                    if (downloadInfo != null) {
                        lValueOf2 = Long.valueOf(downloadInfo.getTotalBytes());
                    }
                    sb.append(lValueOf2);
                    sb.append(",progress=");
                    sb.append(i);
                    ToolsLogUtil.LIZ(StringBuilderCache.release(sb));
                }
                InterfaceC2259561DPj interfaceC2259561DPj2 = c2259551DPi;
                if (interfaceC2259561DPj2 != null) {
                    interfaceC2259561DPj2.onProgress(i, curBytes, totalBytes);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String errorMessage;
                super.onFailed(downloadInfo, baseException);
                InterfaceC2259561DPj interfaceC2259561DPj2 = c2259551DPi;
                if (interfaceC2259561DPj2 != null) {
                    Integer numValueOf = null;
                    if (baseException != null) {
                        errorMessage = baseException.getErrorMessage();
                        numValueOf = Integer.valueOf(baseException.getErrorCode());
                    } else {
                        errorMessage = null;
                    }
                    interfaceC2259561DPj2.LIZIZ(baseException, numValueOf, errorMessage);
                }
            }
        };
        DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
        AbsDownloadTask absDownloadTaskWith = downloadServiceManager.getDownloadService().with(str);
        absDownloadTaskWith.name(str3);
        absDownloadTaskWith.savePath(str2);
        absDownloadTaskWith.monitorScene("duet_react_video");
        if (c964480b63 != null && (l = c964480b63.LIZ) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 1209600;
        }
        absDownloadTaskWith.setCacheLifeTimeMax(jLongValue);
        absDownloadTaskWith.autoRemoveListener(true);
        absDownloadTaskWith.retryCount(downloadServiceManager.getRetryExpCount());
        absDownloadTaskWith.subThreadListener(absDownloadListener);
        absDownloadTaskWith.download();
    }

    public final void LJIIJJI(Video video, final Aweme aweme, final boolean z, final String str, final String str2, final InterfaceC2259561DPj interfaceC2259561DPj) {
        String strRelease;
        VideoUrlModel playAddrH264;
        List<String> listLJIIJ;
        String str3;
        String string;
        VideoDownloadPartialResult videoDownloadPartialResult;
        C13NO hitBitrate;
        Video video2 = video;
        ((IStoryService) this.LIZIZ.getValue()).avPerformanceLog(0, "stream-edit", "downloadBegin");
        if (aweme == null) {
            interfaceC2259561DPj.LIZIZ(new Exception("aweme is null"), -1, "aweme is null");
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        List<String> listLJIIJ2 = null;
        if (str != null && StringsKt__StringsJVMKt.endsWith$default(str, "/", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(File.separator);
            sb2.append(str2);
            strRelease = StringBuilderCache.release(sb2);
        }
        String aid = aweme.getAid();
        if ((video2 != null || (video2 = aweme.getVideo()) != null) && (playAddrH264 = video2.getPlayAddrH264()) != null && !CollectionUtils.isEmpty(playAddrH264.getUrlList())) {
            final boolean zLJIILIIL = LJIILIIL(interfaceC2259561DPj);
            if ((LJII(interfaceC2259561DPj) || zLJIILIIL) && z) {
                C13NO c13noLJIILLIIL = SessionManager.LJJIIZ.LJIILLIIL(aweme.getAid());
                if (c13noLJIILLIIL != null) {
                    listLJIIJ2 = c13noLJIILLIIL.urlList();
                }
                C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("DuetVideoDownloader: cacheUseList = ");
                sb3.append(listLJIIJ2);
                ToolsLogUtil.i(c423330Gc4, StringBuilderCache.release(sb3));
                if (listLJIIJ2 == null) {
                    listLJIIJ2 = LJIIJ(C0G0D.LIZIZ(playAddrH264.getUrlList()), video2);
                }
                listLJIIJ = LJIIJ(listLJIIJ2, video2);
            } else {
                listLJIIJ = LJIIJ(C0G0D.LIZIZ(playAddrH264.getUrlList()), video2);
            }
            final C2259551DPi c2259551DPi = new C2259551DPi(listLJIIJ, interfaceC2259561DPj);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (((IStoryService) this.LIZIZ.getValue()).shareDailyOptimizeOpen()) {
                File file = new File(strRelease);
                if (!file.exists()) {
                    if (!file.getParentFile().exists()) {
                        file.getParentFile().mkdirs();
                    }
                    try {
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.rea16.do.due3", "rea1dowwdow4", "java/io/IOException", ProfileManager.VERSION);
                    }
                    if (!file.createNewFile()) {
                        ToolsLogUtil.LIZ("DuetVideoDownloader: create out file failed");
                        interfaceC2259561DPj.LIZIZ(new Exception("create out file failed"), -1, "create out file failed");
                        return;
                    }
                }
            }
            if (C0KW4.LIZIZ(playAddrH264.getUrlList())) {
                try {
                    List<String> urlList = playAddrH264.getUrlList();
                    if (urlList != null) {
                        str3 = (String) CollectionsKt___CollectionsKt.first((List) urlList);
                    } else {
                        str3 = null;
                    }
                    if (C0KW4.LIZ(str3, strRelease).exists()) {
                        c2259551DPi.LIZJ("local", 0, aweme, strRelease);
                        return;
                    }
                    try {
                        LJIIIZ(interfaceC2259561DPj, zLJIILIIL, jCurrentTimeMillis, strRelease, aweme, listLJIIJ, str, str2);
                    } catch (IOException e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.rea16.do.due3", "rea1dowwdow4", "java/io/IOException", ProfileManager.VERSION);
                        c2259551DPi.LIZIZ(e, -1, e.toString());
                    }
                } catch (IOException e3) {
                    e = e3;
                }
            } else {
                boolean zLIZIZ = false;
                final String str4 = strRelease;
                final List<String> list = listLJIIJ;
                if (!LocalVideoPlayerManager.LIZLLL().LJIIJJI(aid, strRelease, new C1FMJ() { // from class: X.1DPm
                    @Override // X.C1FMJ
                    public final void onFailed() {
                        this.LIZ.LJIIIZ(interfaceC2259561DPj, zLJIILIIL, jCurrentTimeMillis, str4, aweme, list, str, str2);
                    }

                    @Override // X.C1FMJ
                    public final void onSuccess(String str5) {
                        String from;
                        File file2 = new File(str5);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("DuetVideoDownloader: isLocalAvailable=true target=");
                        sb4.append(str5);
                        sb4.append(", exists=");
                        sb4.append(file2.exists());
                        ToolsLogUtil.LIZ(StringBuilderCache.release(sb4));
                        if (!file2.exists()) {
                            this.LIZ.LJIIIZ(interfaceC2259561DPj, zLJIILIIL, jCurrentTimeMillis, str4, aweme, list, str5, str2);
                            return;
                        }
                        FeedbackServiceProxy.INSTANCE.getFeedbackRuntimeBehaviorService().event("download_success");
                        InterfaceC2259561DPj interfaceC2259561DPj2 = c2259551DPi;
                        if (interfaceC2259561DPj2 != null) {
                            interfaceC2259561DPj2.onStart();
                        }
                        InterfaceC2259561DPj interfaceC2259561DPj3 = c2259551DPi;
                        if (interfaceC2259561DPj3 != null) {
                            interfaceC2259561DPj3.onProgress(100, file2.length(), file2.length());
                        }
                        InterfaceC2259561DPj interfaceC2259561DPj4 = c2259551DPi;
                        if (interfaceC2259561DPj4 != null) {
                            interfaceC2259561DPj4.LIZJ("local", 4, aweme, str4);
                        }
                        ToolsLogUtil.LIZ("DuetVideoDownloader: try Use local Video success");
                        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                        InterfaceC2259561DPj interfaceC2259561DPj5 = interfaceC2259561DPj;
                        if (interfaceC2259561DPj5 == null || (from = interfaceC2259561DPj5.getFrom()) == null) {
                            from = "";
                        }
                        eventJsonBuilder.addValuePair("from", from);
                        eventJsonBuilder.addValuePair("stream_edit", Boolean.valueOf(zLJIILIIL));
                        eventJsonBuilder.addValuePair("local_file", Boolean.TRUE);
                        eventJsonBuilder.addValuePair("status", (Integer) 0);
                        JSONObject jSONObjectBuild = eventJsonBuilder.build();
                        EventJsonBuilder eventJsonBuilder2 = new EventJsonBuilder();
                        eventJsonBuilder2.addValuePair("duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        eventJsonBuilder2.addValuePair("filePath", str4);
                        MonitorUtils.monitorEvent("aweme_player_cache_error_rate", jSONObjectBuild, eventJsonBuilder2.build(), null);
                    }
                })) {
                    VideoUrlModel videoUrlModelLJI = C13S7.LJI(video2);
                    if (videoUrlModelLJI != null && (hitBitrate = videoUrlModelLJI.getHitBitrate()) != null) {
                        string = Integer.valueOf(hitBitrate.isBytevc1()).toString();
                    } else {
                        string = null;
                    }
                    C423330Gc4 c423330Gc42 = C423330Gc4.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("enable=");
                    sb4.append(C2236231CXq.LIZ());
                    sb4.append(",bytevc=");
                    sb4.append(string);
                    ToolsLogUtil.i(c423330Gc42, StringBuilderCache.release(sb4));
                    if (ABManager.getInstance().getBooleanValue(true, "duet_video_partial_downloader", 31744, false) && (string == null || string.length() == 0)) {
                        string = "0";
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("bytevc=");
                    sb5.append(string);
                    ToolsLogUtil.i(c423330Gc42, StringBuilderCache.release(sb5));
                    String str5 = "";
                    if (C2236231CXq.LIZ() && CollectionsKt___CollectionsKt.contains((List) DuetVideoCodingWhiteList.LIZ.getValue(), string)) {
                        if (listLJIIJ.isEmpty()) {
                            videoDownloadPartialResult = null;
                        } else {
                            videoDownloadPartialResult = null;
                            if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isFixShareVideoUrl()) {
                                String str6 = (String) CollectionsKt___CollectionsKt.lastOrNull((List) listLJIIJ);
                                if (str6 != null) {
                                    str5 = str6;
                                }
                            } else {
                                str5 = listLJIIJ.get(0);
                            }
                        }
                        if (!LJIILIIL(interfaceC2259561DPj)) {
                            zLIZIZ = C2236231CXq.LIZIZ();
                        }
                        if (z) {
                            videoDownloadPartialResult = new VideoDownloadPartialResult(aweme, str5, strRelease);
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("DuetVideoDownloader: try use video cache url=");
                        sb6.append(str5);
                        sb6.append(", waitCache=");
                        sb6.append(zLIZIZ);
                        sb6.append(", copyUnfinishedCache=");
                        sb6.append(z);
                        ToolsLogUtil.i(c423330Gc42, StringBuilderCache.release(sb6));
                        VideoUrlModel videoUrlModelLJI2 = C13S7.LJI(video2);
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("DuetVideoDownloader: cacheSize=");
                        sb7.append(C13S7.LIZLLL(videoUrlModelLJI2));
                        sb7.append(" getVideoSize= ");
                        sb7.append(C13S7.LJII(videoUrlModelLJI2));
                        sb7.append(' ');
                        ToolsLogUtil.i(c423330Gc42, StringBuilderCache.release(sb7));
                        final String str7 = str5;
                        final String str8 = strRelease;
                        final List<String> list2 = listLJIIJ;
                        final VideoDownloadPartialResult videoDownloadPartialResult2 = videoDownloadPartialResult;
                        final Video video3 = video2;
                        final boolean z2 = zLIZIZ;
                        C13T6 c13t6 = new C13T6() { // from class: X.1DPo
                            @Override // X.C13T6
                            public final void LIZ(int i) {
                                String from;
                                C423330Gc4 c423330Gc43 = C423330Gc4.LIZIZ;
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("DuetVideoDownloader: copy video cache error , isWaitCache ");
                                sb8.append(C2236231CXq.LIZIZ());
                                ToolsLogUtil.i(c423330Gc43, StringBuilderCache.release(sb8));
                                EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                                InterfaceC2259561DPj interfaceC2259561DPj2 = interfaceC2259561DPj;
                                if (interfaceC2259561DPj2 == null || (from = interfaceC2259561DPj2.getFrom()) == null) {
                                    from = "";
                                }
                                eventJsonBuilder.addValuePair("from", from);
                                eventJsonBuilder.addValuePair("local_file", Boolean.FALSE);
                                eventJsonBuilder.addValuePair("stream_edit", Boolean.valueOf(zLJIILIIL));
                                eventJsonBuilder.addValuePair("status", (Integer) 1);
                                JSONObject jSONObjectBuild = eventJsonBuilder.build();
                                EventJsonBuilder eventJsonBuilder2 = new EventJsonBuilder();
                                eventJsonBuilder2.addValuePair("duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                eventJsonBuilder2.addValuePair("filePath", str8);
                                eventJsonBuilder2.addValuePair(PushMessageHelper.ERROR_TYPE, Integer.valueOf(i));
                                eventJsonBuilder2.addValuePair("cur_url", str7);
                                MonitorUtils.monitorEvent("aweme_player_cache_error_rate", jSONObjectBuild, eventJsonBuilder2.build(), null);
                                if (this.LIZ.LJIILIIL(interfaceC2259561DPj)) {
                                    InterfaceC2259561DPj interfaceC2259561DPj3 = interfaceC2259561DPj;
                                    if (interfaceC2259561DPj3 != null) {
                                        Aweme aweme2 = aweme;
                                        String str9 = (String) CollectionsKt___CollectionsKt.lastOrNull((List) list2);
                                        if (str9 == null) {
                                            str9 = "";
                                        }
                                        interfaceC2259561DPj3.LIZJ(str9, 3, aweme2, "");
                                    }
                                    ToolsLogUtil.i(c423330Gc43, "DuetVideoDownloader: copy cache failed onCopyError, use stream url....");
                                    return;
                                }
                                DuetReactVideoDownloader duetReactVideoDownloader = this.LIZ;
                                String str10 = str;
                                String str11 = str2;
                                duetReactVideoDownloader.getClass();
                                DuetReactVideoDownloader.LJIIL(str10, str11);
                                this.LIZ.LJI(list2, str, str2, interfaceC2259561DPj);
                                ToolsLogUtil.i(c423330Gc43, "DuetVideoDownloader: copy cache failed onCopyError, will download....");
                            }

                            @Override // X.C13T6
                            public final void LIZIZ(long j, long j2, String str9) {
                                C423330Gc4 c423330Gc43 = C423330Gc4.LIZIZ;
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("DuetVideoDownloader: onFileInfo() called with: mediaSize = ");
                                sb8.append(j);
                                sb8.append(", cacheSizeFromZero = ");
                                sb8.append(j2);
                                sb8.append(", localFilePath = ");
                                sb8.append(str9);
                                ToolsLogUtil.i(c423330Gc43, StringBuilderCache.release(sb8));
                                VideoDownloadPartialResult videoDownloadPartialResult3 = videoDownloadPartialResult2;
                                if (videoDownloadPartialResult3 != null) {
                                    videoDownloadPartialResult3.setMediaSize(Long.valueOf(j));
                                    videoDownloadPartialResult3.setCacheSizeFromZero(Long.valueOf(j2));
                                    videoDownloadPartialResult3.setLocalFilePath(str9);
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:28:0x00e4  */
                            @Override // X.C13T6
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onCopyComplete(boolean r38, int r39, java.lang.String r40) {
                                /*
                                    Method dump skipped, instructions count: 734
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C2259611DPo.onCopyComplete(boolean, int, java.lang.String):void");
                            }
                        };
                        SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(video2, aweme);
                        IVideoPreloadManager iVideoPreloadManagerLIZ = C13U1.LIZ();
                        if (iVideoPreloadManagerLIZ != null) {
                            iVideoPreloadManagerLIZ.LJIIL(simVideoUrlModelLIZJ, strRelease, zLIZIZ, z, c13t6);
                            return;
                        }
                        return;
                    }
                    ToolsLogUtil.i(c423330Gc42, "DuetVideoDownloader: not use video cache");
                    if (LJIILIIL(interfaceC2259561DPj)) {
                        String str9 = (String) CollectionsKt___CollectionsKt.lastOrNull((List) listLJIIJ);
                        if (str9 == null) {
                            str9 = "";
                        }
                        interfaceC2259561DPj.LIZJ(str9, 3, aweme, "");
                        ToolsLogUtil.i(c423330Gc42, "DuetVideoDownloader: cache experiment not open, use stream url....");
                        return;
                    }
                    LJIIL(str, str2);
                    LJI(listLJIIJ, str, str2, interfaceC2259561DPj);
                    ToolsLogUtil.i(c423330Gc42, "DuetVideoDownloader: cache experiment not open, will download....");
                }
            }
        }
    }

    public final void LJIIIZ(InterfaceC2259561DPj interfaceC2259561DPj, boolean z, long j, String str, Aweme aweme, List<String> list, String str2, String str3) {
        String from;
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        if (interfaceC2259561DPj == null || (from = interfaceC2259561DPj.getFrom()) == null) {
            from = "";
        }
        eventJsonBuilder.addValuePair("from", from);
        eventJsonBuilder.addValuePair("stream_edit", Boolean.valueOf(z));
        eventJsonBuilder.addValuePair("local_file", Boolean.TRUE);
        eventJsonBuilder.addValuePair("status", (Integer) 1);
        JSONObject jSONObjectBuild = eventJsonBuilder.build();
        EventJsonBuilder eventJsonBuilder2 = new EventJsonBuilder();
        eventJsonBuilder2.addValuePair("duration", Long.valueOf(System.currentTimeMillis() - j));
        eventJsonBuilder2.addValuePair("filePath", str);
        eventJsonBuilder2.addValuePair("error_reason", "local_file_error");
        MonitorUtils.monitorEvent("aweme_player_cache_error_rate", jSONObjectBuild, eventJsonBuilder2.build(), null);
        if (LJIILIIL(interfaceC2259561DPj)) {
            if (interfaceC2259561DPj != null) {
                String str4 = (String) CollectionsKt___CollectionsKt.lastOrNull((List) list);
                if (str4 == null) {
                    str4 = "";
                }
                interfaceC2259561DPj.LIZJ(str4, 3, aweme, "");
            }
            ToolsLogUtil.LIZ("DuetVideoDownloader: try Use local Video failed, use stream url");
            return;
        }
        LJIIL(str2, str3);
        LJI(list, str2, str3, interfaceC2259561DPj);
        ToolsLogUtil.LIZ("DuetVideoDownloader: try Use local Video failed");
    }
}
