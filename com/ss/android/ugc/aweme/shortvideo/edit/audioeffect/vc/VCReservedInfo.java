package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class VCReservedInfo {

    @SerializedName("vid")
    public final String vid;

    public final VCReservedInfo copy(String str) {
        return new VCReservedInfo(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VCReservedInfo) && Intrinsics.areEqual(this.vid, ((VCReservedInfo) obj).vid);
    }

    public int hashCode() {
        String str = this.vid;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VCReservedInfo(vid=");
        sb.append(this.vid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getVid() {
        return this.vid;
    }

    public VCReservedInfo() {
        this("");
    }

    public VCReservedInfo(String str) {
        this.vid = str;
    }
}
