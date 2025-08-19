package com.bytedance.android.shopping.api.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECSceneTransitionData implements Serializable {

    @SerializedName("share_element_transition_name")
    public final String transitionName;

    @SerializedName("share_element_view_id")
    public final Integer transitionSharedViewId;

    public final ECSceneTransitionData copy(String str, Integer num) {
        return new ECSceneTransitionData(str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECSceneTransitionData)) {
            return false;
        }
        ECSceneTransitionData eCSceneTransitionData = (ECSceneTransitionData) obj;
        return Intrinsics.areEqual(this.transitionName, eCSceneTransitionData.transitionName) && Intrinsics.areEqual(this.transitionSharedViewId, eCSceneTransitionData.transitionSharedViewId);
    }

    public int hashCode() {
        String str = this.transitionName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.transitionSharedViewId;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECSceneTransitionData(transitionName=");
        sb.append(this.transitionName);
        sb.append(", transitionSharedViewId=");
        sb.append(this.transitionSharedViewId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTransitionName() {
        return this.transitionName;
    }

    public final Integer getTransitionSharedViewId() {
        return this.transitionSharedViewId;
    }

    public ECSceneTransitionData() {
        this(null, null);
    }

    public ECSceneTransitionData(String str, Integer num) {
        this.transitionName = str;
        this.transitionSharedViewId = num;
    }
}
