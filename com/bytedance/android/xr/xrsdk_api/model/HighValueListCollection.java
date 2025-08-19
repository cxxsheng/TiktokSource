package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class HighValueListCollection {

    @SerializedName("is_effect_default")
    public int isEffectDefault;

    @SerializedName("items")
    public List<HighValueItem> items;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.isEffectDefault), this.items};
    }

    public final HighValueListCollection copy(int i, List<HighValueItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new HighValueListCollection(i, items);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HighValueListCollection) {
            return CheckNpe.checkEqual(((HighValueListCollection) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HighValueListCollection:%s,%s", getObjects());
    }

    public final List<HighValueItem> getItems() {
        return this.items;
    }

    public final int isEffectDefault() {
        return this.isEffectDefault;
    }

    public final boolean isAutoEffect() {
        if (this.isEffectDefault == 1) {
            return true;
        }
        return false;
    }

    public HighValueListCollection() {
        this(0, CollectionsKt__CollectionsKt.emptyList());
    }

    public final void setEffectDefault(int i) {
        this.isEffectDefault = i;
    }

    public final void setItems(List<HighValueItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public HighValueListCollection(int i, List<HighValueItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.isEffectDefault = i;
        this.items = items;
    }
}
