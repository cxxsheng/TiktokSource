package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.specact.f2.KproActivityResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ActivitySettingCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public KproActivityResponse activitySetting;

    private Object[] getObjects() {
        return new Object[]{this.activitySetting};
    }

    public final ActivitySettingCombineModel copy(KproActivityResponse activitySetting) {
        Intrinsics.checkNotNullParameter(activitySetting, "activitySetting");
        return new ActivitySettingCombineModel(activitySetting);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActivitySettingCombineModel) {
            return CheckNpe.checkEqual(((ActivitySettingCombineModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ActivitySettingCombineModel:%s", getObjects());
    }

    public final KproActivityResponse getActivitySetting() {
        return this.activitySetting;
    }

    public final void setActivitySetting(KproActivityResponse kproActivityResponse) {
        Intrinsics.checkNotNullParameter(kproActivityResponse, "<set-?>");
        this.activitySetting = kproActivityResponse;
    }

    public ActivitySettingCombineModel(KproActivityResponse activitySetting) {
        Intrinsics.checkNotNullParameter(activitySetting, "activitySetting");
        this.activitySetting = activitySetting;
    }
}
