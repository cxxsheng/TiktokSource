package com.ss.android.ugc.aweme.commerce.sdk.feed.productcard.model;

import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class AnchorPromotionPackResponse extends CommerceBaseResponse {

    @SerializedName("promotions")
    public final Map<String, List<Promotion>> a;
}
