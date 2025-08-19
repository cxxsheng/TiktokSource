package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import X.C549840Lad;
import X.C551810Ldo;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel$setThemeForCompat$1", f = "ConvChatThemeViewModel.kt", i = {}, l = {293}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ConvChatThemeViewModel$setThemeForCompat$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Conversation $conv;
    public final /* synthetic */ ChatThemeBg $customBg;
    public final /* synthetic */ String $from;
    public final /* synthetic */ ChatTheme $usingTheme;
    public int label;
    public final /* synthetic */ ConvChatThemeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConvChatThemeViewModel$setThemeForCompat$1(ConvChatThemeViewModel convChatThemeViewModel, Conversation conversation, ChatThemeBg chatThemeBg, ChatTheme chatTheme, String str, Continuation<? super ConvChatThemeViewModel$setThemeForCompat$1> continuation) {
        super(2, continuation);
        this.this$0 = convChatThemeViewModel;
        this.$conv = conversation;
        this.$customBg = chatThemeBg;
        this.$usingTheme = chatTheme;
        this.$from = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConvChatThemeViewModel$setThemeForCompat$1(this.this$0, this.$conv, this.$customBg, this.$usingTheme, this.$from, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String key;
        Object objLIZIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objLIZIZ = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C549840Lad c549840Lad = this.this$0.b;
            String conversationId = this.$conv.getConversationId();
            ChatThemeBg chatThemeBg = this.$customBg;
            ChatTheme chatTheme = this.$usingTheme;
            if (chatTheme != null) {
                key = chatTheme.getKey();
            } else {
                key = null;
            }
            String str = this.$from;
            Boolean boolBoxBoolean = Boxing.boxBoolean(true);
            Conversation conversation = this.$conv;
            Intrinsics.checkNotNullParameter(conversation, "<this>");
            C551810Ldo c551810Ldo = new C551810Ldo(conversationId, chatThemeBg, false, key, str, boolBoxBoolean, Boxing.boxBoolean(ConversationExtKt.LJLZ(conversation)), Boolean.FALSE);
            this.label = 1;
            objLIZIZ = c549840Lad.LIZIZ(c551810Ldo, this);
            if (objLIZIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (Result.m1873isSuccessimpl(objLIZIZ)) {
            IMLog2.LJIIJ(IMModuleTag.CHAT_THEME, "setThemeForCompat ok", null);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objLIZIZ);
        if (thM1869exceptionOrNullimpl != null) {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setThemeForCompat gg ");
            sb.append(thM1869exceptionOrNullimpl);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        return Unit.INSTANCE;
    }
}
