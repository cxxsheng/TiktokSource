package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.model.ShareSettings;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ShareSettingCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public ShareSettings shareSetting;

    private Object[] getObjects() {
        return new Object[]{this.shareSetting};
    }

    public final ShareSettingCombineModel copy(ShareSettings shareSetting) {
        Intrinsics.checkNotNullParameter(shareSetting, "shareSetting");
        return new ShareSettingCombineModel(shareSetting);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShareSettingCombineModel) {
            return CheckNpe.checkEqual(((ShareSettingCombineModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShareSettingCombineModel:%s", getObjects());
    }

    public final ShareSettings getShareSetting() {
        return this.shareSetting;
    }

    public final void setShareSetting(ShareSettings shareSettings) {
        Intrinsics.checkNotNullParameter(shareSettings, "<set-?>");
        this.shareSetting = shareSettings;
    }

    public ShareSettingCombineModel(ShareSettings shareSetting) {
        Intrinsics.checkNotNullParameter(shareSetting, "shareSetting");
        this.shareSetting = shareSetting;
    }
}
