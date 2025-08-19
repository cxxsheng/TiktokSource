package com.bytedance.ies.nle.mediapublic.nlesession.runtimeapi;

import X.C1097570eYi;
import com.bytedance.ies.nle.editor_jni.INLEMattingRuntime;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NLEMattingRuntimeImplPublic extends C1097570eYi implements INLEMattingRuntime {
    public final Lazy LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLEMattingRuntimeImplPublic(NLEMediaSessionWrapper nleEditorPublic) {
        super(nleEditorPublic);
        Intrinsics.checkNotNullParameter(nleEditorPublic, "nleEditorPublic");
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(nleEditorPublic, 58));
    }
}
