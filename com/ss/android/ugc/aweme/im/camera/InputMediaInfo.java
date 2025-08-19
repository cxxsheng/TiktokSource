package com.ss.android.ugc.aweme.im.camera;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class InputMediaInfo implements Serializable {
    public final String mediaPath;
    public final String mediaType;

    public final InputMediaInfo copy(String str, String str2) {
        return new InputMediaInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InputMediaInfo)) {
            return false;
        }
        InputMediaInfo inputMediaInfo = (InputMediaInfo) obj;
        return Intrinsics.areEqual(this.mediaPath, inputMediaInfo.mediaPath) && Intrinsics.areEqual(this.mediaType, inputMediaInfo.mediaType);
    }

    public int hashCode() {
        String str = this.mediaPath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mediaType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputMediaInfo(mediaPath=");
        sb.append(this.mediaPath);
        sb.append(", mediaType=");
        sb.append(this.mediaType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMediaPath() {
        return this.mediaPath;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    public InputMediaInfo() {
        this(null, null);
    }

    public InputMediaInfo(String str, String str2) {
        this.mediaPath = str;
        this.mediaType = str2;
    }
}
