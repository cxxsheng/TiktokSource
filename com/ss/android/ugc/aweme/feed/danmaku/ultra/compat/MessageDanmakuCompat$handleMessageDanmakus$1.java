package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C0XAI;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.model.DanmakuParam;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.MessageDanmakuCompat$handleMessageDanmakus$1", f = "MessageDanmakuCompat.kt", i = {}, l = {GsonReflectExperiment.GSON_REDEX_CACHE_NEED}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MessageDanmakuCompat$handleMessageDanmakus$1 extends SuspendLambda implements Function1<Continuation<? super List<? extends DanmakuStruct>>, Object> {
    public final /* synthetic */ DanmakuConfig $danmakuConfig;
    public final /* synthetic */ DanmakuParam $messageDanmaku;
    public final /* synthetic */ C0XAI $model;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageDanmakuCompat$handleMessageDanmakus$1(DanmakuParam danmakuParam, C0XAI c0xai, DanmakuConfig danmakuConfig, Continuation<? super MessageDanmakuCompat$handleMessageDanmakus$1> continuation) {
        super(1, continuation);
        this.$messageDanmaku = danmakuParam;
        this.$model = c0xai;
        this.$danmakuConfig = danmakuConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MessageDanmakuCompat$handleMessageDanmakus$1(this.$messageDanmaku, this.$model, this.$danmakuConfig, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends DanmakuStruct>> continuation) {
        return invoke2((Continuation<? super List<DanmakuStruct>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<DanmakuStruct>> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            DanmakuParam danmakuParam = this.$messageDanmaku;
            C0XAI c0xai = this.$model;
            DanmakuConfig danmakuConfig = this.$danmakuConfig;
            this.label = 1;
            obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new MessageDanmakuCompat$handleMessageDanmakus$3(danmakuConfig, c0xai, danmakuParam, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
