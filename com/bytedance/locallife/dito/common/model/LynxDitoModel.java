package com.bytedance.locallife.dito.common.model;

import X.C1910330zhc;
import X.C1916390zrO;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class LynxDitoModel extends BaseDitoModel<Object> {
    public long LJIIIZ;
    public final Lazy LJIIJ;

    public final String LJIIJ() {
        Object value = this.LJIIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-stringRawData>(...)");
        return (String) value;
    }

    @Override // com.bytedance.locallife.dito.model.BaseDitoModel
    public String LJFF() {
        Map<String, String> template;
        String str;
        DitoNode ditoNode = this.LIZIZ.LIZ;
        if (ditoNode == null || (template = ditoNode.getTemplate()) == null || (str = template.get("url")) == null) {
            return "";
        }
        return str;
    }

    public static String LJIIJJI(LynxDitoModel lynxDitoModel) {
        Map<String, String> template;
        String str;
        lynxDitoModel.getClass();
        DitoNode ditoNode = lynxDitoModel.LIZIZ.LIZ;
        if (ditoNode == null || (template = ditoNode.getTemplate()) == null || (str = template.get("url")) == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.locallife.dito.model.BaseDitoModel
    public Object LIZ(JsonObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object objLIZ = super.LIZ(data);
        this.LJIIIZ = System.currentTimeMillis() - jCurrentTimeMillis;
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===decodeModelData,nodeTag:");
        sb.append(this.LIZIZ.LIZIZ);
        sb.append(",cost:");
        sb.append(this.LJIIIZ);
        c1916390zrO.d("LynxDitoModel", StringBuilderCache.release(sb));
        return objLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxDitoModel(DitoViewModel viewModel, C1910330zhc treeNode) {
        super(viewModel, treeNode);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS562S0200000_37(this, viewModel, 62));
    }
}
