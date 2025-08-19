package com.bytedance.android.shopping.sku.common.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SpecItem implements Serializable {

    @SerializedName("big_pic")
    public final String bigPic;

    @SerializedName("name")
    public final String name;

    @SerializedName("small_pic")
    public final String smallPic;

    @SerializedName("spec_item_id")
    public final String specItemId;

    public final String getBigPic() {
        return this.bigPic;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSmallPic() {
        return this.smallPic;
    }

    public final String getSpecItemId() {
        return this.specItemId;
    }

    public SpecItem() {
        this("", "", "", "");
    }

    public SpecItem(String name, String specItemId, String bigPic, String smallPic) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(specItemId, "specItemId");
        Intrinsics.checkNotNullParameter(bigPic, "bigPic");
        Intrinsics.checkNotNullParameter(smallPic, "smallPic");
        this.name = name;
        this.specItemId = specItemId;
        this.bigPic = bigPic;
        this.smallPic = smallPic;
    }
}
