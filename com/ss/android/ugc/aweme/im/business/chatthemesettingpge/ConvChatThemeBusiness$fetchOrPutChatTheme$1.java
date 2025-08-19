package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeBusiness", f = "ConvChatThemeBusiness.kt", i = {}, l = {70, 75, 79}, m = "fetchOrPutChatTheme-yxL6bBk", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ConvChatThemeBusiness$fetchOrPutChatTheme$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ConvChatThemeBusiness this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConvChatThemeBusiness$fetchOrPutChatTheme$1(ConvChatThemeBusiness convChatThemeBusiness, Continuation<? super ConvChatThemeBusiness$fetchOrPutChatTheme$1> continuation) {
        super(continuation);
        this.this$0 = convChatThemeBusiness;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZJ = this.this$0.LIZJ(null, 0, false, null, this);
        return objLIZJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZJ : Result.m1865boximpl(objLIZJ);
    }
}
