package com.bytedance.ies.ugc.aweme.dito.model;

import X.C1910320zhb;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class LynxDitoModel extends BaseDitoModel<Object> {
    public static final /* synthetic */ int LJIIJ = 0;
    public long LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final String LJIIJ() {
        Object value = this.LJIIIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel
    public String LJFF() {
        Map<String, String> template;
        String str;
        DitoNode ditoNode = this.LIZIZ.LIZ;
        if (ditoNode == null || (template = ditoNode.getTemplate()) == null || (str = template.get("url")) == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel
    public Object LIZ(JsonObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object objLIZ = super.LIZ(data);
        this.LJIIIIZZ = System.currentTimeMillis() - jCurrentTimeMillis;
        return objLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxDitoModel(DitoViewModel viewModel, C1910320zhb treeNode) {
        super(viewModel, treeNode);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS562S0200000_37(this, viewModel, 44));
    }
}
