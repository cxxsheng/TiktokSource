package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.BarDataExtModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickTopBarServiceLogic$matchAndCombineBadgeText$2", f = "ChatStickTopBarServiceLogic.kt", i = {0}, l = {458}, m = "invokeSuspend", n = {"pattern"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class ChatStickTopBarServiceLogic$matchAndCombineBadgeText$2 extends SuspendLambda implements Function2<BarDataExtModel, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<String> $badgeText;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ChatStickTopBarServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatStickTopBarServiceLogic$matchAndCombineBadgeText$2(ChatStickTopBarServiceLogic chatStickTopBarServiceLogic, Ref.ObjectRef<String> objectRef, Continuation<? super ChatStickTopBarServiceLogic$matchAndCombineBadgeText$2> continuation) {
        super(2, continuation);
        this.this$0 = chatStickTopBarServiceLogic;
        this.$badgeText = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatStickTopBarServiceLogic$matchAndCombineBadgeText$2 chatStickTopBarServiceLogic$matchAndCombineBadgeText$2 = new ChatStickTopBarServiceLogic$matchAndCombineBadgeText$2(this.this$0, this.$badgeText, continuation);
        chatStickTopBarServiceLogic$matchAndCombineBadgeText$2.L$0 = obj;
        return chatStickTopBarServiceLogic$matchAndCombineBadgeText$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(BarDataExtModel barDataExtModel, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(barDataExtModel, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Regex regex;
        String value;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                regex = (Regex) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            BarDataExtModel barDataExtModel = (BarDataExtModel) this.L$0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\\{\\{");
            sb.append(barDataExtModel.getKey());
            sb.append("\\}\\}");
            regex = new Regex(StringBuilderCache.release(sb));
            int placeHolderType = barDataExtModel.getPlaceHolderType();
            if (placeHolderType != 1) {
                if (placeHolderType != 2) {
                    if (placeHolderType != 3) {
                        if (placeHolderType != 4) {
                            value = barDataExtModel.getValue();
                        } else {
                            value = barDataExtModel.getValue();
                        }
                    } else {
                        value = "";
                    }
                } else {
                    value = barDataExtModel.getValue();
                }
                IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("matchAndCombineBadgeText:");
                sb2.append(value);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                Ref.ObjectRef<String> objectRef = this.$badgeText;
                objectRef.element = regex.replaceFirst(objectRef.element, value);
                return Unit.INSTANCE;
            }
            ChatStickTopBarServiceLogic chatStickTopBarServiceLogic = this.this$0;
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(barDataExtModel.getValue());
            this.L$0 = regex;
            this.label = 1;
            obj = chatStickTopBarServiceLogic.LJIJI(longOrNull, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        value = (String) obj;
        IMModuleTag iMModuleTag2 = IMModuleTag.NewFloatingBar;
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("matchAndCombineBadgeText:");
        sb22.append(value);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb22), null);
        Ref.ObjectRef<String> objectRef2 = this.$badgeText;
        objectRef2.element = regex.replaceFirst(objectRef2.element, value);
        return Unit.INSTANCE;
    }
}
