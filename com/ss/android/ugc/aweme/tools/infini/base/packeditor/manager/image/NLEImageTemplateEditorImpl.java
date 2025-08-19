package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.image;

import X.C771590U8k;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.image.ImageTemplateAddOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.image.ImageTemplateRemoveOperation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class NLEImageTemplateEditorImpl implements INLEImageTemplateEditor {
    public Function1<? super BaseOperation, Unit> LIZ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor
    public void LJFF(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.image.INLEImageTemplateEditor
    public final void LJIIZILJ() {
        Function1<? super BaseOperation, Unit> function1 = this.LIZ;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handleOperation");
            function1 = null;
        }
        function1.invoke(new ImageTemplateRemoveOperation());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.image.INLEImageTemplateEditor
    public final void LJLLL(C771590U8k params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Function1<? super BaseOperation, Unit> function1 = this.LIZ;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handleOperation");
            function1 = null;
        }
        function1.invoke(new ImageTemplateAddOperation(params));
    }
}
