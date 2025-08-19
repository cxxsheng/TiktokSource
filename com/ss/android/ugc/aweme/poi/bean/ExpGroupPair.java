package com.ss.android.ugc.aweme.poi.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ExpGroupPair implements Serializable {

    @SerializedName("exp_group")
    public final Integer expGroup;

    @SerializedName("exp_name")
    public final String expName;

    public final ExpGroupPair copy(String str, Integer num) {
        return new ExpGroupPair(str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExpGroupPair)) {
            return false;
        }
        ExpGroupPair expGroupPair = (ExpGroupPair) obj;
        return Intrinsics.areEqual(this.expName, expGroupPair.expName) && Intrinsics.areEqual(this.expGroup, expGroupPair.expGroup);
    }

    public int hashCode() {
        String str = this.expName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.expGroup;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExpGroupPair(expName=");
        sb.append(this.expName);
        sb.append(", expGroup=");
        sb.append(this.expGroup);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getExpGroup() {
        return this.expGroup;
    }

    public final String getExpName() {
        return this.expName;
    }

    public ExpGroupPair() {
        this(null, null);
    }

    public ExpGroupPair(String str, Integer num) {
        this.expName = str;
        this.expGroup = num;
    }
}
