package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes31.dex */
public final class IMFeedShareGroupComprehensiveModel implements Serializable {

    @SerializedName("group_type_allowed")
    public final List<Integer> allowedGroupTypes = CollectionsKt__CollectionsKt.arrayListOf(-1, 0, 1, 3, 4, 7, 8, 9, 10, 11, 12, 14, 15, 16, 17, 20, 21);

    @SerializedName("max_group_member_count")
    public final int maxCount = 20;

    @SerializedName("min_group_member_count")
    public final int minCount = 3;

    public final List<Integer> getAllowedGroupTypes() {
        return this.allowedGroupTypes;
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    public final int getMinCount() {
        return this.minCount;
    }
}
