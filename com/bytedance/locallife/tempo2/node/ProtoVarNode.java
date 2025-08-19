package com.bytedance.locallife.tempo2.node;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ProtoVarNode extends ProtoNode {
    public List<String> bodyPostOrderArray;
    public final Map<String, String> dynamicVarMap;
    public final Map<String, String> varMap;

    public final List<String> getBodyPostOrderArray() {
        return this.bodyPostOrderArray;
    }

    public final Map<String, String> getDynamicVarMap() {
        return this.dynamicVarMap;
    }

    public final Map<String, String> getVarMap() {
        return this.varMap;
    }

    public final void setBodyPostOrderArray(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bodyPostOrderArray = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProtoVarNode(String id, String str, Map<String, String> varMap, Map<String, String> dynamicVarMap, List<String> bodyPostOrderArray) {
        super(id, "var", str, 0);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(varMap, "varMap");
        Intrinsics.checkNotNullParameter(dynamicVarMap, "dynamicVarMap");
        Intrinsics.checkNotNullParameter(bodyPostOrderArray, "bodyPostOrderArray");
        this.varMap = varMap;
        this.dynamicVarMap = dynamicVarMap;
        this.bodyPostOrderArray = bodyPostOrderArray;
    }
}
