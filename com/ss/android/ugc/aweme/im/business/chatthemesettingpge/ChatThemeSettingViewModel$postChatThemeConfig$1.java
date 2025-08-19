package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingViewModel", f = "ChatThemeSettingViewModel.kt", i = {1, 1, 1, 1}, l = {86, 93, 104}, m = "postChatThemeConfig-BWLJW6A", n = {"this", "convId", "chatTheme", "shareToOther"}, s = {"L$0", "L$1", "L$2", "Z$0"})
/* loaded from: classes6.dex */
public final class ChatThemeSettingViewModel$postChatThemeConfig$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ChatThemeSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatThemeSettingViewModel$postChatThemeConfig$1(ChatThemeSettingViewModel chatThemeSettingViewModel, Continuation<? super ChatThemeSettingViewModel$postChatThemeConfig$1> continuation) {
        super(continuation);
        this.this$0 = chatThemeSettingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objDl1 = this.this$0.dl1(null, false, null, this);
        return objDl1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDl1 : Result.m1865boximpl(objDl1);
    }
}
