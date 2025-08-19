package com.ss.android.downloadlib.downloader;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class InsertAppendHandler implements IDownloadCompleteHandler {
    public static final String TAG = "InsertAppendHandler";
    public boolean localCheck;

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler
    public boolean needHandle(DownloadInfo downloadInfo) throws JSONException {
        int i;
        int i2;
        try {
            JSONObject jSONObject = new JSONObject();
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            tTDownloaderLogger.innerLogD(str, "needHandle", "判断是否需要对apk进行注入clickid的处理");
            this.localCheck = false;
            if (downloadInfo == null) {
                tTDownloaderLogger.innerLogD(str, "needHandle", "downloadInfo为空，不进行处理");
                sendInsertAppendResultEvent(false, jSONObject, 1, "no downloadInfo", null, 0);
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
            if (nativeModelByInfo == null) {
                tTDownloaderLogger.innerLogD(str, "needHandle", "没有获取到NativeDownloadModel，无法读取开关，不进行处理");
                sendInsertAppendResultEvent(false, jSONObject, 2, "no NativeDownloadModel", null, 0);
                return false;
            }
            if (nativeModelByInfo.hasInsertAppendInfoInApk.get()) {
                tTDownloaderLogger.innerLogD(str, "needHandle", "已注入，不进行重复操作");
                return false;
            }
            if (!DownloadSettingUtils.checkIfInsertAppendInApkEnabled(nativeModelByInfo)) {
                tTDownloaderLogger.innerLogD(str, "needHandle", "开关关闭，不进行处理");
                return false;
            }
            this.localCheck = true;
            Pair<Long, String> appendPair = getAppendPair(downloadInfo, jSONObject, 0);
            ConcurrentHashMap<String, Object> tempCacheData = downloadInfo.getTempCacheData();
            if (appendPair == null) {
                i = 1;
            } else {
                i = 2;
            }
            tempCacheData.put("append_pair", Integer.valueOf(i));
            if (appendPair != null) {
                jSONObject.putOpt("append_insert_cost_timestamp", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                jSONObject.putOpt("override_offset", appendPair.first);
                jSONObject.putOpt("append_info", appendPair.second);
                if (this.localCheck) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                jSONObject.putOpt("local_check", Integer.valueOf(i2));
                sendInsertAppendResultEvent(true, jSONObject, 0, "success", downloadInfo, 0);
                return true;
            }
            sendInsertAppendResultEvent(false, jSONObject, 7, "no append info pair", downloadInfo, 0);
            return false;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.dow.InsertAppendHandler", "needHandle", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0178 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handle(com.ss.android.socialbase.downloader.model.DownloadInfo r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.downloader.InsertAppendHandler.handle(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
    }

    private Pair<Long, String> getAppendPair(DownloadInfo downloadInfo, JSONObject jSONObject, int i) throws JSONException {
        if (downloadInfo != null) {
            try {
                String redirectPartialUrlResults = downloadInfo.getRedirectPartialUrlResults();
                if (TextUtils.isEmpty(redirectPartialUrlResults)) {
                    TTDownloaderLogger.INSTANCE.innerLogD(TAG, "getAppendPair", "DownloadInfo未返回302之后的下载链接，不进行处理");
                    sendInsertAppendResultEvent(false, jSONObject, 3, "no redirect partial url", downloadInfo, i);
                    return null;
                }
                TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("302之后的下载链接是:");
                sb.append(redirectPartialUrlResults);
                tTDownloaderLogger.innerLogD(str, "getAppendPair", StringBuilderCache.release(sb));
                jSONObject.putOpt("redirect_partial_url", redirectPartialUrlResults);
                Uri uri = Uri.parse(redirectPartialUrlResults);
                String lastPathSegment = uri.getLastPathSegment();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("包含offset的segment为:");
                sb2.append(lastPathSegment);
                tTDownloaderLogger.innerLogD(str, "getAppendPair", StringBuilderCache.release(sb2));
                String offsetString = DownloadInsideHelper.getOffsetString(lastPathSegment);
                if (TextUtils.isEmpty(offsetString)) {
                    tTDownloaderLogger.innerLogD(str, "getAppendPair", "获取offset为空");
                    sendInsertAppendResultEvent(false, jSONObject, 4, "no offset info", downloadInfo, i);
                    return null;
                }
                String queryParameter = uri.getQueryParameter("append");
                if (TextUtils.isEmpty(queryParameter)) {
                    tTDownloaderLogger.innerLogD(str, "getAppendPair", "获取append信息为空");
                    sendInsertAppendResultEvent(false, jSONObject, 5, "no append info", downloadInfo, i);
                    return null;
                }
                return new Pair<>(Long.valueOf(Long.parseLong(offsetString)), queryParameter);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.dow.InsertAppendHandler", "getAppendPair", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    private void sendInsertAppendResultEvent(boolean z, JSONObject jSONObject, int i, String str, DownloadInfo downloadInfo, int i2) throws JSONException {
        int i3;
        if (z) {
            i3 = 1;
        } else {
            i3 = 2;
        }
        try {
            jSONObject.putOpt("append_insert_result", Integer.valueOf(i3));
            if (!z) {
                jSONObject.putOpt("append_insert_error_code", Integer.valueOf(i));
                jSONObject.putOpt("append_insert_error_msg", str);
            }
            if (downloadInfo != null) {
                NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
                if (nativeModelByInfo != null) {
                    if (i2 == 1) {
                        AdEventHandler.getInstance().sendUserEvent("bdal_download_insert_append_in_apk_result", jSONObject, nativeModelByInfo);
                        return;
                    } else {
                        AdEventHandler.getInstance().sendUserEvent("bdal_download_insert_append_in_apk_before_check", jSONObject, nativeModelByInfo);
                        return;
                    }
                }
                return;
            }
            if (i2 == 1) {
                AdEventHandler.getInstance().sendUserEvent("bdal_download_insert_append_in_apk_result", jSONObject, null);
            } else {
                AdEventHandler.getInstance().sendUserEvent("bdal_download_insert_append_in_apk_before_check", jSONObject, null);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.dow.InsertAppendHandler", "sendInsertAppendResultEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
