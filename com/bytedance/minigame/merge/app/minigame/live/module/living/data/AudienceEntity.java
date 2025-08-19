package com.bytedance.minigame.merge.app.minigame.live.module.living.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AudienceEntity {

    @SerializedName("avatar_thumb")
    public final String avatar;

    @SerializedName("fans_club_name")
    public final String fansClub;

    @SerializedName("fans_img")
    public final String fansImg;

    @SerializedName("fans_level")
    public final int fansLevel;

    @SerializedName("follow_status")
    public int followStatus;

    @SerializedName("level_img")
    public final String levelImage;

    @SerializedName("nickname")
    public final String nick;

    @SerializedName("rank")
    public final int rank;

    @SerializedName("score")
    public final String score;

    @SerializedName("id")
    public final String uid;

    public final AudienceEntity copy(int i, String avatar, String nick, String score, int i2, String levelImage, int i3, String fansClub, String fansImg, String uid) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(nick, "nick");
        Intrinsics.checkNotNullParameter(score, "score");
        Intrinsics.checkNotNullParameter(levelImage, "levelImage");
        Intrinsics.checkNotNullParameter(fansClub, "fansClub");
        Intrinsics.checkNotNullParameter(fansImg, "fansImg");
        Intrinsics.checkNotNullParameter(uid, "uid");
        return new AudienceEntity(i, avatar, nick, score, i2, levelImage, i3, fansClub, fansImg, uid);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudienceEntity(rank=");
        sb.append(this.rank);
        sb.append(", avatar=");
        sb.append(this.avatar);
        sb.append(", nick=");
        sb.append(this.nick);
        sb.append(", score=");
        sb.append(this.score);
        sb.append(", followStatus=");
        sb.append(this.followStatus);
        sb.append(", levelImage=");
        sb.append(this.levelImage);
        sb.append(", fansLevel=");
        sb.append(this.fansLevel);
        sb.append(", fansClub=");
        sb.append(this.fansClub);
        sb.append(", fansImg=");
        sb.append(this.fansImg);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getFansClub() {
        return this.fansClub;
    }

    public final String getFansImg() {
        return this.fansImg;
    }

    public final int getFansLevel() {
        return this.fansLevel;
    }

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final String getLevelImage() {
        return this.levelImage;
    }

    public final String getNick() {
        return this.nick;
    }

    public final int getRank() {
        return this.rank;
    }

    public final String getScore() {
        return this.score;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return this.uid.hashCode();
    }

    public final void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(AudienceEntity.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.minigame.merge.app.minigame.live.module.living.data.AudienceEntity");
        if (Intrinsics.areEqual(this.uid, ((AudienceEntity) obj).uid)) {
            return true;
        }
        return false;
    }

    public AudienceEntity(int i, String avatar, String nick, String score, int i2, String levelImage, int i3, String fansClub, String fansImg, String uid) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(nick, "nick");
        Intrinsics.checkNotNullParameter(score, "score");
        Intrinsics.checkNotNullParameter(levelImage, "levelImage");
        Intrinsics.checkNotNullParameter(fansClub, "fansClub");
        Intrinsics.checkNotNullParameter(fansImg, "fansImg");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.rank = i;
        this.avatar = avatar;
        this.nick = nick;
        this.score = score;
        this.followStatus = i2;
        this.levelImage = levelImage;
        this.fansLevel = i3;
        this.fansClub = fansClub;
        this.fansImg = fansImg;
        this.uid = uid;
    }
}
