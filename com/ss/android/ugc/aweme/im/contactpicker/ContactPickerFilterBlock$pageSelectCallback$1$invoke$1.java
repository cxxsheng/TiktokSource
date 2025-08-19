package com.ss.android.ugc.aweme.im.contactpicker;

import X.C383870Euc;
import X.InterfaceC375920Ehn;
import androidx.core.view.MotionEventCompat;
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
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerFilterBlock$pageSelectCallback$1$invoke$1", f = "ContactPickerFilterBlock.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_6}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ContactPickerFilterBlock$pageSelectCallback$1$invoke$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C383870Euc $page;
    public int label;
    public final /* synthetic */ ContactPickerFilterBlock this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactPickerFilterBlock$pageSelectCallback$1$invoke$1(ContactPickerFilterBlock contactPickerFilterBlock, C383870Euc c383870Euc, Continuation<? super ContactPickerFilterBlock$pageSelectCallback$1$invoke$1> continuation) {
        super(2, continuation);
        this.this$0 = contactPickerFilterBlock;
        this.$page = c383870Euc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactPickerFilterBlock$pageSelectCallback$1$invoke$1(this.this$0, this.$page, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC375920Ehn interfaceC375920Ehn;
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
            if (!Intrinsics.areEqual(this.this$0.u.getValue(), this.$page) && (interfaceC375920Ehn = this.this$0.f10568t.LIZIZ) != null) {
                interfaceC375920Ehn.LIZ(this.$page, true);
            }
            MutableStateFlow<C383870Euc> mutableStateFlow = this.this$0.u;
            C383870Euc c383870Euc = this.$page;
            this.label = 1;
            if (mutableStateFlow.emit(c383870Euc, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
