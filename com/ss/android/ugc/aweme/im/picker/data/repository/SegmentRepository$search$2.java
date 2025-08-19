package com.ss.android.ugc.aweme.im.picker.data.repository;

import X.C0LU6;
import X.C0LU8;
import X.C0LUA;
import X.C1842120xvb;
import com.ss.android.ugc.aweme.services.NitaOptAB;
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
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$search$2", f = "SegmentRepository.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SegmentRepository$search$2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends List<? extends C1842120xvb>>>, Object> {
    public final /* synthetic */ boolean $isPageSearchingMore;
    public final /* synthetic */ boolean $isSegmentSearchingMore;
    public final /* synthetic */ String $keyword;
    public final /* synthetic */ int $pageSize;
    public int label;
    public final /* synthetic */ SegmentRepository<DataType> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentRepository$search$2(SegmentRepository<DataType> segmentRepository, String str, boolean z, boolean z2, int i, Continuation<? super SegmentRepository$search$2> continuation) {
        super(1, continuation);
        this.this$0 = segmentRepository;
        this.$keyword = str;
        this.$isPageSearchingMore = z;
        this.$isSegmentSearchingMore = z2;
        this.$pageSize = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SegmentRepository$search$2(this.this$0, this.$keyword, this.$isPageSearchingMore, this.$isSegmentSearchingMore, this.$pageSize, continuation);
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
    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$search$2$6", f = "SegmentRepository.kt", i = {}, l = {125, NitaOptAB.OPEN_ALL}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$search$2$6, reason: invalid class name */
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
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                SegmentRepository<DataType> segmentRepository = this.this$0;
                if (segmentRepository.LJIILL) {
                    C0LU6<DataType> c0lu6 = segmentRepository.LJIIIZ;
                    this.L$0 = null;
                    this.label = 1;
                    if (c0lu6.LIZJ() == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    C0LU6<DataType> c0lu62 = segmentRepository.LJIIIZ;
                    this.L$0 = null;
                    this.label = 2;
                    if (c0lu62.LIZIZ() == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [DataType] */
    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$search$2$5", f = "SegmentRepository.kt", i = {}, l = {118, 120}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.data.repository.SegmentRepository$search$2$5, reason: invalid class name */
    public static final class AnonymousClass5<DataType> extends SuspendLambda implements Function3<Long, Integer, Continuation<? super C0LUA<DataType>>, Object> {
        public final /* synthetic */ String $keyword;
        public /* synthetic */ int I$0;
        public /* synthetic */ long J$0;
        public int label;
        public final /* synthetic */ SegmentRepository<DataType> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(SegmentRepository<DataType> segmentRepository, String str, Continuation<? super AnonymousClass5> continuation) {
            super(3, continuation);
            this.this$0 = segmentRepository;
            this.$keyword = str;
        }

        public final Object invoke(long j, int i, Continuation<? super C0LUA<DataType>> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.this$0, this.$keyword, continuation);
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
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
            } else {
                ResultKt.throwOnFailure(obj);
                long j = this.J$0;
                int i2 = this.I$0;
                SegmentRepository<DataType> segmentRepository = this.this$0;
                if (segmentRepository.LJIILL) {
                    C0LU6<DataType> c0lu6 = segmentRepository.LJIIIZ;
                    String str = this.$keyword;
                    List<DataType> list = segmentRepository.LJIIZILJ;
                    this.label = 1;
                    obj = c0lu6.LJ(str, list, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    C0LU6<DataType> c0lu62 = segmentRepository.LJIIIZ;
                    String str2 = this.$keyword;
                    this.label = 2;
                    obj = c0lu62.LIZ(i2, str2, j, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return obj;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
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
            String str = this.$keyword;
            boolean z2 = this.$isPageSearchingMore;
            if (this.$isSegmentSearchingMore && Intrinsics.areEqual(segmentRepository.LJI, str)) {
                z = true;
            } else {
                z = false;
            }
            int i2 = this.$pageSize;
            SegmentRepository<DataType> segmentRepository2 = this.this$0;
            int i3 = segmentRepository2.LJIILJJIL;
            C0LU8<Long> c0lu8 = new C0LU8<>(new ALambdaS844S0100000_13(segmentRepository2, 524), new ALambdaS138S1100000_13((SegmentRepository) this.this$0, this.$keyword, (String) 26));
            C0LU8<Boolean> c0lu82 = new C0LU8<>(new ALambdaS844S0100000_13(this.this$0, 525), new ALambdaS897S0100000_13(this.this$0, 479));
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.this$0, this.$keyword, null);
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.this$0, null);
            SegmentRepository<DataType> segmentRepository3 = this.this$0;
            Collection collection = segmentRepository3.LJIJ;
            List<C1842120xvb> list = segmentRepository3.LIZJ;
            Mutex mutex = segmentRepository3.LIZLLL;
            this.label = 1;
            objLJI = segmentRepository.LJI(true, str, z2, z, i2, i3, c0lu8, c0lu82, anonymousClass5, anonymousClass6, collection, list, mutex, this);
            if (objLJI == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m1865boximpl(objLJI);
    }
}
