package com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg;

import androidx.core.view.MotionEventCompat;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.ChatBGViewModel", f = "ChatBGViewModel.kt", i = {0, 0, 0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_12, 57}, m = "postChatBGConfig-hUnOzRk", n = {"this", "convId", "chatThemeKey", "shareToOther", "onlySetBg"}, s = {"L$0", "L$1", "L$2", "Z$0", "Z$1"})
/* loaded from: classes6.dex */
public final class ChatBGViewModel$postChatBGConfig$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ChatBGViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBGViewModel$postChatBGConfig$1(ChatBGViewModel chatBGViewModel, Continuation<? super ChatBGViewModel$postChatBGConfig$1> continuation) {
        super(continuation);
        this.this$0 = chatBGViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objYk1 = this.this$0.Yk1(null, false, null, null, false, this);
        return objYk1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objYk1 : Result.m1865boximpl(objYk1);
    }
}
