package com.ss.android.excitingvideo.model;

import X.C0AXU;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PullData {

    @SerializedName("options")
    public final C0AXU options;

    @SerializedName("stream_data")
    public final String streamData;

    public final PullData copy(String str, C0AXU c0axu) {
        return new PullData(str, c0axu);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PullData)) {
            return false;
        }
        PullData pullData = (PullData) obj;
        return Intrinsics.areEqual(this.streamData, pullData.streamData) && Intrinsics.areEqual(this.options, pullData.options);
    }

    public int hashCode() {
        String str = this.streamData;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C0AXU c0axu = this.options;
        return iHashCode + (c0axu != null ? c0axu.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PullData(streamData=");
        sb.append(this.streamData);
        sb.append(", options=");
        sb.append(this.options);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0AXU getOptions() {
        return this.options;
    }

    public final String getStreamData() {
        return this.streamData;
    }

    public PullData() {
        this(null, null);
    }

    public PullData(String str, C0AXU c0axu) {
        this.streamData = str;
        this.options = c0axu;
    }
}
