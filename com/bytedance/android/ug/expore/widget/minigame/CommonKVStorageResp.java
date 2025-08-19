package com.bytedance.android.ug.expore.widget.minigame;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CommonKVStorageResp implements Serializable {

    @SerializedName("err_msg")
    public final String errorMsg;

    @SerializedName("err_no")
    public final int errorNo;

    @SerializedName("get_value")
    public final String values;

    public final CommonKVStorageResp copy(String str, String errorMsg, int i) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        return new CommonKVStorageResp(str, errorMsg, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonKVStorageResp)) {
            return false;
        }
        CommonKVStorageResp commonKVStorageResp = (CommonKVStorageResp) obj;
        return Intrinsics.areEqual(this.values, commonKVStorageResp.values) && Intrinsics.areEqual(this.errorMsg, commonKVStorageResp.errorMsg) && this.errorNo == commonKVStorageResp.errorNo;
    }

    public int hashCode() {
        String str = this.values;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.errorMsg.hashCode()) * 31) + this.errorNo;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonKVStorageResp(values=");
        sb.append(this.values);
        sb.append(", errorMsg=");
        sb.append(this.errorMsg);
        sb.append(", errorNo=");
        sb.append(this.errorNo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final int getErrorNo() {
        return this.errorNo;
    }

    public final String getValues() {
        return this.values;
    }

    public CommonKVStorageResp() {
        this(null, "", 0);
    }

    public CommonKVStorageResp(String str, String errorMsg, int i) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.values = str;
        this.errorMsg = errorMsg;
        this.errorNo = i;
    }
}
