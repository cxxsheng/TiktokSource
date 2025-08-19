package com.bytedance.kmp.shopping.live.pop_card.opt;

import X.C1F8P;
import androidx.core.view.MotionEventCompat;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene;
import com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardResponse;
import com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository;
import com.bytedance.kmp.shopping.live.room.LiveRoomInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.opt.PopCardPreloadUtils$preloadCardEnter$1", f = "PopCardPreloadUtils.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PopCardPreloadUtils$preloadCardEnter$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PopCardResponse>, Object> {
    public int label;
    public final /* synthetic */ PopCardPreloadUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopCardPreloadUtils$preloadCardEnter$1(PopCardPreloadUtils popCardPreloadUtils, Continuation<? super PopCardPreloadUtils$preloadCardEnter$1> continuation) {
        super(2, continuation);
        this.this$0 = popCardPreloadUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopCardPreloadUtils$preloadCardEnter$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PopCardResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            this.this$0.LJ = C1F8P.LIZ().LIZIZ();
            PopCardPreloadUtils popCardPreloadUtils = this.this$0;
            PopCardRepository popCardRepository = popCardPreloadUtils.LIZIZ;
            LiveRoomInfo liveRoomInfo = popCardPreloadUtils.LIZ;
            CardScene cardScene = CardScene.ENTER_ROOM;
            this.label = 1;
            obj = popCardRepository.LIZ(liveRoomInfo, cardScene, null, null, null, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.LJFF = C1F8P.LIZ().LIZIZ();
        return obj;
    }
}
