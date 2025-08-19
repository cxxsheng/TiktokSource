package com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components;

import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes7.dex */
public final class CoverComponentParams extends BaseComponentParams {

    @SerializedName("background")
    public String background;

    @SerializedName("ratio")
    public Float ratio;

    public final String getBackground() {
        return this.background;
    }

    public final Float getRatio() {
        return this.ratio;
    }

    public final void setBackground(String str) {
        this.background = str;
    }

    public final void setRatio(Float f) {
        this.ratio = f;
    }

    public CoverComponentParams(Integer num, Integer num2, List<Integer> list, List<Integer> list2, String str, Float f) {
        super(num, num2, list, list2);
        this.background = str;
        this.ratio = f;
    }
}
