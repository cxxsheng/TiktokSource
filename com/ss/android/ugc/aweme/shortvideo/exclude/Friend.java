package com.ss.android.ugc.aweme.shortvideo.exclude;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;

/* loaded from: classes33.dex */
public final class Friend extends User implements Comparable<Friend> {
    public String finalName;
    public String finalNamePinyin;
    public String sortLetters;

    public final String getFinalName() {
        return this.finalName;
    }

    public final String getFinalNamePinyin() {
        return this.finalNamePinyin;
    }

    public final String getSortLetters() {
        return this.sortLetters;
    }

    public final void setFinalName(String str) {
        this.finalName = str;
    }

    public final void setFinalNamePinyin(String str) {
        this.finalNamePinyin = str;
    }

    public final void setSortLetters(String str) {
        this.sortLetters = str;
    }

    @Override // java.lang.Comparable
    public int compareTo(Friend friend) {
        String str;
        if (this.finalName != null) {
            if (friend == null || friend.finalName == null || (str = this.sortLetters) == null) {
                return -1;
            }
            String str2 = friend.sortLetters;
            if (str2 == null) {
                str2 = "";
            }
            return str.compareTo(str2);
        }
        return 1;
    }

    public Friend(User user) {
        UrlModel avatarThumb;
        String uid;
        String secUid;
        String strLIZLLL;
        String nickname;
        int followStatus;
        if (user != null) {
            avatarThumb = user.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        setAvatarThumb(avatarThumb);
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        setUid(uid);
        if (user != null) {
            secUid = user.getSecUid();
        } else {
            secUid = null;
        }
        setSecUid(secUid);
        if (user == null) {
            strLIZLLL = "";
        } else {
            strLIZLLL = UserNameUtils.LIZLLL(user);
        }
        setRemarkName(strLIZLLL);
        if (user != null) {
            nickname = user.getNickname();
        } else {
            nickname = null;
        }
        setNickname(nickname);
        if (user != null) {
            followStatus = user.getFollowStatus();
        } else {
            followStatus = 0;
        }
        setFollowStatus(followStatus);
        setFollowerStatus(user != null ? user.getFollowerStatus() : 0);
        setUniqueId(user != null ? user.getUniqueId() : null);
    }
}
