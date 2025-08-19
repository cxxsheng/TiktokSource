package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base;

import X.C1740240vHH;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage$initSendDeleteLayout$1$3", f = "AbsEmoticonPage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AbsEmoticonPage$initSendDeleteLayout$1$3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1740240vHH $this_run;
    public /* synthetic */ boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsEmoticonPage$initSendDeleteLayout$1$3(C1740240vHH c1740240vHH, Continuation<? super AbsEmoticonPage$initSendDeleteLayout$1$3> continuation) {
        super(2, continuation);
        this.$this_run = c1740240vHH;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AbsEmoticonPage$initSendDeleteLayout$1$3 absEmoticonPage$initSendDeleteLayout$1$3 = new AbsEmoticonPage$initSendDeleteLayout$1$3(this.$this_run, continuation);
        absEmoticonPage$initSendDeleteLayout$1$3.Z$0 = ((Boolean) obj).booleanValue();
        return absEmoticonPage$initSendDeleteLayout$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$this_run.LIZJ(this.Z$0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
