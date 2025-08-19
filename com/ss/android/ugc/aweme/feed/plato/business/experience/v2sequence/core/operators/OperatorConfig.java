package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OperatorConfig {
    public final List<String> operatorValue;
    public final String type;

    public final OperatorConfig copy(String type, List<String> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new OperatorConfig(type, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OperatorConfig)) {
            return false;
        }
        OperatorConfig operatorConfig = (OperatorConfig) obj;
        return Intrinsics.areEqual(this.type, operatorConfig.type) && Intrinsics.areEqual(this.operatorValue, operatorConfig.operatorValue);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        List<String> list = this.operatorValue;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OperatorConfig(type=");
        sb.append(this.type);
        sb.append(", operatorValue=");
        sb.append(this.operatorValue);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getOperatorValue() {
        return this.operatorValue;
    }

    public final String getType() {
        return this.type;
    }

    public OperatorConfig(String type, List<String> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.operatorValue = list;
    }
}
