package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS32S0001000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorFullScreenComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public ADVEditorFullScreenComponent$sceneActions$1$4(Object obj) {
        super(1, obj, ADVEditorFullScreenComponent.class, "onProgressChanged", "onProgressChanged(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ADVEditorFullScreenComponent aDVEditorFullScreenComponent = (ADVEditorFullScreenComponent) this.receiver;
        aDVEditorFullScreenComponent.s0().dC(i * 1000, "seekTimeAsync", NLESeekFlag.EDITOR_SEEK_FLAG_OnGoing, null, null, AFLambdaS315S0000000_17.get$arr$(262));
        aDVEditorFullScreenComponent.setState(new ALambdaS32S0001000_17(i, 4));
    }
}
