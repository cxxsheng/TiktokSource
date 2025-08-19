package com.bytedance.locallife.tempo2.node;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ProtoIfNode extends ProtoNode {
    public final List<String> alternatePostOrderArray;
    public final String conditionStr;
    public final List<String> consequentPostOrderArray;
    public final boolean isScript;

    public final List<String> getAlternatePostOrderArray() {
        return this.alternatePostOrderArray;
    }

    public final String getConditionStr() {
        return this.conditionStr;
    }

    public final List<String> getConsequentPostOrderArray() {
        return this.consequentPostOrderArray;
    }

    public final boolean isScript() {
        return this.isScript;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProtoIfNode(String id, String str, String conditionStr, boolean z, List<String> consequentPostOrderArray, List<String> alternatePostOrderArray) {
        super(id, "if", str, 0);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conditionStr, "conditionStr");
        Intrinsics.checkNotNullParameter(consequentPostOrderArray, "consequentPostOrderArray");
        Intrinsics.checkNotNullParameter(alternatePostOrderArray, "alternatePostOrderArray");
        this.conditionStr = conditionStr;
        this.isScript = z;
        this.consequentPostOrderArray = consequentPostOrderArray;
        this.alternatePostOrderArray = alternatePostOrderArray;
    }
}
