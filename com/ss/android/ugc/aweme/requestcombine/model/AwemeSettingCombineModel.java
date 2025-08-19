package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AwemeSettingCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public JsonElement awemeSetting;

    private Object[] getObjects() {
        return new Object[]{this.awemeSetting};
    }

    public final AwemeSettingCombineModel copy(JsonElement awemeSetting) {
        Intrinsics.checkNotNullParameter(awemeSetting, "awemeSetting");
        return new AwemeSettingCombineModel(awemeSetting);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AwemeSettingCombineModel) {
            return CheckNpe.checkEqual(((AwemeSettingCombineModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AwemeSettingCombineModel:%s", getObjects());
    }

    public final JsonElement getAwemeSetting() {
        return this.awemeSetting;
    }

    public final void setAwemeSetting(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<set-?>");
        this.awemeSetting = jsonElement;
    }

    public AwemeSettingCombineModel(JsonElement awemeSetting) {
        Intrinsics.checkNotNullParameter(awemeSetting, "awemeSetting");
        this.awemeSetting = awemeSetting;
    }
}
