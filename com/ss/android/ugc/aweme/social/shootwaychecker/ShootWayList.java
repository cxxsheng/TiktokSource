package com.ss.android.ugc.aweme.social.shootwaychecker;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes17.dex */
public final class ShootWayList extends BaseShootWayResponse {

    @SerializedName("data")
    public List<String> data = CollectionsKt__CollectionsKt.emptyList();

    public final List<String> getData() {
        return this.data;
    }

    public final void setData(List<String> list) {
        this.data = list;
    }
}
