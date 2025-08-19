package com.ss.android.ugc.aweme.mate.matelist.list.simplesort;

import X.C370790EYw;
import X.C370820EYz;
import X.InterfaceC370710EYo;
import X.InterfaceC375120EgV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM$setCurrentSlideIndexEntryFlow$1$1$1", f = "MateListSimpleSortVM.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateListSimpleSortVM$setCurrentSlideIndexEntryFlow$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<InterfaceC375120EgV> $currentDisplayList;
    public final /* synthetic */ C370820EYz $selectedEntity;
    public int label;
    public final /* synthetic */ MateListSimpleSortVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MateListSimpleSortVM$setCurrentSlideIndexEntryFlow$1$1$1(List<? extends InterfaceC375120EgV> list, C370820EYz c370820EYz, MateListSimpleSortVM mateListSimpleSortVM, Continuation<? super MateListSimpleSortVM$setCurrentSlideIndexEntryFlow$1$1$1> continuation) {
        super(2, continuation);
        this.$currentDisplayList = list;
        this.$selectedEntity = c370820EYz;
        this.this$0 = mateListSimpleSortVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateListSimpleSortVM$setCurrentSlideIndexEntryFlow$1$1$1(this.$currentDisplayList, this.$selectedEntity, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM$setCurrentSlideIndexEntryFlow$1$1$1$1", f = "MateListSimpleSortVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.mate.matelist.list.simplesort.MateListSimpleSortVM$setCurrentSlideIndexEntryFlow$1$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $index;
        public int label;
        public final /* synthetic */ MateListSimpleSortVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MateListSimpleSortVM mateListSimpleSortVM, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = mateListSimpleSortVM;
            this.$index = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$index, continuation);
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
                InterfaceC370710EYo interfaceC370710EYo = this.this$0.d;
                if (interfaceC370710EYo != null) {
                    interfaceC370710EYo.hC0(this.$index);
                    return Unit.INSTANCE;
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            int size = this.$currentDisplayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (Intrinsics.areEqual(C370790EYw.LIZ(this.$currentDisplayList.get(i2)), this.$selectedEntity)) {
                    SocialLog socialLog = SocialLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setCurrentSlideIndexEntryFlow_");
                    sb.append(this.$selectedEntity.LIZ);
                    sb.append("_scroll_to_index_");
                    sb.append(i2);
                    socialLog.LIZLLL("mate_list_sort", StringBuilderCache.release(sb));
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, i2, null);
                    this.label = 1;
                    if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
