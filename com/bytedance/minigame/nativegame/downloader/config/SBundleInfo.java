package com.bytedance.minigame.nativegame.downloader.config;

import X.AbstractC481060Imz;
import X.C472780IZd;
import X.C481050Imy;
import android.text.TextUtils;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SBundleInfo extends SFileInfo {
    public boolean is_main_resource;
    public boolean keep_after_unzip;
    public long size;
    public boolean unzip_all;
    public List<SFileInfo> unzip_files;
    public String download_link = "";
    public String abi = "";
    public String compression = "zip";

    public final String getAbi() {
        return this.abi;
    }

    public final String getCompression() {
        return this.compression;
    }

    public final String getDownload_link() {
        return this.download_link;
    }

    public final boolean getKeep_after_unzip() {
        return this.keep_after_unzip;
    }

    public final long getSize() {
        return this.size;
    }

    public final boolean getUnzip_all() {
        return this.unzip_all;
    }

    public final List<SFileInfo> getUnzip_files() {
        return this.unzip_files;
    }

    public final boolean is_main_resource() {
        return this.is_main_resource;
    }

    private final boolean hasUnzipFiles() {
        List<SFileInfo> list = this.unzip_files;
        if (list == null || list.size() <= 0) {
            return false;
        }
        return true;
    }

    public final boolean isMainResource() {
        if (isAbiValid() && this.is_main_resource) {
            return true;
        }
        return false;
    }

    public final boolean shouldDownloadByUseFile() {
        if (isAbiValid()) {
            return bundleDownloadCheckByUseFile();
        }
        return false;
    }

    public final boolean isAbiValid() {
        if (!TextUtils.isEmpty(this.abi)) {
            String str = this.abi;
            String hostAbi = HostAppInfoUtil.getHostInfo().getHostAbi();
            Intrinsics.checkNotNullExpressionValue(hostAbi, "getHostInfo().hostAbi");
            if (!TextUtils.equals(str, hostAbi)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean isCommonBundle() {
        List<String> listOptListString;
        if (isAbiValid()) {
            Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
            String fileName = getFilename();
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MG_STARK_BUNDLE_CONFIG.toString());
            if (jSONObjectLIZLLL == null || (listOptListString = MiniAppSettingsHelper.optListString(jSONObjectLIZLLL, "stark_common_bundles_key")) == null) {
                listOptListString = C481050Imy.LIZIZ;
            }
            if (listOptListString.contains(fileName)) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final boolean bundleDownloadCheckByUseFile() {
        boolean z;
        if (hasUnzipFiles()) {
            List<SFileInfo> list = this.unzip_files;
            if (list != null) {
                z = true;
                for (SItemInfo sItemInfo : list) {
                    if (isCommonBundle()) {
                        if (!sItemInfo.checkCommonPkgExists()) {
                            z = false;
                        }
                    } else if (!sItemInfo.checkPrivatePkgExists()) {
                        z = false;
                    }
                }
            } else {
                z = true;
            }
            return !z;
        }
        if (isCommonBundle()) {
            if (checkCommonPkgExists()) {
                return false;
            }
        } else if (checkPrivatePkgExists()) {
            return false;
        }
        return true;
    }

    public final void setKeep_after_unzip(boolean z) {
        this.keep_after_unzip = z;
    }

    public final void setSize(long j) {
        this.size = j;
    }

    public final void setUnzip_all(boolean z) {
        this.unzip_all = z;
    }

    public final void setUnzip_files(List<SFileInfo> list) {
        this.unzip_files = list;
    }

    public final void set_main_resource(boolean z) {
        this.is_main_resource = z;
    }

    public final void setAbi(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.abi = str;
    }

    public final void setCompression(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.compression = str;
    }

    public final void setDownload_link(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.download_link = str;
    }
}
