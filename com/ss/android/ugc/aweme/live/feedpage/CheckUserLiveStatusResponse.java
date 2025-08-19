package com.ss.android.ugc.aweme.live.feedpage;

import X.C778190UXu;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes13.dex */
public final class CheckUserLiveStatusResponse extends BaseResponse {

    @SerializedName("data")
    public final List<C778190UXu> a = CollectionsKt__CollectionsKt.emptyList();

    public final List<C778190UXu> getData() {
        return this.a;
    }
}
