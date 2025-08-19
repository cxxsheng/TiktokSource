package com.ss.android.downloadlib.downloader;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.download.api.config.IApkUpdateHandler;
import com.ss.android.download.api.utils.ToolUtils;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import java.io.File;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ApkUpdateManager implements IDownloadCompleteHandler {
    @Override // com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler
    public boolean needHandle(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            return ToolUtils.shouldDownloadWithPatchApply(DownloadSetting.obtain(downloadInfo.getId()), downloadInfo.getMimeType());
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadCompleteHandler
    public void handle(DownloadInfo downloadInfo) {
        JSONObject jSONObjectCopyJson;
        IApkUpdateHandler apkUpdateHandler = GlobalInfo.getApkUpdateHandler();
        if (downloadInfo != null && apkUpdateHandler != null) {
            String packageName = downloadInfo.getPackageName();
            String targetFilePath = downloadInfo.getTargetFilePath();
            File properOutputPath = getProperOutputPath(packageName, targetFilePath);
            NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
            if (nativeModelByInfo != null) {
                jSONObjectCopyJson = com.ss.android.downloadlib.utils.ToolUtils.copyJson(nativeModelByInfo.getExtra());
            } else {
                jSONObjectCopyJson = null;
            }
            apkUpdateHandler.tryApkUpdate(packageName, targetFilePath, properOutputPath, jSONObjectCopyJson);
            downloadInfo.setMimeType("application/vnd.android.package-archive");
            downloadInfo.setName(properOutputPath.getName());
            downloadInfo.setMd5(null);
        }
    }

    private File getProperOutputPath(String str, String str2) {
        File file = new File(str2);
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf > 0) {
            str = name.substring(0, iLastIndexOf);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".apk");
        return new File(file.getParent(), StringBuilderCache.release(sb));
    }
}
