package com.ss.android.ugc.aweme.im.contactpicker.render;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$cellCheckBoxRender$1$onCheckChange$1", f = "SelectableCellRender.kt", i = {}, l = {72, 73}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SelectableCellRender$cellCheckBoxRender$1$onCheckChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IMContact $contact;
    public int label;
    public final /* synthetic */ SelectableCellRender$cellCheckBoxRender$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectableCellRender$cellCheckBoxRender$1$onCheckChange$1(SelectableCellRender$cellCheckBoxRender$1 selectableCellRender$cellCheckBoxRender$1, IMContact iMContact, Continuation<? super SelectableCellRender$cellCheckBoxRender$1$onCheckChange$1> continuation) {
        super(2, continuation);
        this.this$0 = selectableCellRender$cellCheckBoxRender$1;
        this.$contact = iMContact;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelectableCellRender$cellCheckBoxRender$1$onCheckChange$1(this.this$0, this.$contact, continuation);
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
            MutableSharedFlow<String> mutableSharedFlow = this.this$0.LIZ;
            String singleId = this.$contact.getSingleId();
            Intrinsics.checkNotNullExpressionValue(singleId, "getSingleId(...)");
            this.label = 1;
            if (mutableSharedFlow.emit(singleId, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        SelectableCellRender$cellCheckBoxRender$1 selectableCellRender$cellCheckBoxRender$1 = this.this$0;
        this.label = 2;
        FlowCollector flowCollector = selectableCellRender$cellCheckBoxRender$1.LIZIZ;
        Object obj2 = Unit.INSTANCE;
        Object objEmit = flowCollector.emit(obj2, this);
        if (objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            obj2 = objEmit;
        }
        if (obj2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
