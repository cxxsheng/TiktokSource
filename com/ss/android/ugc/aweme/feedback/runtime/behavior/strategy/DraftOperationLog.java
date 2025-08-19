package com.ss.android.ugc.aweme.feedback.runtime.behavior.strategy;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DraftOperationLog {

    @SerializedName("count")
    public final int count;

    @SerializedName("e_code")
    public final List<DraftOperationCode> errorCode;

    @SerializedName("name")
    public final String name;

    @SerializedName("success_count")
    public final int successCount;

    public final DraftOperationLog copy(String str, int i, List<DraftOperationCode> list, int i2) {
        return new DraftOperationLog(str, i, list, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DraftOperationLog)) {
            return false;
        }
        DraftOperationLog draftOperationLog = (DraftOperationLog) obj;
        return Intrinsics.areEqual(this.name, draftOperationLog.name) && this.count == draftOperationLog.count && Intrinsics.areEqual(this.errorCode, draftOperationLog.errorCode) && this.successCount == draftOperationLog.successCount;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.count) * 31;
        List<DraftOperationCode> list = this.errorCode;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.successCount;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DraftOperationLog(name=");
        sb.append(this.name);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", successCount=");
        sb.append(this.successCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCount() {
        return this.count;
    }

    public final List<DraftOperationCode> getErrorCode() {
        return this.errorCode;
    }

    public final String getName() {
        return this.name;
    }

    public final int getSuccessCount() {
        return this.successCount;
    }

    public DraftOperationLog() {
        this("", 0, CollectionsKt__CollectionsKt.emptyList(), 0);
    }

    public DraftOperationLog(String str, int i, List<DraftOperationCode> list, int i2) {
        this.name = str;
        this.count = i;
        this.errorCode = list;
        this.successCount = i2;
    }
}
