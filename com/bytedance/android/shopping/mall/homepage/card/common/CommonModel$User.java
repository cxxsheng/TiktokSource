package com.bytedance.android.shopping.mall.homepage.card.common;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CommonModel$User {
    public final String avatar;
    public final String nickname;

    private Object[] getObjects() {
        return new Object[]{this.avatar, this.nickname};
    }

    public final CommonModel$User copy(String avatar, String nickname) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        return new CommonModel$User(avatar, nickname);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonModel$User) {
            return CheckNpe.checkEqual(((CommonModel$User) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonModel$User:%s,%s", getObjects());
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public CommonModel$User(String avatar, String nickname) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        this.avatar = avatar;
        this.nickname = nickname;
    }
}
