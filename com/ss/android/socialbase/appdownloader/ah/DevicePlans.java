package com.ss.android.socialbase.appdownloader.ah;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import java.io.File;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DevicePlans {
    public static boolean checkDevicePlanValid(Context context, String str, JSONObject jSONObject, DownloadSetting downloadSetting) {
        IAhDevicePlan vbiDevicePlan;
        if (context == null || str == null) {
            return false;
        }
        String appDownloadPath = AppDownloadUtils.getAppDownloadPath();
        if (TextUtils.isEmpty(appDownloadPath) || TextUtils.isEmpty(str)) {
            return false;
        }
        if (RomUtils.isVivo() && str.equals("v1")) {
            vbiDevicePlan = new V1DevicePlan(context, downloadSetting, appDownloadPath);
        } else if (RomUtils.isVivo() && str.equals("v2")) {
            vbiDevicePlan = new V2DevicePlan(context, downloadSetting, appDownloadPath);
        } else if (RomUtils.isVivo() && str.equals("v3")) {
            vbiDevicePlan = new V3DevicePlan(context, downloadSetting, appDownloadPath);
        } else if (RomUtils.isVivo() && str.equals("v4")) {
            vbiDevicePlan = new V4DevicePlan(context, downloadSetting, appDownloadPath);
        } else if (RomUtils.isOppo() && str.equals("o1")) {
            vbiDevicePlan = new O1DevicePlan(context, downloadSetting, appDownloadPath);
        } else if (RomUtils.isOppo() && str.equals("o2")) {
            vbiDevicePlan = new O2DevicePlan(context, downloadSetting, appDownloadPath);
        } else if (RomUtils.isOppo() && str.equals("o3")) {
            vbiDevicePlan = new O3DevicePlan(context, downloadSetting, appDownloadPath, appDownloadPath, appDownloadPath);
        } else if (RomUtils.isVivo() && str.equals("custom")) {
            vbiDevicePlan = new CustomJumpDevicePlan(context, downloadSetting, appDownloadPath, jSONObject);
        } else {
            if (!RomUtils.isVivo() || !str.equals("vbi")) {
                return false;
            }
            vbiDevicePlan = new VbiDevicePlan(context, downloadSetting, appDownloadPath);
        }
        if (!vbiDevicePlan.isValid()) {
            return false;
        }
        return true;
    }

    public static AbsDevicePlan createDevicePlan(Context context, String str, JSONObject jSONObject, DownloadInfo downloadInfo) {
        File parentFile;
        if (downloadInfo == null || context == null || jSONObject == null || TextUtils.isEmpty(str)) {
            return null;
        }
        DownloadFile downloadFile = new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName());
        if (downloadFile.getFile() == null || (parentFile = downloadFile.getFile().getParentFile()) == null) {
            return null;
        }
        DownloadSetting downloadSettingObtain = DownloadSetting.obtain(downloadInfo);
        if (str.equals("v1")) {
            return new V1DevicePlan(context, downloadSettingObtain, downloadInfo.getTargetFilePath());
        }
        if (str.equals("v2")) {
            return new V2DevicePlan(context, downloadSettingObtain, parentFile.getAbsolutePath());
        }
        if (str.equals("v3")) {
            return new V3DevicePlan(context, downloadSettingObtain, parentFile.getAbsolutePath());
        }
        if (str.equals("v4")) {
            return new V4DevicePlan(context, downloadSettingObtain, parentFile.getAbsolutePath());
        }
        if (str.equals("o1")) {
            return new O1DevicePlan(context, downloadSettingObtain, parentFile.getAbsolutePath());
        }
        if (str.equals("o2")) {
            return new O2DevicePlan(context, downloadSettingObtain, parentFile.getAbsolutePath());
        }
        if (str.equals("o3")) {
            String dBJsonString = downloadInfo.getDBJsonString("file_content_uri");
            if (TextUtils.isEmpty(dBJsonString)) {
                return null;
            }
            return new O3DevicePlan(context, downloadSettingObtain, parentFile.getAbsolutePath(), dBJsonString, downloadInfo.getName());
        }
        if (str.equals("custom")) {
            return new CustomJumpDevicePlan(context, downloadSettingObtain, parentFile.getAbsolutePath(), jSONObject);
        }
        if (!str.equals("vbi")) {
            return null;
        }
        Uri uriForFile = AppDownloadUtils.getUriForFile(downloadInfo, Downloader.getInstance(context).getDownloadFileUriProvider(downloadInfo.getId()), context, AppDownloader.getInstance().getFileProviderAuthority(), new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName()).getFile());
        if (uriForFile == null) {
            return new VbiDevicePlan(context, downloadSettingObtain, "");
        }
        return new VbiDevicePlan(context, downloadSettingObtain, uriForFile.toString());
    }
}
