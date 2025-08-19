package com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UploadMsgData {

    @SerializedName("data")
    public final String data;

    @SerializedName("is_first_upload")
    public Boolean firstUpload;

    @SerializedName("downstream_log_id")
    public String logId;

    @SerializedName("message_id")
    public final String messageId;

    @SerializedName("client_impression_ts_in_ms")
    public final Long ts;

    @SerializedName("upload_message_type")
    public final Integer type;

    public final UploadMsgData copy(Integer num, String str, String str2, Long l, Boolean bool) {
        return new UploadMsgData(num, str, str2, l, bool);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadMsgData(type=");
        sb.append(this.type);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", messageId=");
        sb.append(this.messageId);
        sb.append(", ts=");
        sb.append(this.ts);
        sb.append(", firstUpload=");
        sb.append(this.firstUpload);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getData() {
        return this.data;
    }

    public final Boolean getFirstUpload() {
        return this.firstUpload;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final Long getTs() {
        return this.ts;
    }

    public final Integer getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.messageId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public UploadMsgData() {
        this(0, "", "", 0L, Boolean.FALSE);
    }

    public final void setFirstUpload(Boolean bool) {
        this.firstUpload = bool;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(UploadMsgData.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api.UploadMsgData");
        if (Intrinsics.areEqual(this.messageId, ((UploadMsgData) obj).messageId)) {
            return true;
        }
        return false;
    }

    public UploadMsgData(Integer num, String str, String str2, Long l, Boolean bool) {
        this.type = num;
        this.data = str;
        this.messageId = str2;
        this.ts = l;
        this.firstUpload = bool;
        this.logId = "";
    }
}
