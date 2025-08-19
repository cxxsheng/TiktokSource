package com.ss.android.ugc.aweme.lvideo.theater;

import X.C09GS;
import X.C09GT;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lvideo.filter.utils.RetorfitUtilsKt;
import com.ss.android.ugc.aweme.lvideo.theater.coupon.CouponApi;
import com.ss.android.ugc.aweme.lvideo.theater.coupon.CouponResponse;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes45.dex */
public final class TheaterPageVM extends ViewModel {
    public final MutableLiveData<Float> a = new MutableLiveData<>();
    public final MutableLiveData<Long> b = new MutableLiveData<>();
    public final HashMap<String, Integer> c = new HashMap<>();
    public final QLiveData<Long> d = new QLiveData<>();
    public final QLiveData<Long> e = new QLiveData<>();
    public final Lazy f;
    public final C09GS g;
    public final ArrayList<String> h;
    public final ArrayList<String> i;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09GS] */
    public TheaterPageVM() {
        Lazy lazyLIZ = RetorfitUtilsKt.LIZ(CouponApi.class);
        this.f = lazyLIZ;
        final CouponApi couponApi = (CouponApi) lazyLIZ.getValue();
        this.g = new FlowUseCase<C09GT, CouponResponse>(couponApi) { // from class: X.09GS
            public final CouponApi LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
                Intrinsics.checkNotNullParameter(couponApi, "api");
                this.LIZIZ = couponApi;
            }

            @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
            public final Flow<C09I5<CouponResponse>> LIZ(C09GT c09gt) {
                C09GT parameters = c09gt;
                Intrinsics.checkNotNullParameter(parameters, "parameters");
                return ResultKt.LIZ(this.LIZIZ.sendCouponRequest(parameters.LIZ, parameters.LIZIZ));
            }
        };
        this.h = new ArrayList<>();
        this.i = new ArrayList<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Yk1(com.ss.android.ugc.aweme.base.model.UrlModel r9, kotlin.coroutines.Continuation<? super X.C09I5<java.lang.Integer>> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM$getColor$1
            if (r0 == 0) goto Lb6
            r5 = r10
            com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM$getColor$1 r5 = (com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM$getColor$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb6
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            java.lang.String r4 = ""
            r3 = 2
            r7 = 1
            if (r0 == 0) goto L5b
            if (r0 == r7) goto L4f
            if (r0 != r3) goto Lbd
            java.lang.Object r9 = r5.L$1
            com.ss.android.ugc.aweme.base.model.UrlModel r9 = (com.ss.android.ugc.aweme.base.model.UrlModel) r9
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM r1 = (com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM) r1
            kotlin.ResultKt.throwOnFailure(r2)
        L2f:
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = r1.c
            java.lang.String r0 = r9.getUri()
            if (r0 == 0) goto L3e
            r4 = r0
        L3e:
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            r1.put(r4, r0)
            X.09I9 r1 = new X.09I9
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            r1.<init>(r0)
            return r1
        L4f:
            java.lang.Object r9 = r5.L$1
            com.ss.android.ugc.aweme.base.model.UrlModel r9 = (com.ss.android.ugc.aweme.base.model.UrlModel) r9
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM r1 = (com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM) r1
            kotlin.ResultKt.throwOnFailure(r2)
            goto L9d
        L5b:
            kotlin.ResultKt.throwOnFailure(r2)
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = r8.c
            java.lang.String r0 = r9.getUri()
            java.lang.Object r0 = r1.get(r0)
            if (r0 != 0) goto Ld0
            r5.L$0 = r8
            r5.L$1 = r9
            r5.label = r7
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r5)
            r2.<init>(r0, r7)
            r2.initCancellability()
            X.08hE r0 = X.C2227308hI.LIZ(r9)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
            X.099K r0 = new X.099K
            r0.<init>()
            r1.loadBitmap(r0)
            java.lang.Object r2 = r2.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto L99
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L99:
            if (r2 != r6) goto L9c
            return r6
        L9c:
            r1 = r8
        L9d:
            X.09I5 r2 = (X.C09I5) r2
            boolean r0 = r2 instanceof X.C09I9
            if (r0 == 0) goto Lc5
            X.09I9 r2 = (X.C09I9) r2
            T r0 = r2.LIZIZ
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            r5.L$0 = r1
            r5.L$1 = r9
            r5.label = r3
            java.lang.Object r2 = com.ss.android.ugc.aweme.lvideo.theater.utils.ColorHelper.LIZ(r0, r5)
            if (r2 != r6) goto L2f
            return r6
        Lb6:
            com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM$getColor$1 r5 = new com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM$getColor$1
            r5.<init>(r8, r10)
            goto L12
        Lbd:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lc5:
            X.09IA r1 = new X.09IA
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>(r4)
            r1.<init>(r0)
            return r1
        Ld0:
            X.09I9 r1 = new X.09I9
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM.Yk1(com.ss.android.ugc.aweme.base.model.UrlModel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
