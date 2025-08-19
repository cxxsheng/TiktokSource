package com.bytedance.netecho.result;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class IcmpDetectResult extends Result {
    public final int errorCode;
    public final int errorStage;
    public final IcmpPacketResult[] packetResults;
    public final boolean success;

    public final IcmpDetectResult copy(boolean z, IcmpPacketResult[] icmpPacketResultArr, int i, int i2) {
        return new IcmpDetectResult(z, icmpPacketResultArr, i, i2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IcmpDetectResult) {
                IcmpDetectResult icmpDetectResult = (IcmpDetectResult) obj;
                if (this.success != icmpDetectResult.success || !Intrinsics.areEqual(this.packetResults, icmpDetectResult.packetResults) || this.errorStage != icmpDetectResult.errorStage || this.errorCode != icmpDetectResult.errorCode) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean z = this.success;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        IcmpPacketResult[] icmpPacketResultArr = this.packetResults;
        return ((((i + (icmpPacketResultArr != null ? Arrays.hashCode(icmpPacketResultArr) : 0)) * 31) + this.errorStage) * 31) + this.errorCode;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IcmpDetectResult(success=");
        sb.append(this.success);
        sb.append(", packetResults=");
        sb.append(Arrays.toString(this.packetResults));
        sb.append(", errorStage=");
        sb.append(this.errorStage);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final int getErrorStage() {
        return this.errorStage;
    }

    public final IcmpPacketResult[] getPacketResults() {
        return this.packetResults;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public IcmpDetectResult(boolean z, IcmpPacketResult[] icmpPacketResultArr, int i, int i2) {
        this.success = z;
        this.packetResults = icmpPacketResultArr;
        this.errorStage = i;
        this.errorCode = i2;
    }
}
