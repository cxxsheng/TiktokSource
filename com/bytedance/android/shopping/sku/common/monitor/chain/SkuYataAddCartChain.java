package com.bytedance.android.shopping.sku.common.monitor.chain;

import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuYataAddCartChain {
    public static void LIZ() {
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataAddCartChain", AFLambdaS303S0000000_7.get$arr$(661));
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LIZJ("ec_sku").LJIIIZ.invoke();
    }

    public SkuYataAddCartChain(JSONObject baseParams, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataAddCartChain", AFLambdaS303S0000000_7.get$arr$(660));
        ECProcessMonitor.LIZ.getClass();
        ActionRateListener.LIZJ(ECProcessMonitor.LIZJ("ec_sku"), baseParams, null, z, 2);
    }

    public static void LIZLLL(final int i, final boolean z) {
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataAddCartChain", new Function0<String>() { // from class: com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataAddCartChain$onAddCartStart$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAddCartStart  isNewApi:");
                sb.append(z);
                sb.append("  sceneType:");
                sb.append(i);
                return StringBuilderCache.release(sb);
            }
        });
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LIZJ("ec_sku").LJIIIIZZ(i, z);
        ECProcessMonitor.LIZJ("ec_sku").LIZLLL();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C349810Dgm r8, java.lang.Throwable r9) {
        /*
            kotlin.Lazy r0 = com.bytedance.android.shopping.sku.common.utils.SkuCommonLog.LIZ
            kotlin.jvm.internal.ALambdaS532S0200000_7 r1 = new kotlin.jvm.internal.ALambdaS532S0200000_7
            r0 = 185(0xb9, float:2.59E-43)
            r1.<init>(r8, r9, r0)
            java.lang.String r0 = "SkuYataAddCartChain"
            com.bytedance.android.shopping.sku.common.utils.SkuCommonLog.LIZ(r0, r1)
            com.bytedance.android.ec.core.monitor.ECProcessMonitor r0 = com.bytedance.android.ec.core.monitor.ECProcessMonitor.LIZ
            r0.getClass()
            java.lang.String r0 = "ec_sku"
            X.0D0T r3 = com.bytedance.android.ec.core.monitor.ECProcessMonitor.LIZJ(r0)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r1 = "use_new_api"
            r0 = 1
            r2.put(r1, r0)
            if (r8 == 0) goto L55
            java.lang.String r1 = r8.LJ
        L28:
            java.lang.String r0 = "log_id"
            r2.put(r0, r1)
            r3.LIZ(r2)
            if (r9 != 0) goto L3c
            if (r8 == 0) goto L3b
            int r0 = r8.LIZIZ
            if (r0 != 0) goto L3e
            r3.LJI()
        L3b:
            return
        L3c:
            if (r8 == 0) goto L49
        L3e:
            int r4 = r8.LIZIZ
            java.lang.String r5 = r8.LIZJ
            r6 = 0
            r8 = 12
            r7 = r6
            X.C0D0T.LJIIIZ(r3, r4, r5, r6, r7, r8)
        L49:
            if (r9 == 0) goto L3b
            r4 = -5
            r5 = 0
            r8 = 14
            r6 = r5
            r7 = r5
            X.C0D0T.LJIIIZ(r3, r4, r5, r6, r7, r8)
            return
        L55:
            r1 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataAddCartChain.LIZIZ(X.0Dgm, java.lang.Throwable):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.bytedance.android.shopping.sku.outer.business.cart.repo.SkuOuterAddToCartResponse r8, java.lang.Throwable r9) {
        /*
            kotlin.Lazy r0 = com.bytedance.android.shopping.sku.common.utils.SkuCommonLog.LIZ
            kotlin.jvm.internal.ALambdaS532S0200000_7 r1 = new kotlin.jvm.internal.ALambdaS532S0200000_7
            r0 = 186(0xba, float:2.6E-43)
            r1.<init>(r8, r9, r0)
            java.lang.String r0 = "SkuYataAddCartChain"
            com.bytedance.android.shopping.sku.common.utils.SkuCommonLog.LIZ(r0, r1)
            com.bytedance.android.ec.core.monitor.ECProcessMonitor r0 = com.bytedance.android.ec.core.monitor.ECProcessMonitor.LIZ
            r0.getClass()
            java.lang.String r0 = "ec_sku"
            X.0D0T r3 = com.bytedance.android.ec.core.monitor.ECProcessMonitor.LIZJ(r0)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r1 = "use_new_api"
            r0 = 0
            r2.put(r1, r0)
            if (r8 == 0) goto L5d
            java.lang.String r1 = r8.getLogId()
        L2a:
            java.lang.String r0 = "log_id"
            r2.put(r0, r1)
            r3.LIZ(r2)
            if (r9 != 0) goto L40
            if (r8 == 0) goto L3f
            int r0 = r8.getStatusCode()
            if (r0 != 0) goto L42
            r3.LJI()
        L3f:
            return
        L40:
            if (r8 == 0) goto L51
        L42:
            int r4 = r8.getStatusCode()
            java.lang.String r5 = r8.getStatusMsg()
            r6 = 0
            r8 = 12
            r7 = r6
            X.C0D0T.LJIIIZ(r3, r4, r5, r6, r7, r8)
        L51:
            if (r9 == 0) goto L3f
            r4 = -5
            r5 = 0
            r8 = 14
            r6 = r5
            r7 = r5
            X.C0D0T.LJIIIZ(r3, r4, r5, r6, r7, r8)
            return
        L5d:
            r1 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataAddCartChain.LIZJ(com.bytedance.android.shopping.sku.outer.business.cart.repo.SkuOuterAddToCartResponse, java.lang.Throwable):void");
    }
}
