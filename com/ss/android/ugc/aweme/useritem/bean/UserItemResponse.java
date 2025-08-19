package com.ss.android.ugc.aweme.useritem.bean;

import X.C01NC;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UserItemResponse extends BaseResponse {

    @SerializedName("item_level")
    public final int a;

    @SerializedName("user_item_list")
    public final List<C01NC> b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserItemResponse)) {
            return false;
        }
        UserItemResponse userItemResponse = (UserItemResponse) obj;
        return this.a == userItemResponse.a && Intrinsics.areEqual(this.b, userItemResponse.b);
    }

    public final int hashCode() {
        int i = this.a * 31;
        List<C01NC> list = this.b;
        return i + (list == null ? 0 : list.hashCode());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserItemResponse(level=");
        sb.append(this.a);
        sb.append(", userItemStruct=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C01NC> LJJLIIIJLJLI() {
        return this.b;
    }

    public UserItemResponse(int i, List<C01NC> list) {
        this.a = i;
        this.b = list;
    }
}
