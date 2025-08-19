package com.ss.android.ugc.aweme.feedback.runtime.behavior.strategy;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LocalDraftLog {

    @SerializedName("created_at")
    public final String createdAt;

    @SerializedName("current_count")
    public final int currentCount;

    @SerializedName("available_size")
    public final String internalAvailable;

    @SerializedName("last_modified")
    public final String lastModified;

    @SerializedName("name")
    public final String name;

    @SerializedName("other_count_list")
    public final List<Integer> otherCountList;

    @SerializedName("total_count")
    public final int totalCount;

    public final LocalDraftLog copy(String str, String str2, String str3, int i, int i2, List<Integer> list, String str4) {
        return new LocalDraftLog(str, str2, str3, i, i2, list, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalDraftLog)) {
            return false;
        }
        LocalDraftLog localDraftLog = (LocalDraftLog) obj;
        return Intrinsics.areEqual(this.name, localDraftLog.name) && Intrinsics.areEqual(this.createdAt, localDraftLog.createdAt) && Intrinsics.areEqual(this.lastModified, localDraftLog.lastModified) && this.currentCount == localDraftLog.currentCount && this.totalCount == localDraftLog.totalCount && Intrinsics.areEqual(this.otherCountList, localDraftLog.otherCountList) && Intrinsics.areEqual(this.internalAvailable, localDraftLog.internalAvailable);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.createdAt;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastModified;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.currentCount) * 31) + this.totalCount) * 31;
        List<Integer> list = this.otherCountList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.internalAvailable;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalDraftLog(name=");
        sb.append(this.name);
        sb.append(", createdAt=");
        sb.append(this.createdAt);
        sb.append(", lastModified=");
        sb.append(this.lastModified);
        sb.append(", currentCount=");
        sb.append(this.currentCount);
        sb.append(", totalCount=");
        sb.append(this.totalCount);
        sb.append(", otherCountList=");
        sb.append(this.otherCountList);
        sb.append(", internalAvailable=");
        sb.append(this.internalAvailable);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final int getCurrentCount() {
        return this.currentCount;
    }

    public final String getInternalAvailable() {
        return this.internalAvailable;
    }

    public final String getLastModified() {
        return this.lastModified;
    }

    public final String getName() {
        return this.name;
    }

    public final List<Integer> getOtherCountList() {
        return this.otherCountList;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public LocalDraftLog() {
        this("", "", "", 0, 0, CollectionsKt__CollectionsKt.emptyList(), "Unknown");
    }

    public LocalDraftLog(String str, String str2, String str3, int i, int i2, List<Integer> list, String str4) {
        this.name = str;
        this.createdAt = str2;
        this.lastModified = str3;
        this.currentCount = i;
        this.totalCount = i2;
        this.otherCountList = list;
        this.internalAvailable = str4;
    }
}
