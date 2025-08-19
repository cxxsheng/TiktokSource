package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.simkit.model.bitrateselect.RateSettingsResponse;
import com.ss.android.ugc.aweme.video.simkit.PlayerTypeAbConfigV2Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RateSettingCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public RateSettingsResponse<PlayerTypeAbConfigV2Aweme> rateSetting;

    private Object[] getObjects() {
        return new Object[]{this.rateSetting};
    }

    public final RateSettingCombineModel copy(RateSettingsResponse<PlayerTypeAbConfigV2Aweme> rateSetting) {
        Intrinsics.checkNotNullParameter(rateSetting, "rateSetting");
        return new RateSettingCombineModel(rateSetting);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RateSettingCombineModel) {
            return CheckNpe.checkEqual(((RateSettingCombineModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RateSettingCombineModel:%s", getObjects());
    }

    public final RateSettingsResponse<PlayerTypeAbConfigV2Aweme> getRateSetting() {
        return this.rateSetting;
    }

    public final void setRateSetting(RateSettingsResponse<PlayerTypeAbConfigV2Aweme> rateSettingsResponse) {
        Intrinsics.checkNotNullParameter(rateSettingsResponse, "<set-?>");
        this.rateSetting = rateSettingsResponse;
    }

    public RateSettingCombineModel(RateSettingsResponse<PlayerTypeAbConfigV2Aweme> rateSetting) {
        Intrinsics.checkNotNullParameter(rateSetting, "rateSetting");
        this.rateSetting = rateSetting;
    }
}
