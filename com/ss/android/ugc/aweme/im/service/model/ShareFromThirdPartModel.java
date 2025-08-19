package com.ss.android.ugc.aweme.im.service.model;

import java.io.Serializable;

/* loaded from: classes31.dex */
public final class ShareFromThirdPartModel implements Serializable {
    public String extraMsg;
    public Long sdkLaunchTime;
    public Long shareLaunchTime;
    public String thirdDialogExtra;
    public int thirdInviteAppId;
    public int thirdShareType;
    public String appName = "";
    public String thirdPackage = "";
    public String thirdClientKey = "";
    public String thirdLinkId = "";
    public String appIcon = "";
    public String sdkVersion = "";
    public String coldStart = "0";
    public int imSelectNumber = 1;

    public final String getAppIcon() {
        return this.appIcon;
    }

    public final String getAppName() {
        return this.appName;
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

    public final Long getSdkLaunchTime() {
        return this.sdkLaunchTime;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final Long getShareLaunchTime() {
        return this.shareLaunchTime;
    }

    public final String getThirdClientKey() {
        return this.thirdClientKey;
    }

    public final String getThirdDialogExtra() {
        return this.thirdDialogExtra;
    }

    public final int getThirdInviteAppId() {
        return this.thirdInviteAppId;
    }

    public final String getThirdLinkId() {
        return this.thirdLinkId;
    }

    public final String getThirdPackage() {
        return this.thirdPackage;
    }

    public final int getThirdShareType() {
        return this.thirdShareType;
    }

    public final void setAppIcon(String str) {
        this.appIcon = str;
    }

    public final void setAppName(String str) {
        this.appName = str;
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

    public final void setSdkLaunchTime(Long l) {
        this.sdkLaunchTime = l;
    }

    public final void setSdkVersion(String str) {
        this.sdkVersion = str;
    }

    public final void setShareLaunchTime(Long l) {
        this.shareLaunchTime = l;
    }

    public final void setThirdClientKey(String str) {
        this.thirdClientKey = str;
    }

    public final void setThirdDialogExtra(String str) {
        this.thirdDialogExtra = str;
    }

    public final void setThirdInviteAppId(int i) {
        this.thirdInviteAppId = i;
    }

    public final void setThirdLinkId(String str) {
        this.thirdLinkId = str;
    }

    public final void setThirdPackage(String str) {
        this.thirdPackage = str;
    }

    public final void setThirdShareType(int i) {
        this.thirdShareType = i;
    }
}
