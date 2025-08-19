package com.ss.android.ugc.aweme.recuser.service.downgrade;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RecUserDowngradeSettingsModel {

    @SerializedName("is_downgrade_all")
    public final boolean isDowngradeAll;

    @SerializedName("recommend_types")
    public final List<Integer> recommendTypes;

    private Object[] getObjects() {
        return new Object[]{this.recommendTypes, Boolean.valueOf(this.isDowngradeAll)};
    }

    public final RecUserDowngradeSettingsModel copy(List<Integer> recommendTypes, boolean z) {
        Intrinsics.checkNotNullParameter(recommendTypes, "recommendTypes");
        return new RecUserDowngradeSettingsModel(recommendTypes, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecUserDowngradeSettingsModel) {
            return CheckNpe.checkEqual(((RecUserDowngradeSettingsModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RecUserDowngradeSettingsModel:%s,%s", getObjects());
    }

    public final List<Integer> getRecommendTypes() {
        return this.recommendTypes;
    }

    public final boolean isDowngradeAll() {
        return this.isDowngradeAll;
    }

    public RecUserDowngradeSettingsModel() {
        this(CollectionsKt__CollectionsKt.emptyList(), false);
    }

    public RecUserDowngradeSettingsModel(List<Integer> recommendTypes, boolean z) {
        Intrinsics.checkNotNullParameter(recommendTypes, "recommendTypes");
        this.recommendTypes = recommendTypes;
        this.isDowngradeAll = z;
    }
}
