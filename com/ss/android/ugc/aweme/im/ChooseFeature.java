package com.ss.android.ugc.aweme.im;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ChooseFeature implements Serializable {

    @SerializedName("feature")
    public final String feature;

    @SerializedName("selectId")
    public final Integer selectId;

    public final ChooseFeature copy(String str, Integer num) {
        return new ChooseFeature(str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChooseFeature)) {
            return false;
        }
        ChooseFeature chooseFeature = (ChooseFeature) obj;
        return Intrinsics.areEqual(this.feature, chooseFeature.feature) && Intrinsics.areEqual(this.selectId, chooseFeature.selectId);
    }

    public int hashCode() {
        String str = this.feature;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.selectId;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChooseFeature(feature=");
        sb.append(this.feature);
        sb.append(", selectId=");
        sb.append(this.selectId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFeature() {
        return this.feature;
    }

    public final Integer getSelectId() {
        return this.selectId;
    }

    public ChooseFeature() {
        this("", null);
    }

    public ChooseFeature(String str, Integer num) {
        this.feature = str;
        this.selectId = num;
    }
}
