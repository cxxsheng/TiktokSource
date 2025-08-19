package com.ss.android.ugc.aweme.im.contactpicker;

import X.InterfaceC375290Egm;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchBoxBlock$onCreate$1$1", f = "ContactPickerSearchBoxBlock.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ContactPickerSearchBoxBlock$onCreate$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC375290Egm $titleBlockApi;
    public int label;
    public final /* synthetic */ ContactPickerSearchBoxBlock this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactPickerSearchBoxBlock$onCreate$1$1(InterfaceC375290Egm interfaceC375290Egm, ContactPickerSearchBoxBlock contactPickerSearchBoxBlock, Continuation<? super ContactPickerSearchBoxBlock$onCreate$1$1> continuation) {
        super(2, continuation);
        this.$titleBlockApi = interfaceC375290Egm;
        this.this$0 = contactPickerSearchBoxBlock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactPickerSearchBoxBlock$onCreate$1$1(this.$titleBlockApi, this.this$0, continuation);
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
            final ContactPickerSearchBoxBlock contactPickerSearchBoxBlock = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.05Pv
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    if (obj2 == null) {
                        return Unit.INSTANCE;
                    }
                    DmtEditText dmtEditText = contactPickerSearchBoxBlock.w;
                    DmtEditText dmtEditText2 = null;
                    if (dmtEditText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
                        dmtEditText = null;
                    }
                    dmtEditText.setText("");
                    DmtEditText dmtEditText3 = contactPickerSearchBoxBlock.w;
                    if (dmtEditText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
                        dmtEditText3 = null;
                    }
                    dmtEditText3.clearFocus();
                    DmtEditText dmtEditText4 = contactPickerSearchBoxBlock.w;
                    if (dmtEditText4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
                    } else {
                        dmtEditText2 = dmtEditText4;
                    }
                    KeyboardUtils.dismissKeyboard(dmtEditText2);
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
