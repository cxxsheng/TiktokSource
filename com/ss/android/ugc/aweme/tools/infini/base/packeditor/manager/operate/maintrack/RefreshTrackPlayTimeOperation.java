package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack;

import X.C0SR9;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.OperationType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class RefreshTrackPlayTimeOperation extends BaseOperation {
    public final int LIZLLL;
    public final C0SR9 LJ = new C0SR9("RefreshTrackPlayTime", OperationType.UNKNOWN);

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

    public RefreshTrackPlayTimeOperation(int i) {
        this.LIZLLL = i;
    }
}
