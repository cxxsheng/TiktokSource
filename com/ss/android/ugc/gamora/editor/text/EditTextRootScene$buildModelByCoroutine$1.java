package com.ss.android.ugc.gamora.editor.text;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.text.EditTextRootScene", f = "EditTextRootScene.kt", i = {0, 0, 1, 1, 1, 1}, l = {419, 422}, m = "buildModelByCoroutine", n = {"this", "duration", "this", "imgPath", "op", "duration"}, s = {"L$0", "I$0", "L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes10.dex */
public final class EditTextRootScene$buildModelByCoroutine$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ EditTextRootScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTextRootScene$buildModelByCoroutine$1(EditTextRootScene editTextRootScene, Continuation<? super EditTextRootScene$buildModelByCoroutine$1> continuation) {
        super(continuation);
        this.this$0 = editTextRootScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LLJJIJIL(this);
    }
}
