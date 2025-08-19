package com.bytedance.android.shopping.collect.function.base;

import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.collect.container.CollectYataFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectYataToastFunction extends AbsASyncHandleFunction {
    public final CollectYataFragment LIZ;

    public CollectYataToastFunction(CollectYataFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006f A[PHI: r6
      0x006f: PHI (r6v10 java.lang.String) = (r6v6 java.lang.String), (r6v3 java.lang.String) binds: [B:19:0x006d, B:14:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0075 A[PHI: r6
      0x0075: PHI (r6v9 java.lang.String) = (r6v6 java.lang.String), (r6v10 java.lang.String) binds: [B:19:0x006d, B:21:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0E62 r8, kotlin.jvm.functions.Function1<? super X.C0E66, kotlin.Unit> r9) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "chainNextCallback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r1 = "CollectSelfFun-selfToast"
            java.lang.String r0 = "selfToast"
            com.bytedance.android.shopping.collect.util.CollectCommonLog.LIZJ(r1, r0)
            com.bytedance.android.shopping.collect.container.CollectYataFragment r0 = r7.LIZ
            X.0DsP r1 = r0.f7086m
            r0 = 158(0x9e, float:2.21E-43)
            kotlin.jvm.internal.AFLambdaS359S0000000_7 r2 = kotlin.jvm.internal.AFLambdaS359S0000000_7.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS359S0000000_7 r2 = (kotlin.jvm.internal.AFLambdaS359S0000000_7) r2
            r1.getClass()
            java.lang.String r0 = "toastAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            X.0Dlz r5 = new X.0Dlz
            com.bytedance.android.shopping.collect.repo.model.CollectParams r0 = r1.LIZIZ
            r3 = 0
            if (r0 == 0) goto L96
            java.lang.String r1 = r0.getMonitorId()
        L30:
            java.util.Map<java.lang.String, X.0DsS> r0 = X.C357050DsS.LJII
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            X.0DsS r0 = (X.C357050DsS) r0
            r5.<init>(r8, r2, r0)
            X.0E62 r0 = r5.LIZ
            java.util.Map r0 = r0.LJIIIIZZ()
            java.lang.String r2 = "toast_message"
            if (r0 == 0) goto L94
            java.lang.Object r6 = r0.get(r2)
        L4b:
            boolean r0 = r6 instanceof java.lang.String
            if (r0 == 0) goto L92
            java.lang.String r6 = (java.lang.String) r6
        L51:
            r4 = 0
            if (r6 == 0) goto L5a
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)
            if (r0 == 0) goto L6f
        L5a:
            X.0E62 r1 = r5.LIZ
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r6 = r1.LJJIFFI(r2, r0)
            boolean r0 = r6 instanceof java.lang.String
            if (r0 != 0) goto L6b
            r6 = r3
        L6b:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L75
        L6f:
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)
            if (r0 == 0) goto L84
        L75:
            X.0DsS r0 = r5.LIZJ
            if (r0 == 0) goto L84
            X.0DkS r2 = r0.LIZLLL
            if (r2 == 0) goto L84
            com.bytedance.android.shopping.collect.monitor.error.CollectErrorMonitorType r1 = com.bytedance.android.shopping.collect.monitor.error.CollectErrorMonitorType.SELF_FUN_ERROR
            java.lang.String r0 = "selfToast  toastMsg is null"
            r2.LIZIZ(r1, r0, r3)
        L84:
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r0 = r5.LIZIZ
            r0.invoke(r6)
            r0 = 7
            X.0E66 r0 = X.C0E67.LIZJ(r4, r3, r3, r0)
            r9.invoke(r0)
            return
        L92:
            r6 = r3
            goto L51
        L94:
            r6 = r3
            goto L4b
        L96:
            r1 = r3
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.collect.function.base.CollectYataToastFunction.LIZJ(X.0E62, kotlin.jvm.functions.Function1):void");
    }
}
