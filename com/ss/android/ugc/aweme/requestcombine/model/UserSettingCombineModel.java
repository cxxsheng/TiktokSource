package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class UserSettingCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public PushSettings userSetting;

    private Object[] getObjects() {
        return new Object[]{this.userSetting};
    }

    public final UserSettingCombineModel copy(PushSettings userSetting) {
        Intrinsics.checkNotNullParameter(userSetting, "userSetting");
        return new UserSettingCombineModel(userSetting);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserSettingCombineModel) {
            return CheckNpe.checkEqual(((UserSettingCombineModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UserSettingCombineModel:%s", getObjects());
    }

    public final PushSettings getUserSetting() {
        return this.userSetting;
    }

    public final void setUserSetting(PushSettings pushSettings) {
        Intrinsics.checkNotNullParameter(pushSettings, "<set-?>");
        this.userSetting = pushSettings;
    }

    public UserSettingCombineModel(PushSettings userSetting) {
        Intrinsics.checkNotNullParameter(userSetting, "userSetting");
        this.userSetting = userSetting;
    }
}
