package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class DownloadSettings {

    @SerializedName("download_dialog_config")
    public DownloadDialogSettings downloadDialogConfig;

    @SerializedName("download_lib_switch")
    public Integer downloadLibSwitch;

    public DownloadDialogSettings getDownloadDialogConfig() throws NullValueException {
        DownloadDialogSettings downloadDialogSettings = this.downloadDialogConfig;
        if (downloadDialogSettings != null) {
            return downloadDialogSettings;
        }
        throw new NullValueException();
    }

    public Integer getDownloadLibSwitch() throws NullValueException {
        Integer num = this.downloadLibSwitch;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }
}
