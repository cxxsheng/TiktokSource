package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel", f = "ConvChatThemeViewModel.kt", i = {}, l = {378}, m = "maybeSetTheme", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ConvChatThemeViewModel$maybeSetTheme$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ConvChatThemeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConvChatThemeViewModel$maybeSetTheme$1(ConvChatThemeViewModel convChatThemeViewModel, Continuation<? super ConvChatThemeViewModel$maybeSetTheme$1> continuation) {
        super(continuation);
        this.this$0 = convChatThemeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.al1(null, this);
    }
}
