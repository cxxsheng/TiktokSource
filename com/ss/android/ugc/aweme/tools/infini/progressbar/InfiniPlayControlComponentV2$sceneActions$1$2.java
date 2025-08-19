package com.ss.android.ugc.aweme.tools.infini.progressbar;

import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniPlayControlComponentV2$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public InfiniPlayControlComponentV2$sceneActions$1$2(Object obj) {
        super(1, obj, InfiniPlayControlComponentV2.class, "onProgressChanged", "onProgressChanged(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        InfiniPlayControlComponentV2 infiniPlayControlComponentV2 = (InfiniPlayControlComponentV2) this.receiver;
        infiniPlayControlComponentV2.u0().tt0(i * 1000, "play_control", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        infiniPlayControlComponentV2.setState(new ALambdaS43S0001000_29(i, 37));
    }
}
