package com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon;

import X.C364601Mz;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon.CouponUtils$getPreviewCouponData$2", f = "CouponUtils.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CouponUtils$getPreviewCouponData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<C364601Mz> $data;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponUtils$getPreviewCouponData$2(Ref.ObjectRef<C364601Mz> objectRef, Continuation<? super CouponUtils$getPreviewCouponData$2> continuation) {
        super(2, continuation);
        this.$data = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CouponUtils$getPreviewCouponData$2(this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef<C364601Mz> objectRef;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            objectRef = this.$data;
            Lazy lazy = CouponUtils.LIZ;
            this.L$0 = objectRef;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            ((ShopIconCouponPopupApi) CouponUtils.LIZ.getValue()).getCouponPreviewResponseData(2059, "mall_popup").subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new Observer<C364601Mz>() { // from class: X.02Kx
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Continuation<C364601Mz> continuation = safeContinuation;
                    Result.m1866constructorimpl(null);
                    continuation.resumeWith(null);
                }

                @Override // io.reactivex.Observer
                public final void onNext(C364601Mz c364601Mz) {
                    C364601Mz response = c364601Mz;
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.LIZ() == null) {
                        Continuation<C364601Mz> continuation = safeContinuation;
                        Result.m1866constructorimpl(null);
                        continuation.resumeWith(null);
                    } else {
                        Continuation<C364601Mz> continuation2 = safeContinuation;
                        Result.m1866constructorimpl(response);
                        continuation2.resumeWith(response);
                    }
                }
            });
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        objectRef.element = obj;
        return Unit.INSTANCE;
    }
}
