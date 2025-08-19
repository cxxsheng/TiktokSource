package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes31.dex */
public final class PlatformationBackup {

    @SerializedName("message_conf")
    public final Boolean messageConfBackup;

    @SerializedName("plus_panel")
    public final Boolean plusPanelConf;

    public final Boolean getMessageConfBackup() {
        return this.messageConfBackup;
    }

    public final Boolean getPlusPanelConf() {
        return this.plusPanelConf;
    }

    public PlatformationBackup() {
        Boolean bool = Boolean.FALSE;
        this.messageConfBackup = bool;
        this.plusPanelConf = bool;
    }
}
