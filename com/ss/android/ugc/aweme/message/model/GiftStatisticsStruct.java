package com.ss.android.ugc.aweme.message.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes22.dex */
public final class GiftStatisticsStruct {

    @SerializedName("total_diamond_count")
    public int totalDiamondCount;

    @SerializedName("total_gift_list")
    public List<Gift> totalGiftList;

    public final int LIZ() {
        return this.totalDiamondCount;
    }

    public final List<Gift> LIZIZ() {
        return this.totalGiftList;
    }
}
