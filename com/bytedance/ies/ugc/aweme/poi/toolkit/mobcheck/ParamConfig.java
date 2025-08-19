package com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ParamConfig implements Serializable {

    @SerializedName("logic")
    public final String logic;

    @SerializedName("param_predicates")
    public final List<ParamPredicate> paramPredicates;

    public final ParamConfig copy(String str, List<ParamPredicate> list) {
        return new ParamConfig(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParamConfig)) {
            return false;
        }
        ParamConfig paramConfig = (ParamConfig) obj;
        return Intrinsics.areEqual(this.logic, paramConfig.logic) && Intrinsics.areEqual(this.paramPredicates, paramConfig.paramPredicates);
    }

    public int hashCode() {
        String str = this.logic;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ParamPredicate> list = this.paramPredicates;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParamConfig(logic=");
        sb.append(this.logic);
        sb.append(", paramPredicates=");
        sb.append(this.paramPredicates);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLogic() {
        return this.logic;
    }

    public final List<ParamPredicate> getParamPredicates() {
        return this.paramPredicates;
    }

    public ParamConfig() {
        this(null, null);
    }

    public ParamConfig(String str, List<ParamPredicate> list) {
        this.logic = str;
        this.paramPredicates = list;
    }
}
