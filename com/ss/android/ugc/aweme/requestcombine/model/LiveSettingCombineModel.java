package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.live.settings.LiveSDKSettingResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LiveSettingCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public LiveSDKSettingResponse liveSetting;

    private Object[] getObjects() {
        return new Object[]{this.liveSetting};
    }

    public final LiveSettingCombineModel copy(LiveSDKSettingResponse liveSetting) {
        Intrinsics.checkNotNullParameter(liveSetting, "liveSetting");
        return new LiveSettingCombineModel(liveSetting);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveSettingCombineModel) {
            return CheckNpe.checkEqual(((LiveSettingCombineModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveSettingCombineModel:%s", getObjects());
    }

    public final LiveSDKSettingResponse getLiveSetting() {
        return this.liveSetting;
    }

    public final void setLiveSetting(LiveSDKSettingResponse liveSDKSettingResponse) {
        Intrinsics.checkNotNullParameter(liveSDKSettingResponse, "<set-?>");
        this.liveSetting = liveSDKSettingResponse;
    }

    public LiveSettingCombineModel(LiveSDKSettingResponse liveSetting) {
        Intrinsics.checkNotNullParameter(liveSetting, "liveSetting");
        this.liveSetting = liveSetting;
    }
}
