package com.ss.android.ugc.aweme.feed.long_press_panel.utils;

import X.C1072280dtv;
import X.C1090930eO0;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelItemDetector$onExpandableModuleExpanded$1", f = "LongPressPanelItemDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class LongPressPanelItemDetector$onExpandableModuleExpanded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LongPressPanelAbsModule $lppModule;
    public int label;
    public final /* synthetic */ LongPressPanelItemDetector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressPanelItemDetector$onExpandableModuleExpanded$1(LongPressPanelAbsModule longPressPanelAbsModule, LongPressPanelItemDetector longPressPanelItemDetector, Continuation<? super LongPressPanelItemDetector$onExpandableModuleExpanded$1> continuation) {
        super(2, continuation);
        this.$lppModule = longPressPanelAbsModule;
        this.this$0 = longPressPanelItemDetector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongPressPanelItemDetector$onExpandableModuleExpanded$1(this.$lppModule, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1072280dtv.LIZJ(this.$lppModule.LJIL(), C1090930eO0.LJFF(this.$lppModule), false, this.$lppModule.LJIIZILJ(this.this$0.c));
            LongPressPanelItemDetector longPressPanelItemDetector = this.this$0;
            LongPressPanelAbsModule longPressPanelAbsModule = this.$lppModule;
            String str = longPressPanelAbsModule.f;
            AFLambdaS382S0000000_24 aFLambdaS382S0000000_24 = AFLambdaS382S0000000_24.get$arr$(83);
            longPressPanelAbsModule.LJJ().toString();
            longPressPanelItemDetector.getClass();
            ((Boolean) aFLambdaS382S0000000_24.invoke(str)).booleanValue();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
