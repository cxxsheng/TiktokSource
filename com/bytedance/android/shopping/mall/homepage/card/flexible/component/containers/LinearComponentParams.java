package com.bytedance.android.shopping.mall.homepage.card.flexible.component.containers;

import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes7.dex */
public final class LinearComponentParams extends BaseComponentParams {

    @SerializedName("background")
    public final String background;

    @SerializedName("corner_radius")
    public final Integer cornerRadius;

    @SerializedName("gravity")
    public final String gravity;

    @SerializedName("orientation")
    public final String orientation;

    public final String getBackground() {
        return this.background;
    }

    public final Integer getCornerRadius() {
        return this.cornerRadius;
    }

    public final String getGravity() {
        return this.gravity;
    }

    public final String getOrientation() {
        return this.orientation;
    }

    public LinearComponentParams(Integer num, Integer num2, List<Integer> list, List<Integer> list2, String str, String str2, Integer num3, String str3) {
        super(num, num2, list, list2);
        this.gravity = str;
        this.orientation = str2;
        this.cornerRadius = num3;
        this.background = str3;
    }
}
