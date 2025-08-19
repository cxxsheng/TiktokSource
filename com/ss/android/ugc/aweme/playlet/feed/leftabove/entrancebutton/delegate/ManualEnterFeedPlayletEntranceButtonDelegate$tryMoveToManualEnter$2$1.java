package com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate;

import X.C1101460eez;
import com.ss.ugc.aweme.EntertainmentButtonSwitchConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate.ManualEnterFeedPlayletEntranceButtonDelegate$tryMoveToManualEnter$2$1", f = "ManualEnterFeedPlayletEntranceButtonDelegate.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class ManualEnterFeedPlayletEntranceButtonDelegate$tryMoveToManualEnter$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ EntertainmentButtonSwitchConfig $it;
    public int label;
    public final /* synthetic */ ManualEnterFeedPlayletEntranceButtonDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManualEnterFeedPlayletEntranceButtonDelegate$tryMoveToManualEnter$2$1(ManualEnterFeedPlayletEntranceButtonDelegate manualEnterFeedPlayletEntranceButtonDelegate, EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig, Continuation<? super ManualEnterFeedPlayletEntranceButtonDelegate$tryMoveToManualEnter$2$1> continuation) {
        super(2, continuation);
        this.this$0 = manualEnterFeedPlayletEntranceButtonDelegate;
        this.$it = entertainmentButtonSwitchConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ManualEnterFeedPlayletEntranceButtonDelegate$tryMoveToManualEnter$2$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            ManualEnterFeedPlayletEntranceButtonDelegate manualEnterFeedPlayletEntranceButtonDelegate = this.this$0;
            MutableSharedFlow<C1101460eez> mutableSharedFlow = manualEnterFeedPlayletEntranceButtonDelegate.LIZ;
            EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig = this.$it;
            String str = entertainmentButtonSwitchConfig.text;
            if (str == null) {
                str = "点击看全集";
            }
            String str2 = entertainmentButtonSwitchConfig.richText;
            if (str2 == null) {
                str2 = "";
            }
            C1101460eez c1101460eez = new C1101460eez(str, str2, (Function0) new ALambdaS550S0200000_25(manualEnterFeedPlayletEntranceButtonDelegate, entertainmentButtonSwitchConfig, 42), 8);
            this.label = 1;
            if (mutableSharedFlow.emit(c1101460eez, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
