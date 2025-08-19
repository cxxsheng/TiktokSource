package com.bytedance.locallife.host.tempo.view;

import X.C1910330zhc;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class DitoTempoModel<T> extends BaseDitoModel<T> {
    public final Lazy LJIIIZ;

    @Override // com.bytedance.locallife.dito.model.BaseDitoModel
    public final String LJFF() {
        Map<String, String> template;
        String str;
        DitoNode ditoNode = this.LIZIZ.LIZ;
        if (ditoNode == null || (template = ditoNode.getTemplate()) == null || (str = template.get("url")) == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoTempoModel(DitoViewModel viewModel, C1910330zhc treeNode) {
        super(viewModel, treeNode);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((DitoTempoModel) this, 191));
    }
}
