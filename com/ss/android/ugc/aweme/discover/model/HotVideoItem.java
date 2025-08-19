package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class HotVideoItem implements Serializable {

    @SerializedName("aweme_info")
    public Aweme aweme;

    @SerializedName("hot_value")
    public long hotValue;

    @SerializedName("label")
    public int label;

    public Aweme getAweme() {
        return this.aweme;
    }

    public long getHotValue() {
        return this.hotValue;
    }

    public int getLabel() {
        return this.label;
    }

    public int hashCode() {
        int iHashCode;
        Aweme aweme = this.aweme;
        if (aweme != null) {
            iHashCode = aweme.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = ((iHashCode * 31) + this.label) * 31;
        long j = this.hotValue;
        return i + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotVideoItem{aweme=");
        sb.append(this.aweme);
        sb.append(", label=");
        sb.append(this.label);
        sb.append(", hotValue=");
        sb.append(this.hotValue);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public void setHotValue(long j) {
        this.hotValue = j;
    }

    public void setLabel(int i) {
        this.label = i;
    }

    public void setRequestId(String str) {
        Aweme aweme = this.aweme;
        if (aweme != null) {
            aweme.setRequestId(str);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HotVideoItem hotVideoItem = (HotVideoItem) obj;
        if (this.label != hotVideoItem.label || this.hotValue != hotVideoItem.hotValue) {
            return false;
        }
        Aweme aweme = this.aweme;
        Aweme aweme2 = hotVideoItem.aweme;
        if (aweme != null) {
            return aweme.equals(aweme2);
        }
        if (aweme2 == null) {
            return true;
        }
        return false;
    }
}
