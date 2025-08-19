package com.bytedance.ies.ugc.aweme.hangout.desktopguide.gallery;

import X.C374840Eg3;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.hangout.desktopguide.gallery.HangoutWidget44Repository$convertContentData$2", f = "HangoutWidget44Repository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class HangoutWidget44Repository$convertContentData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C374840Eg3[] $array;
    public final /* synthetic */ List<Aweme> $feedList;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ HangoutWidget44Repository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HangoutWidget44Repository$convertContentData$2(C374840Eg3[] c374840Eg3Arr, List<? extends Aweme> list, HangoutWidget44Repository hangoutWidget44Repository, Continuation<? super HangoutWidget44Repository$convertContentData$2> continuation) {
        super(2, continuation);
        this.$array = c374840Eg3Arr;
        this.$feedList = list;
        this.this$0 = hangoutWidget44Repository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HangoutWidget44Repository$convertContentData$2 hangoutWidget44Repository$convertContentData$2 = new HangoutWidget44Repository$convertContentData$2(this.$array, this.$feedList, this.this$0, continuation);
        hangoutWidget44Repository$convertContentData$2.L$0 = obj;
        return hangoutWidget44Repository$convertContentData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.hangout.desktopguide.gallery.HangoutWidget44Repository$convertContentData$2$1", f = "HangoutWidget44Repository.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_3}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.hangout.desktopguide.gallery.HangoutWidget44Repository$convertContentData$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C374840Eg3[] $array;
        public final /* synthetic */ Aweme $aweme;
        public final /* synthetic */ int $i;
        public int I$0;
        public Object L$0;
        public int label;
        public final /* synthetic */ HangoutWidget44Repository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C374840Eg3[] c374840Eg3Arr, int i, HangoutWidget44Repository hangoutWidget44Repository, Aweme aweme, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$array = c374840Eg3Arr;
            this.$i = i;
            this.this$0 = hangoutWidget44Repository;
            this.$aweme = aweme;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$array, this.$i, this.this$0, this.$aweme, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            Object[] objArr;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    i = this.I$0;
                    Object[] objArr2 = (Object[]) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objArr = objArr2;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                C374840Eg3[] c374840Eg3Arr = this.$array;
                i = this.$i;
                HangoutWidget44Repository hangoutWidget44Repository = this.this$0;
                Aweme aweme = this.$aweme;
                this.L$0 = c374840Eg3Arr;
                this.I$0 = i;
                this.label = 1;
                obj = hangoutWidget44Repository.LJIILJJIL(aweme, this);
                objArr = c374840Eg3Arr;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objArr[i] = obj;
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            int length = this.$array.length;
            for (int i = 0; i < length; i++) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$array, i, this.this$0, this.$feedList.get(i), null), 3, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
