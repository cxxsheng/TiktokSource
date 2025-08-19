package com.ss.android.ugc.aweme.app;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PopInterceptItem implements Serializable {

    @SerializedName("condition")
    public final Condition condition;

    @SerializedName("keyList")
    public final List<String> keyList;

    public final PopInterceptItem copy(List<String> list, Condition condition) {
        return new PopInterceptItem(list, condition);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopInterceptItem)) {
            return false;
        }
        PopInterceptItem popInterceptItem = (PopInterceptItem) obj;
        return Intrinsics.areEqual(this.keyList, popInterceptItem.keyList) && Intrinsics.areEqual(this.condition, popInterceptItem.condition);
    }

    public int hashCode() {
        List<String> list = this.keyList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Condition condition = this.condition;
        return iHashCode + (condition != null ? condition.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopInterceptItem(keyList=");
        sb.append(this.keyList);
        sb.append(", condition=");
        sb.append(this.condition);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Condition getCondition() {
        return this.condition;
    }

    public final List<String> getKeyList() {
        return this.keyList;
    }

    public PopInterceptItem() {
        this(null, null);
    }

    public PopInterceptItem(List<String> list, Condition condition) {
        this.keyList = list;
        this.condition = condition;
    }
}
