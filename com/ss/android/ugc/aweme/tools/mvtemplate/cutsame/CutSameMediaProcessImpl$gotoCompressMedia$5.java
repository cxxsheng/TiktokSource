package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame;

import X.C1377760lqd;
import X.C708690RkG;
import X.InterfaceC1099230ebO;
import com.ss.android.ugc.cut_ui.CutSource;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameMediaProcessImpl$gotoCompressMedia$5", f = "CutSameMediaProcessImpl.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class CutSameMediaProcessImpl$gotoCompressMedia$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CutSource $cutSource;
    public final /* synthetic */ String $md5;
    public int label;
    public final /* synthetic */ C708690RkG this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutSameMediaProcessImpl$gotoCompressMedia$5(C708690RkG c708690RkG, CutSource cutSource, String str, Continuation<? super CutSameMediaProcessImpl$gotoCompressMedia$5> continuation) {
        super(2, continuation);
        this.this$0 = c708690RkG;
        this.$cutSource = cutSource;
        this.$md5 = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CutSameMediaProcessImpl$gotoCompressMedia$5(this.this$0, this.$cutSource, this.$md5, continuation);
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
            C1377760lqd c1377760lqd = new C1377760lqd(this.this$0.a);
            this.label = 1;
            obj = c1377760lqd.LIZJ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        InterfaceC1099230ebO interfaceC1099230ebO = (InterfaceC1099230ebO) obj;
        if (interfaceC1099230ebO != null) {
            interfaceC1099230ebO.LLFII(this.$cutSource, this.$md5).LLJJI();
        }
        return Unit.INSTANCE;
    }
}
