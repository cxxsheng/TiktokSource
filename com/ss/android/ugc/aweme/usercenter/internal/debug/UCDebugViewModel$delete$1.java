package com.ss.android.ugc.aweme.usercenter.internal.debug;

import X.AbstractC380560EpH;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.debug.UCDebugViewModel$delete$1", f = "UCDebugViewModel.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UCDebugViewModel$delete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AbstractC380560EpH $entity;
    public int label;
    public final /* synthetic */ UCDebugViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UCDebugViewModel$delete$1(UCDebugViewModel uCDebugViewModel, AbstractC380560EpH abstractC380560EpH, Continuation<? super UCDebugViewModel$delete$1> continuation) {
        super(2, continuation);
        this.this$0 = uCDebugViewModel;
        this.$entity = abstractC380560EpH;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UCDebugViewModel$delete$1(this.this$0, this.$entity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.debug.UCDebugViewModel$delete$1$3", f = "UCDebugViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.usercenter.internal.debug.UCDebugViewModel$delete$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<AbstractC380560EpH> $items;
        public final /* synthetic */ List<AbstractC380560EpH> $newAll;
        public int label;
        public final /* synthetic */ UCDebugViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(UCDebugViewModel uCDebugViewModel, List<AbstractC380560EpH> list, List<AbstractC380560EpH> list2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = uCDebugViewModel;
            this.$newAll = list;
            this.$items = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$newAll, this.$items, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                UCDebugViewModel uCDebugViewModel = this.this$0;
                uCDebugViewModel.b.setValue(this.$newAll);
                this.this$0.a.setValue(this.$items);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List arrayList;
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
            this.this$0.c.getStorage().LIZLLL("").LJI(CollectionsKt__CollectionsJVMKt.listOf(this.$entity.getPrimaryKey()), null);
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.this$0.Yk1());
            CollectionsKt__MutableCollectionsKt.removeAll(mutableList, (Function1) new ALambdaS892S0100000_8(this.$entity, 391));
            List<AbstractC380560EpH> value = this.this$0.a.getValue();
            if (value == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
                arrayList = new ArrayList();
            }
            CollectionsKt__MutableCollectionsKt.removeAll(arrayList, (Function1) new ALambdaS892S0100000_8(this.$entity, 392));
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, mutableList, arrayList, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
