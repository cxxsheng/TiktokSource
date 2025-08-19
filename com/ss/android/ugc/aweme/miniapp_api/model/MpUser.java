package com.ss.android.ugc.aweme.miniapp_api.model;

import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes36.dex */
public class MpUser {
    public String gender;
    public String nickName;
    public String secUid;
    public String userId;

    public String getGender() {
        return this.gender;
    }

    public String getNickName() {
        return this.nickName;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setGender(String str) {
        this.gender = str;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public MpUser getMpUserFromUser(User user) {
        String nickname;
        String strValueOf;
        String uid;
        String secUid = "";
        if (user == null) {
            nickname = "";
        } else {
            nickname = user.getNickname();
        }
        this.nickName = nickname;
        if (user == null) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(user.getGender());
        }
        this.gender = strValueOf;
        if (user == null) {
            uid = "";
        } else {
            uid = user.getUid();
        }
        this.userId = uid;
        if (user != null) {
            secUid = user.getSecUid();
        }
        this.secUid = secUid;
        return this;
    }
}
