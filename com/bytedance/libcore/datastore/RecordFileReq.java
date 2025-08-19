package com.bytedance.libcore.datastore;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class RecordFileReq {

    @SerializedName("from_record")
    public int fromRecord;

    @SerializedName("request_type")
    public int type;

    @SerializedName("project_id")
    public String projectId = "";

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra = "";

    public final String getExtra() {
        return this.extra;
    }

    public final int getFromRecord() {
        return this.fromRecord;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final int getType() {
        return this.type;
    }

    public final void setFromRecord(int i) {
        this.fromRecord = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra = str;
    }

    public final void setProjectId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.projectId = str;
    }
}
