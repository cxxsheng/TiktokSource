package com.ss.android.downloadlib.addownload;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadTaskKeyManager {
    public static final String TAG = "DownloadTaskKeyManager";
    public final ConcurrentHashMap<String, String> urls;

    public static class SingleTonHolder {
        public static DownloadTaskKeyManager INSTANCE = new DownloadTaskKeyManager();
    }

    public static DownloadTaskKeyManager getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public DownloadTaskKeyManager() {
        this.urls = new ConcurrentHashMap<>();
    }

    private void printUrls() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : this.urls.entrySet()) {
            sb.append(entry.getKey());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(entry.getValue());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() > 0) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("当前存储的数据为:");
            sb2.append(sb.substring(0, sb.length() - 1));
            tTDownloaderLogger.innerLogD("OrderDownload", "printUrls", StringBuilderCache.release(sb2));
            return;
        }
        TTDownloaderLogger.INSTANCE.innerLogD("OrderDownload", "printUrls", "当前还没有记录url和taskkey的映射记录");
    }

    private String parseGameStationObj(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("task_group");
        if (TextUtils.isEmpty(strOptString)) {
            return "";
        }
        return strOptString;
    }

    private String parseOrderDownloadObj(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("filtered_download_url");
        if (!TextUtils.isEmpty(strOptString)) {
            return strOptString;
        }
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "parseOrderDownloadObj", "未获取到需要的参数,不符合预期");
        return "";
    }

    public void unbindMapByUrl(String str) {
        if (!TextUtils.isEmpty(str) && checkValueExist(this.urls.keySet(), str)) {
            this.urls.remove(str);
            printUrls();
        }
    }

    public boolean whetherTaskKey(String str) {
        if (!str.contains("https") && !str.contains("http")) {
            return true;
        }
        return false;
    }

    public boolean checkEnableTaskKeyForOrderDownload(DownloadModel downloadModel) {
        if (!(downloadModel instanceof AdDownloadModel) || downloadModel.getExtra() == null) {
            return false;
        }
        JSONObject extra = downloadModel.getExtra();
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadModel中传递的extra信息为:");
        sb.append(extra);
        tTDownloaderLogger.innerLogD(str, "checkEnableTaskKeyForOrderDownload", StringBuilderCache.release(sb));
        if (extra == null || !TextUtils.equals(extra.optString("biz"), "booking_official_notification")) {
            return false;
        }
        return true;
    }

    public String getDownloadTaskKey(String str) throws NoSuchAlgorithmException {
        String filteredDownloadUrl = ToolUtils.getFilteredDownloadUrl(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(1000);
        sb.append(filteredDownloadUrl);
        String strMd5Hex = DownloadUtils.md5Hex(StringBuilderCache.release(sb));
        if (this.urls.containsValue(strMd5Hex)) {
            return strMd5Hex;
        }
        return null;
    }

    public String getTaskKeyByUrl(String str) {
        printUrls();
        if (TextUtils.isEmpty(str) || this.urls.isEmpty() || !checkValueExist(this.urls.keySet(), str)) {
            return null;
        }
        return this.urls.get(str);
    }

    public void unBindMapByTaskKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str2 : this.urls.keySet()) {
            if (TextUtils.equals(this.urls.get(str2), str)) {
                this.urls.remove(str2);
                printUrls();
            }
        }
    }

    public String getDownloadTaskKey(AdDownloadModel adDownloadModel) {
        printUrls();
        String taskKeyObject = parseTaskKeyObject(adDownloadModel.getTaskKeyObject(), adDownloadModel.getTaskKeyCallScene());
        if (!TextUtils.isEmpty(taskKeyObject)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(taskKeyObject);
            sb.append(adDownloadModel.getTaskKeyCallScene());
            return DownloadUtils.md5Hex(StringBuilderCache.release(sb));
        }
        return null;
    }

    private boolean checkValueExist(Set<String> set, String str) {
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    public String getDownloadTaskKey(int i, JSONObject jSONObject) {
        String taskKeyObject = parseTaskKeyObject(jSONObject, i);
        if (!TextUtils.isEmpty(taskKeyObject)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(taskKeyObject);
            sb.append(i);
            return DownloadUtils.md5Hex(StringBuilderCache.release(sb));
        }
        return null;
    }

    public String parseTaskKeyObject(JSONObject jSONObject, int i) {
        if (jSONObject != null) {
            if (i != 11) {
                if (i == 1000) {
                    return parseOrderDownloadObj(jSONObject);
                }
                return "";
            }
            return parseGameStationObj(jSONObject);
        }
        return "";
    }

    public void addDownloadUrlToTaskKey(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && !checkValueExist(this.urls.keySet(), str2)) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "addDownloadUrlToTaskKey", "添加下载链接与taskkey的映射关系");
            this.urls.put(str2, str);
            printUrls();
        }
    }
}
