package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RecFoodsDetailGroup implements Serializable {

    @SerializedName("rec_food_icon")
    public UrlModel recFoodIcon;

    @SerializedName("rec_food_list_data")
    public String recFoodListData;

    @SerializedName("rec_foods")
    public final List<RecFood> recFoods;

    public final RecFoodsDetailGroup copy(List<RecFood> list, String str, UrlModel urlModel) {
        return new RecFoodsDetailGroup(list, str, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecFoodsDetailGroup)) {
            return false;
        }
        RecFoodsDetailGroup recFoodsDetailGroup = (RecFoodsDetailGroup) obj;
        return Intrinsics.areEqual(this.recFoods, recFoodsDetailGroup.recFoods) && Intrinsics.areEqual(this.recFoodListData, recFoodsDetailGroup.recFoodListData) && Intrinsics.areEqual(this.recFoodIcon, recFoodsDetailGroup.recFoodIcon);
    }

    public int hashCode() {
        List<RecFood> list = this.recFoods;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.recFoodListData;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel = this.recFoodIcon;
        return iHashCode2 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecFoodsDetailGroup(recFoods=");
        sb.append(this.recFoods);
        sb.append(", recFoodListData=");
        sb.append(this.recFoodListData);
        sb.append(", recFoodIcon=");
        sb.append(this.recFoodIcon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getRecFoodIcon() {
        return this.recFoodIcon;
    }

    public final String getRecFoodListData() {
        return this.recFoodListData;
    }

    public final List<RecFood> getRecFoods() {
        return this.recFoods;
    }

    public RecFoodsDetailGroup() {
        this(null, null, null);
    }

    public final void setRecFoodIcon(UrlModel urlModel) {
        this.recFoodIcon = urlModel;
    }

    public final void setRecFoodListData(String str) {
        this.recFoodListData = str;
    }

    public RecFoodsDetailGroup(List<RecFood> list, String str, UrlModel urlModel) {
        this.recFoods = list;
        this.recFoodListData = str;
        this.recFoodIcon = urlModel;
    }
}
