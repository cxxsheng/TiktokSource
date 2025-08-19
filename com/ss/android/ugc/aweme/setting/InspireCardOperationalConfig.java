package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InspireCardOperationalConfig {

    @SerializedName("height_ratio")
    public final int heightRatio;

    @SerializedName("id")
    public final String id;

    @SerializedName("white_category_id_list")
    public final List<Integer> whiteCategoryIdList;

    @SerializedName("width_ratio")
    public final int widthRatio;

    private Object[] getObjects() {
        return new Object[]{this.id, this.whiteCategoryIdList, Integer.valueOf(this.widthRatio), Integer.valueOf(this.heightRatio)};
    }

    public final InspireCardOperationalConfig copy(String id, List<Integer> whiteCategoryIdList, int i, int i2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(whiteCategoryIdList, "whiteCategoryIdList");
        return new InspireCardOperationalConfig(id, whiteCategoryIdList, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InspireCardOperationalConfig) {
            return CheckNpe.checkEqual(((InspireCardOperationalConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InspireCardOperationalConfig:%s,%s,%s,%s", getObjects());
    }

    public final int getHeightRatio() {
        return this.heightRatio;
    }

    public final String getId() {
        return this.id;
    }

    public final List<Integer> getWhiteCategoryIdList() {
        return this.whiteCategoryIdList;
    }

    public final int getWidthRatio() {
        return this.widthRatio;
    }

    public InspireCardOperationalConfig() {
        this("125058765", CollectionsKt__CollectionsJVMKt.listOf(43018), 9, 16);
    }

    public InspireCardOperationalConfig(String id, List<Integer> whiteCategoryIdList, int i, int i2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(whiteCategoryIdList, "whiteCategoryIdList");
        this.id = id;
        this.whiteCategoryIdList = whiteCategoryIdList;
        this.widthRatio = i;
        this.heightRatio = i2;
    }
}
