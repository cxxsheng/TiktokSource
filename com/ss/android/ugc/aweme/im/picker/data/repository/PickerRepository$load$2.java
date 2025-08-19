package com.ss.android.ugc.aweme.im.picker.data.repository;

import X.C0LU8;
import X.C1842120xvb;
import androidx.core.view.MotionEventCompat;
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
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$load$2", f = "PickerRepository.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PickerRepository$load$2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends List<? extends C1842120xvb>>>, Object> {
    public final /* synthetic */ boolean $isLoadingMore;
    public final /* synthetic */ int $pageSize;
    public int label;
    public final /* synthetic */ PickerRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerRepository$load$2(PickerRepository pickerRepository, boolean z, int i, Continuation<? super PickerRepository$load$2> continuation) {
        super(1, continuation);
        this.this$0 = pickerRepository;
        this.$isLoadingMore = z;
        this.$pageSize = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PickerRepository$load$2(this.this$0, this.$isLoadingMore, this.$pageSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Result<? extends List<? extends C1842120xvb>>> continuation) {
        return invoke2((Continuation<? super Result<? extends List<C1842120xvb>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super Result<? extends List<C1842120xvb>>> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$load$2$6", f = "PickerRepository.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$load$2$6, reason: invalid class name */
    public static final class AnonymousClass6 extends SuspendLambda implements Function5<SegmentRepository<?>, Boolean, Boolean, Integer, Continuation<? super Result<? extends List<? extends C1842120xvb>>>, Object> {
        public /* synthetic */ int I$0;
        public /* synthetic */ Object L$0;
        public /* synthetic */ boolean Z$0;
        public /* synthetic */ boolean Z$1;
        public int label;

        public AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(5, continuation);
        }

        public final Object invoke(SegmentRepository<?> segmentRepository, boolean z, boolean z2, int i, Continuation<? super Result<? extends List<C1842120xvb>>> continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(continuation);
            anonymousClass6.L$0 = segmentRepository;
            anonymousClass6.Z$0 = z;
            anonymousClass6.Z$1 = z2;
            anonymousClass6.I$0 = i;
            return anonymousClass6.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Object invoke(SegmentRepository<?> segmentRepository, Boolean bool, Boolean bool2, Integer num, Continuation<? super Result<? extends List<? extends C1842120xvb>>> continuation) {
            return invoke(segmentRepository, bool.booleanValue(), bool2.booleanValue(), num.intValue(), (Continuation<? super Result<? extends List<C1842120xvb>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objLJFF;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objLJFF = ((Result) obj).m1875unboximpl();
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                SegmentRepository segmentRepository = (SegmentRepository) this.L$0;
                boolean z = this.Z$0;
                boolean z2 = this.Z$1;
                int i2 = this.I$0;
                this.label = 1;
                objLJFF = segmentRepository.LJFF(z, z2, i2, this);
                if (objLJFF == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Result.m1865boximpl(objLJFF);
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
            PickerRepository pickerRepository = this.this$0;
            boolean z = this.$isLoadingMore;
            int i2 = this.$pageSize;
            C0LU8<SegmentRepository<?>> c0lu8 = new C0LU8<>(new ALambdaS844S0100000_13(pickerRepository, 518), new ALambdaS897S0100000_13(this.this$0, 474));
            C0LU8<Boolean> c0lu82 = new C0LU8<>(new ALambdaS844S0100000_13(this.this$0, 519), new ALambdaS897S0100000_13(this.this$0, 475));
            AFLambdaS367S0000000_13 aFLambdaS367S0000000_13 = AFLambdaS367S0000000_13.get$arr$(150);
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(null);
            PickerRepository pickerRepository2 = this.this$0;
            List<C1842120xvb> list = pickerRepository2.LIZ;
            Mutex mutex = pickerRepository2.LIZIZ;
            this.label = 1;
            objLJI = pickerRepository.LJI(z, i2, c0lu8, c0lu82, aFLambdaS367S0000000_13, anonymousClass6, list, mutex, this);
            if (objLJI == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m1865boximpl(objLJI);
    }
}
