package com.ss.android.ugc.musicprovider.download;

import X.AbstractC19720311yw;
import X.C1234190i74;
import X.C1DQS;
import X.C1DRT;
import X.C1DRY;
import X.C2231991CHi;
import X.C2259911DQs;
import X.InterfaceC20148213ll;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.abtest.MusicBeatFileDownloadGzip;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.musicprovider.util.RhythmMusicUtil;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MusicBeatFileDownloadTask implements C1DRY {
    public static final Lazy<C2231991CHi> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(724));
    public final UrlModel LIZ;
    public final String LIZIZ;
    public final CountDownLatch LIZJ;
    public final String LIZLLL;
    public int LJ;
    public MusicBeatFileDownloadTask$start$1 LJFF;
    public InterfaceC20148213ll LJI;
    public C1DRT LJII;

    @Override // X.C1DRY
    public final void cancel() {
        Downloader.getInstance(IMusicExternalServiceKt.LIZ().LIZIZ().getApplication()).removeSubThreadListener(this.LJ, this.LJFF);
        this.LJII = null;
    }

    @Override // X.C1DRY
    public final void release() {
        Downloader.getInstance(IMusicExternalServiceKt.LIZ().LIZIZ().getApplication()).removeSubThreadListener(this.LJ, this.LJFF);
        this.LJII = null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.musicprovider.download.MusicBeatFileDownloadTask$start$1] */
    public final void LIZ() {
        HttpHeader httpHeader;
        if (!C2259911DQs.LJ(this.LIZ)) {
            CountDownLatch countDownLatch = this.LIZJ;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Download Music Beat illegal beat url: ");
            sb.append(C2259911DQs.LJI(this.LIZ));
            c1dqsLJIIJ.e(StringBuilderCache.release(sb));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (MusicBeatFileDownloadGzip.enable()) {
            httpHeader = new HttpHeader("Accept-Encoding", "gzip");
        } else {
            httpHeader = new HttpHeader("Accept-Encoding", " ");
        }
        arrayList.add(httpHeader);
        this.LJFF = new AbstractC19720311yw() { // from class: com.ss.android.ugc.musicprovider.download.MusicBeatFileDownloadTask$start$1
            {
                super("MusicBeatDownloader callback");
            }

            @Override // X.AbstractC19720311yw, com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                super.onPause(downloadInfo);
                CountDownLatch countDownLatch2 = this.b.LIZJ;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
            }

            @Override // X.AbstractC19720311yw, com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                super.onCanceled(downloadInfo);
                InterfaceC20148213ll interfaceC20148213ll = this.b.LJI;
                if (interfaceC20148213ll != null) {
                    interfaceC20148213ll.onCancel();
                }
                CountDownLatch countDownLatch2 = this.b.LIZJ;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                MusicBeatFileDownloadTask musicBeatFileDownloadTask = this.b;
                C1DRT c1drt = musicBeatFileDownloadTask.LJII;
                if (c1drt != null) {
                    c1drt.LIZLLL(musicBeatFileDownloadTask.LIZIZ, musicBeatFileDownloadTask);
                }
            }

            @Override // X.AbstractC19720311yw, com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                super.onStart(downloadInfo);
                MusicBeatFileDownloadTask musicBeatFileDownloadTask = this.b;
                C1DRT c1drt = musicBeatFileDownloadTask.LJII;
                if (c1drt != null) {
                    c1drt.LIZ(musicBeatFileDownloadTask.LIZIZ, musicBeatFileDownloadTask);
                }
                InterfaceC20148213ll interfaceC20148213ll = this.b.LJI;
                if (interfaceC20148213ll != null) {
                    interfaceC20148213ll.onStart();
                }
                C1DQS c1dqsLJIIJ2 = IMusicExternalServiceKt.LIZ().LJIIJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Download Music Beat start time: ");
                sb2.append(System.currentTimeMillis());
                c1dqsLJIIJ2.d(StringBuilderCache.release(sb2));
            }

            @Override // X.AbstractC19720311yw, com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                String targetFilePath;
                super.onSuccessed(downloadInfo);
                InterfaceC20148213ll interfaceC20148213ll = this.b.LJI;
                Long lValueOf = null;
                if (interfaceC20148213ll != null) {
                    if (downloadInfo == null || (targetFilePath = downloadInfo.getTargetFilePath()) == null) {
                        targetFilePath = "";
                    }
                    interfaceC20148213ll.LIZ(targetFilePath, null);
                }
                C1DQS c1dqsLJIIJ2 = IMusicExternalServiceKt.LIZ().LJIIJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Download Music Beat success time: ");
                sb2.append(System.currentTimeMillis());
                sb2.append(" duration: ");
                if (downloadInfo != null) {
                    lValueOf = Long.valueOf(downloadInfo.getDownloadTime());
                }
                sb2.append(lValueOf);
                c1dqsLJIIJ2.d(StringBuilderCache.release(sb2));
                CountDownLatch countDownLatch2 = this.b.LIZJ;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                MusicBeatFileDownloadTask musicBeatFileDownloadTask = this.b;
                C1DRT c1drt = musicBeatFileDownloadTask.LJII;
                if (c1drt != null) {
                    c1drt.LIZLLL(musicBeatFileDownloadTask.LIZIZ, musicBeatFileDownloadTask);
                }
                C1234190i74.LIZ.LJFF().LJJJJLL(new ALambdaS932S0100000_48(downloadInfo, 497));
            }

            @Override // X.AbstractC19720311yw, com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String connectionUrl;
                super.onFailed(downloadInfo, baseException);
                InterfaceC20148213ll interfaceC20148213ll = this.b.LJI;
                if (interfaceC20148213ll != null) {
                    interfaceC20148213ll.LIZIZ(new DownloadException());
                }
                C1DQS c1dqsLJIIJ2 = IMusicExternalServiceKt.LIZ().LJIIJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Download Music Beat beat url fail, cur url: ");
                Integer numValueOf = null;
                if (downloadInfo != null) {
                    connectionUrl = downloadInfo.getConnectionUrl();
                } else {
                    connectionUrl = null;
                }
                sb2.append(connectionUrl);
                sb2.append(",retry url index: ");
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getCurBackUpUrlIndex());
                }
                sb2.append(numValueOf);
                c1dqsLJIIJ2.d(StringBuilderCache.release(sb2));
                CountDownLatch countDownLatch2 = this.b.LIZJ;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                MusicBeatFileDownloadTask musicBeatFileDownloadTask = this.b;
                C1DRT c1drt = musicBeatFileDownloadTask.LJII;
                if (c1drt != null) {
                    c1drt.LIZLLL(musicBeatFileDownloadTask.LIZIZ, musicBeatFileDownloadTask);
                }
                C1234190i74.LIZ.LJFF().LJJJJLL(new ALambdaS932S0100000_48(downloadInfo, 496));
            }
        };
        C1DQS c1dqsLJIIJ2 = IMusicExternalServiceKt.LIZ().LJIIJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Download Music Beat url: ");
        sb2.append(C2259911DQs.LIZJ(this.LIZ));
        c1dqsLJIIJ2.i(StringBuilderCache.release(sb2));
        DownloadTask downloadTaskWith = BaseDownloader.with(IMusicExternalServiceKt.LIZ().LIZIZ().getApplication());
        downloadTaskWith.url(C2259911DQs.LIZJ(this.LIZ));
        downloadTaskWith.backUpUrls(C2259911DQs.LIZ(this.LIZ));
        downloadTaskWith.savePath(RhythmMusicUtil.MUSIC_RHYTHM_DIR);
        downloadTaskWith.name(this.LIZLLL);
        downloadTaskWith.retryCount(3);
        downloadTaskWith.monitorScene("music_beat_file");
        downloadTaskWith.subThreadListener(this.LJFF);
        downloadTaskWith.extraHeaders(arrayList);
        this.LJ = downloadTaskWith.download();
    }

    public MusicBeatFileDownloadTask(UrlModel beatUrl, String musicPath, String musicId, CountDownLatch countDownLatch) {
        Intrinsics.checkNotNullParameter(beatUrl, "beatUrl");
        Intrinsics.checkNotNullParameter(musicPath, "musicPath");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        this.LIZ = beatUrl;
        this.LIZIZ = musicId;
        this.LIZJ = countDownLatch;
        this.LJ = -1;
        String str = RhythmMusicUtil.MUSIC_RHYTHM_DIR;
        StringBuilder sb = StringBuilderCache.get();
        String str2 = RhythmMusicUtil.MUSIC_RHYTHM_DIR;
        sb.append(str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DigestUtils.md5Hex(musicPath));
        sb2.append(".json");
        sb.append(StringBuilderCache.release(sb2));
        Intrinsics.checkNotNullExpressionValue(StringBuilderCache.release(sb), "getRhythmMusicFilePath(...)");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(DigestUtils.md5Hex(musicPath));
        sb3.append(".json");
        String strRelease = StringBuilderCache.release(sb3);
        Intrinsics.checkNotNullExpressionValue(strRelease, "getMusicRhythmFileName(...)");
        this.LIZLLL = strRelease;
        FileUtils.LIZJ(str2, false);
    }
}
