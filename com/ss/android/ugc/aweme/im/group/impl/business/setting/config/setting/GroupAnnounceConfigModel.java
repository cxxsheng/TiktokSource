package com.ss.android.ugc.aweme.im.group.impl.business.setting.config.setting;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class GroupAnnounceConfigModel implements Serializable {

    @SerializedName("public_group_empty_notice_tip")
    public String publicGroupEmptyNoticeTip;

    @SerializedName("public_group_permission_tip")
    public String publicGroupPermissionTip;

    @SerializedName("social_group_empty_notice_tip")
    public String socialGroupEmptyNoticeTip;

    @SerializedName("social_group_permission_tip")
    public String socialGroupPermissionTip;

    public final String getPublicGroupEmptyNoticeTip() {
        return this.publicGroupEmptyNoticeTip;
    }

    public final String getPublicGroupPermissionTip() {
        return this.publicGroupPermissionTip;
    }

    public final String getSocialGroupEmptyNoticeTip() {
        return this.socialGroupEmptyNoticeTip;
    }

    public final String getSocialGroupPermissionTip() {
        return this.socialGroupPermissionTip;
    }

    public final void setPublicGroupEmptyNoticeTip(String str) {
        this.publicGroupEmptyNoticeTip = str;
    }

    public final void setPublicGroupPermissionTip(String str) {
        this.publicGroupPermissionTip = str;
    }

    public final void setSocialGroupEmptyNoticeTip(String str) {
        this.socialGroupEmptyNoticeTip = str;
    }

    public final void setSocialGroupPermissionTip(String str) {
        this.socialGroupPermissionTip = str;
    }
}
