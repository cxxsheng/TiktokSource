package com.ss.android.ugc.aweme.following.ui;

import X.C1321460kNp;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class FollowingFollowerPageParam implements Serializable {
    public String fansCountStr;
    public boolean isMine;
    public String mSecUid;
    public PageType pageType;
    public boolean showNewFansPagePage;
    public String uid;

    public enum PageType implements Serializable {
        following,
        follower
    }

    public String getFansCountStr() {
        return this.fansCountStr;
    }

    public PageType getPageType() {
        return this.pageType;
    }

    public String getSecUid() {
        return this.mSecUid;
    }

    public boolean getShowNewFansPagePage() {
        return this.showNewFansPagePage;
    }

    public String getUid() {
        return this.uid;
    }

    public User getUser() {
        return C1321460kNp.LIZLLL;
    }

    public boolean isMine() {
        return this.isMine;
    }

    public void setFansCountStr(String str) {
        this.fansCountStr = str;
    }

    public void setMine(boolean z) {
        this.isMine = z;
    }

    public void setPageType(PageType pageType) {
        this.pageType = pageType;
    }

    public void setSecUid(String str) {
        this.mSecUid = str;
    }

    public void setShowNewFansPagePage(boolean z) {
        this.showNewFansPagePage = z;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public FollowingFollowerPageParam(String str, boolean z, PageType pageType, boolean z2, String str2) {
        this.uid = str;
        this.isMine = z;
        this.pageType = pageType;
        this.showNewFansPagePage = z2;
        this.fansCountStr = str2;
    }
}
