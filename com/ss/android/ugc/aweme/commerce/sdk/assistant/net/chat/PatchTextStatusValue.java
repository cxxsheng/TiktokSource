package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PatchTextStatusValue {

    @SerializedName("text_status")
    public final Integer textStatus;

    public final PatchTextStatusValue copy(Integer num) {
        return new PatchTextStatusValue(num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PatchTextStatusValue) && Intrinsics.areEqual(this.textStatus, ((PatchTextStatusValue) obj).textStatus);
    }

    public int hashCode() {
        Integer num = this.textStatus;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PatchTextStatusValue(textStatus=");
        sb.append(this.textStatus);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getTextStatus() {
        return this.textStatus;
    }

    public PatchTextStatusValue() {
        this(null);
    }

    public PatchTextStatusValue(Integer num) {
        this.textStatus = num;
    }
}
