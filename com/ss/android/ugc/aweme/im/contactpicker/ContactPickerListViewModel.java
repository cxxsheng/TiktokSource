package com.ss.android.ugc.aweme.im.contactpicker;

import X.C0FDV;
import X.C375970Ehs;
import X.C383870Euc;
import X.InterfaceC375460Eh3;
import X.InterfaceC375940Ehp;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class ContactPickerListViewModel implements CoroutineScope {
    public final C375970Ehs a;
    public final CoroutineContext b;
    public final InterfaceC375460Eh3 c;
    public final MutableStateFlow<C0FDV> d;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b;
    }

    public final void ni0() {
        IMLog2.LJIIJ(IMModuleTag.CONTACT_PICKER, "ContactPickerListViewModel, loadFirstPage", null);
        InterfaceC375940Ehp interfaceC375940Ehp = this.a.LJ;
        if (interfaceC375940Ehp != null) {
            interfaceC375940Ehp.LJFF(new ALambdaS839S0100000_8(this, 170));
        } else {
            this.c.ni0();
        }
    }

    public final boolean hasMore() {
        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactPickerListViewModel, hasMore: ");
        sb.append(this.c.hasMore());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return this.c.hasMore();
    }

    public final boolean isLoading() {
        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactPickerListViewModel, isLoading: ");
        sb.append(this.c.isLoading());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return this.c.isLoading();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerListViewModel$1", f = "ContactPickerListViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_2}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerListViewModel$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactPickerListViewModel.this.new AnonymousClass1(continuation);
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
                StateFlow<C0FDV> stateFlowLh1 = ContactPickerListViewModel.this.c.Lh1();
                final ContactPickerListViewModel contactPickerListViewModel = ContactPickerListViewModel.this;
                FlowCollector<? super C0FDV> flowCollector = new FlowCollector() { // from class: X.08xK
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ContactPickerListViewModel, onContactLoadResult: ");
                        sb.append(obj2);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        Object objEmit = contactPickerListViewModel.d.emit(obj2, continuation);
                        if (objEmit != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return Unit.INSTANCE;
                        }
                        return objEmit;
                    }
                };
                this.label = 1;
                if (stateFlowLh1.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    public ContactPickerListViewModel(C383870Euc page, C375970Ehs listConfig) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(listConfig, "listConfig");
        this.a = listConfig;
        this.b = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        this.c = page.LIZJ;
        this.d = StateFlowKt.MutableStateFlow(null);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }
}
