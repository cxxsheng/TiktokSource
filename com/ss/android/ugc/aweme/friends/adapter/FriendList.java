package com.ss.android.ugc.aweme.friends.adapter;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class FriendList extends ModelChecker implements Serializable, Comparable<FriendList> {
    public String finalName;
    public String finalNamePinyin;

    @SerializedName("user_info")
    public User mUser;
    public boolean needRebindData;
    public String sortLetters;
    public boolean usedForRecent;

    public FriendList() {
    }

    public String getFinalName() {
        return this.finalName;
    }

    public String getFinalNamePinyin() {
        return this.finalNamePinyin;
    }

    public String getSortLetters() {
        return this.sortLetters;
    }

    public User getUser() {
        return this.mUser;
    }

    public int hashCode() {
        User user = this.mUser;
        if (user == null) {
            return super.hashCode();
        }
        return user.getUid().hashCode();
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public FriendList m849clone() {
        FriendList friendList;
        User userM949clone;
        try {
            friendList = (FriendList) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ada.fri19", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            friendList = new FriendList();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        User user = this.mUser;
        if (user != null) {
            userM949clone = user.m949clone();
        } else {
            userM949clone = null;
        }
        friendList.mUser = userM949clone;
        friendList.finalName = this.finalName;
        friendList.finalNamePinyin = this.finalNamePinyin;
        friendList.sortLetters = this.sortLetters;
        friendList.usedForRecent = this.usedForRecent;
        friendList.needRebindData = true;
        return friendList;
    }

    public void setFinalName(String str) {
        this.finalName = str;
    }

    public void setFinalNamePinyin(String str) {
        this.finalNamePinyin = str;
    }

    public void setSortLetters(String str) {
        this.sortLetters = str;
    }

    public void setUser(User user) {
        this.mUser = user;
    }

    public FriendList(User user) {
        this.mUser = user;
    }

    @Override // java.lang.Comparable
    public int compareTo(FriendList friendList) {
        if (this.finalName != null) {
            if (friendList.finalName == null) {
                return -1;
            }
            return getSortLetters().compareTo(friendList.getSortLetters());
        }
        return 1;
    }

    public boolean equals(Object obj) {
        User user;
        if (!(obj instanceof FriendList)) {
            return false;
        }
        FriendList friendList = (FriendList) obj;
        if (friendList.getUser() == null || (user = this.mUser) == null || !user.equals(friendList.getUser()) || this.usedForRecent != friendList.usedForRecent || this.needRebindData != friendList.needRebindData) {
            return false;
        }
        return true;
    }
}
