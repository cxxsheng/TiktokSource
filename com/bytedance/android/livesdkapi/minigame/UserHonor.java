package com.bytedance.android.livesdkapi.minigame;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class UserHonor implements Serializable {

    @SerializedName("badge_with_level")
    public ImageModel badgeWithLevel;

    @SerializedName("level")
    public int level;

    public final UserHonor copy(int i, ImageModel imageModel) {
        return new UserHonor(i, imageModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserHonor)) {
            return false;
        }
        UserHonor userHonor = (UserHonor) obj;
        return this.level == userHonor.level && Intrinsics.areEqual(this.badgeWithLevel, userHonor.badgeWithLevel);
    }

    public int hashCode() {
        int i = this.level * 31;
        ImageModel imageModel = this.badgeWithLevel;
        return i + (imageModel == null ? 0 : imageModel.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserHonor(level=");
        sb.append(this.level);
        sb.append(", badgeWithLevel=");
        sb.append(this.badgeWithLevel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImageModel getBadgeWithLevel() {
        return this.badgeWithLevel;
    }

    public final int getLevel() {
        return this.level;
    }

    public UserHonor() {
        this(0, null);
    }

    public final void setBadgeWithLevel(ImageModel imageModel) {
        this.badgeWithLevel = imageModel;
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    public UserHonor(int i, ImageModel imageModel) {
        this.level = i;
        this.badgeWithLevel = imageModel;
    }
}
