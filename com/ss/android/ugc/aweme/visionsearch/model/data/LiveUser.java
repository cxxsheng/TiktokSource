package com.ss.android.ugc.aweme.visionsearch.model.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LiveUser implements Serializable {

    @SerializedName("avatar_thumb")
    public UrlModel avatarThumb;

    @SerializedName("nickname")
    public String nickname;

    @SerializedName("id")
    public long uid;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.uid), this.nickname, this.avatarThumb};
    }

    public final LiveUser copy(long j, String nickname, UrlModel avatarThumb) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(avatarThumb, "avatarThumb");
        return new LiveUser(j, nickname, avatarThumb);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveUser) {
            return CheckNpe.checkEqual(((LiveUser) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveUser:%s,%s,%s", LIZ());
    }

    public final UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setUid(long j) {
        this.uid = j;
    }

    public final void setAvatarThumb(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "<set-?>");
        this.avatarThumb = urlModel;
    }

    public final void setNickname(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickname = str;
    }

    public LiveUser(long j, String nickname, UrlModel avatarThumb) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(avatarThumb, "avatarThumb");
        this.uid = j;
        this.nickname = nickname;
        this.avatarThumb = avatarThumb;
    }
}
