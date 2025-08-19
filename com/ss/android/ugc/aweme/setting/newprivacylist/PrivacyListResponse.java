package com.ss.android.ugc.aweme.setting.newprivacylist;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PrivacyListResponse extends BaseResponse {

    @SerializedName("block_list")
    public final List<User> a;

    @SerializedName("has_more")
    public final boolean b;

    @SerializedName("last_cursor")
    public final long c;

    @SerializedName("total")
    public final int d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivacyListResponse)) {
            return false;
        }
        PrivacyListResponse privacyListResponse = (PrivacyListResponse) obj;
        return Intrinsics.areEqual(this.a, privacyListResponse.a) && this.b == privacyListResponse.b && this.c == privacyListResponse.c && this.d == privacyListResponse.d;
    }

    public final int hashCode() {
        List<User> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        int i = this.b ? 1231 : 1237;
        long j = this.c;
        return ((((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.d;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacyListResponse(blockList=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", cursor=");
        sb.append(this.c);
        sb.append(", total=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<User> getBlockList() {
        return this.a;
    }

    public final long getCursor() {
        return this.c;
    }

    public final boolean getHasMore() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PrivacyListResponse(List<? extends User> list, boolean z, long j, int i) {
        this.a = list;
        this.b = z;
        this.c = j;
        this.d = i;
    }
}
