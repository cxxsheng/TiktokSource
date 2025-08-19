package com.ss.android.ugc.aweme.im.picker.data.repository;

import X.C0LU6;
import X.C0LU8;
import X.C0LUA;
import X.C1842120xvb;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$load$2", f = "SegmentRepository.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SegmentRepository$load$2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends List<? extends C1842120xvb>>>, Object> {
    public final /* synthetic */ boolean $isPageLoadingMore;
    public final /* synthetic */ boolean $isSegmentLoadingMore;
    public final /* synthetic */ int $pageSize;
    public int label;
    public final /* synthetic */ SegmentRepository<DataType> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentRepository$load$2(SegmentRepository<DataType> segmentRepository, boolean z, boolean z2, int i, Continuation<? super SegmentRepository$load$2> continuation) {
        super(1, continuation);
        this.this$0 = segmentRepository;
        this.$isPageLoadingMore = z;
        this.$isSegmentLoadingMore = z2;
        this.$pageSize = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SegmentRepository$load$2(this.this$0, this.$isPageLoadingMore, this.$isSegmentLoadingMore, this.$pageSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Result<? extends List<? extends C1842120xvb>>> continuation) {
        return invoke2((Continuation<? super Result<? extends List<C1842120xvb>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super Result<? extends List<C1842120xvb>>> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Add missing generic type declarations: [DataType] */
    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$load$2$5", f = "SegmentRepository.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$load$2$5, reason: invalid class name */
    public static final class AnonymousClass5<DataType> extends SuspendLambda implements Function3<Long, Integer, Continuation<? super C0LUA<DataType>>, Object> {
        public /* synthetic */ int I$0;
        public /* synthetic */ long J$0;
        public int label;
        public final /* synthetic */ SegmentRepository<DataType> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(SegmentRepository<DataType> segmentRepository, Continuation<? super AnonymousClass5> continuation) {
            super(3, continuation);
            this.this$0 = segmentRepository;
        }

        public final Object invoke(long j, int i, Continuation<? super C0LUA<DataType>> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.this$0, continuation);
            anonymousClass5.J$0 = j;
            anonymousClass5.I$0 = i;
            return anonymousClass5.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Long l, Integer num, Object obj) {
            return invoke(l.longValue(), num.intValue(), (Continuation) obj);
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
                long j = this.J$0;
                int i2 = this.I$0;
                C0LU6<DataType> c0lu6 = this.this$0.LJIIIZ;
                this.label = 1;
                obj = c0lu6.LJFF(i2, j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [DataType] */
    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$load$2$6", f = "SegmentRepository.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$load$2$6, reason: invalid class name */
    public static final class AnonymousClass6<DataType> extends SuspendLambda implements Function3<List<? extends DataType>, List<? extends DataType>, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public int label;
        public final /* synthetic */ SegmentRepository<DataType> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(SegmentRepository<DataType> segmentRepository, Continuation<? super AnonymousClass6> continuation) {
            super(3, continuation);
            this.this$0 = segmentRepository;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(List<? extends DataType> list, List<? extends DataType> list2, Continuation<? super Unit> continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.this$0, continuation);
            anonymousClass6.L$0 = list;
            anonymousClass6.L$1 = list2;
            return anonymousClass6.invokeSuspend(Unit.INSTANCE);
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
                List list = (List) this.L$0;
                C0LU6<DataType> c0lu6 = this.this$0.LJIIIZ;
                this.L$0 = null;
                this.label = 1;
                if (c0lu6.LIZLLL(list, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLJI;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objLJI = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            SegmentRepository<DataType> segmentRepository = this.this$0;
            boolean z = this.$isPageLoadingMore;
            boolean z2 = this.$isSegmentLoadingMore;
            int i2 = this.$pageSize;
            int i3 = segmentRepository.LJIILIIL;
            C0LU8<Long> c0lu8 = new C0LU8<>(new ALambdaS844S0100000_13(segmentRepository, 522), new ALambdaS897S0100000_13(this.this$0, 477));
            C0LU8<Boolean> c0lu82 = new C0LU8<>(new ALambdaS844S0100000_13(this.this$0, 523), new ALambdaS897S0100000_13(this.this$0, 478));
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.this$0, null);
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.this$0, null);
            SegmentRepository<DataType> segmentRepository2 = this.this$0;
            Collection collection = segmentRepository2.LJIIZILJ;
            List<C1842120xvb> list = segmentRepository2.LIZ;
            Mutex mutex = segmentRepository2.LIZIZ;
            this.label = 1;
            objLJI = segmentRepository.LJI(false, null, z, z2, i2, i3, c0lu8, c0lu82, anonymousClass5, anonymousClass6, collection, list, mutex, this);
            if (objLJI == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m1865boximpl(objLJI);
    }
}
