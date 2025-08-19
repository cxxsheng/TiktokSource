package com.ss.android.ugc.aweme.school.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.school.report.annotation.RequestType;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

@RequestType("2")
/* loaded from: classes.dex */
public final class LeaderBoardItemList extends BaseResponse {

    @SerializedName("users")
    public final ArrayList<Object> a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LeaderBoardItemList) && Intrinsics.areEqual(this.a, ((LeaderBoardItemList) obj).a);
    }

    public final int hashCode() {
        ArrayList<Object> arrayList = this.a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LeaderBoardItemList(users=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public LeaderBoardItemList() {
        this(null);
    }

    public LeaderBoardItemList(ArrayList<Object> arrayList) {
        this.a = arrayList;
    }
}
