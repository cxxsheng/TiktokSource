package com.bytedance.android.livesdk.livecommerce.network.response;

import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECPromotionSingleEntry implements Serializable {

    @SerializedName("element_block")
    public final ECCustomizedElement elementBlock;

    @SerializedName("single_entry_type")
    public final int singleEntryType;

    public final ECCustomizedElement getElementBlock() {
        return this.elementBlock;
    }

    public final int getSingleEntryType() {
        return this.singleEntryType;
    }
}
