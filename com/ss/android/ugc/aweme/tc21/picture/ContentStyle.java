package com.ss.android.ugc.aweme.tc21.picture;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class ContentStyle {

    @SerializedName("avatar")
    public final boolean avatar;

    @SerializedName("nick_name")
    public final boolean nick_name;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final boolean title;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.avatar), Boolean.valueOf(this.nick_name), Boolean.valueOf(this.title)};
    }

    public final ContentStyle copy(boolean z, boolean z2, boolean z3) {
        return new ContentStyle(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ContentStyle) {
            return CheckNpe.checkEqual(((ContentStyle) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ContentStyle:%s,%s,%s", getObjects());
    }

    public final boolean getAvatar() {
        return this.avatar;
    }

    public final boolean getNick_name() {
        return this.nick_name;
    }

    public final boolean getTitle() {
        return this.title;
    }

    public ContentStyle() {
        this(true, true, true);
    }

    public ContentStyle(boolean z, boolean z2, boolean z3) {
        this.avatar = z;
        this.nick_name = z2;
        this.title = z3;
    }
}
