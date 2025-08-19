package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ServiceIconContentStruct implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("type")
    public final int type;

    public final ServiceIconContentStruct copy(int i, String str) {
        return new ServiceIconContentStruct(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceIconContentStruct)) {
            return false;
        }
        ServiceIconContentStruct serviceIconContentStruct = (ServiceIconContentStruct) obj;
        return this.type == serviceIconContentStruct.type && Intrinsics.areEqual(this.content, serviceIconContentStruct.content);
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.content;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceIconContentStruct(type=");
        sb.append(this.type);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final int getType() {
        return this.type;
    }

    public ServiceIconContentStruct() {
        this(0, "");
    }

    public ServiceIconContentStruct(int i, String str) {
        this.type = i;
        this.content = str;
    }
}
