package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async;

import X.AbstractC1673680tXv;
import X.C08OV;
import X.C146D;
import X.C1673740tY1;
import X.C1673790tY6;
import X.C1673830tYA;
import X.C19818112Zc;
import X.InterfaceC1673490tXc;
import X.InterfaceC21510018zv;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AsyncTopViewSubLokiController extends AbstractC1673680tXv {
    public boolean d;
    public final Lazy e;
    public final Lazy f;

    @Override // X.AbstractC1673680tXv
    public final boolean LIZLLL(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return true;
    }

    public final C1673830tYA<Integer> LJIIIZ() {
        C1673740tY1 c1673740tY1LIZ = C08OV.LIZ(this.a.getFragment(), 6);
        if (c1673740tY1LIZ != null) {
            return c1673740tY1LIZ.n;
        }
        return null;
    }

    @Override // X.AbstractC1673680tXv
    public final void LJ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        if (this.d) {
            lokiComponent.destroy();
            return;
        }
        C1673830tYA<Integer> c1673830tYALJIIIZ = LJIIIZ();
        if (c1673830tYALJIIIZ == null) {
            return;
        }
        c1673830tYALJIIIZ.postValue(1);
    }

    @Override // X.AbstractC1673680tXv
    public final boolean LJIIIIZZ(InterfaceC21510018zv lokiComponent) {
        Map<String, Object> hostData;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        if (!CommonAdDataBaseUtils.LJJJZ(this.a.getAweme()) || (hostData = lokiComponent.LJIIIZ().getHostData()) == null || !Intrinsics.areEqual(hostData.get("can_show_in_splash"), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    @Override // X.AbstractC1673680tXv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.InterfaceC374620Efh r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewSubLokiController$onLifecycle$1
            if (r0 == 0) goto L68
            r4 = r7
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewSubLokiController$onLifecycle$1 r4 = (com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewSubLokiController$onLifecycle$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L68
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L58
            if (r1 != r0) goto L6e
            java.lang.Object r6 = r4.L$1
            X.0Efh r6 = (X.InterfaceC374620Efh) r6
            java.lang.Object r1 = r4.L$0
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewSubLokiController r1 = (com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewSubLokiController) r1
            kotlin.ResultKt.throwOnFailure(r3)
        L2a:
            boolean r0 = r6 instanceof X.C1673480tXb
            if (r0 == 0) goto L44
            kotlin.Lazy r0 = r1.e
            java.lang.Object r1 = r0.getValue()
            androidx.lifecycle.Observer r1 = (androidx.lifecycle.Observer) r1
            X.0tXb r6 = (X.C1673480tXb) r6
            int r0 = r6.LIZ
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r1.onChanged(r0)
        L41:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L44:
            boolean r0 = r6 instanceof X.C1673470tXa
            if (r0 == 0) goto L41
            kotlin.Lazy r0 = r1.f
            java.lang.Object r1 = r0.getValue()
            androidx.lifecycle.Observer r1 = (androidx.lifecycle.Observer) r1
            X.0tXa r6 = (X.C1673470tXa) r6
            java.lang.Object r0 = r6.LIZ
            r1.onChanged(r0)
            goto L41
        L58:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.L$1 = r6
            r4.label = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != r2) goto L66
            return r2
        L66:
            r1 = r5
            goto L2a
        L68:
            com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewSubLokiController$onLifecycle$1 r4 = new com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewSubLokiController$onLifecycle$1
            r4.<init>(r5, r7)
            goto L12
        L6e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncTopViewSubLokiController.LIZIZ(X.0Efh, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.AbstractC1673680tXv
    public final void LIZJ(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
        C1673830tYA<Integer> c1673830tYALJIIIZ;
        AwemeRawAd awemeRawAdLIZIZ;
        Integer value;
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Intrinsics.checkNotNullParameter(error, "error");
        super.LIZJ(lokiComponent, error);
        C1673830tYA<Integer> c1673830tYALJIIIZ2 = LJIIIZ();
        if ((c1673830tYALJIIIZ2 == null || (value = c1673830tYALJIIIZ2.getValue()) == null || value.intValue() != -1) && (c1673830tYALJIIIZ = LJIIIZ()) != null) {
            c1673830tYALJIIIZ.postValue(-1);
        }
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "show_failed", null);
        c19818112ZcLJ.LIZJ(error.LIZJ, "fail_reason");
        c19818112ZcLJ.LJIIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncTopViewSubLokiController(C146D provider, InterfaceC1673490tXc lokiProvider, Function1<? super InterfaceC21510018zv, Boolean> isEnterClearedProvider) {
        super(provider, lokiProvider, isEnterClearedProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        Intrinsics.checkNotNullParameter(isEnterClearedProvider, "isEnterClearedProvider");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 225));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(lokiProvider, 192));
    }
}
