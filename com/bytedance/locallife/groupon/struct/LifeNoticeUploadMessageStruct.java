package com.bytedance.locallife.groupon.struct;

import X.C0LSZ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LifeNoticeUploadMessageStruct {
    public static final C0LSZ Companion = new Object() { // from class: X.0LSZ
    };

    @SerializedName("data")
    public String rawData;

    @SerializedName("upload_message_type")
    public int uploadMessageType;

    public final LifeNoticeUploadMessageStruct copy(int i, String str) {
        return new LifeNoticeUploadMessageStruct(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeNoticeUploadMessageStruct)) {
            return false;
        }
        LifeNoticeUploadMessageStruct lifeNoticeUploadMessageStruct = (LifeNoticeUploadMessageStruct) obj;
        return this.uploadMessageType == lifeNoticeUploadMessageStruct.uploadMessageType && Intrinsics.areEqual(this.rawData, lifeNoticeUploadMessageStruct.rawData);
    }

    public int hashCode() {
        int i = this.uploadMessageType * 31;
        String str = this.rawData;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeNoticeUploadMessageStruct(uploadMessageType=");
        sb.append(this.uploadMessageType);
        sb.append(", rawData=");
        sb.append(this.rawData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final int getUploadMessageType() {
        return this.uploadMessageType;
    }

    public LifeNoticeUploadMessageStruct() {
        this(0, null);
    }

    public final void setRawData(String str) {
        this.rawData = str;
    }

    public final void setUploadMessageType(int i) {
        this.uploadMessageType = i;
    }

    public LifeNoticeUploadMessageStruct(int i, String str) {
        this.uploadMessageType = i;
        this.rawData = str;
    }
}
