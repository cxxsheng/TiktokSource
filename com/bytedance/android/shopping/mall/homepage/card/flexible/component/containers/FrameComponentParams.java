package com.bytedance.android.shopping.mall.homepage.card.flexible.component.containers;

import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes7.dex */
public final class FrameComponentParams extends BaseComponentParams {

    @SerializedName("background")
    public final String background;

    @SerializedName("corner_radius")
    public final Integer cornerRadius;

    public final String getBackground() {
        return this.background;
    }

    public final Integer getCornerRadius() {
        return this.cornerRadius;
    }

    public FrameComponentParams(Integer num, Integer num2, List<Integer> list, List<Integer> list2, Integer num3, String str) {
        super(num, num2, list, list2);
        this.cornerRadius = num3;
        this.background = str;
    }
}
