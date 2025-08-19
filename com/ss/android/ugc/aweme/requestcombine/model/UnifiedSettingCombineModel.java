package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class UnifiedSettingCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public JsonElement setting;

    private Object[] getObjects() {
        return new Object[]{this.setting};
    }

    public final UnifiedSettingCombineModel copy(JsonElement setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        return new UnifiedSettingCombineModel(setting);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UnifiedSettingCombineModel) {
            return CheckNpe.checkEqual(((UnifiedSettingCombineModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UnifiedSettingCombineModel:%s", getObjects());
    }

    public final JsonElement getSetting() {
        return this.setting;
    }

    public final void setSetting(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<set-?>");
        this.setting = jsonElement;
    }

    public UnifiedSettingCombineModel(JsonElement setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        this.setting = setting;
    }
}
