package com.ss.android.deviceregister.dtrait.interceptor;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.deviceregister.dtrait.constant.DTraitRiskType;

/* loaded from: classes37.dex */
public final class DTraitRule {
    public final String LIZ;
    public final MatchType LIZIZ;
    public final DTraitRiskType LIZJ;
    public final int LIZLLL;

    public enum MatchType {
        PREFIX,
        EXACT
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DTraitRule{pattern='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", matchType=");
        sb.append(this.LIZIZ);
        sb.append(", riskType=");
        sb.append(this.LIZJ);
        sb.append(", timeout=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public DTraitRule(String str, MatchType matchType, DTraitRiskType dTraitRiskType, int i) {
        this.LIZ = str;
        this.LIZIZ = matchType;
        this.LIZJ = dTraitRiskType;
        this.LIZLLL = i;
    }
}
