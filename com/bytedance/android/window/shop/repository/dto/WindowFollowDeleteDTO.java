package com.bytedance.android.window.shop.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class WindowFollowDeleteDTO extends CommerceBaseResponse {

    @SerializedName("delete_follow_success_msg")
    public final String deleteFollowSuccessMsg;

    public final WindowFollowDeleteDTO copy(String str) {
        return new WindowFollowDeleteDTO(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WindowFollowDeleteDTO) && Intrinsics.areEqual(this.deleteFollowSuccessMsg, ((WindowFollowDeleteDTO) obj).deleteFollowSuccessMsg);
    }

    public int hashCode() {
        String str = this.deleteFollowSuccessMsg;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowFollowDeleteDTO(deleteFollowSuccessMsg=");
        sb.append(this.deleteFollowSuccessMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDeleteFollowSuccessMsg() {
        return this.deleteFollowSuccessMsg;
    }

    public WindowFollowDeleteDTO() {
        this(null);
    }

    public WindowFollowDeleteDTO(String str) {
        this.deleteFollowSuccessMsg = str;
    }
}
