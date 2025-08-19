package com.ss.android.ugc.aweme.im.contactpicker.repository;

import X.C0FDT;
import X.C0FDV;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.repository.FansRepository$loadData$1$1", f = "FansRepository.kt", i = {}, l = {122, 125}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FansRepository$loadData$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<IMContact> $fansList;
    public final /* synthetic */ boolean $isFirstPage;
    public int label;
    public final /* synthetic */ FansRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FansRepository$loadData$1$1(boolean z, FansRepository fansRepository, List<? extends IMContact> list, Continuation<? super FansRepository$loadData$1$1> continuation) {
        super(2, continuation);
        this.$isFirstPage = z;
        this.this$0 = fansRepository;
        this.$fansList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FansRepository$loadData$1$1(this.$isFirstPage, this.this$0, this.$fansList, continuation);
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
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            if (this.$isFirstPage) {
                ((ArrayList) this.this$0.c).clear();
                ((ArrayList) this.this$0.c).addAll(this.$fansList);
                FansRepository fansRepository = this.this$0;
                MutableStateFlow<C0FDV> mutableStateFlow = fansRepository.d;
                C0FDT c0fdt = new C0FDT(false, CollectionsKt___CollectionsKt.toList(fansRepository.c), this.$fansList, this.this$0.i);
                this.label = 1;
                if (mutableStateFlow.emit(c0fdt, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                ((ArrayList) this.this$0.c).addAll(this.$fansList);
                FansRepository fansRepository2 = this.this$0;
                MutableStateFlow<C0FDV> mutableStateFlow2 = fansRepository2.d;
                C0FDT c0fdt2 = new C0FDT(true, CollectionsKt___CollectionsKt.toList(fansRepository2.c), this.$fansList, this.this$0.i);
                this.label = 2;
                if (mutableStateFlow2.emit(c0fdt2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
