package com.ss.android.ecom.pigeon.user.repo;

import X.C2384571IGe;
import java.io.Serializable;
import java.util.List;
import kotlin.Deprecated;

/* loaded from: classes49.dex */
public final class UserEnterChatResp implements Serializable {
    public static final C2384571IGe Companion = new C2384571IGe();
    public Integer announcementType;
    public String btmCDId;
    public String buttonText;
    public Boolean clear = Boolean.FALSE;
    public String content;
    public Integer pushRefreshTime;
    public Integer refreshTime;
    public String rightIcon;
    public String tipIcon;
    public String tipText;
    public String type;
    public String url;
    public List<Object> urlList;
    public String viewTrackInfo;

    @Deprecated(message = "已过时，以后使用 url ")
    public static /* synthetic */ void getUrlList$annotations() {
    }

    public final Integer getAnnouncementType() {
        return this.announcementType;
    }

    public final String getBtmCDId() {
        return this.btmCDId;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final Boolean getClear() {
        return this.clear;
    }

    public final String getContent() {
        return this.content;
    }

    public final Integer getPushRefreshTime() {
        return this.pushRefreshTime;
    }

    public final Integer getRefreshTime() {
        return this.refreshTime;
    }

    public final String getRightIcon() {
        return this.rightIcon;
    }

    public final String getTipIcon() {
        return this.tipIcon;
    }

    public final String getTipText() {
        return this.tipText;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final List<Object> getUrlList() {
        return this.urlList;
    }

    public final String getViewTrackInfo() {
        return this.viewTrackInfo;
    }

    public final void setAnnouncementType(Integer num) {
        this.announcementType = num;
    }

    public final void setBtmCDId(String str) {
        this.btmCDId = str;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setClear(Boolean bool) {
        this.clear = bool;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setPushRefreshTime(Integer num) {
        this.pushRefreshTime = num;
    }

    public final void setRefreshTime(Integer num) {
        this.refreshTime = num;
    }

    public final void setRightIcon(String str) {
        this.rightIcon = str;
    }

    public final void setTipIcon(String str) {
        this.tipIcon = str;
    }

    public final void setTipText(String str) {
        this.tipText = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setUrlList(List<Object> list) {
        this.urlList = list;
    }

    public final void setViewTrackInfo(String str) {
        this.viewTrackInfo = str;
    }
}
