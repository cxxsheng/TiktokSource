package com.ss.android.ugc.gamora.editor.text.toolbar;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarViewModel", f = "KeyBoardToolbarViewModel.kt", i = {0}, l = {146}, m = "downloadByIds-gIAlu-s", n = {"effectId"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class KeyBoardToolbarViewModel$downloadByIds$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ KeyBoardToolbarViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyBoardToolbarViewModel$downloadByIds$1(KeyBoardToolbarViewModel keyBoardToolbarViewModel, Continuation<? super KeyBoardToolbarViewModel$downloadByIds$1> continuation) {
        super(continuation);
        this.this$0 = keyBoardToolbarViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objYk1 = this.this$0.Yk1(null, this);
        return objYk1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objYk1 : Result.m1865boximpl(objYk1);
    }
}
