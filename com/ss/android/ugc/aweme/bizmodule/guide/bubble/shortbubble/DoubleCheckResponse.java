package com.ss.android.ugc.aweme.bizmodule.guide.bubble.shortbubble;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DoubleCheckResponse {

    @SerializedName("update_bubble_data")
    public String bubbleData;

    @SerializedName("receive_bubble_data_valid")
    public boolean valid;

    public final DoubleCheckResponse copy(boolean z, String str) {
        return new DoubleCheckResponse(z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DoubleCheckResponse)) {
            return false;
        }
        DoubleCheckResponse doubleCheckResponse = (DoubleCheckResponse) obj;
        return this.valid == doubleCheckResponse.valid && Intrinsics.areEqual(this.bubbleData, doubleCheckResponse.bubbleData);
    }

    public int hashCode() {
        int i = (this.valid ? 1231 : 1237) * 31;
        String str = this.bubbleData;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoubleCheckResponse(valid=");
        sb.append(this.valid);
        sb.append(", bubbleData=");
        sb.append(this.bubbleData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBubbleData() {
        return this.bubbleData;
    }

    public final boolean getValid() {
        return this.valid;
    }

    public DoubleCheckResponse() {
        this(false, null);
    }

    public final void setBubbleData(String str) {
        this.bubbleData = str;
    }

    public final void setValid(boolean z) {
        this.valid = z;
    }

    public DoubleCheckResponse(boolean z, String str) {
        this.valid = z;
        this.bubbleData = str;
    }
}
