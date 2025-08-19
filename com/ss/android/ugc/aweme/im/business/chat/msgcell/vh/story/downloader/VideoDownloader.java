package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.downloader;

import X.C0KJE;
import X.C0MGU;
import X.C1740710vI2;
import X.C1752340van;
import X.InterfaceC1746250vQy;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.Reason;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.EncryptedVideoApiManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS49S2100000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class VideoDownloader {
    public final C0MGU LIZ;
    public final Lazy LIZIZ;
    public final String LIZJ;
    public InterfaceC1746250vQy LIZLLL;
    public final C1752340van LJ;

    public final EncryptedVideoContent LIZJ() {
        return (EncryptedVideoContent) this.LIZIZ.getValue();
    }

    public VideoDownloader(C0MGU downloadInfo) {
        String strRelease;
        String secretKey;
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        this.LIZ = downloadInfo;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 543));
        if (TextUtils.isEmpty(downloadInfo.LJ)) {
            String strLJIIIZ = PlatformAbility.LIZIZ.getCommonFeed().LJIIIZ(C1740710vI2.LIZJ(), String.valueOf(System.currentTimeMillis()), true);
            EncryptedVideoContent encryptedVideoContentLIZJ = LIZJ();
            if (encryptedVideoContentLIZJ != null) {
                secretKey = encryptedVideoContentLIZJ.getSecretKey();
            } else {
                secretKey = null;
            }
            String strMd5Hex = DigestUtils.md5Hex(secretKey);
            strMd5Hex = strMd5Hex == null ? String.valueOf(System.currentTimeMillis()) : strMd5Hex;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJIIIZ);
            sb.append(strMd5Hex);
            sb.append(".mp4");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = downloadInfo.LJ;
        }
        this.LIZJ = strRelease;
        C1752340van c1752340van = new C1752340van();
        c1752340van.LIZ = "VideoDownloader-startDownloadVideo";
        this.LJ = c1752340van;
    }

    public final void LIZ(C0KJE c0kje) {
        String secretKey;
        String tosKey;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadPath ");
        sb.append(this.LIZJ);
        IMLog.i(StringBuilderCache.release(sb));
        this.LIZLLL = c0kje;
        if (LIZJ() != null) {
            EncryptedVideoContent encryptedVideoContentLIZJ = LIZJ();
            if (encryptedVideoContentLIZJ != null) {
                secretKey = encryptedVideoContentLIZJ.getSecretKey();
            } else {
                secretKey = null;
            }
            if (!TextUtils.isEmpty(secretKey) && !TextUtils.isEmpty(this.LIZJ)) {
                String str = this.LIZJ;
                if (str != null) {
                    if (FileHelper.LIZ(str)) {
                        c0kje.LIZ(str);
                        return;
                    }
                    EncryptedVideoContent encryptedVideoContentLIZJ2 = LIZJ();
                    if (encryptedVideoContentLIZJ2 == null || (tosKey = encryptedVideoContentLIZJ2.getTosKey()) == null) {
                        return;
                    }
                    this.LJ.LIZIZ = System.currentTimeMillis();
                    String str2 = EncryptedVideoApiManager.LIZ;
                    EncryptedVideoApiManager.LIZLLL(tosKey, this.LIZ.LIZLLL, new ALambdaS49S2100000_34(this, tosKey, str, 1));
                    return;
                }
                return;
            }
        }
        InterfaceC1746250vQy interfaceC1746250vQy = this.LIZLLL;
        if (interfaceC1746250vQy != null) {
            interfaceC1746250vQy.LIZIZ(Reason.PARAM_ERROR);
        }
    }

    public final void LIZIZ(String str, String str2, String str3) {
        Video video = new Video();
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(str);
        urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(str));
        video.setDownloadAddr(urlModel);
        File fileLJIIJJI = FileHelper.LJIIJJI();
        if (fileLJIIJJI == null) {
            fileLJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C1740710vI2.LIZJ());
        }
        String absolutePath = fileLJIIJJI.getAbsolutePath();
        this.LJ.LIZJ = System.currentTimeMillis();
        Activity activity = this.LIZ.LIZ;
        Intrinsics.checkNotNull(activity);
        ALambdaS49S2100000_34 aLambdaS49S2100000_34 = new ALambdaS49S2100000_34(this, str2, str3, 0);
        ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(this, 541);
        Intrinsics.checkNotNullParameter(activity, "activity");
        PlatformAbility.LIZIZ.getProfile().LJIL(absolutePath, activity, video, aLambdaS49S2100000_34, aLambdaS865S0100000_34);
    }
}
