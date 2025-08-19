package com.ss.android.ugc.aweme.memories.component.playcontrol.ui;

import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class MemoriesProcessUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public MemoriesProcessUIComponent$sceneActions$1$2(Object obj) {
        super(1, obj, MemoriesProcessUIComponent.class, "onProgressChanged", "onProgressChanged(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        MemoriesProcessUIComponent memoriesProcessUIComponent = (MemoriesProcessUIComponent) this.receiver;
        memoriesProcessUIComponent.s0().tt0(i * 1000, "play_control", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
        memoriesProcessUIComponent.setState(new ALambdaS43S0001000_29(i, 10));
    }
}
