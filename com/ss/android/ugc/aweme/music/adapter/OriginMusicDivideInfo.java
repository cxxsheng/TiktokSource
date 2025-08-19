package com.ss.android.ugc.aweme.music.adapter;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OriginMusicDivideInfo {
    public final Boolean isFold;
    public final String type;

    public final OriginMusicDivideInfo copy(String str, Boolean bool) {
        return new OriginMusicDivideInfo(str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OriginMusicDivideInfo)) {
            return false;
        }
        OriginMusicDivideInfo originMusicDivideInfo = (OriginMusicDivideInfo) obj;
        return Intrinsics.areEqual(this.type, originMusicDivideInfo.type) && Intrinsics.areEqual(this.isFold, originMusicDivideInfo.isFold);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isFold;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OriginMusicDivideInfo(type=");
        sb.append(this.type);
        sb.append(", isFold=");
        sb.append(this.isFold);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getType() {
        return this.type;
    }

    public final Boolean isFold() {
        return this.isFold;
    }

    public OriginMusicDivideInfo() {
        this(null, null);
    }

    public OriginMusicDivideInfo(String str, Boolean bool) {
        this.type = str;
        this.isFold = bool;
    }
}
