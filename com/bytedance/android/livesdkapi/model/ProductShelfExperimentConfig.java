package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes25.dex */
public final class ProductShelfExperimentConfig {

    @SerializedName("product_img_show")
    public final boolean LIZ;

    @SerializedName("product_title_show")
    public final boolean LIZIZ;

    @SerializedName("product_list_show")
    public final boolean LIZJ;

    @SerializedName("product_course_num_show")
    public final boolean LIZLLL;

    @SerializedName("product_giveaway_show")
    public final boolean LJ;

    @SerializedName("product_validity_show")
    public final boolean LJFF;

    @SerializedName("product_price_show")
    public final boolean LJI;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProductShelfExperimentConfig) {
            return CheckNpe.checkEqual(((ProductShelfExperimentConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProductShelfExperimentConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean getProductCourseNumShow() {
        return this.LIZLLL;
    }

    public final boolean getProductGiveawayShow() {
        return this.LJ;
    }

    public final boolean getProductImgShow() {
        return this.LIZ;
    }

    public final boolean getProductListShow() {
        return this.LIZJ;
    }

    public final boolean getProductPriceShow() {
        return this.LJI;
    }

    public final boolean getProductTitleShow() {
        return this.LIZIZ;
    }

    public final boolean getProductValidityShow() {
        return this.LJFF;
    }

    public ProductShelfExperimentConfig() {
        this(false, false, false, false, false, false, false);
    }

    public ProductShelfExperimentConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
    }
}
