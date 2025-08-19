package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$updateThemeCacheOnlyAtInfoOtherAndFetchUrlModel$1", f = "ConvChatThemeViewModel.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ConvChatThemeViewModel$updateThemeCacheOnlyAtInfoOtherAndFetchUrlModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Conversation $conv;
    public final /* synthetic */ ChatTheme $netChatTheme;
    public int label;
    public final /* synthetic */ ConvChatThemeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConvChatThemeViewModel$updateThemeCacheOnlyAtInfoOtherAndFetchUrlModel$1(ConvChatThemeViewModel convChatThemeViewModel, Conversation conversation, ChatTheme chatTheme, Continuation<? super ConvChatThemeViewModel$updateThemeCacheOnlyAtInfoOtherAndFetchUrlModel$1> continuation) {
        super(2, continuation);
        this.this$0 = convChatThemeViewModel;
        this.$conv = conversation;
        this.$netChatTheme = chatTheme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConvChatThemeViewModel$updateThemeCacheOnlyAtInfoOtherAndFetchUrlModel$1(this.this$0, this.$conv, this.$netChatTheme, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0247  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$updateThemeCacheOnlyAtInfoOtherAndFetchUrlModel$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
