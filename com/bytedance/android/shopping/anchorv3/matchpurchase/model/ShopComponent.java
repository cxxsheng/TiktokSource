package com.bytedance.android.shopping.anchorv3.matchpurchase.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.AllCombinationStruct;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ShopComponent implements Serializable {

    @SerializedName("all_combination_struct")
    public final AllCombinationStruct allCombinationStruct;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("title_icon")
    public final ECUrlModel titleIcon;

    public final AllCombinationStruct getAllCombinationStruct() {
        return this.allCombinationStruct;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ECUrlModel getTitleIcon() {
        return this.titleIcon;
    }
}
