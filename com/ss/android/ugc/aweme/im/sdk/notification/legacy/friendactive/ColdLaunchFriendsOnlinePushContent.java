package com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive;

import X.C2245601Co7;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import java.util.List;

/* loaded from: classes44.dex */
public final class ColdLaunchFriendsOnlinePushContent extends BannerInfo {
    public static final C2245601Co7 Companion = new C2245601Co7();
    public List<String> avatarUrlList;

    @SerializedName("avatar_url_list")
    public String avatarUrlListStr;
    public InnerPushMessage innerPushMessage;
    public List<String> secUidList;

    @SerializedName("sec_uid_list")
    public String secUidListStr;
    public List<IMUser> userList;
    public String title = "";
    public String text = "";

    public final List<String> getAvatarUrlList() {
        return this.avatarUrlList;
    }

    public final String getAvatarUrlListStr() {
        return this.avatarUrlListStr;
    }

    public final InnerPushMessage getInnerPushMessage() {
        return this.innerPushMessage;
    }

    public final List<String> getSecUidList() {
        return this.secUidList;
    }

    public final String getSecUidListStr() {
        return this.secUidListStr;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<IMUser> getUserList() {
        return this.userList;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColdLaunchFriendsOnlinePushContent(userList=");
        sb.append(this.userList);
        sb.append(", secUidList=");
        sb.append(this.secUidListStr);
        sb.append(", avatarUrlList=");
        sb.append(this.avatarUrlListStr);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setAvatarUrlList(List<String> list) {
        this.avatarUrlList = list;
    }

    public final void setAvatarUrlListStr(String str) {
        this.avatarUrlListStr = str;
    }

    public final void setInnerPushMessage(InnerPushMessage innerPushMessage) {
        this.innerPushMessage = innerPushMessage;
    }

    public final void setSecUidList(List<String> list) {
        this.secUidList = list;
    }

    public final void setSecUidListStr(String str) {
        this.secUidListStr = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUserList(List<IMUser> list) {
        this.userList = list;
    }
}
