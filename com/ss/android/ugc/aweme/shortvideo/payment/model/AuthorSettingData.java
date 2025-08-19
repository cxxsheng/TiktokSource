package com.ss.android.ugc.aweme.shortvideo.payment.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AuthorSettingData {

    @SerializedName("paid_video_config")
    public PaidVideoConfigSetting paidVideoConfig;

    private Object[] getObjects() {
        return new Object[]{this.paidVideoConfig};
    }

    public final AuthorSettingData copy(PaidVideoConfigSetting paidVideoConfig) {
        Intrinsics.checkNotNullParameter(paidVideoConfig, "paidVideoConfig");
        return new AuthorSettingData(paidVideoConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AuthorSettingData) {
            return CheckNpe.checkEqual(((AuthorSettingData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AuthorSettingData:%s", getObjects());
    }

    public final PaidVideoConfigSetting getPaidVideoConfig() {
        return this.paidVideoConfig;
    }

    public final void setPaidVideoConfig(PaidVideoConfigSetting paidVideoConfigSetting) {
        Intrinsics.checkNotNullParameter(paidVideoConfigSetting, "<set-?>");
        this.paidVideoConfig = paidVideoConfigSetting;
    }

    public AuthorSettingData(PaidVideoConfigSetting paidVideoConfig) {
        Intrinsics.checkNotNullParameter(paidVideoConfig, "paidVideoConfig");
        this.paidVideoConfig = paidVideoConfig;
    }
}
