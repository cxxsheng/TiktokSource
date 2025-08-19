package com.ss.android.ugc.aweme.apibean;

import X.C2189301AfV;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SongListStatusInfo implements Serializable {
    public static final C2189301AfV Companion = new Object() { // from class: X.1AfV
    };

    @SerializedName("err_reason")
    public String errReason;

    @SerializedName("status")
    public int status;

    public final SongListStatusInfo copy(int i, String str) {
        return new SongListStatusInfo(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SongListStatusInfo)) {
            return false;
        }
        SongListStatusInfo songListStatusInfo = (SongListStatusInfo) obj;
        return this.status == songListStatusInfo.status && Intrinsics.areEqual(this.errReason, songListStatusInfo.errReason);
    }

    public int hashCode() {
        int i = this.status * 31;
        String str = this.errReason;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SongListStatusInfo(status=");
        sb.append(this.status);
        sb.append(", errReason=");
        sb.append(this.errReason);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getErrReason() {
        return this.errReason;
    }

    public final int getStatus() {
        return this.status;
    }

    public SongListStatusInfo() {
        this(3, null);
    }

    public final void setErrReason(String str) {
        this.errReason = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public SongListStatusInfo(int i, String str) {
        this.status = i;
        this.errReason = str;
    }
}
