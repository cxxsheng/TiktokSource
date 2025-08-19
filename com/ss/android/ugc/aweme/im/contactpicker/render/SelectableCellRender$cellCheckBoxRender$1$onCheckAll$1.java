package com.ss.android.ugc.aweme.im.contactpicker.render;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.Iterator;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$cellCheckBoxRender$1$onCheckAll$1", f = "SelectableCellRender.kt", i = {}, l = {100, 102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SelectableCellRender$cellCheckBoxRender$1$onCheckAll$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<IMContact> $changedList;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ SelectableCellRender$cellCheckBoxRender$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SelectableCellRender$cellCheckBoxRender$1$onCheckAll$1(List<? extends IMContact> list, SelectableCellRender$cellCheckBoxRender$1 selectableCellRender$cellCheckBoxRender$1, Continuation<? super SelectableCellRender$cellCheckBoxRender$1$onCheckAll$1> continuation) {
        super(2, continuation);
        this.$changedList = list;
        this.this$0 = selectableCellRender$cellCheckBoxRender$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelectableCellRender$cellCheckBoxRender$1$onCheckAll$1(this.$changedList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SelectableCellRender$cellCheckBoxRender$1 selectableCellRender$cellCheckBoxRender$1;
        Iterator it;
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
            it = (Iterator) this.L$1;
            selectableCellRender$cellCheckBoxRender$1 = (SelectableCellRender$cellCheckBoxRender$1) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            List<IMContact> list = this.$changedList;
            selectableCellRender$cellCheckBoxRender$1 = this.this$0;
            it = list.iterator();
        }
        while (it.hasNext()) {
            IMContact iMContact = (IMContact) it.next();
            MutableSharedFlow<String> mutableSharedFlow = selectableCellRender$cellCheckBoxRender$1.LIZ;
            String singleId = iMContact.getSingleId();
            Intrinsics.checkNotNullExpressionValue(singleId, "getSingleId(...)");
            this.L$0 = selectableCellRender$cellCheckBoxRender$1;
            this.L$1 = it;
            this.label = 1;
            if (mutableSharedFlow.emit(singleId, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        SelectableCellRender$cellCheckBoxRender$1 selectableCellRender$cellCheckBoxRender$12 = this.this$0;
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        FlowCollector flowCollector = selectableCellRender$cellCheckBoxRender$12.LIZIZ;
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
