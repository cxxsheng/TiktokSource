package com.ss.android.ugc.aweme.im.contactpicker;

import X.InterfaceC390660FDh;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerTitleBlock$onSelectPage$1", f = "ContactPickerTitleBlock.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ContactPickerTitleBlock$onSelectPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC390660FDh $page;
    public int label;
    public final /* synthetic */ ContactPickerTitleBlock this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactPickerTitleBlock$onSelectPage$1(ContactPickerTitleBlock contactPickerTitleBlock, InterfaceC390660FDh interfaceC390660FDh, Continuation<? super ContactPickerTitleBlock$onSelectPage$1> continuation) {
        super(2, continuation);
        this.this$0 = contactPickerTitleBlock;
        this.$page = interfaceC390660FDh;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactPickerTitleBlock$onSelectPage$1(this.this$0, this.$page, continuation);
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
            MutableStateFlow<InterfaceC390660FDh> mutableStateFlow = this.this$0.u;
            InterfaceC390660FDh interfaceC390660FDh = this.$page;
            this.label = 1;
            if (mutableStateFlow.emit(interfaceC390660FDh, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
