package com.bytedance.android.livesdkapi.minigame;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class Fansclub implements Serializable {

    @SerializedName("badge")
    public ImageModel badge;

    @SerializedName("club_name")
    public String clubName;

    @SerializedName("level")
    public int level;

    public final Fansclub copy(int i, String str, ImageModel imageModel) {
        return new Fansclub(i, str, imageModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Fansclub)) {
            return false;
        }
        Fansclub fansclub = (Fansclub) obj;
        return this.level == fansclub.level && Intrinsics.areEqual(this.clubName, fansclub.clubName) && Intrinsics.areEqual(this.badge, fansclub.badge);
    }

    public int hashCode() {
        int i = this.level * 31;
        String str = this.clubName;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        ImageModel imageModel = this.badge;
        return iHashCode + (imageModel != null ? imageModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fansclub(level=");
        sb.append(this.level);
        sb.append(", clubName=");
        sb.append(this.clubName);
        sb.append(", badge=");
        sb.append(this.badge);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImageModel getBadge() {
        return this.badge;
    }

    public final String getClubName() {
        return this.clubName;
    }

    public final int getLevel() {
        return this.level;
    }

    public Fansclub() {
        this(0, null, null);
    }

    public final void setBadge(ImageModel imageModel) {
        this.badge = imageModel;
    }

    public final void setClubName(String str) {
        this.clubName = str;
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    public Fansclub(int i, String str, ImageModel imageModel) {
        this.level = i;
        this.clubName = str;
        this.badge = imageModel;
    }
}
