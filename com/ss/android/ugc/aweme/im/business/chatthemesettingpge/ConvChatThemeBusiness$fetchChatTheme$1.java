package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import androidx.core.view.MotionEventCompat;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeBusiness", f = "ConvChatThemeBusiness.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "fetchChatTheme-0E7RQCE", n = {"themeExtKey", "conv"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class ConvChatThemeBusiness$fetchChatTheme$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ConvChatThemeBusiness this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConvChatThemeBusiness$fetchChatTheme$1(ConvChatThemeBusiness convChatThemeBusiness, Continuation<? super ConvChatThemeBusiness$fetchChatTheme$1> continuation) {
        super(continuation);
        this.this$0 = convChatThemeBusiness;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZIZ = this.this$0.LIZIZ(null, null, this);
        return objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZIZ : Result.m1865boximpl(objLIZIZ);
    }
}
