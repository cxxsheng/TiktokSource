package com.ss.ugc.aweme;

import X.C1738950vFC;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DuetData implements Serializable {
    public static final C1738950vFC Companion = new Object() { // from class: X.0vFC
    };

    @SerializedName("media_path")
    public int duetRule;

    @SerializedName("media_path")
    public String mediaPath;

    @SerializedName("type")
    public int type;

    public final DuetData copy(int i, String str, int i2) {
        return new DuetData(i, str, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DuetData)) {
            return false;
        }
        DuetData duetData = (DuetData) obj;
        return this.type == duetData.type && Intrinsics.areEqual(this.mediaPath, duetData.mediaPath) && this.duetRule == duetData.duetRule;
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.mediaPath;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.duetRule;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuetData(type=");
        sb.append(this.type);
        sb.append(", mediaPath=");
        sb.append(this.mediaPath);
        sb.append(", duetRule=");
        sb.append(this.duetRule);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDuetRule() {
        return this.duetRule;
    }

    public final String getMediaPath() {
        return this.mediaPath;
    }

    public final int getType() {
        return this.type;
    }

    public DuetData() {
        this(-1, null, -1);
    }

    public final boolean isFollow() {
        if (this.duetRule == 1) {
            return true;
        }
        return false;
    }

    public final boolean isSender() {
        if (this.duetRule == 0) {
            return true;
        }
        return false;
    }

    public final boolean isDuetType() {
        if (!isSender() && !isFollow()) {
            return false;
        }
        return true;
    }

    public final void setDuetRule(int i) {
        this.duetRule = i;
    }

    public final void setMediaPath(String str) {
        this.mediaPath = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public DuetData(int i, String str, int i2) {
        this.type = i;
        this.mediaPath = str;
        this.duetRule = i2;
    }
}
