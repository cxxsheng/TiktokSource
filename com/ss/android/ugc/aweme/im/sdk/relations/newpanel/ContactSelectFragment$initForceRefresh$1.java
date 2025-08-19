package com.ss.android.ugc.aweme.im.sdk.relations.newpanel;

import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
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
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment$initForceRefresh$1", f = "ContactSelectFragment.kt", i = {}, l = {1539}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class ContactSelectFragment$initForceRefresh$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ContactSelectFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactSelectFragment$initForceRefresh$1(ContactSelectFragment contactSelectFragment, Continuation<? super ContactSelectFragment$initForceRefresh$1> continuation) {
        super(2, continuation);
        this.this$0 = contactSelectFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactSelectFragment$initForceRefresh$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ListParams listParams;
        SharedFlow<String> sharedFlow;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            final ContactSelectFragment contactSelectFragment = this.this$0;
            ContactParams contactParams = contactSelectFragment.r;
            if (contactParams != null && (listParams = contactParams.LJIIIZ) != null && (sharedFlow = listParams.LJJIIZI) != null) {
                FlowCollector<? super String> flowCollector = new FlowCollector() { // from class: X.0xtO
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        contactSelectFragment.aW(true);
                        ContactSelectListViewModel contactSelectListViewModel = contactSelectFragment.Q;
                        if (contactSelectListViewModel != null) {
                            contactSelectListViewModel.ql1(true, "init_force");
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        throw new KotlinNothingValueException();
    }
}
