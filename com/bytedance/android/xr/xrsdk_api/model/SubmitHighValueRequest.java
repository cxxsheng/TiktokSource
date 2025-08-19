package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SubmitHighValueRequest {

    @SerializedName("items")
    public final List<HighValueSubmitItem> itemList;

    private final List<HighValueSubmitItem> component1() {
        return this.itemList;
    }

    private Object[] getObjects() {
        return new Object[]{this.itemList};
    }

    public final SubmitHighValueRequest copy(List<HighValueSubmitItem> itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        return new SubmitHighValueRequest(itemList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SubmitHighValueRequest) {
            return CheckNpe.checkEqual(((SubmitHighValueRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SubmitHighValueRequest:%s", getObjects());
    }

    public SubmitHighValueRequest(List<HighValueSubmitItem> itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.itemList = itemList;
    }
}
