package com.ss.android.ugc.aweme.lvideo.theater.repository;

import X.C09I5;
import X.C09I9;
import X.C09IA;
import X.InterfaceC2383809Fp;
import com.ss.android.ugc.aweme.lvideo.theater.model.PageEntityType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageRepository$data$1", f = "LVTheaterPageRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTheaterPageRepository$data$1 extends SuspendLambda implements Function3<C09I5<? extends List<? extends InterfaceC2383809Fp>>, C09I5<? extends List<? extends InterfaceC2383809Fp>>, Continuation<? super C09I5<? extends List<? extends InterfaceC2383809Fp>>>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;
    public final /* synthetic */ LVTheaterPageRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTheaterPageRepository$data$1(LVTheaterPageRepository lVTheaterPageRepository, Continuation<? super LVTheaterPageRepository$data$1> continuation) {
        super(3, continuation);
        this.this$0 = lVTheaterPageRepository;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(C09I5<? extends List<? extends InterfaceC2383809Fp>> c09i5, C09I5<? extends List<? extends InterfaceC2383809Fp>> c09i52, Continuation<? super C09I5<? extends List<? extends InterfaceC2383809Fp>>> continuation) {
        LVTheaterPageRepository$data$1 lVTheaterPageRepository$data$1 = new LVTheaterPageRepository$data$1(this.this$0, continuation);
        lVTheaterPageRepository$data$1.L$0 = c09i5;
        lVTheaterPageRepository$data$1.L$1 = c09i52;
        return lVTheaterPageRepository$data$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C09I5 c09i5 = (C09I5) this.L$0;
            C09I5 c09i52 = (C09I5) this.L$1;
            if (c09i5 instanceof C09I9) {
                C09I9 c09i9 = (C09I9) c09i5;
                if (((List) c09i9.LIZIZ).isEmpty()) {
                    return new C09IA(new EntityEmptyError());
                }
                LVTheaterPageRepository lVTheaterPageRepository = this.this$0;
                if (lVTheaterPageRepository.LJIILJJIL != PageEntityType.Channel || lVTheaterPageRepository.LIZJ.LIZLLL || !(c09i52 instanceof C09I9)) {
                    return c09i9;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((Collection) c09i9.LIZIZ);
                arrayList.addAll((Collection) ((C09I9) c09i52).LIZIZ);
                return new C09I9(arrayList);
            }
            return c09i5;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
