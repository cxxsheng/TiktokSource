package com.ss.android.ugc.aweme.tools.infini.progressbar;

import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniPlayControlComponentV3$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public InfiniPlayControlComponentV3$sceneActions$1$2(Object obj) {
        super(1, obj, InfiniPlayControlComponentV3.class, "onProgressChanged", "onProgressChanged(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        InfiniPlayControlComponentV3 infiniPlayControlComponentV3 = (InfiniPlayControlComponentV3) this.receiver;
        infiniPlayControlComponentV3.t0().tt0(i * 1000, "play_control", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        infiniPlayControlComponentV3.setState(new ALambdaS43S0001000_29(i, 39));
    }
}
