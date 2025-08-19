package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.databinding;

import X.C0SR9;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.OperationType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class DataBindingOperation extends BaseOperation {
    public final C0SR9 LIZLLL;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final C0SR9 LIZLLL() {
        return this.LIZLLL;
    }

    public DataBindingOperation(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZLLL = new C0SR9(scene, OperationType.UNKNOWN);
    }
}
