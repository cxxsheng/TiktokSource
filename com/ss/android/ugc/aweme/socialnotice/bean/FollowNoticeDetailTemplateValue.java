package com.ss.android.ugc.aweme.socialnotice.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FollowNoticeDetailTemplateValue implements Serializable {

    @SerializedName("type")
    public int type;

    @SerializedName("value")
    public String value;

    public final FollowNoticeDetailTemplateValue copy(int i, String str) {
        return new FollowNoticeDetailTemplateValue(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowNoticeDetailTemplateValue)) {
            return false;
        }
        FollowNoticeDetailTemplateValue followNoticeDetailTemplateValue = (FollowNoticeDetailTemplateValue) obj;
        return this.type == followNoticeDetailTemplateValue.type && Intrinsics.areEqual(this.value, followNoticeDetailTemplateValue.value);
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.value;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowNoticeDetailTemplateValue(type=");
        sb.append(this.type);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public FollowNoticeDetailTemplateValue() {
        this(-1, null);
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setValue(String str) {
        this.value = str;
    }

    public FollowNoticeDetailTemplateValue(int i, String str) {
        this.type = i;
        this.value = str;
    }
}
