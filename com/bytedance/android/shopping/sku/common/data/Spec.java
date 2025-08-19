package com.bytedance.android.shopping.sku.common.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Spec implements Serializable {

    @SerializedName("can_show_big_pic")
    public final Boolean canShowBigPic;

    @SerializedName("can_show_small_pic")
    public final Boolean canShowSmallPic;

    @SerializedName("name")
    public final String name;

    @SerializedName("spec_index")
    public final String specIndex;

    @SerializedName("spec_item_list")
    public final List<SpecItem> specItemList;

    public final Boolean getCanShowBigPic() {
        return this.canShowBigPic;
    }

    public final Boolean getCanShowSmallPic() {
        return this.canShowSmallPic;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSpecIndex() {
        return this.specIndex;
    }

    public final List<SpecItem> getSpecItemList() {
        return this.specItemList;
    }

    public Spec() {
        this("", "", CollectionsKt__CollectionsKt.emptyList(), null, null);
    }

    public Spec(String specIndex, String name, List<SpecItem> specItemList, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(specIndex, "specIndex");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(specItemList, "specItemList");
        this.specIndex = specIndex;
        this.name = name;
        this.specItemList = specItemList;
        this.canShowBigPic = bool;
        this.canShowSmallPic = bool2;
    }
}
