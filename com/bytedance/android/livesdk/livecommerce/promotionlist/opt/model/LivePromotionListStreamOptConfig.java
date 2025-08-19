package com.bytedance.android.livesdk.livecommerce.promotionlist.opt.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class LivePromotionListStreamOptConfig implements Serializable {

    @SerializedName("enable_category_message_opt")
    public final int enableCategoryMsgOpt;

    @SerializedName("enable_list_refresh_message_opt")
    public final int enableListRefreshMsgOpt;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.enableCategoryMsgOpt), Integer.valueOf(this.enableListRefreshMsgOpt)};
    }

    public final LivePromotionListStreamOptConfig copy(int i, int i2) {
        return new LivePromotionListStreamOptConfig(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LivePromotionListStreamOptConfig) {
            return CheckNpe.checkEqual(((LivePromotionListStreamOptConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LivePromotionListStreamOptConfig:%s,%s", LIZ());
    }

    public final int getEnableCategoryMsgOpt() {
        return this.enableCategoryMsgOpt;
    }

    public final int getEnableListRefreshMsgOpt() {
        return this.enableListRefreshMsgOpt;
    }

    public LivePromotionListStreamOptConfig() {
        this(0, 0);
    }

    public LivePromotionListStreamOptConfig(int i, int i2) {
        this.enableCategoryMsgOpt = i;
        this.enableListRefreshMsgOpt = i2;
    }
}
