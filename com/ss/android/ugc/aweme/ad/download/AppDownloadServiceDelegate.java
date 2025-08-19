package com.ss.android.ugc.aweme.ad.download;

import X.AbstractC19577011bp;
import X.AbstractC19577611bv;
import X.AbstractC19578111c0;
import X.C19571511aw;
import X.InterfaceC19773912Ic;
import android.content.Context;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService;
import com.ss.android.ugc.aweme.ad.download.api.handler.IAdNativeDownloadHandler;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AppDownloadServiceDelegate implements IAdAppDownloadService {
    public static volatile AppDownloadServiceDelegate LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(230));

    public static AppDownloadServiceDelegate LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (AppDownloadServiceDelegate.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AppDownloadServiceDelegate();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    public final ITTDownloader LJIIJ() {
        return LJIILJJIL().getITTDownloader();
    }

    public final IAdNativeDownloadHandler LJIILJJIL() {
        return (IAdNativeDownloadHandler) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    public final InterfaceC19773912Ic getDownloadDepend() {
        return LJIILJJIL().getDownloadDepend();
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    public final TTDownloader getTTDownloader() {
        return LJIILJJIL().getTTDownloader();
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    public final AdWebViewDownloadManager getWebViewDownloadManager() {
        return LJIILJJIL().getWebViewDownloadManager();
    }

    public static IAdAppDownloadService LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdAppDownloadService.class, false);
        if (serviceFromMap != null) {
            return (IAdAppDownloadService) serviceFromMap;
        }
        return LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final void cancel(int i) {
        LJIILJJIL().cancel(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final void restart(int i) {
        LJIILJJIL().restart(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final DownloadInfo getDownloadInfo(int i) {
        return LJIILJJIL().getDownloadInfo(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbsDownloadTask getDownloadTask(int i) {
        return com.ss.android.ugc.appdownload.impl.AppDownloadServiceDelegate.LJIIL().getDownloadTask(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19577611bv getPageLifeMonitor(int i) {
        return LJIILJJIL().getPageLifeMonitor(i);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19577011bp getViewLifeMonitor(int i) {
        return LJIILJJIL().getViewLifeMonitor(i);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LJIILJJIL().init(context);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbstractC19578111c0 with(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return LJIILJJIL().with(url);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    public final AdDownloadModel createDownloadModel(Context context, AwemeRawAd awemeRawAd) {
        return LJIILJJIL().createDownloadModel(context, awemeRawAd, true, "result_ad");
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final int getDownloadId(String str, String str2) {
        return LJIILJJIL().getDownloadId(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final AbsDownloadTask with(String url, Object obj) {
        Intrinsics.checkNotNullParameter(url, "url");
        return LJIILJJIL().with(url, obj);
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.service.IBaseDownloadService
    public final DownloadInfo getDownloadInfo(String str, String str2) {
        return LJIILJJIL().getDownloadInfo(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.ss.android.download.api.download.DownloadModel r16, int r17) {
        /*
            r15 = this;
            if (r16 == 0) goto L48
            com.ss.android.ugc.aweme.ad.download.push.DownloadInnerPushContent r5 = new com.ss.android.ugc.aweme.ad.download.push.DownloadInnerPushContent
            java.lang.String r6 = r16.getAppIcon()
            java.lang.String r4 = ""
            if (r6 != 0) goto Ld
            r6 = r4
        Ld:
            java.lang.String r7 = r16.getName()
            if (r7 != 0) goto L14
            r7 = r4
        L14:
            r3 = 6
            r2 = 5
            r1 = 1
            r10 = r17
            if (r10 == r1) goto L61
            r0 = 3
            if (r10 == r0) goto L61
            if (r10 == r2) goto L4c
            if (r10 == r3) goto L4c
            java.lang.String r8 = "您有未安装的任务"
        L24:
            if (r10 == r1) goto L49
            r0 = 2
            if (r10 != r0) goto L4e
            java.lang.String r9 = "管理"
        L2b:
            java.lang.String r11 = r16.getDownloadUrl()
            if (r11 != 0) goto L32
            r11 = r4
        L32:
            long r12 = r16.getId()
            java.lang.String r14 = r16.getLogExtra()
            if (r14 != 0) goto L3d
            r14 = r4
        L3d:
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r14)
            X.12iH r0 = new X.12iH
            r0.<init>()
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.runOnUiThread(r0)
        L48:
            return
        L49:
            java.lang.String r9 = "去管理"
            goto L2b
        L4c:
            java.lang.String r8 = "您预约下载的游戏已完成下载"
        L4e:
            if (r10 == r2) goto L5e
            if (r10 == r3) goto L5b
            r0 = 7
            if (r10 == r0) goto L58
            java.lang.String r9 = "继续"
            goto L2b
        L58:
            java.lang.String r9 = "跳商店"
            goto L2b
        L5b:
            java.lang.String r9 = "查看详情"
            goto L2b
        L5e:
            java.lang.String r9 = "去安装"
            goto L2b
        L61:
            java.lang.String r8 = "您有未下载完成的任务"
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate.LIZJ(com.ss.android.download.api.download.DownloadModel, int):void");
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService
    public final AdDownloadModel LJIIIZ(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, String str6) {
        long jLongValue;
        Long longOrNull;
        C19571511aw c19571511aw = C19571511aw.LIZ;
        long jLongValue2 = 0;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2);
        if (longOrNull2 != null) {
            jLongValue2 = longOrNull2.longValue();
        }
        return C19571511aw.LIZIZ(c19571511aw, jLongValue, jLongValue2, false, str3, str5, str6, null, null, str4, null, null, false, 0, null, null, null, jSONObject, 0L, null, null, false, 2006212);
    }
}
