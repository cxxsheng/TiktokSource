package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import X.C1754620veT;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABAutoEmojiCacheSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiCacheManager$tryWarmup$1", f = "AutoEmojiCacheManager.kt", i = {}, l = {524, 534}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AutoEmojiCacheManager$tryWarmup$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isNeedEffect;
    public final /* synthetic */ SessionInfo $sessionInfo;
    public int label;
    public final /* synthetic */ AutoEmojiCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoEmojiCacheManager$tryWarmup$1(SessionInfo sessionInfo, AutoEmojiCacheManager autoEmojiCacheManager, boolean z, Continuation<? super AutoEmojiCacheManager$tryWarmup$1> continuation) {
        super(2, continuation);
        this.$sessionInfo = sessionInfo;
        this.this$0 = autoEmojiCacheManager;
        this.$isNeedEffect = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoEmojiCacheManager$tryWarmup$1(this.$sessionInfo, this.this$0, this.$isNeedEffect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strValueOf;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            long j = ABAutoEmojiCacheSetting.LIZJ;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        IMLog.LIZIZ("AutoEmojiCache", "tryWarmup data execute");
        SessionInfo sessionInfo = this.$sessionInfo;
        if (sessionInfo == null) {
            return Unit.INSTANCE;
        }
        String conversationId = sessionInfo.getConversationId();
        if (sessionInfo.isSingleChat()) {
            strValueOf = String.valueOf(C1754620veT.LJ(conversationId));
        } else {
            strValueOf = "0";
        }
        AutoEmojiCacheManager autoEmojiCacheManager = this.this$0;
        Integer numBoxInt = Boxing.boxInt(this.$sessionInfo.getChatType());
        boolean z = this.$isNeedEffect;
        this.label = 2;
        autoEmojiCacheManager.getClass();
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.m3542catch(FlowKt.onEach(FlowKt.flow(new AutoEmojiCacheManager$realWarmup$2(autoEmojiCacheManager, null)), new AutoEmojiCacheManager$realWarmup$3("warmup", strValueOf, conversationId, 0, autoEmojiCacheManager, numBoxInt, z, null)), new AutoEmojiCacheManager$realWarmup$4(null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), autoEmojiCacheManager.LIZ);
        if (Unit.INSTANCE == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
