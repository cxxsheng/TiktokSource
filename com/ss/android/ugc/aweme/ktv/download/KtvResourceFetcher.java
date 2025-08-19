package com.ss.android.ugc.aweme.ktv.download;

import X.AbstractC19720311yw;
import X.C02SC;
import X.C1DRP;
import X.C2259911DQs;
import X.C2259971DQy;
import X.C2260041DRf;
import X.C2260161DRr;
import X.C2260171DRs;
import X.C2260181DRt;
import X.C2260241DRz;
import X.InterfaceC20148213ll;
import Y.AConsumerS135S0100000_48;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.ktv.download.KtvResourceFetcher;
import com.ss.android.ugc.aweme.music.network.MusicApiService;
import com.ss.android.ugc.aweme.music.service.KtvDownloadResponse;
import com.ss.android.ugc.aweme.music.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS172S1100000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class KtvResourceFetcher {
    public final Context LIZ;
    public final C1DRP LIZIZ;
    public final C2260161DRr LIZJ;
    public final Lazy LIZLLL;
    public DoubleBallLoadingDialog LJ;
    public UrlModel LJFF;
    public UrlModel LJI;
    public UrlModel LJII;
    public UrlModel LJIIIIZZ;
    public KtvDownloadResponse LJIIIZ;
    public C2260041DRf LJIIJ;

    public final void LJFF() {
        LIZ();
        this.LIZIZ.LIZLLL();
        this.LIZJ.LIZ();
        ((C2260171DRs) this.LIZLLL.getValue()).LIZ();
    }

    public final void LIZ() {
        try {
            DoubleBallLoadingDialog doubleBallLoadingDialog = this.LJ;
            if (doubleBallLoadingDialog != null && doubleBallLoadingDialog.isShowing()) {
                DoubleBallLoadingDialog doubleBallLoadingDialog2 = this.LJ;
                if (doubleBallLoadingDialog2 != null) {
                    doubleBallLoadingDialog2.dismiss();
                }
                this.LJ = null;
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kt.do.ktv10", "disdi", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.kt.do.ktv10", "disdi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1DRp] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1DRi] */
    public final void LIZJ() {
        List<String> urlList;
        C2260161DRr c2260161DRr = this.LIZJ;
        UrlModel urlModel = this.LJII;
        Intrinsics.checkNotNull(urlModel);
        final ?? r3 = new InterfaceC20148213ll() { // from class: X.1DRi
            @Override // X.InterfaceC20148213ll
            public final void onStart() {
            }

            @Override // X.InterfaceC20148213ll
            public final void onCancel() {
                this.LIZ.LJFF();
                C2260041DRf c2260041DRf = this.LIZ.LJIIJ;
                if (c2260041DRf == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadListener");
                    c2260041DRf = null;
                }
                c2260041DRf.LIZIZ(3, new DownloadException(10003, "download cancel"));
            }

            @Override // X.InterfaceC20148213ll
            public final void LIZIZ(DownloadException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.LIZ.LJFF();
                C2260041DRf c2260041DRf = this.LIZ.LJIIJ;
                if (c2260041DRf == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadListener");
                    c2260041DRf = null;
                }
                c2260041DRf.LIZIZ(3, error);
            }

            @Override // X.InterfaceC20148213ll
            public final void onProgress(int i) {
                int i2 = (int) ((i / 100.0f) * 10);
                DoubleBallLoadingDialog doubleBallLoadingDialog = this.LIZ.LJ;
                if (doubleBallLoadingDialog != null) {
                    doubleBallLoadingDialog.setProgress(i2);
                }
            }

            /* JADX WARN: Type inference failed for: r0v18, types: [X.1DRq] */
            /* JADX WARN: Type inference failed for: r3v0, types: [X.1DRk] */
            @Override // X.InterfaceC20148213ll
            public final void LIZ(String lyricPath, MusicWaveBean musicWaveBean) {
                List<String> urlList2;
                Intrinsics.checkNotNullParameter(lyricPath, "lyricPath");
                C2260241DRz c2260241DRz = C2260241DRz.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetch lyric path=");
                sb.append(lyricPath);
                ToolsLogUtil.d(c2260241DRz, "KtvResourceFetcher", StringBuilderCache.release(sb));
                C2260041DRf c2260041DRf = this.LIZ.LJIIJ;
                KtvDownloadResponse ktvDownloadResponse = null;
                if (c2260041DRf == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadListener");
                    c2260041DRf = null;
                }
                c2260041DRf.LIZLLL(lyricPath);
                this.LIZ.LIZJ.LIZ();
                KtvDownloadResponse ktvDownloadResponse2 = this.LIZ.LJIIIZ;
                if (ktvDownloadResponse2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("response");
                } else {
                    ktvDownloadResponse = ktvDownloadResponse2;
                }
                ktvDownloadResponse.setLyricPath(lyricPath);
                final KtvResourceFetcher ktvResourceFetcher = this.LIZ;
                if (ktvResourceFetcher.LJIIIIZZ == null) {
                    C1DRP c1drp = ktvResourceFetcher.LIZIZ;
                    UrlModel urlModel2 = ktvResourceFetcher.LJFF;
                    Intrinsics.checkNotNull(urlModel2);
                    c1drp.LIZJ(urlModel2, new C2260111DRm(ktvResourceFetcher));
                    return;
                }
                C2260171DRs c2260171DRs = (C2260171DRs) ktvResourceFetcher.LIZLLL.getValue();
                UrlModel urlModel3 = ktvResourceFetcher.LJIIIIZZ;
                Intrinsics.checkNotNull(urlModel3);
                final ?? r32 = new InterfaceC20148213ll() { // from class: X.1DRk
                    @Override // X.InterfaceC20148213ll
                    public final void onStart() {
                    }

                    @Override // X.InterfaceC20148213ll
                    public final void onCancel() {
                        ktvResourceFetcher.LJFF();
                        C2260041DRf c2260041DRf2 = ktvResourceFetcher.LJIIJ;
                        if (c2260041DRf2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("downloadListener");
                            c2260041DRf2 = null;
                        }
                        c2260041DRf2.LIZIZ(4, new DownloadException(10003, "download cancel"));
                    }

                    @Override // X.InterfaceC20148213ll
                    public final void LIZIZ(DownloadException error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        ktvResourceFetcher.LJFF();
                        C2260041DRf c2260041DRf2 = ktvResourceFetcher.LJIIJ;
                        if (c2260041DRf2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("downloadListener");
                            c2260041DRf2 = null;
                        }
                        c2260041DRf2.LIZIZ(4, error);
                    }

                    @Override // X.InterfaceC20148213ll
                    public final void onProgress(int i) {
                        int i2 = (int) (10 + ((i / 100.0f) * 30));
                        DoubleBallLoadingDialog doubleBallLoadingDialog = ktvResourceFetcher.LJ;
                        if (doubleBallLoadingDialog != null) {
                            doubleBallLoadingDialog.setProgress(i2);
                        }
                    }

                    @Override // X.InterfaceC20148213ll
                    public final void LIZ(String musicFile, MusicWaveBean musicWaveBean2) {
                        Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                        KtvDownloadResponse ktvDownloadResponse3 = ktvResourceFetcher.LJIIIZ;
                        if (ktvDownloadResponse3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("response");
                            ktvDownloadResponse3 = null;
                        }
                        ktvDownloadResponse3.setTuningMidiPath(musicFile);
                        KtvResourceFetcher ktvResourceFetcher2 = ktvResourceFetcher;
                        C1DRP c1drp2 = ktvResourceFetcher2.LIZIZ;
                        UrlModel urlModel4 = ktvResourceFetcher2.LJFF;
                        Intrinsics.checkNotNull(urlModel4);
                        c1drp2.LIZJ(urlModel4, new C2260111DRm(ktvResourceFetcher2));
                        ((C2260171DRs) ktvResourceFetcher.LIZLLL.getValue()).LIZ();
                        C2260241DRz c2260241DRz2 = C2260241DRz.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("fetch tuningMidiPath path=");
                        sb2.append(musicFile);
                        ToolsLogUtil.d(c2260241DRz2, "KtvResourceFetcher", StringBuilderCache.release(sb2));
                    }
                };
                c2260171DRs.getClass();
                if (urlModel3 == null || (urlList2 = urlModel3.getUrlList()) == null || urlList2.isEmpty()) {
                    return;
                }
                String strLIZJ = C2259911DQs.LIZJ(urlModel3);
                String path = Uri.parse(strLIZJ).getPath();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(DigestUtils.md5Hex(path));
                sb2.append(".mid");
                String strRelease = StringBuilderCache.release(sb2);
                c2260171DRs.LIZIZ = new AbstractC19720311yw() { // from class: X.1DRq
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("Midi Downloader callback");
                    }

                    @Override // X.AbstractC19720311yw, com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onProgress(DownloadInfo downloadInfo) {
                        super.onProgress(downloadInfo);
                        if (downloadInfo != null) {
                            InterfaceC20148213ll interfaceC20148213ll = r32;
                            if (downloadInfo.getTotalBytes() <= 0) {
                                return;
                            }
                            interfaceC20148213ll.onProgress((int) ((downloadInfo.getCurBytes() * 100) / downloadInfo.getTotalBytes()));
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
                    @Override // X.AbstractC19720311yw, com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo r4) {
                        /*
                            r3 = this;
                            super.onSuccessed(r4)
                            if (r4 == 0) goto L1d
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = r4.getSavePath()
                            r1.append(r0)
                            java.lang.String r0 = r4.getName()
                            r1.append(r0)
                            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            if (r2 != 0) goto L1f
                        L1d:
                            java.lang.String r2 = ""
                        L1f:
                            X.13ll r1 = r2
                            r0 = 0
                            r1.LIZ(r2, r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2260151DRq.onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
                    }

                    @Override // X.AbstractC19720311yw, com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        int errorCode;
                        String errorMessage;
                        super.onFailed(downloadInfo, baseException);
                        InterfaceC20148213ll interfaceC20148213ll = r32;
                        if (baseException != null) {
                            errorCode = baseException.getErrorCode();
                        } else {
                            errorCode = -1;
                        }
                        String connectionUrl = null;
                        if (baseException != null) {
                            errorMessage = baseException.getErrorMessage();
                        } else {
                            errorMessage = null;
                        }
                        if (downloadInfo != null) {
                            connectionUrl = downloadInfo.getConnectionUrl();
                        }
                        interfaceC20148213ll.LIZIZ(new DownloadException(errorCode, errorMessage, connectionUrl));
                    }
                };
                DownloadTask downloadTaskWith = BaseDownloader.with(IMusicExternalServiceKt.LIZ().LIZIZ().getApplication());
                downloadTaskWith.url(strLIZJ);
                downloadTaskWith.backUpUrls(C2259911DQs.LIZ(urlModel3));
                downloadTaskWith.savePath(C2260171DRs.LIZJ);
                downloadTaskWith.name(strRelease);
                downloadTaskWith.retryCount(3);
                downloadTaskWith.extraHeaders(CollectionsKt__CollectionsJVMKt.listOf(new HttpHeader("download_scene", "midi")));
                downloadTaskWith.monitorScene("midi_file");
                downloadTaskWith.subThreadListener(c2260171DRs.LIZIZ);
                downloadTaskWith.addListenerToSameTask(true);
                c2260171DRs.LIZ = downloadTaskWith.download();
            }
        };
        c2260161DRr.getClass();
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && !urlList.isEmpty()) {
            String strLIZJ = C2259911DQs.LIZJ(urlModel);
            String strMd5Hex = DigestUtils.md5Hex(Uri.parse(strLIZJ).getPath());
            c2260161DRr.LIZIZ = new AbstractC19720311yw() { // from class: X.1DRp
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("Lyric Downloader callback");
                }

                @Override // X.AbstractC19720311yw, com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onProgress(DownloadInfo downloadInfo) {
                    super.onProgress(downloadInfo);
                    if (downloadInfo != null) {
                        InterfaceC20148213ll interfaceC20148213ll = r3;
                        if (downloadInfo.getTotalBytes() <= 0) {
                            return;
                        }
                        interfaceC20148213ll.onProgress((int) ((downloadInfo.getCurBytes() * 100) / downloadInfo.getTotalBytes()));
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
                @Override // X.AbstractC19720311yw, com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo r4) {
                    /*
                        r3 = this;
                        super.onSuccessed(r4)
                        if (r4 == 0) goto L1d
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = r4.getSavePath()
                        r1.append(r0)
                        java.lang.String r0 = r4.getName()
                        r1.append(r0)
                        java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        if (r2 != 0) goto L1f
                    L1d:
                        java.lang.String r2 = ""
                    L1f:
                        X.13ll r1 = r2
                        r0 = 0
                        r1.LIZ(r2, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2260141DRp.onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
                }

                @Override // X.AbstractC19720311yw, com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    int errorCode;
                    String errorMessage;
                    super.onFailed(downloadInfo, baseException);
                    InterfaceC20148213ll interfaceC20148213ll = r3;
                    if (baseException != null) {
                        errorCode = baseException.getErrorCode();
                    } else {
                        errorCode = -1;
                    }
                    String connectionUrl = null;
                    if (baseException != null) {
                        errorMessage = baseException.getErrorMessage();
                    } else {
                        errorMessage = null;
                    }
                    if (downloadInfo != null) {
                        connectionUrl = downloadInfo.getConnectionUrl();
                    }
                    interfaceC20148213ll.LIZIZ(new DownloadException(errorCode, errorMessage, connectionUrl));
                }
            };
            DownloadTask downloadTaskWith = BaseDownloader.with(IMusicExternalServiceKt.LIZ().LIZIZ().getApplication());
            downloadTaskWith.url(strLIZJ);
            downloadTaskWith.backUpUrls(C2259911DQs.LIZ(urlModel));
            downloadTaskWith.savePath(C2260161DRr.LIZJ);
            downloadTaskWith.name(strMd5Hex);
            downloadTaskWith.retryCount(3);
            downloadTaskWith.extraHeaders(CollectionsKt__CollectionsJVMKt.listOf(new HttpHeader("download_scene", "lyric")));
            downloadTaskWith.monitorScene("lyric_file");
            downloadTaskWith.subThreadListener(c2260161DRr.LIZIZ);
            downloadTaskWith.addListenerToSameTask(true);
            c2260161DRr.LIZ = downloadTaskWith.download();
        }
    }

    public KtvResourceFetcher(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new C1DRP(true, false, false, "ChooseKtv");
        this.LIZJ = new C2260161DRr();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(368));
    }

    public final void LIZLLL(String musicId) {
        Lazy lazy = MusicApiService.LIZ;
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullExpressionValue(Single.fromObservable(MusicApiService.LIZJ().queryMusicWithScene(StringsKt__StringsKt.trim((CharSequence) musicId).toString(), 204)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS172S1100000_48(this, musicId, 17), 44), new AConsumerS135S0100000_48((Function1) new ALambdaS172S1100000_48(musicId, this, 18), 44)), "subscribe(...)");
    }

    public static final void LJ(String str, KtvResourceFetcher ktvResourceFetcher) {
        C2260241DRz c2260241DRz = C2260241DRz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchMappingMusicModel failed musicId=");
        sb.append(str);
        ToolsLogUtil.d(c2260241DRz, "KtvResourceFetcher", StringBuilderCache.release(sb));
        C2260041DRf c2260041DRf = ktvResourceFetcher.LJIIJ;
        if (c2260041DRf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadListener");
            c2260041DRf = null;
        }
        c2260041DRf.LIZIZ(0, new DownloadException(10004, "fetch musicmodel failed"));
    }

    public final void LIZIZ(C2259971DQy downloadBean, C2260181DRt downloadListener) {
        String str;
        Intrinsics.checkNotNullParameter(downloadBean, "downloadBean");
        Intrinsics.checkNotNullParameter(downloadListener, "downloadListener");
        this.LJFF = downloadBean.LIZJ;
        this.LJI = downloadBean.LIZLLL;
        this.LJII = downloadBean.LJ;
        this.LJIIIIZZ = downloadBean.LJII;
        if (downloadBean.LJI) {
            C02SC.LIZ(new ALambdaS573S0200000_48(this, downloadListener, 56));
        }
        this.LJIIJ = new C2260041DRf(downloadListener, downloadBean, System.currentTimeMillis(), this);
        this.LJIIIZ = new KtvDownloadResponse(-1, -1, -1, false, null, null, null, null, null);
        if (downloadBean.LJFF && (str = downloadBean.LIZIZ) != null && str.length() != 0) {
            String str2 = downloadBean.LIZIZ;
            Intrinsics.checkNotNull(str2);
            LIZLLL(str2);
        } else if (this.LJFF != null && this.LJI != null && this.LJII != null) {
            LIZJ();
        } else {
            LIZ();
            downloadListener.LIZIZ(0, new DownloadException(10001, "invalid params"));
        }
    }
}
