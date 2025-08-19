package com.bytedance.bdp.appbase.strategy;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StrategyError {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final List<String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StrategyError)) {
            return false;
        }
        StrategyError strategyError = (StrategyError) obj;
        return Intrinsics.areEqual(this.LIZ, strategyError.LIZ) && this.LIZIZ == strategyError.LIZIZ && this.LIZJ == strategyError.LIZJ && Intrinsics.areEqual(this.LIZLLL, strategyError.LIZLLL) && Intrinsics.areEqual(this.LJ, strategyError.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public enum Domain {
        DEVELOPER("developer"),
        BDP("bdp"),
        SERVER("server");

        public final String domain;

        public final String getDomain() {
            return this.domain;
        }

        Domain(String str) {
            this.domain = str;
        }
    }

    /* loaded from: classes40.dex */
    public enum ErrorCode {
        STRATEGY_DISABLE(-100),
        STRATEGY_UNKNOWN(-101),
        UNKNOWN_EXCEPTION(-110),
        METHOD_NOT_IMPLEMENTED(-111),
        POLICY_NOT_READY(-112),
        POLICY_NULL(-113),
        DETECTED_TEXT_BLANK(-114);

        public final int code;

        public final int getCode() {
            return this.code;
        }

        ErrorCode(int i) {
            this.code = i;
        }
    }

    public final int getCode() {
        return this.LIZIZ;
    }

    public final String getDomain() {
        return this.LIZ;
    }

    public final String getSummary() {
        return this.LIZLLL;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrategyError(domain=");
        sb.append(this.LIZ);
        sb.append(", code=");
        sb.append(this.LIZIZ);
        sb.append(", subCode=");
        sb.append(this.LIZJ);
        sb.append(", summary=");
        sb.append(this.LIZLLL);
        sb.append(", stacks=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public StrategyError(String str, int i, int i2, String str2, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str2;
        this.LJ = list;
    }
}
