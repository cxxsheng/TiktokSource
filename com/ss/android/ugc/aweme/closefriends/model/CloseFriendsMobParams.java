package com.ss.android.ugc.aweme.closefriends.model;

import java.io.Serializable;

/* loaded from: classes24.dex */
public final class CloseFriendsMobParams implements Serializable {
    public String enterFrom;
    public String enterMethod;
    public String homepageOwnerId;
    public String insertAwemeId;
    public boolean isFromMomentTab;
    public boolean needInsertAweme;
    public String previousPage;
    public boolean updateNotice;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getHomepageOwnerId() {
        return this.homepageOwnerId;
    }

    public final String getInsertAwemeId() {
        return this.insertAwemeId;
    }

    public final boolean getNeedInsertAweme() {
        return this.needInsertAweme;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final boolean getUpdateNotice() {
        return this.updateNotice;
    }

    public final boolean isFromMomentTab() {
        return this.isFromMomentTab;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setFromMomentTab(boolean z) {
        this.isFromMomentTab = z;
    }

    public final void setHomepageOwnerId(String str) {
        this.homepageOwnerId = str;
    }

    public final void setInsertAwemeId(String str) {
        this.insertAwemeId = str;
    }

    public final void setNeedInsertAweme(boolean z) {
        this.needInsertAweme = z;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setUpdateNotice(boolean z) {
        this.updateNotice = z;
    }
}
