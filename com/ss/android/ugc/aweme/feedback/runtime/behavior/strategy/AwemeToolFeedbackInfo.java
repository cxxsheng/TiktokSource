package com.ss.android.ugc.aweme.feedback.runtime.behavior.strategy;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AwemeToolFeedbackInfo {

    @SerializedName("cancel_count")
    public final int cancelCount;
    public final int count;

    @SerializedName("e_code")
    public final List<AwemeToolFeedbackECode> eCode;
    public final String name;

    @SerializedName("success_count")
    public final int successCount;

    public final AwemeToolFeedbackInfo copy(String name, int i, int i2, int i3, List<AwemeToolFeedbackECode> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new AwemeToolFeedbackInfo(name, i, i2, i3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeToolFeedbackInfo)) {
            return false;
        }
        AwemeToolFeedbackInfo awemeToolFeedbackInfo = (AwemeToolFeedbackInfo) obj;
        return Intrinsics.areEqual(this.name, awemeToolFeedbackInfo.name) && this.count == awemeToolFeedbackInfo.count && this.successCount == awemeToolFeedbackInfo.successCount && this.cancelCount == awemeToolFeedbackInfo.cancelCount && Intrinsics.areEqual(this.eCode, awemeToolFeedbackInfo.eCode);
    }

    public int hashCode() {
        int iHashCode = ((((((this.name.hashCode() * 31) + this.count) * 31) + this.successCount) * 31) + this.cancelCount) * 31;
        List<AwemeToolFeedbackECode> list = this.eCode;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeToolFeedbackInfo(name=");
        sb.append(this.name);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", successCount=");
        sb.append(this.successCount);
        sb.append(", cancelCount=");
        sb.append(this.cancelCount);
        sb.append(", eCode=");
        sb.append(this.eCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCancelCount() {
        return this.cancelCount;
    }

    public final int getCount() {
        return this.count;
    }

    public final List<AwemeToolFeedbackECode> getECode() {
        return this.eCode;
    }

    public final String getName() {
        return this.name;
    }

    public final int getSuccessCount() {
        return this.successCount;
    }

    public AwemeToolFeedbackInfo() {
        this("", 0, 0, 0, new ArrayList());
    }

    public AwemeToolFeedbackInfo(String name, int i, int i2, int i3, List<AwemeToolFeedbackECode> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.count = i;
        this.successCount = i2;
        this.cancelCount = i3;
        this.eCode = list;
    }
}
