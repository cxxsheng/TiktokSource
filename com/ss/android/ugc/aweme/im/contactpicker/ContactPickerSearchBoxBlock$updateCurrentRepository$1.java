package com.ss.android.ugc.aweme.im.contactpicker;

import X.InterfaceC375460Eh3;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchBoxBlock;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchBoxBlock$updateCurrentRepository$1", f = "ContactPickerSearchBoxBlock.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ContactPickerSearchBoxBlock$updateCurrentRepository$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC375460Eh3 $repository;
    public int label;
    public final /* synthetic */ ContactPickerSearchBoxBlock this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactPickerSearchBoxBlock$updateCurrentRepository$1(ContactPickerSearchBoxBlock contactPickerSearchBoxBlock, InterfaceC375460Eh3 interfaceC375460Eh3, Continuation<? super ContactPickerSearchBoxBlock$updateCurrentRepository$1> continuation) {
        super(2, continuation);
        this.this$0 = contactPickerSearchBoxBlock;
        this.$repository = interfaceC375460Eh3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactPickerSearchBoxBlock$updateCurrentRepository$1(this.this$0, this.$repository, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchBoxBlock$updateCurrentRepository$1$1", f = "ContactPickerSearchBoxBlock.kt", i = {}, l = {186}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchBoxBlock$updateCurrentRepository$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC375460Eh3 $repository;
        public int label;
        public final /* synthetic */ ContactPickerSearchBoxBlock this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC375460Eh3 interfaceC375460Eh3, ContactPickerSearchBoxBlock contactPickerSearchBoxBlock, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$repository = interfaceC375460Eh3;
            this.this$0 = contactPickerSearchBoxBlock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$repository, this.this$0, continuation);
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
                MutableStateFlow mutableStateFlowWX = this.$repository.WX();
                final ContactPickerSearchBoxBlock contactPickerSearchBoxBlock = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0Egn
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        C375310Ego c375310Ego = (C375310Ego) obj2;
                        if (c375310Ego != null && c375310Ego.LIZIZ != null && Intrinsics.areEqual(c375310Ego.LIZIZ, contactPickerSearchBoxBlock.B)) {
                            if (c375310Ego.LIZ.isEmpty()) {
                                Object objEmit = contactPickerSearchBoxBlock.f10570t.emit(C375320Egp.LIZ, continuation);
                                if (objEmit != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    return Unit.INSTANCE;
                                }
                                return objEmit;
                            }
                            ContactPickerSearchBoxBlock contactPickerSearchBoxBlock2 = contactPickerSearchBoxBlock;
                            MutableStateFlow<InterfaceC375350Egs> mutableStateFlow = contactPickerSearchBoxBlock2.f10570t;
                            String str = contactPickerSearchBoxBlock2.B;
                            if (str == null) {
                                str = "";
                            }
                            Object objEmit2 = mutableStateFlow.emit(new C375330Egq(str, c375310Ego.LIZ), continuation);
                            if (objEmit2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objEmit2;
                            }
                            return Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableStateFlowWX.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.z = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
            ContactPickerSearchBoxBlock contactPickerSearchBoxBlock = this.this$0;
            CoroutineScope coroutineScope = contactPickerSearchBoxBlock.z;
            if (coroutineScope != null) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$repository, contactPickerSearchBoxBlock, null), 3, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
