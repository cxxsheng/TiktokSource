package com.bytedance.im.core.utils.aggregation;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConvKvWriteTask extends BaseAggregationTask {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final Integer LJ;
    public final Runnable LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConvKvWriteTask)) {
            return false;
        }
        ConvKvWriteTask convKvWriteTask = (ConvKvWriteTask) obj;
        return Intrinsics.areEqual(this.LIZ, convKvWriteTask.LIZ) && Intrinsics.areEqual(this.LIZIZ, convKvWriteTask.LIZIZ) && Intrinsics.areEqual(this.LIZJ, convKvWriteTask.LIZJ) && this.LIZLLL == convKvWriteTask.LIZLLL && Intrinsics.areEqual(this.LJ, convKvWriteTask.LJ) && Intrinsics.areEqual(this.LJFF, convKvWriteTask.LJFF) && this.LJI == convKvWriteTask.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Integer num = this.LJ;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Runnable runnable = this.LJFF;
        return ((iHashCode4 + (runnable != null ? runnable.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConvKvWriteTask(conversationId=");
        sb.append(this.LIZ);
        sb.append(", key=");
        sb.append(this.LIZIZ);
        sb.append(", value=");
        sb.append(this.LIZJ);
        sb.append(", triggerUpdateConversation=");
        sb.append(this.LIZLLL);
        sb.append(", reason=");
        sb.append(this.LJ);
        sb.append(", callback=");
        sb.append(this.LJFF);
        sb.append(", remove=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.im.core.utils.aggregation.BaseAggregationTask
    public final AggregationTrigger LIZ() {
        return AggregationTrigger.CONV_KV_WRITE;
    }

    public ConvKvWriteTask(String str, String str2, String str3, boolean z, Integer num, Runnable runnable) {
        this(str, str2, str3, z, num, runnable, false);
    }

    public ConvKvWriteTask(String str, String str2, String str3, boolean z, Integer num, Runnable runnable, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = z;
        this.LJ = num;
        this.LJFF = runnable;
        this.LJI = z2;
    }
}
