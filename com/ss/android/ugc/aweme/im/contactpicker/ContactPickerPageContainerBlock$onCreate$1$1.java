package com.ss.android.ugc.aweme.im.contactpicker;

import X.InterfaceC375290Egm;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerPageBlock;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerPageContainerBlock;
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
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerPageContainerBlock$onCreate$1$1", f = "ContactPickerPageContainerBlock.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_2}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ContactPickerPageContainerBlock$onCreate$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC375290Egm $titleBlockApi;
    public int label;
    public final /* synthetic */ ContactPickerPageContainerBlock this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactPickerPageContainerBlock$onCreate$1$1(InterfaceC375290Egm interfaceC375290Egm, ContactPickerPageContainerBlock contactPickerPageContainerBlock, Continuation<? super ContactPickerPageContainerBlock$onCreate$1$1> continuation) {
        super(2, continuation);
        this.$titleBlockApi = interfaceC375290Egm;
        this.this$0 = contactPickerPageContainerBlock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactPickerPageContainerBlock$onCreate$1$1(this.$titleBlockApi, this.this$0, continuation);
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
            MutableStateFlow mutableStateFlowLIZ = this.$titleBlockApi.LIZ();
            final ContactPickerPageContainerBlock contactPickerPageContainerBlock = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0FDO
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    View viewLJIILJJIL;
                    InterfaceC390660FDh interfaceC390660FDh = (InterfaceC390660FDh) obj2;
                    if (interfaceC390660FDh == null) {
                        return Unit.INSTANCE;
                    }
                    ContactPickerPageContainerBlock contactPickerPageContainerBlock2 = contactPickerPageContainerBlock;
                    int iIndexOf = contactPickerPageContainerBlock2.v.indexOf(interfaceC390660FDh);
                    for (ContactPickerPageBlock contactPickerPageBlock : contactPickerPageContainerBlock2.w) {
                        if (contactPickerPageBlock != null && (viewLJIILJJIL = contactPickerPageBlock.LJIILJJIL()) != null) {
                            viewLJIILJJIL.setVisibility(4);
                        }
                    }
                    ContactPickerPageBlock contactPickerPageBlock2 = contactPickerPageContainerBlock2.w[iIndexOf];
                    if (contactPickerPageBlock2 == null) {
                        contactPickerPageBlock2 = new ContactPickerPageBlock(interfaceC390660FDh, contactPickerPageContainerBlock2.u);
                        contactPickerPageContainerBlock2.LJJIIJZLJL(contactPickerPageBlock2, new FrameLayout.LayoutParams(-1, -1), true);
                        contactPickerPageContainerBlock2.w[iIndexOf] = contactPickerPageBlock2;
                    }
                    contactPickerPageBlock2.LJIILJJIL().setVisibility(0);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableStateFlowLIZ.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
