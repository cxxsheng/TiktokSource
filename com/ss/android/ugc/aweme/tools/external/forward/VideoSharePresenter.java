package com.ss.android.ugc.aweme.tools.external.forward;

import X.C018W;
import X.C0G0D;
import X.C0KW4;
import X.C0L45;
import X.C0L8H;
import X.C0L97;
import X.C2227308hI;
import X.C542250L8i;
import X.C542300L8n;
import Y.AConsumerS99S0100000_12;
import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleInputParam;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetReactVideoDownloadService;
import com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetReactVideoDownloader;
import com.ss.android.ugc.aweme.tools.external.forward.VideoSharePresenter;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class VideoSharePresenter {
    public final Context LIZ;
    public final Aweme LIZIZ;
    public final VideoShareToDailyListener LIZJ;
    public final C542300L8n LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Function3<C0L8H, BlackAreaDetectResultWrapper, CanvasNewStyleConfig, Unit> LJI;
    public Pair<Integer, Integer> LJII;
    public final C0L8H LJIIIIZZ;
    public Pair<Integer, Integer> LJIIIZ;
    public final Lazy LJIIJ;

    public final IStoryService LIZJ() {
        return (IStoryService) this.LJIIJ.getValue();
    }

    public final Pair<Integer, Integer> LIZ() {
        Integer numValueOf;
        Pair<Integer, Integer> pair;
        if (this.LJIIIZ == null) {
            Video video = this.LIZIZ.getVideo();
            Integer numValueOf2 = null;
            if (video != null) {
                numValueOf = Integer.valueOf(video.getWidth());
            } else {
                numValueOf = null;
            }
            Integer numValueOf3 = Integer.valueOf(C0G0D.LJI(numValueOf));
            Video video2 = this.LIZIZ.getVideo();
            if (video2 != null) {
                numValueOf2 = Integer.valueOf(video2.getHeight());
            }
            Pair pair2 = new Pair(numValueOf3, Integer.valueOf(C0G0D.LJI(numValueOf2)));
            int iIntValue = this.LJII.getFirst().intValue();
            int iIntValue2 = this.LJII.getSecond().intValue();
            float fLJFF = FowardUtilKt.LJFF() * 0.58f;
            float f = iIntValue2 * fLJFF;
            float f2 = iIntValue * fLJFF;
            if (f < (((Number) pair2.getSecond()).intValue() / ((Number) pair2.getFirst()).intValue()) * f2) {
                pair = TuplesKt.to(Integer.valueOf((int) Math.ceil((((Number) pair2.getFirst()).intValue() / ((Number) pair2.getSecond()).intValue()) * f)), Integer.valueOf((int) Math.ceil(r4)));
            } else {
                pair = TuplesKt.to(Integer.valueOf((int) Math.ceil(f2)), Integer.valueOf((int) Math.ceil(f2 / (((Number) pair2.getFirst()).intValue() / ((Number) pair2.getSecond()).intValue()))));
            }
            this.LJIIIZ = pair;
        }
        Pair<Integer, Integer> pair3 = this.LJIIIZ;
        Intrinsics.checkNotNull(pair3);
        return pair3;
    }

    public final float LIZIZ(String str) {
        TextView textView = new TextView(this.LIZ);
        textView.setTextSize(13.0f);
        textView.setText(str);
        return Layout.getDesiredWidth(textView.getText().toString(), 0, textView.getText().length(), textView.getPaint());
    }

    public final void LJ(String str, List<String> list, String str2, ShareVideoToStoryModel shareVideoToStoryModel) {
        VideoUrlModel playAddrH264;
        Intrinsics.checkNotNullParameter(shareVideoToStoryModel, "shareVideoToStoryModel");
        boolean zShareDailyOptimizeOpen = LIZJ().shareDailyOptimizeOpen();
        IStoryService iStoryServiceLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("se-");
        sb.append(true);
        sb.append("-opt-");
        sb.append(zShareDailyOptimizeOpen);
        iStoryServiceLIZJ.avPerformanceLog(3, "stream-edit", StringBuilderCache.release(sb));
        Video video = this.LIZIZ.getVideo();
        if (video != null) {
            playAddrH264 = video.getPlayAddrH264();
        } else {
            playAddrH264 = null;
        }
        boolean z = false;
        if (playAddrH264 != null && !CollectionUtils.isEmpty(playAddrH264.getUrlList())) {
            String strCacheDir = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().cacheConfig().cacheDir();
            String strMd5Hex = DigestUtils.md5Hex(playAddrH264.toString());
            DuetReactVideoDownloadService duetReactVideoDownloadServiceLJ = DuetReactVideoDownloader.LJ();
            Video video2 = this.LIZIZ.getVideo();
            if (video2 != null && video2.hasValidDash()) {
                z = true;
            }
            boolean z2 = !z;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (duetReactVideoDownloadServiceLJ != null) {
                Aweme aweme = this.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strMd5Hex);
                sb2.append(".mp4");
                duetReactVideoDownloadServiceLJ.LIZ(aweme, z2, strCacheDir, StringBuilderCache.release(sb2), new VideoSharePresenter$prepareVideoInfo$1(this, z2, jCurrentTimeMillis, str, list, str2, shareVideoToStoryModel));
                return;
            }
            return;
        }
        C0L97.LIZIZ(0, "prepareMaterial", this.LJFF);
        C542250L8i.LIZJ(C542250L8i.LIZIZ(shareVideoToStoryModel));
        this.LIZJ.onAnyFail();
    }

    public final void LIZLLL(final BlackAreaDetectResultWrapper blackAreaDetectResultWrapper, final CanvasNewStyleConfig canvasNewStyleConfig, CanvasNewStyleInputParam canvasNewStyleInputParam, String str) {
        float f;
        float fFloatValue;
        List<String> urlList;
        String str2;
        int i;
        Function0 function0;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Pair pair;
        Video video;
        UrlModel originCover;
        List<String> urlList2;
        UrlModel originCover2;
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().avPerformanceLog(1, "stream-edit", "onStoryServiceReadyBack");
        C0L8H c0l8h = this.LJIIIIZZ;
        String strValueOf = String.valueOf(c0l8h.LIZIZ);
        if (TextUtils.isEmpty(strValueOf)) {
            new Pair(Float.valueOf(0.0f), Float.valueOf(0.0f));
        } else {
            Pair<Integer, Integer> pairLIZ = LIZ();
            if (C018W.LIZ) {
                new Pair(Float.valueOf(0.21000001f), Float.valueOf((((pairLIZ.getSecond().floatValue() / 2.0f) + UnitUtils.dp2px(2.0d)) / this.LJII.getSecond().floatValue()) + 0.5f));
            } else {
                new Pair(Float.valueOf((((this.LJII.getFirst().intValue() - pairLIZ.getFirst().intValue()) + LIZIZ(strValueOf)) / 2.0f) / this.LJII.getFirst().floatValue()), Float.valueOf((((pairLIZ.getSecond().floatValue() / 2.0f) + UnitUtils.dp2px(15.0d)) / this.LJII.getSecond().floatValue()) + 0.5f));
            }
        }
        float f2 = 2;
        float f3 = 110;
        c0l8h.LJFF = (((((this.LJII.getSecond().intValue() - r2.getSecond().intValue()) / f2) + ((int) FunctoolsKt.LIZJ(13))) + LIZ().getSecond().floatValue()) + f3) / this.LJII.getSecond().intValue();
        canvasNewStyleConfig.setCanvasNewStyleInputParam(canvasNewStyleInputParam);
        if (StringUtilsKt.isNonNullOrEmpty(canvasNewStyleConfig.getAnimPath())) {
            f = 1.3f;
        } else {
            f = 1.0f;
        }
        float f4 = f * 0.58f;
        int iIntValue = this.LJII.getFirst().intValue();
        int iIntValue2 = this.LJII.getSecond().intValue();
        Pair<Integer, Integer> pairLIZ2 = LIZ();
        if (pairLIZ2.getFirst().intValue() > pairLIZ2.getSecond().intValue()) {
            fFloatValue = (pairLIZ2.getSecond().floatValue() * 1.0f) / ((pairLIZ2.getFirst().floatValue() * 1.0f) / iIntValue);
        } else {
            fFloatValue = iIntValue2;
        }
        canvasNewStyleConfig.setVideoRectTopPixel((iIntValue2 - ((int) (fFloatValue * f4))) / f2);
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).storyService().avPerformanceLog(1, "stream-edit", "beginCalculateBackgroundColor");
        Video video2 = this.LIZIZ.getVideo();
        if (video2 != null && (originCover2 = video2.getOriginCover()) != null) {
            urlList = originCover2.getUrlList();
        } else {
            urlList = null;
        }
        String str3 = "";
        if (CollectionUtils.isEmpty(urlList) || (video = this.LIZIZ.getVideo()) == null || (originCover = video.getOriginCover()) == null || (urlList2 = originCover.getUrlList()) == null || (str2 = (String) CollectionsKt___CollectionsKt.last((List) urlList2)) == null) {
            str2 = "";
        }
        canvasNewStyleConfig.setCoverUrl(str2);
        Pair<Integer, Integer> pairLIZ3 = LIZ();
        canvasNewStyleConfig.setVideoFrameWidth(pairLIZ3.getFirst().intValue());
        canvasNewStyleConfig.setVideoFrameHeight(pairLIZ3.getSecond().intValue());
        C542300L8n c542300L8n = this.LIZLLL;
        if (c542300L8n != null) {
            this.LJIIIIZZ.LJII = UnitUtils.px2sp(UnitUtils.dp2px(36.0d));
            C0L8H c0l8h2 = this.LJIIIIZZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(new SimpleDateFormat("yyyy.MM.dd", Locale.CHINA).format(Long.valueOf(this.LIZIZ.getCreateTime() * 1000)));
            sb.append("  #");
            sb.append(c542300L8n.LIZIZ);
            sb.append(' ');
            c0l8h2.LJI = StringBuilderCache.release(sb);
            C0L8H c0l8h3 = this.LJIIIIZZ;
            int i2 = c0l8h3.LJII;
            Aweme aweme = this.LIZIZ;
            Pair<Integer, Integer> screenSize = this.LJII;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(screenSize, "screenSize");
            Video video3 = aweme.getVideo();
            if (video3 != null) {
                numValueOf3 = Integer.valueOf(video3.getWidth());
            } else {
                numValueOf3 = null;
            }
            int iLJI = C0G0D.LJI(numValueOf3);
            Video video4 = aweme.getVideo();
            if (video4 != null) {
                numValueOf4 = Integer.valueOf(video4.getHeight());
            } else {
                numValueOf4 = null;
            }
            Pair<Integer, Integer> pairLIZ4 = C0L45.LIZ(iLJI, C0G0D.LJI(numValueOf4), null);
            int iIntValue3 = screenSize.getFirst().intValue();
            float fIntValue = screenSize.getSecond().intValue() * 0.65f;
            float f5 = iIntValue3 * 0.65f;
            if (fIntValue < (pairLIZ4.getSecond().intValue() / pairLIZ4.getFirst().intValue()) * f5) {
                pair = TuplesKt.to(Integer.valueOf((int) Math.ceil((pairLIZ4.getFirst().intValue() / pairLIZ4.getSecond().intValue()) * fIntValue)), Integer.valueOf((int) Math.ceil(r3)));
            } else {
                pair = TuplesKt.to(Integer.valueOf((int) Math.ceil(f5)), Integer.valueOf((int) Math.ceil(f5 / (pairLIZ4.getFirst().intValue() / pairLIZ4.getSecond().intValue()))));
            }
            Pair<Float, Float> pair2 = TuplesKt.to(Float.valueOf(0.5f), Float.valueOf((((((this.LJII.getSecond().intValue() - ((Number) pair.getSecond()).intValue()) / f2) + i2) + ((Number) pair.getSecond()).floatValue()) + f3) / this.LJII.getSecond().intValue()));
            Intrinsics.checkNotNullParameter(pair2, "<set-?>");
            c0l8h3.LJIIIIZZ = pair2;
            function0 = null;
            i = 1;
        } else {
            i = 1;
            function0 = null;
        }
        IExternalService.Companion.getOrDefault$default(companion, function0, i, function0).storyService().clearFirstFrameBitmap();
        Video video5 = this.LIZIZ.getVideo();
        if (video5 != null) {
            numValueOf = Integer.valueOf(video5.getWidth());
        } else {
            numValueOf = null;
        }
        int iLJI2 = C0G0D.LJI(numValueOf);
        Video video6 = this.LIZIZ.getVideo();
        if (video6 != null) {
            numValueOf2 = Integer.valueOf(video6.getHeight());
        } else {
            numValueOf2 = null;
        }
        int iLJI3 = C0G0D.LJI(numValueOf2);
        if (CollectionUtils.isEmpty(canvasNewStyleInputParam.getBackgroundPath())) {
            UrlModel originCover3 = null;
            IStoryService iStoryServiceStoryService = IExternalService.Companion.getOrDefault$default(companion, null, i, null).storyService();
            Video video7 = this.LIZIZ.getVideo();
            if (video7 != null) {
                originCover3 = video7.getOriginCover();
            }
            iStoryServiceStoryService.calculateBackgroundColor(str, iLJI2, iLJI3, str2, blackAreaDetectResultWrapper, C2227308hI.LIZ(originCover3)).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS235S0300000_12(this, blackAreaDetectResultWrapper, canvasNewStyleConfig, 88), 106), new AConsumerS99S0100000_12((Function1) new ALambdaS235S0300000_12(this, blackAreaDetectResultWrapper, canvasNewStyleConfig, 89), 106));
            return;
        }
        List<String> backgroundPath = canvasNewStyleInputParam.getBackgroundPath();
        if (!CollectionUtils.isEmpty(backgroundPath)) {
            Intrinsics.checkNotNull(backgroundPath);
            Iterator<T> it = backgroundPath.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str4 = (String) it.next();
                if (!TextUtils.isEmpty(str4)) {
                    str3 = str4;
                    break;
                }
            }
        }
        if (TextUtils.isEmpty(str3)) {
            this.LJI.invoke(this.LJIIIIZZ, blackAreaDetectResultWrapper, canvasNewStyleConfig);
            return;
        }
        if (C0KW4.LIZIZ(CollectionsKt__CollectionsKt.arrayListOf(str3))) {
            if (new File(str3).exists()) {
                this.LJIIIIZZ.LIZLLL = str3;
            }
            this.LJI.invoke(this.LJIIIIZZ, blackAreaDetectResultWrapper, canvasNewStyleConfig);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.LIZ.getApplicationContext()).getAbsolutePath());
        sb2.append(File.separator);
        sb2.append("picture/video_bgm");
        final String strRelease = StringBuilderCache.release(sb2);
        FileUtils.LIZJ(strRelease, false);
        final String strHexDigest = Md5Utils.hexDigest(str3);
        DownloadTask downloadTaskWith = BaseDownloader.with(this.LIZ);
        downloadTaskWith.url(str3);
        downloadTaskWith.ignoreDataVerify(true);
        downloadTaskWith.savePath(strRelease);
        downloadTaskWith.name(strHexDigest);
        downloadTaskWith.monitorScene("video_share_resource_2");
        downloadTaskWith.subThreadListener(new IDownloadListener() { // from class: X.0L8K
            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstStart(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstSuccess(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPrepare(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                File file = new File(strRelease, strHexDigest);
                if (file.exists()) {
                    this.a.LJIIIIZZ.LIZLLL = file.getAbsolutePath();
                }
                VideoSharePresenter videoSharePresenter = this.a;
                videoSharePresenter.LJI.invoke(videoSharePresenter.LJIIIIZZ, blackAreaDetectResultWrapper, canvasNewStyleConfig);
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                VideoSharePresenter videoSharePresenter = this.a;
                videoSharePresenter.LJI.invoke(videoSharePresenter.LJIIIIZZ, blackAreaDetectResultWrapper, canvasNewStyleConfig);
            }
        });
        downloadTaskWith.download();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoSharePresenter(Context context, Aweme aweme, VideoShareToDailyListener listener, C542300L8n c542300L8n, String nickname, String str, Function3<? super C0L8H, ? super BlackAreaDetectResultWrapper, ? super CanvasNewStyleConfig, Unit> dataCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(dataCallback, "dataCallback");
        this.LIZ = context;
        this.LIZIZ = aweme;
        this.LIZJ = listener;
        this.LIZLLL = c542300L8n;
        this.LJ = nickname;
        this.LJFF = str;
        this.LJI = dataCallback;
        this.LJII = new Pair<>(Integer.valueOf(ScreenUtils.getScreenWidth(context)), Integer.valueOf(ScreenUtils.getScreenHeight(context)));
        this.LJIIIIZZ = new C0L8H();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(484));
        IExternalService.Companion.loadPlugin().then(new ALambdaS896S0100000_12(this, 1012));
    }
}
