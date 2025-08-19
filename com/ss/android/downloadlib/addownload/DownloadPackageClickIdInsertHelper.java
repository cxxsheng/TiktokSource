package com.ss.android.downloadlib.addownload;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadPackageClickIdInsertHelper {
    public static final String TAG = "DownloadPackageClickIdInsertHelper";

    public static class SingleTonHolder {
        public static DownloadPackageClickIdInsertHelper INSTANCE = new DownloadPackageClickIdInsertHelper();
    }

    public DownloadPackageClickIdInsertHelper() {
    }

    public static DownloadPackageClickIdInsertHelper getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public HttpHeader insertClickIdNature(NativeDownloadModel nativeDownloadModel) throws JSONException {
        String clickIdHeaderFromExtra;
        JSONObject jSONObject = new JSONObject();
        JSONObject extra = nativeDownloadModel.getModel().getExtra();
        boolean z = false;
        if (extra != null) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            tTDownloaderLogger.innerLogD(str, "insertClickIdNature", "尝试从extra中获取click_id");
            clickIdHeaderFromExtra = DownloadInsideHelper.getClickIdHeaderFromExtra(extra);
            if (!TextUtils.isEmpty(clickIdHeaderFromExtra)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("从extra中获取成功, click_id为");
                sb.append(clickIdHeaderFromExtra);
                tTDownloaderLogger.innerLogD(str, "insertClickIdNature", StringBuilderCache.release(sb));
                z = true;
                ToolUtils.safePut(jSONObject, "click_id_nature_success", 1);
                ToolUtils.safePut(jSONObject, "click_id_nature", clickIdHeaderFromExtra);
            } else {
                ToolUtils.safePut(jSONObject, "click_id_nature_success", 3);
            }
        } else {
            ToolUtils.safePut(jSONObject, "click_id_nature_success", 2);
            clickIdHeaderFromExtra = "";
        }
        AdEventHandler.getInstance().sendUnityEvent("download_click_id_nature", jSONObject, nativeDownloadModel);
        AdEventHandler.getInstance().sendUserEvent("bdal_download_click_id_nature_insert", jSONObject, nativeDownloadModel);
        if (z) {
            return new HttpHeader("clickid-nature", clickIdHeaderFromExtra);
        }
        return null;
    }

    public HttpHeader insertClickId(NativeDownloadModel nativeDownloadModel) throws JSONException {
        String clickIdHeaderFromLogExtra;
        JSONObject jSONObject = new JSONObject();
        boolean z = false;
        if (!TextUtils.isEmpty(nativeDownloadModel.getModel().getLogExtra())) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            tTDownloaderLogger.innerLogD(str, "insertClickId", "尝试从log_extra中获取click_id");
            clickIdHeaderFromLogExtra = DownloadInsideHelper.getClickIdHeaderFromLogExtra(nativeDownloadModel.getModel().getLogExtra());
            if (!TextUtils.isEmpty(clickIdHeaderFromLogExtra)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("从log_extra中获取成功, click_id为");
                sb.append(clickIdHeaderFromLogExtra);
                tTDownloaderLogger.innerLogD(str, "insertClickId", StringBuilderCache.release(sb));
                z = true;
                ToolUtils.safePut(jSONObject, "click_id_success", 1);
                ToolUtils.safePut(jSONObject, "click_id", clickIdHeaderFromLogExtra);
            } else {
                ToolUtils.safePut(jSONObject, "click_id_success", 3);
            }
        } else {
            ToolUtils.safePut(jSONObject, "click_id_success", 2);
            clickIdHeaderFromLogExtra = "";
        }
        AdEventHandler.getInstance().sendUnityEvent("download_click_id", jSONObject, nativeDownloadModel);
        AdEventHandler.getInstance().sendUserEvent("bdal_download_click_id_insert", jSONObject, nativeDownloadModel);
        if (z) {
            return new HttpHeader("clickid", clickIdHeaderFromLogExtra);
        }
        return null;
    }
}
