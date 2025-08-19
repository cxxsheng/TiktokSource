package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.template;

import X.C0SR9;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.OperationType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TemplateBindOperation extends BaseOperation {
    public final String LIZLLL;
    public final C0SR9 LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final boolean LJII() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final C0SR9 LIZLLL() {
        return this.LJ;
    }

    public final boolean LJIIIIZZ() {
        boolean z;
        String str = this.LIZLLL;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public TemplateBindOperation(String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZLLL = str;
        this.LJ = new C0SR9(scene, OperationType.UNKNOWN);
    }
}
