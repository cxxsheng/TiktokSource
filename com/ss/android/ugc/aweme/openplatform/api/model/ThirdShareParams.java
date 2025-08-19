package com.ss.android.ugc.aweme.openplatform.api.model;

import X.C544940LIr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ThirdShareParams implements Serializable {
    public static final C544940LIr Companion = new C544940LIr();

    @SerializedName("app_name")
    public String appName;

    @SerializedName("client_key")
    public String clientKey;

    @SerializedName("extra_msg")
    public String extraMsg;

    @SerializedName("im_select_number")
    public int imSelectNumber;

    @SerializedName("invite_app_id")
    public Integer inviteAppId;

    @SerializedName("link_id")
    public String linkId;

    @SerializedName(Constants.PACKAGE_NAME)
    public String packageName;

    @SerializedName("sdk_launch_time")
    public Long sdkLaunchTime;

    @SerializedName("sdk_version")
    public String sdkVersion;

    @SerializedName("share_launch_time")
    public Long shareLaunchTime;

    @SerializedName("share_type")
    public int shareType;

    @SerializedName("cold_start")
    public String coldStart = "0";

    @SerializedName("app_icon")
    public String appIcon = "";

    public final String getAppIcon() {
        return this.appIcon;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getClientKey() {
        return this.clientKey;
    }

    public final String getColdStart() {
        return this.coldStart;
    }

    public final String getExtraMsg() {
        return this.extraMsg;
    }

    public final int getImSelectNumber() {
        return this.imSelectNumber;
    }

    public final Integer getInviteAppId() {
        return this.inviteAppId;
    }

    public final String getLinkId() {
        return this.linkId;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Long getSdkLaunchTime() {
        return this.sdkLaunchTime;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final Long getShareLaunchTime() {
        return this.shareLaunchTime;
    }

    public final int getShareType() {
        return this.shareType;
    }

    public final void reset() {
        this.shareType = 0;
        this.appName = null;
        this.packageName = null;
        this.clientKey = null;
        this.linkId = null;
        this.inviteAppId = null;
    }

    public final String toJsonString() {
        try {
            String json = GsonUtil.toJson(this);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.api.mo.thi7", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public final void setAppIcon(String str) {
        this.appIcon = str;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setClientKey(String str) {
        this.clientKey = str;
    }

    public final void setColdStart(String str) {
        this.coldStart = str;
    }

    public final void setExtraMsg(String str) {
        this.extraMsg = str;
    }

    public final void setImSelectNumber(int i) {
        this.imSelectNumber = i;
    }

    public final void setInviteAppId(Integer num) {
        this.inviteAppId = num;
    }

    public final void setLinkId(String str) {
        this.linkId = str;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setSdkLaunchTime(Long l) {
        this.sdkLaunchTime = l;
    }

    public final void setSdkVersion(String str) {
        this.sdkVersion = str;
    }

    public final void setShareLaunchTime(Long l) {
        this.shareLaunchTime = l;
    }

    public final void setShareType(int i) {
        this.shareType = i;
    }
}
