package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class RecommendGroupInviteCardContent extends BaseContent {

    @SerializedName("recommend_users")
    public List<MentionUser> recommendUsers;

    /* loaded from: classes29.dex */
    public static final class MentionUser implements Serializable {

        @SerializedName("avatar_large")
        public String avatarLarge;

        @SerializedName("nick_name")
        public String nickName;

        @SerializedName("sec_uid")
        public String secUid;

        @SerializedName("user_id")
        public String userId;

        public final String getAvatarLarge() {
            return this.avatarLarge;
        }

        public final String getNickName() {
            return this.nickName;
        }

        public final String getSecUid() {
            return this.secUid;
        }

        public final String getUserId() {
            return this.userId;
        }

        public final void setAvatarLarge(String str) {
            this.avatarLarge = str;
        }

        public final void setNickName(String str) {
            this.nickName = str;
        }

        public final void setSecUid(String str) {
            this.secUid = str;
        }

        public final void setUserId(String str) {
            this.userId = str;
        }
    }

    public final List<MentionUser> getRecommendUsers() {
        return this.recommendUsers;
    }

    public final void setRecommendUsers(List<MentionUser> list) {
        this.recommendUsers = list;
    }
}
