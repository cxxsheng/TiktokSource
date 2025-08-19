package com.ss.android.ugc.aweme.profile.notice;

import X.C0W3W;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MultiAccountNoticeResponse extends BaseResponse {

    @SerializedName("total_count")
    public int a;

    @SerializedName("counts")
    public List<C0W3W> b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiAccountNoticeResponse)) {
            return false;
        }
        MultiAccountNoticeResponse multiAccountNoticeResponse = (MultiAccountNoticeResponse) obj;
        return this.a == multiAccountNoticeResponse.a && Intrinsics.areEqual(this.b, multiAccountNoticeResponse.b);
    }

    public final int hashCode() {
        int i = this.a * 31;
        List<C0W3W> list = this.b;
        return i + (list == null ? 0 : list.hashCode());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiAccountNoticeResponse(totalCount=");
        sb.append(this.a);
        sb.append(", noticeStruct=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0W3W> LJJLIIIJLJLI() {
        return this.b;
    }

    public MultiAccountNoticeResponse() {
        this(0, CollectionsKt__CollectionsKt.emptyList());
    }

    public MultiAccountNoticeResponse(int i, List<C0W3W> list) {
        this.a = i;
        this.b = list;
    }
}
