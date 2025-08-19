package com.bytedance.bdp.serviceapi.hostimpl.account.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class BdpUserInfo {
    public String avatarUrl;
    public String country;
    public String gender;
    public boolean isLogin;
    public String language;
    public String nickName;
    public String phoneNum;
    public String secUID;
    public String sessionId;
    public String userId;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpUserInfo{\navatarUrl='");
        sb.append(this.avatarUrl);
        sb.append("',\nnickName='");
        sb.append(this.nickName);
        sb.append("',\ngender='");
        sb.append(this.gender);
        sb.append("',\nlanguage='");
        sb.append(this.language);
        sb.append("',\ncountry='");
        sb.append(this.country);
        sb.append("',\nisLogin=");
        sb.append(this.isLogin);
        sb.append("',\nuserId='");
        sb.append(this.userId);
        sb.append("',\nsecUID='");
        sb.append(this.secUID);
        sb.append("',\nsessionId='");
        sb.append(this.sessionId);
        sb.append("',\nphoneNum='");
        sb.append(this.phoneNum);
        sb.append("',\n}");
        return StringBuilderCache.release(sb);
    }
}
