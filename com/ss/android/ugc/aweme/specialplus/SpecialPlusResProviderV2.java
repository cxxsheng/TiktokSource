package com.ss.android.ugc.aweme.specialplus;

import O.O;
import X.C01I2;
import X.C0HJ8;
import X.C1339120kqJ;
import X.C1FSE;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C428690Gki;
import X.C951090akS;
import Y.AConsumerS122S0100000_35;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bef.effectsdk.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SpecialPlusResProviderV2 {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final C951090akS LIZJ;
    public static final Lazy LIZLLL;

    public static SpecialPlusConfigV2 LIZJ() {
        return (SpecialPlusConfigV2) LIZLLL.getValue();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2317371Fga.LIZ));
        String str = File.separator;
        sb.append(str);
        sb.append("superentrance");
        String strRelease = StringBuilderCache.release(sb);
        LIZ = strRelease;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(str);
        sb2.append("special_plus_v2.gif");
        LIZIZ = StringBuilderCache.release(sb2);
        LIZJ = new C951090akS();
        LIZLLL = LazyKt__LazyJVMKt.lazy((SpecialPlusResProviderV2$config$2) new Function0<SpecialPlusConfigV2>() { // from class: com.ss.android.ugc.aweme.specialplus.SpecialPlusResProviderV2$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SpecialPlusConfigV2 invoke() {
                return C01I2.LIZ();
            }
        });
    }

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1G59.LIZLLL(C1339120kqJ.LIZIZ, "SpecialPlusV2", "downloadSpecialAnimRes start");
        if (LIZJ() == null) {
            return;
        }
        SpecialPlusConfigV2 specialPlusConfigV2LIZJ = LIZJ();
        Intrinsics.checkNotNull(specialPlusConfigV2LIZJ);
        if (!Intrinsics.areEqual(C2268221DjV.LIZ().LJLIL().LIZ(), Boolean.FALSE) && specialPlusConfigV2LIZJ.getEnable()) {
            if (!specialPlusConfigV2LIZJ.getForbidActivity()) {
                SpecialPlusTimePeriod[] validTime = specialPlusConfigV2LIZJ.getValidTime();
                if (validTime != null && validTime.length != 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    for (SpecialPlusTimePeriod specialPlusTimePeriod : validTime) {
                        if (jCurrentTimeMillis > specialPlusTimePeriod.getEnd()) {
                        }
                    }
                }
            }
            AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getSpringDowngradeService().getClass();
            if (AVServiceProxyImpl.lambda$getSpringDowngradeService$0("av_special_plus_prefetch")) {
                C1G59.LIZLLL(C1339120kqJ.LIZIZ, "SpecialPlusV2", "downgrade mode,forbidden request.");
                return;
            }
            SpecialPlusConfigV2 specialPlusConfigV2LIZJ2 = LIZJ();
            Intrinsics.checkNotNull(specialPlusConfigV2LIZJ2);
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            C1G59.LIZLLL(c1339120kqJ, "SpecialPlusV2", "downloadSpecialPlusAnimUrl start");
            String animUrl = specialPlusConfigV2LIZJ2.getAnimUrl();
            String str = "";
            if (animUrl == null) {
                animUrl = "";
            }
            if (animUrl.length() == 0) {
                C1G59.LIZLLL(c1339120kqJ, "SpecialPlusV2", "downloadSpecialPlusAnimUrl url isEmpty");
            } else {
                final String strLIZIZ = C0HJ8.LIZIZ(Uri.parse(animUrl).getPath());
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getMD5String(...)");
                String string = LIZJ.LIZ.getString("res_download_anim_url_md5", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (Intrinsics.areEqual(strLIZIZ, string) && FileUtils.LIZJ(LIZIZ)) {
                    C1G59.LIZLLL(c1339120kqJ, "SpecialPlusV2", "downloadSpecialPlusAnimUrl icon do not need to be downloaded");
                } else {
                    FileUtils.LJIJI(LIZIZ);
                    C1G59.LIZLLL(c1339120kqJ, "SpecialPlusV2", "downloadSpecialPlusAnimUrl icon need download and start download");
                    DownloadTask downloadTaskWith = BaseDownloader.with(context);
                    downloadTaskWith.url(animUrl);
                    downloadTaskWith.name("special_plus_v2.gif");
                    downloadTaskWith.savePath(LIZ);
                    downloadTaskWith.monitorScene("special_plusAnim_resource_1");
                    downloadTaskWith.force(true);
                    downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: com.ss.android.ugc.aweme.specialplus.SpecialPlusResProviderV2$downloadSpecialPlusAnimUrl$1
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(DownloadInfo downloadInfo) {
                            super.onSuccessed(downloadInfo);
                            C1G59.LIZLLL(C1339120kqJ.LIZIZ, "SpecialPlusV2", "downloadSpecialPlusAnimUrl onSuccess");
                            C951090akS c951090akS = SpecialPlusResProviderV2.LIZJ;
                            String md5 = strLIZIZ;
                            c951090akS.getClass();
                            Intrinsics.checkNotNullParameter(md5, "md5");
                            c951090akS.LIZ.storeString("res_download_anim_url_md5", md5);
                            CreativeMonitorExperiment.LJII("special_plus_download", new ALambdaS893S0100000_9(downloadInfo, 632));
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                            super.onFailed(downloadInfo, baseException);
                            C1G59.LIZLLL(C1339120kqJ.LIZIZ, "SpecialPlusV2", "downloadSpecialPlusAnimUrl onFail");
                            C951090akS c951090akS = SpecialPlusResProviderV2.LIZJ;
                            c951090akS.getClass();
                            c951090akS.LIZ.storeString("res_download_anim_url_md5", "");
                            CreativeMonitorExperiment.LJII("special_plus_download", new ALambdaS893S0100000_9(downloadInfo, 631));
                        }
                    });
                    downloadTaskWith.download();
                }
            }
            SpecialPlusConfigV2 specialPlusConfigV2LIZJ3 = LIZJ();
            Intrinsics.checkNotNull(specialPlusConfigV2LIZJ3);
            if (!specialPlusConfigV2LIZJ3.getForbidRandomSticker()) {
                SpecialPlusConfigV2 specialPlusConfigV2LIZJ4 = LIZJ();
                Intrinsics.checkNotNull(specialPlusConfigV2LIZJ4);
                SpecialPlusConfigV2 specialPlusConfigV2LIZJ5 = LIZJ();
                Intrinsics.checkNotNull(specialPlusConfigV2LIZJ5);
                String imgUrl = specialPlusConfigV2LIZJ5.getImgUrl();
                if (imgUrl != null) {
                    str = imgUrl;
                }
                LIZIZ(context, specialPlusConfigV2LIZJ4, str, "special_plus_v2_static.png", "special_plus_v2_static_temp.png");
                return;
            }
            SpecialPlusConfigV2 specialPlusConfigV2LIZJ6 = LIZJ();
            if ((specialPlusConfigV2LIZJ6 != null && (!specialPlusConfigV2LIZJ6.getEnable() || SpecialPlusResourceStrategy.LIZIZ().size() >= specialPlusConfigV2LIZJ6.getShowCountEveryday() || !SpecialPlusResourceStrategy.LIZLLL(specialPlusConfigV2LIZJ6))) || C2317371Fga.LJIJI.isTeenModeOn() || Intrinsics.areEqual(C2268221DjV.LIZ().LJLIL().LIZ(), Boolean.FALSE)) {
                return;
            }
            C1G59.LIZLLL(c1339120kqJ, "SpecialPlusV2", "needFetchRecommendResource true");
            SpecialPlusConfigV2 specialPlusConfigV2LIZJ7 = LIZJ();
            Intrinsics.checkNotNull(specialPlusConfigV2LIZJ7);
            C1G59.LJIILJJIL(c1339120kqJ, "SpecialPlusV2", "fetchResourceFromServerAndDownload start");
            C1FSE c1fse = ISpecialPlusResourceApi.LIZ;
            Application application = C2317371Fga.LIZ;
            String appVersion = AppContextManager.INSTANCE.getBussinessVersionName();
            c1fse.getClass();
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            ((ISpecialPlusResourceApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), ISpecialPlusResourceApi.class, 1016, null)).fetchSpecialPlusResource("", BuildConfig.VERSION_NAME, appVersion, 2).subscribe(new AConsumerS122S0100000_35(new ALambdaS508S0200000_35(context, specialPlusConfigV2LIZJ7, 31), 21), new AConsumerS122S0100000_35(AFLambdaS362S0000000_9.get$arr$(400), 21));
            return;
        }
        C1G59.LIZLLL(C1339120kqJ.LIZIZ, "SpecialPlusV2", "downloadSpecialAnimRes configuration is expired");
    }

    public static void LIZIZ(Context context, SpecialPlusConfigV2 specialPlusConfigV2, String str, String str2, String str3) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        C1G59.LIZLLL(c1339120kqJ, "SpecialPlusV2", "downloadSpecialPlusStaticImageUrl start");
        final boolean staticImgMaskOn = specialPlusConfigV2.getStaticImgMaskOn();
        if (str.length() == 0) {
            C1G59.LIZLLL(c1339120kqJ, "SpecialPlusV2", "downloadSpecialPlusStaticImageUrl url isEmpty");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        String str4 = LIZ;
        sb.append(str4);
        String str5 = File.separator;
        sb.append(str5);
        sb.append(str2);
        final String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str4);
        sb2.append(str5);
        sb2.append(str3);
        final String strRelease2 = StringBuilderCache.release(sb2);
        final String strLIZIZ = C0HJ8.LIZIZ(Uri.parse(str).getPath());
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getMD5String(...)");
        String string = LIZJ.LIZ.getString("res_download_image_url_md5", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (Intrinsics.areEqual(strLIZIZ, string) && FileUtils.LIZJ(strRelease)) {
            C1G59.LIZLLL(c1339120kqJ, "SpecialPlusV2", "downloadSpecialPlusStaticImageUrl icon do not need to be downloaded");
            return;
        }
        FileUtils.LJIJI(strRelease);
        FileUtils.LJIJI(strRelease2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("downloadSpecialPlusStaticImageUrl icon need download and start download ");
        sb3.append(str);
        sb3.append(' ');
        sb3.append(str2);
        C1G59.LIZLLL(c1339120kqJ, "SpecialPlusV2", StringBuilderCache.release(sb3));
        DownloadTask downloadTaskWith = BaseDownloader.with(context);
        downloadTaskWith.url(str);
        if (staticImgMaskOn) {
            str2 = str3;
        }
        downloadTaskWith.name(str2);
        downloadTaskWith.savePath(str4);
        downloadTaskWith.force(true);
        downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: com.ss.android.ugc.aweme.specialplus.SpecialPlusResProviderV2$downloadSpecialPlusStaticImageUrl$1
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                C1G59.LIZLLL(C1339120kqJ.LIZIZ, "SpecialPlusV2", "downloadSpecialPlusStaticImageUrl onSuccess");
                if (staticImgMaskOn) {
                    final String str6 = strRelease2;
                    final String str7 = strRelease;
                    final String str8 = strLIZIZ;
                    ThreadExtensionKt.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.specialplus.SpecialPlusResProviderV2$downloadSpecialPlusStaticImageUrl$1$onSuccessed$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str6);
                            File file = new File(str7);
                            try {
                                try {
                                    Bitmap bitmapLIZ = C428690Gki.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                    if (bitmapLIZ != null) {
                                        bitmapLIZ.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                                    }
                                    fileOutputStream.flush();
                                    fileOutputStream.close();
                                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
                                    }
                                    if (bitmapLIZ != null) {
                                        bitmapLIZ.recycle();
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe3.SpecialPlusResProviderV2$downloadSpecialPlusStaticImageUrl$1$onSuccessed$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                    C1G59.LIZLLL(C1339120kqJ.LIZIZ, "SpecialPlusV2", O.C("downloadSpecialPlusStaticImageUrl mask fail, e=", e.getMessage()));
                                }
                                FileUtils.LJIJI(str6);
                                C951090akS c951090akS = SpecialPlusResProviderV2.LIZJ;
                                String md5 = str8;
                                Intrinsics.checkNotNullParameter(md5, "md5");
                                c951090akS.LIZ.storeString("res_download_image_url_md5", md5);
                                return Unit.INSTANCE;
                            } catch (Throwable th) {
                                FileUtils.LJIJI(str6);
                                throw th;
                            }
                        }
                    });
                } else {
                    C951090akS c951090akS = SpecialPlusResProviderV2.LIZJ;
                    String md5 = strLIZIZ;
                    c951090akS.getClass();
                    Intrinsics.checkNotNullParameter(md5, "md5");
                    c951090akS.LIZ.storeString("res_download_image_url_md5", md5);
                }
                CreativeMonitorExperiment.LJII("special_plus_download", new ALambdaS893S0100000_9(downloadInfo, 634));
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String url;
                super.onFailed(downloadInfo, baseException);
                C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("downloadSpecialPlusStaticImageUrl onFail ");
                sb4.append(baseException);
                sb4.append(' ');
                if (downloadInfo != null) {
                    url = downloadInfo.getUrl();
                } else {
                    url = null;
                }
                sb4.append(url);
                C1G59.LIZLLL(c1339120kqJ2, "SpecialPlusV2", StringBuilderCache.release(sb4));
                C951090akS c951090akS = SpecialPlusResProviderV2.LIZJ;
                c951090akS.getClass();
                c951090akS.LIZ.storeString("res_download_image_url_md5", "");
                CreativeMonitorExperiment.LJII("special_plus_download", new ALambdaS893S0100000_9(downloadInfo, 633));
            }
        });
        downloadTaskWith.download();
    }
}
