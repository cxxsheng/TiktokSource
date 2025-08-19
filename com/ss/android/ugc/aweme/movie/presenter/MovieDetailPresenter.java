package com.ss.android.ugc.aweme.movie.presenter;

import X.C0G80;
import X.C10W6;
import X.C1342130kvA;
import X.C2244551CmQ;
import X.InterfaceC433040Grj;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.movie.presenter.MovieDetailPresenter;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MovieDetailPresenter extends C2244551CmQ<C0G80<C1342130kvA>, InterfaceC433040Grj> {
    public MovieDetailPresenter() {
        bindModel(new C0G80<C1342130kvA>() { // from class: X.0G3x
            @Override // X.C0G80
            public final boolean checkParams(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // X.C0G80
            public final boolean sendRequest(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (!super.sendRequest(params)) {
                    return false;
                }
                if (params.length > 5) {
                    MovieDetailPresenter movieDetailPresenter = this.a;
                    WeakHandler mHandler = this.mHandler;
                    Intrinsics.checkNotNullExpressionValue(mHandler, "mHandler");
                    Object obj = params[1];
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    Object obj2 = params[2];
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) obj2).intValue();
                    String str = (String) params[3];
                    String str2 = (String) params[4];
                    String str3 = (String) params[5];
                    movieDetailPresenter.getClass();
                    MovieDetailPresenter.LJJJJL(mHandler, (String) obj, iIntValue, str, str2, str3);
                    return true;
                }
                MovieDetailPresenter movieDetailPresenter2 = this.a;
                WeakHandler mHandler2 = this.mHandler;
                Intrinsics.checkNotNullExpressionValue(mHandler2, "mHandler");
                Object obj3 = params[1];
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                Object obj4 = params[2];
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue2 = ((Integer) obj4).intValue();
                movieDetailPresenter2.getClass();
                MovieDetailPresenter.LJJJJL(mHandler2, (String) obj3, iIntValue2, null, null, null);
                return true;
            }
        });
    }

    public final void LJJJJLI() {
        if (C10W6.LJIIIZ()) {
            return;
        }
        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS893S0100000_9(this, ReportExperiment.MASK_REPORT));
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        T t2;
        K k = this.mView;
        if (k != 0 && (t2 = this.mModel) != 0) {
            Object data = t2.getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            ((InterfaceC433040Grj) k).onLoadMovieSuccess((C1342130kvA) data);
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        K k = this.mView;
        if (k != 0) {
            ((InterfaceC433040Grj) k).onLoadMovieFailed(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJJL(com.bytedance.common.utility.collection.WeakHandler r11, final java.lang.String r12, int r13, final java.lang.String r14, final java.lang.String r15, final java.lang.String r16) {
        /*
            boolean r0 = X.C10W6.LJIIIZ()
            if (r0 == 0) goto L7
            return
        L7:
            r0 = 12
            r4 = 0
            r2 = 1
            if (r13 != r0) goto L46
            r1 = 1
        Le:
            kotlin.jvm.internal.ALambdaS137S1000000_50 r3 = new kotlin.jvm.internal.ALambdaS137S1000000_50
            r0 = 45
            r6 = r12
            r3.<init>(r6, r0)
            if (r13 == r2) goto L3b
            r0 = 2
            if (r13 == r0) goto L36
            r0 = 3
            if (r13 == r0) goto L36
            kotlin.jvm.internal.ALambdaS107S1000000_9 r5 = new kotlin.jvm.internal.ALambdaS107S1000000_9
            r0 = 6
            r5.<init>(r6, r0)
        L24:
            X.0cEz r2 = X.C1008460cEz.LIZIZ()
            if (r1 != 0) goto L2b
            r3 = r5
        L2b:
            Y.ACallableS396S0100000_9 r1 = new Y.ACallableS396S0100000_9
            r0 = 13
            r1.<init>(r3, r0)
            r2.LIZ(r11, r1, r4)
            return
        L36:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r13)
            goto L3c
        L3b:
            r9 = 0
        L3c:
            com.ss.android.ugc.aweme.movie.presenter.MovieDetailPresenter$fetchData$callable$1 r5 = new com.ss.android.ugc.aweme.movie.presenter.MovieDetailPresenter$fetchData$callable$1
            r10 = r16
            r8 = r15
            r7 = r14
            r5.<init>()
            goto L24
        L46:
            r1 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.movie.presenter.MovieDetailPresenter.LJJJJL(com.bytedance.common.utility.collection.WeakHandler, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
