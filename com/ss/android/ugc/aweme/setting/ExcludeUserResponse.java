package com.ss.android.ugc.aweme.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ExcludeUserResponse extends BaseResponse {

    @SerializedName("dont_share_list")
    public final List<User> excludeUserList;

    @SerializedName("total_count")
    public final int totalCount;

    public final ExcludeUserResponse copy(List<? extends User> list, int i) {
        return new ExcludeUserResponse(list, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExcludeUserResponse)) {
            return false;
        }
        ExcludeUserResponse excludeUserResponse = (ExcludeUserResponse) obj;
        return Intrinsics.areEqual(this.excludeUserList, excludeUserResponse.excludeUserList) && this.totalCount == excludeUserResponse.totalCount;
    }

    public int hashCode() {
        List<User> list = this.excludeUserList;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.totalCount;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcludeUserResponse(excludeUserList=");
        sb.append(this.excludeUserList);
        sb.append(", totalCount=");
        sb.append(this.totalCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<User> getExcludeUserList() {
        return this.excludeUserList;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public ExcludeUserResponse() {
        this(null, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ExcludeUserResponse(List<? extends User> list, int i) {
        this.excludeUserList = list;
        this.totalCount = i;
    }
}
