package com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.viewmodel;

import X.C109X;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.viewmodel.PadChildrenV2ViewModel$catchLaunch$1", f = "PadChildrenV2ViewModel.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PadChildrenV2ViewModel$catchLaunch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
    public final /* synthetic */ int $index;
    public int label;
    public final /* synthetic */ PadChildrenV2ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PadChildrenV2ViewModel$catchLaunch$1(PadChildrenV2ViewModel padChildrenV2ViewModel, int i, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super PadChildrenV2ViewModel$catchLaunch$1> continuation) {
        super(2, continuation);
        this.this$0 = padChildrenV2ViewModel;
        this.$index = i;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadChildrenV2ViewModel$catchLaunch$1(this.this$0, this.$index, this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.f.set(this.$index, Boxing.boxBoolean(true));
                    Function1<Continuation<? super Unit>, Object> function1 = this.$block;
                    this.label = 1;
                    if (function1.invoke(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.chi.sky.vie1.PadChildrenV2ViewModel$catchLaunch$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message != null) {
                    C109X.LIZIZ("PadChildrenV2ViewModel", message);
                }
            }
            this.this$0.f.set(this.$index, Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0.f.set(this.$index, Boxing.boxBoolean(false));
            throw th;
        }
    }
}
