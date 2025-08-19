package com.ss.android.ugc.aweme.enterprise.messagecard.model.image;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class MicroAppInfoModel implements Serializable {

    @SerializedName(Constants.APP_ID)
    public String appId;

    @SerializedName("backup_url")
    public String backupUrl;

    @SerializedName("schema")
    public String schema;

    public final String getAppId() {
        return this.appId;
    }

    public final String getBackupUrl() {
        return this.backupUrl;
    }

    public final String getSchema() {
        return this.schema;
    }

    public MicroAppInfoModel() {
        this(null, null, null);
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setBackupUrl(String str) {
        this.backupUrl = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public MicroAppInfoModel(String str, String str2, String str3) {
        this.appId = str;
        this.backupUrl = str2;
        this.schema = str3;
    }
}
