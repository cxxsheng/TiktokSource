package com.ss.android.ugc.aweme.setting.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class PushSettingFriendOnlinePushConfig {

    @SerializedName("aweme_enable")
    public final boolean awemeEnable;

    @SerializedName("aweme_lite_enable")
    public final boolean awemeLiteEnable;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.awemeEnable), Boolean.valueOf(this.awemeLiteEnable)};
    }

    public final PushSettingFriendOnlinePushConfig copy(boolean z, boolean z2) {
        return new PushSettingFriendOnlinePushConfig(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PushSettingFriendOnlinePushConfig) {
            return CheckNpe.checkEqual(((PushSettingFriendOnlinePushConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PushSettingFriendOnlinePushConfig:%s,%s", getObjects());
    }

    public final boolean getAwemeEnable() {
        return this.awemeEnable;
    }

    public final boolean getAwemeLiteEnable() {
        return this.awemeLiteEnable;
    }

    public PushSettingFriendOnlinePushConfig() {
        this(true, true);
    }

    public PushSettingFriendOnlinePushConfig(boolean z, boolean z2) {
        this.awemeEnable = z;
        this.awemeLiteEnable = z2;
    }
}
