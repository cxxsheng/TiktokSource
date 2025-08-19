package com.ss.android.ugc.aweme.im.business.huolongguo;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class HuolongguoTaskListApi$Extra {

    @SerializedName("logid")
    public final String logId;

    public final HuolongguoTaskListApi$Extra copy(String str) {
        return new HuolongguoTaskListApi$Extra(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HuolongguoTaskListApi$Extra) && Intrinsics.areEqual(this.logId, ((HuolongguoTaskListApi$Extra) obj).logId);
    }

    public int hashCode() {
        String str = this.logId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra(logId=");
        sb.append(this.logId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLogId() {
        return this.logId;
    }

    public HuolongguoTaskListApi$Extra() {
        this(null);
    }

    public HuolongguoTaskListApi$Extra(String str) {
        this.logId = str;
    }
}
