package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel", f = "ConvChatThemeViewModel.kt", i = {2, 2, 2, 2, 6, 6, 6, 6, 6}, l = {219, 225, 230, 234, 246, 250, 255, 259, 266}, m = "fetchUrlModel", n = {"this", "conv", "conThemeMeta", "serverThemeExtKey", "this", "conv", "version", "conThemeMeta", "serverThemeExtKey"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes6.dex */
public final class ConvChatThemeViewModel$fetchUrlModel$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ConvChatThemeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConvChatThemeViewModel$fetchUrlModel$1(ConvChatThemeViewModel convChatThemeViewModel, Continuation<? super ConvChatThemeViewModel$fetchUrlModel$1> continuation) {
        super(continuation);
        this.this$0 = convChatThemeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Zk1(null, null, this);
    }
}
