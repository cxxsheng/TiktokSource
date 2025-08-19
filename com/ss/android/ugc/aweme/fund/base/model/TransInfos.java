package com.ss.android.ugc.aweme.fund.base.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TransInfos implements Serializable {

    @SerializedName("inner_plan_no")
    public String inner_plan_no;

    @SerializedName("resource_no")
    public String resource_no;

    public final TransInfos copy(String str, String str2) {
        return new TransInfos(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransInfos)) {
            return false;
        }
        TransInfos transInfos = (TransInfos) obj;
        return Intrinsics.areEqual(this.inner_plan_no, transInfos.inner_plan_no) && Intrinsics.areEqual(this.resource_no, transInfos.resource_no);
    }

    public int hashCode() {
        String str = this.inner_plan_no;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.resource_no;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getInner_plan_no() {
        return this.inner_plan_no;
    }

    public final String getResource_no() {
        return this.resource_no;
    }

    public TransInfos() {
        this(null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransInfos(inner_plan_no=");
        sb.append(this.inner_plan_no);
        sb.append(", resource_no=");
        sb.append(this.resource_no);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setInner_plan_no(String str) {
        this.inner_plan_no = str;
    }

    public final void setResource_no(String str) {
        this.resource_no = str;
    }

    public TransInfos(String str, String str2) {
        this.inner_plan_no = str;
        this.resource_no = str2;
    }
}
