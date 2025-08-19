package com.ss.android.ugc.aweme.external.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SmartVideoAnchor implements Serializable {

    @SerializedName("album_tips")
    public final String albumTips;

    @SerializedName("enable")
    public final Boolean enable;

    @SerializedName("first_guide")
    public final Boolean firstGuide;

    @SerializedName("use_origin")
    public final Boolean useOrigin;

    public final SmartVideoAnchor copy(Boolean bool, Boolean bool2, Boolean bool3, String str) {
        return new SmartVideoAnchor(bool, bool2, bool3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmartVideoAnchor)) {
            return false;
        }
        SmartVideoAnchor smartVideoAnchor = (SmartVideoAnchor) obj;
        return Intrinsics.areEqual(this.enable, smartVideoAnchor.enable) && Intrinsics.areEqual(this.firstGuide, smartVideoAnchor.firstGuide) && Intrinsics.areEqual(this.useOrigin, smartVideoAnchor.useOrigin) && Intrinsics.areEqual(this.albumTips, smartVideoAnchor.albumTips);
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.firstGuide;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.useOrigin;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str = this.albumTips;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartVideoAnchor(enable=");
        sb.append(this.enable);
        sb.append(", firstGuide=");
        sb.append(this.firstGuide);
        sb.append(", useOrigin=");
        sb.append(this.useOrigin);
        sb.append(", albumTips=");
        sb.append(this.albumTips);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAlbumTips() {
        return this.albumTips;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final Boolean getFirstGuide() {
        return this.firstGuide;
    }

    public final Boolean getUseOrigin() {
        return this.useOrigin;
    }

    public SmartVideoAnchor() {
        this(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, "");
    }

    public SmartVideoAnchor(Boolean bool, Boolean bool2, Boolean bool3, String str) {
        this.enable = bool;
        this.firstGuide = bool2;
        this.useOrigin = bool3;
        this.albumTips = str;
    }
}
