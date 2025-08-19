package com.ss.android.ugc.aweme.im.contactpicker;

import X.C375160EgZ;
import android.view.View;
import android.widget.TextView;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerTitleBlock$onCreate$4$1", f = "ContactPickerTitleBlock.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ContactPickerTitleBlock$onCreate$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ StateFlow<C375160EgZ> $styleState;
    public int label;
    public final /* synthetic */ ContactPickerTitleBlock this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactPickerTitleBlock$onCreate$4$1(StateFlow<C375160EgZ> stateFlow, ContactPickerTitleBlock contactPickerTitleBlock, Continuation<? super ContactPickerTitleBlock$onCreate$4$1> continuation) {
        super(2, continuation);
        this.$styleState = stateFlow;
        this.this$0 = contactPickerTitleBlock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactPickerTitleBlock$onCreate$4$1(this.$styleState, this.this$0, continuation);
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
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            StateFlow<C375160EgZ> stateFlow = this.$styleState;
            final ContactPickerTitleBlock contactPickerTitleBlock = this.this$0;
            FlowCollector<? super C375160EgZ> flowCollector = new FlowCollector() { // from class: X.0EgY
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    float f;
                    C375160EgZ c375160EgZ = (C375160EgZ) obj2;
                    ((TextView) contactPickerTitleBlock.A.getValue()).setText(c375160EgZ.LIZ);
                    ((TextView) contactPickerTitleBlock.A.getValue()).setEnabled(c375160EgZ.LIZIZ);
                    View view = (View) contactPickerTitleBlock.A.getValue();
                    if (c375160EgZ.LIZIZ) {
                        f = 1.0f;
                    } else {
                        f = 0.34f;
                    }
                    view.setAlpha(f);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
