package com.ss.android.ugc.aweme.privacy.commonpanel;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ExcludeUserResponse extends BaseResponse {

    @SerializedName("dont_share_list")
    public final List<User> a;

    @SerializedName("total_count")
    public final int b;

    @SerializedName("sec_user_list")
    public final ArrayList<String> c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExcludeUserResponse)) {
            return false;
        }
        ExcludeUserResponse excludeUserResponse = (ExcludeUserResponse) obj;
        return Intrinsics.areEqual(this.a, excludeUserResponse.a) && this.b == excludeUserResponse.b && Intrinsics.areEqual(this.c, excludeUserResponse.c);
    }

    public final int hashCode() {
        List<User> list = this.a;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.b) * 31;
        ArrayList<String> arrayList = this.c;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcludeUserResponse(excludeUserList=");
        sb.append(this.a);
        sb.append(", totalCount=");
        sb.append(this.b);
        sb.append(", lastExcludeSecUidList=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<User> getExcludeUserList() {
        return this.a;
    }

    public ExcludeUserResponse() {
        this(null, 0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ExcludeUserResponse(List<? extends User> list, int i, ArrayList<String> arrayList) {
        this.a = list;
        this.b = i;
        this.c = arrayList;
    }
}
