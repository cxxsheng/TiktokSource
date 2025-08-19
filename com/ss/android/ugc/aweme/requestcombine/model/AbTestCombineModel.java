package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AbTestCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public JsonElement abTestResponse;

    private Object[] getObjects() {
        return new Object[]{this.abTestResponse};
    }

    public final AbTestCombineModel copy(JsonElement abTestResponse) {
        Intrinsics.checkNotNullParameter(abTestResponse, "abTestResponse");
        return new AbTestCombineModel(abTestResponse);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AbTestCombineModel) {
            return CheckNpe.checkEqual(((AbTestCombineModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AbTestCombineModel:%s", getObjects());
    }

    public final JsonElement getAbTestResponse() {
        return this.abTestResponse;
    }

    public final void setAbTestResponse(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<set-?>");
        this.abTestResponse = jsonElement;
    }

    public AbTestCombineModel(JsonElement abTestResponse) {
        Intrinsics.checkNotNullParameter(abTestResponse, "abTestResponse");
        this.abTestResponse = abTestResponse;
    }
}
