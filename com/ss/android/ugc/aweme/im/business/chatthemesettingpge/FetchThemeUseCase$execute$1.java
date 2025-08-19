package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.FetchThemeUseCase", f = "ChatThemeDataUseCase.kt", i = {0}, l = {462}, m = "execute", n = {"parameters"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class FetchThemeUseCase$execute$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FetchThemeUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchThemeUseCase$execute$1(FetchThemeUseCase fetchThemeUseCase, Continuation<? super FetchThemeUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = fetchThemeUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
