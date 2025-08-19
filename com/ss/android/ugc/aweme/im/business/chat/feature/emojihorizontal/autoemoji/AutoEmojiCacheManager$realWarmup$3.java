package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import X.C551910Ldy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiCacheManager$realWarmup$3", f = "AutoEmojiCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AutoEmojiCacheManager$realWarmup$3 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Integer $chatType;
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ boolean $needEffect;
    public final /* synthetic */ int $queryIndex;
    public final /* synthetic */ String $source;
    public final /* synthetic */ String $targetUid;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AutoEmojiCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoEmojiCacheManager$realWarmup$3(String str, String str2, String str3, int i, AutoEmojiCacheManager autoEmojiCacheManager, Integer num, boolean z, Continuation<? super AutoEmojiCacheManager$realWarmup$3> continuation) {
        super(2, continuation);
        this.$source = str;
        this.$targetUid = str2;
        this.$conversationId = str3;
        this.$queryIndex = i;
        this.this$0 = autoEmojiCacheManager;
        this.$chatType = num;
        this.$needEffect = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AutoEmojiCacheManager$realWarmup$3 autoEmojiCacheManager$realWarmup$3 = new AutoEmojiCacheManager$realWarmup$3(this.$source, this.$targetUid, this.$conversationId, this.$queryIndex, this.this$0, this.$chatType, this.$needEffect, continuation);
        autoEmojiCacheManager$realWarmup$3.L$0 = obj;
        return autoEmojiCacheManager$realWarmup$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            if (str.length() > 0) {
                this.this$0.LJIIIIZZ(new C551910Ldy(str, this.$source, this.$targetUid, this.$conversationId, this.$queryIndex), this.$chatType, this.$needEffect);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
