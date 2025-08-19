package dmt.av.video.superentrance;

import X.C01Z8;
import X.C0HJ8;
import X.C2261011DUy;
import X.C2317371Fga;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.global.config.settings.pojo.SuperEntranceConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS68S1000000_17;

/* loaded from: classes47.dex */
public final class SuperEntranceResProvide {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final C2261011DUy LJFF;
    public static SuperEntranceConfig LJI;
    public static boolean LJII;

    public static SuperEntranceConfig LIZJ() {
        if (LJII) {
            return LJI;
        }
        try {
            LJI = C01Z8.LIZIZ.LIZ.getSuperEntranceConfig();
        } catch (Exception unused) {
        }
        LJII = true;
        return LJI;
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
        sb2.append("babydemo.mp4");
        LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(str);
        sb3.append("loop_babydemo.mp4");
        LIZJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append(str);
        sb4.append("plusicon.png");
        LIZLLL = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease);
        sb5.append(str);
        sb5.append("videobackimg.png");
        LJ = StringBuilderCache.release(sb5);
        LJFF = new C2261011DUy();
    }

    public static boolean LIZ(String str, String str2) throws NoSuchAlgorithmException, IOException {
        if (!FileUtils.LIZJ(str)) {
            return true;
        }
        String strLIZ = C0HJ8.LIZ(new File(str), null);
        if (!TextUtils.isEmpty(str2) && !TextUtils.equals(strLIZ, str2)) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Context context, String str, String str2, String str3, String str4, boolean z) {
        final String str5;
        if (z) {
            str5 = "splash_loop";
        } else {
            str5 = "splash_once";
        }
        if (LIZ(str, str2)) {
            CreativeMonitorExperiment.LJII("super_entrance_download_start", new ALambdaS68S1000000_17(str5, 19));
            DownloadTask downloadTaskWith = BaseDownloader.with(context);
            downloadTaskWith.url(str4);
            downloadTaskWith.name(str3);
            downloadTaskWith.savePath(LIZ);
            downloadTaskWith.monitorScene("super_entrance_reousrce_1");
            downloadTaskWith.force(true);
            downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: dmt.av.video.superentrance.SuperEntranceResProvide$downloadVideoImpl$2
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    super.onSuccessed(downloadInfo);
                    CreativeMonitorExperiment.LJII("super_entrance_download", new ALambdaS63S1000000_12(str5, 195));
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    super.onFailed(downloadInfo, baseException);
                    CreativeMonitorExperiment.LJII("super_entrance_download", new ALambdaS63S1000000_12(str5, 194));
                }
            });
            downloadTaskWith.download();
        }
    }
}
