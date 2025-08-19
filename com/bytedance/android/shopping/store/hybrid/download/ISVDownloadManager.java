package com.bytedance.android.shopping.store.hybrid.download;

import X.C0H90;
import X.C337620D5h;
import X.C600050NYq;
import X.C615010NxY;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.shopping.store.home.event.ECIsvComponentPredownloadEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS31S1100100_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ISVDownloadManager {
    public static String LIZ = "";
    public static String LIZIZ = "";
    public static final C615010NxY LIZJ;
    public static final JSONObject LIZLLL;

    static {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("net_lib_strategy", 5);
        LIZLLL = jSONObject;
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext != null) {
            LIZIZ(applicationContext);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZIZ);
            sb.append("/ec_isv");
            LIZJ = new C615010NxY(StringBuilderCache.release(sb));
        }
    }

    public static void LIZIZ(Context context) {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "ecommerce");
        String string = file.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LIZIZ = string;
        if (!file.exists()) {
            file.mkdir();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.bytedance.android.btm.api.model.PageFinder, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2 */
    public static void LJ(List preLoadInfoList) {
        Intrinsics.checkNotNullParameter(preLoadInfoList, "preLoadInfoList");
        final Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        ?? r6 = 0;
        if (applicationContext == null) {
            ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ISVDownloadManager"), "preDownload failed as app context is null", null, 2, null);
            return;
        }
        LIZIZ(applicationContext);
        File file = new File(LIZIZ, "ec_isv");
        Iterator it = preLoadInfoList.iterator();
        while (it.hasNext()) {
            C600050NYq c600050NYq = (C600050NYq) it.next();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final String str = c600050NYq.LIZ;
            final String str2 = c600050NYq.LIZIZ;
            final ECIsvComponentPredownloadEvent eCIsvComponentPredownloadEvent = new ECIsvComponentPredownloadEvent();
            eCIsvComponentPredownloadEvent.setCdnUrl(str);
            eCIsvComponentPredownloadEvent.setVersion(str2);
            String string = Uri.parse(str).buildUpon().clearQuery().build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            final String strLIZJ = LIZJ(string, str2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZJ);
            sb.append(".js");
            File file2 = new File(file, StringBuilderCache.release(sb));
            if (!LIZLLL(applicationContext, strLIZJ, file2, str2)) {
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ISVDownloadManager");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("already preDownload, skip url: ");
                sb2.append(str);
                eCLoggerTag.i(StringBuilderCache.release(sb2));
                eCIsvComponentPredownloadEvent.setHasCache(1);
                eCIsvComponentPredownloadEvent.setSuccess(Boolean.TRUE);
                eCIsvComponentPredownloadEvent.setTimeCost(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                eCIsvComponentPredownloadEvent.post(r6, r6);
            } else {
                eCIsvComponentPredownloadEvent.setHasCache(0);
                LIZ(applicationContext, file2, string, new Function1<DownloadInfo, Unit>() { // from class: com.bytedance.android.shopping.store.hybrid.download.ISVDownloadManager$preDownload$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DownloadInfo downloadInfo) throws JSONException {
                        String str3 = ISVDownloadManager.LIZ;
                        ISVDownloadManager.LJFF(applicationContext, strLIZJ, str2);
                        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("ISVDownloadManager");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("preDownload success, url: ");
                        sb3.append(str);
                        sb3.append(", timeCost: ");
                        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        eCLoggerTag2.i(StringBuilderCache.release(sb3));
                        eCIsvComponentPredownloadEvent.setSuccess(Boolean.TRUE);
                        eCIsvComponentPredownloadEvent.setTimeCost(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        eCIsvComponentPredownloadEvent.post(null, null);
                        return Unit.INSTANCE;
                    }
                }, new ALambdaS31S1100100_51(str, jCurrentTimeMillis, eCIsvComponentPredownloadEvent, 0));
            }
            r6 = 0;
        }
    }

    public static String LIZJ(String str, String str2) {
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        try {
            strLIZ = C0H90.LIZ(StringBuilderCache.release(sb).getBytes());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.ut.com138", "hexdig2", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            strLIZ = null;
        }
        Intrinsics.checkNotNullExpressionValue(strLIZ, "hexDigest(...)");
        return strLIZ;
    }

    public static void LJFF(Context context, String element, String str) throws JSONException {
        SharedPrefHelper sharedPrefHelperLIZJ = SharedPrefHelper.LIZJ(context, "ec_isv_predownload");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", str);
        jSONObject.put("time", System.currentTimeMillis());
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        sharedPrefHelperLIZJ.LJIIIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, element);
        sharedPrefHelperLIZJ.LIZ();
        C615010NxY c615010NxY = LIZJ;
        if (c615010NxY != null) {
            Intrinsics.checkNotNullParameter(element, "element");
            c615010NxY.LJI.remove(element);
            c615010NxY.LJI.add(element);
            c615010NxY.LIZLLL = true;
        }
    }

    public static boolean LIZLLL(Context context, String str, File file, String str2) {
        if (!file.exists()) {
            return true;
        }
        SharedPrefHelper sharedPrefHelperLIZJ = SharedPrefHelper.LIZJ(context, "ec_isv_predownload");
        String strLJII = sharedPrefHelperLIZJ.LJII(str, "{}");
        sharedPrefHelperLIZJ.LIZ();
        if (strLJII != null && strLJII.length() != 0 && !strLJII.equals("{}")) {
            try {
                String strOptString = new JSONObject(strLJII).optString("version", "");
                if (C337620D5h.LIZJ(strOptString) && strOptString != null) {
                    LIZ = strOptString;
                    if (Intrinsics.areEqual(strOptString, str2)) {
                        return false;
                    }
                } else {
                    Result.m1866constructorimpl(null);
                    return true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hy.do.isv", "con11samve", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return true;
    }

    public static void LIZ(final Context context, final File file, final String str, final Function1 function1, final Function1 function12) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.15w9
            public final void LIZ(Integer num) {
                if (num == null) {
                    return;
                }
                Downloader.getInstance(context).removeSubThreadListener(num.intValue(), this);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                Integer numValueOf;
                super.onCanceled(downloadInfo);
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                LIZ(numValueOf);
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ISVDownloadManager");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download canceled, cdnUrl: ");
                sb.append(str);
                ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                super.onPause(downloadInfo);
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ISVDownloadManager");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download onPause, cdnUrl: ");
                sb.append(str);
                ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                Integer numValueOf;
                super.onSuccessed(downloadInfo);
                if (file.exists()) {
                    Function1<DownloadInfo, Unit> function13 = function1;
                    if (function13 != null) {
                        function13.invoke(downloadInfo);
                    }
                } else {
                    Function1<Throwable, Unit> function14 = function12;
                    if (function14 != null) {
                        function14.invoke(new Throwable("downloader callback success, but file not exists"));
                    }
                }
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                LIZ(numValueOf);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                Integer numValueOf;
                String message;
                super.onFailed(downloadInfo, baseException);
                Function1<Throwable, Unit> function13 = function12;
                if (function13 != null) {
                    function13.invoke(baseException);
                }
                if (downloadInfo != null) {
                    numValueOf = Integer.valueOf(downloadInfo.getId());
                } else {
                    numValueOf = null;
                }
                LIZ(numValueOf);
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ISVDownloadManager");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download onFailed,  ");
                if (baseException != null) {
                    message = baseException.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                sb.append(", cdnUrl: ");
                sb.append(str);
                ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
            }
        };
        DownloadTask downloadTaskWith = BaseDownloader.with(context);
        downloadTaskWith.url(str);
        downloadTaskWith.name(file.getName());
        downloadTaskWith.savePath(file.getParent());
        downloadTaskWith.addListenerToSameTask(true);
        downloadTaskWith.deleteCacheIfCheckFailed(true);
        downloadTaskWith.retryCount(3);
        downloadTaskWith.autoSetHashCodeForSameTask(true);
        downloadTaskWith.ttnetProtectTimeout(20000L);
        downloadTaskWith.expiredRedownload(true);
        downloadTaskWith.expiredHttpCheck(true);
        downloadTaskWith.downloadSetting(LIZLLL);
        downloadTaskWith.force(true);
        downloadTaskWith.subThreadListener(absDownloadListener);
        downloadTaskWith.download();
    }
}
