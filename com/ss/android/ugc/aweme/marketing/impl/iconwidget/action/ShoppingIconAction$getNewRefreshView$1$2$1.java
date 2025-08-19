package com.ss.android.ugc.aweme.marketing.impl.iconwidget.action;

import X.C1111710evW;
import X.C1112840exL;
import X.C1112900exR;
import X.C969700bET;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.marketing.impl.iconwidget.reddot.ECWidgetAPI;
import com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva;
import com.ss.android.ugc.aweme.marketing.impl.model.ShopWidgetInfoApi;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.marketing.impl.iconwidget.action.ShoppingIconAction$getNewRefreshView$1$2$1", f = "ShoppingIconAction.kt", i = {}, l = {325}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class ShoppingIconAction$getNewRefreshView$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1112840exL>, Object> {
    public int label;

    public ShoppingIconAction$getNewRefreshView$1$2$1(Continuation<? super ShoppingIconAction$getNewRefreshView$1$2$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShoppingIconAction$getNewRefreshView$1$2$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1112840exL> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0exT] */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.0exS] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object orThrow = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(orThrow);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(orThrow);
            Lazy lazy = ECWidgetAPI.LIZ;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            ShoppingAppWidgetKeva.LIZ.getClass();
            long j = ShoppingAppWidgetKeva.LIZJ().getLong("ecom_shopping_icon_last_click_time", 0L);
            long j2 = ShoppingAppWidgetKeva.LIZJ().getLong("ecom_shopping_icon_install_time", 0L);
            String string = ShoppingAppWidgetKeva.LIZJ().getString("ecom_shopping_icon_last_session", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = ShoppingAppWidgetKeva.LIZJ().getString("ecom_shopping_icon_last_show_from", "install_self");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String strLIZ = ShoppingAppWidgetKeva.LIZ();
            long j3 = ShoppingAppWidgetKeva.LIZJ().getLong("icon_red_badge_last_click_time", 0L);
            ?? r5 = new Object() { // from class: X.0exS

                @SerializedName("aweme_lite_coin")
                public C1112920exT LIZ;

                public final void LIZ(C1112920exT c1112920exT) {
                    this.LIZ = c1112920exT;
                }
            };
            if (C1111710evW.LIZ(strLIZ)) {
                ?? r0 = new Object() { // from class: X.0exT

                    @SerializedName("task_token")
                    public String LIZ;

                    public final void LIZ(String str) {
                        this.LIZ = str;
                    }
                };
                r0.LIZ(strLIZ);
                r5.LIZ(r0);
            }
            ShopWidgetInfoApi shopWidgetInfoApi = (ShopWidgetInfoApi) ECWidgetAPI.LIZ.getValue();
            C1112900exR c1112900exR = new C1112900exR();
            c1112900exR.LJII("9bf5e73b9d3f41a4942161c53d725765");
            c1112900exR.LJI(string);
            c1112900exR.LIZIZ(string2);
            c1112900exR.LIZJ(Boxing.boxLong(j2));
            c1112900exR.LJ(String.valueOf(j));
            c1112900exR.LJFF(r5);
            c1112900exR.LIZLLL(String.valueOf(j3));
            c1112900exR.LIZ(Boxing.boxBoolean(BaseMainPageExperimentHelper.LJ()));
            shopWidgetInfoApi.getEcomMobileWidgetResponseV2POST(c1112900exR).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new Observer<C969700bET>() { // from class: X.0exU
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
                    Continuation<C1112840exL> continuation = safeContinuation;
                    Result.m1866constructorimpl(null);
                    continuation.resumeWith(null);
                }

                /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
                /* JADX WARN: Removed duplicated region for block: B:35:0x0085 A[PHI: r1 r2
                  0x0085: PHI (r1v4 java.lang.String) = (r1v2 java.lang.String), (r1v5 java.lang.String) binds: [B:34:0x0083, B:30:0x007e] A[DONT_GENERATE, DONT_INLINE]
                  0x0085: PHI (r2v4 X.0exh) = (r2v3 X.0exh), (r2v5 X.0exh) binds: [B:34:0x0083, B:30:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // io.reactivex.Observer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onNext(X.C969700bET r9) {
                    /*
                        r8 = this;
                        X.0bET r9 = (X.C969700bET) r9
                        java.lang.String r0 = "response"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva r0 = com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva.LIZ
                        java.lang.String r2 = r9.LIZIZ()
                        java.lang.String r5 = ""
                        if (r2 != 0) goto L12
                        r2 = r5
                    L12:
                        r0.getClass()
                        com.bytedance.keva.Keva r1 = com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva.LIZJ()
                        java.lang.String r0 = "ecom_shopping_icon_last_session"
                        r1.storeString(r0, r2)
                        java.lang.Long r0 = r9.LIZ()
                        r6 = 0
                        if (r0 == 0) goto L9c
                        long r3 = r0.longValue()
                        r1 = 0
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 != 0) goto L9c
                        java.util.List r0 = r9.LIZJ()
                        if (r0 == 0) goto L9c
                        boolean r0 = r0.isEmpty()
                        if (r0 != 0) goto L9c
                        kotlin.coroutines.Continuation<X.0exL> r4 = r1
                        java.util.List r0 = r9.LIZJ()
                        if (r0 == 0) goto L81
                        java.util.ArrayList r7 = new java.util.ArrayList
                        r7.<init>()
                        java.util.Iterator r3 = r0.iterator()
                    L4c:
                        boolean r0 = r3.hasNext()
                        if (r0 == 0) goto L6c
                        java.lang.Object r2 = r3.next()
                        r0 = r2
                        X.0exg r0 = (X.C1113050exg) r0
                        if (r0 == 0) goto L4c
                        java.lang.Integer r0 = r0.LIZJ()
                        if (r0 == 0) goto L4c
                        int r1 = r0.intValue()
                        r0 = 2
                        if (r1 != r0) goto L4c
                        r7.add(r2)
                        goto L4c
                    L6c:
                        java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r7)
                        X.0exg r0 = (X.C1113050exg) r0
                        if (r0 == 0) goto L81
                        X.0exh r2 = r0.LIZIZ()
                        if (r2 == 0) goto L82
                        java.lang.String r1 = r2.LIZIZ()
                        if (r1 != 0) goto L85
                        goto L82
                    L81:
                        r2 = r6
                    L82:
                        r1 = r5
                        if (r2 == 0) goto L90
                    L85:
                        java.lang.String r0 = r2.LJ()
                        if (r0 == 0) goto L8c
                        r5 = r0
                    L8c:
                        java.lang.String r6 = r2.LIZJ()
                    L90:
                        X.0exL r0 = new X.0exL
                        r0.<init>(r1, r5, r6)
                        kotlin.Result.m1866constructorimpl(r0)
                        r4.resumeWith(r0)
                        return
                    L9c:
                        kotlin.coroutines.Continuation<X.0exL> r0 = r1
                        kotlin.Result.m1866constructorimpl(r6)
                        r0.resumeWith(r6)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1112930exU.onNext(java.lang.Object):void");
                }
            });
            orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return orThrow;
    }
}
