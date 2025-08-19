package com.ss.android.ugc.aweme.teen.search.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TeenSearchAlbumMatchContent implements Serializable {

    @SerializedName("extract_mode")
    public final Integer extractMode;

    @SerializedName("name")
    public final String name;

    @SerializedName("summary")
    public final String summary;

    public final TeenSearchAlbumMatchContent copy(String str, String str2, Integer num) {
        return new TeenSearchAlbumMatchContent(str, str2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenSearchAlbumMatchContent)) {
            return false;
        }
        TeenSearchAlbumMatchContent teenSearchAlbumMatchContent = (TeenSearchAlbumMatchContent) obj;
        return Intrinsics.areEqual(this.name, teenSearchAlbumMatchContent.name) && Intrinsics.areEqual(this.summary, teenSearchAlbumMatchContent.summary) && Intrinsics.areEqual(this.extractMode, teenSearchAlbumMatchContent.extractMode);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.summary;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.extractMode;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenSearchAlbumMatchContent(name=");
        sb.append(this.name);
        sb.append(", summary=");
        sb.append(this.summary);
        sb.append(", extractMode=");
        sb.append(this.extractMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getExtractMode() {
        return this.extractMode;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSummary() {
        return this.summary;
    }

    public TeenSearchAlbumMatchContent() {
        this("", "", 0);
    }

    public TeenSearchAlbumMatchContent(String str, String str2, Integer num) {
        this.name = str;
        this.summary = str2;
        this.extractMode = num;
    }
}
