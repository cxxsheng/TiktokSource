package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C1906430zbK;
import X.C1908530zei;
import X.C1910320zhb;
import X.C1916670zrq;
import com.bytedance.commerce.base.view.OneShotPreDrawListener;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS1S1500100_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoBtmV2Plugin extends AbsDitoLifeCyclePlugin implements Observer<C1908530zei> {
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final boolean e;
    public final long f;
    public final boolean g;
    public final Lazy h;

    public DitoBtmV2Plugin() {
        Dito dito = Dito.LIZ;
        this.e = Dito.LIZJ().getEnableBtmComponentSizeCheck();
        this.f = Dito.LIZJ().getBtmComponentMaxWatchLayoutTs();
        this.g = true;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(33));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILIIL(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ != null) {
            LJ().g.LJJIJIIJI().observe(ditoFragmentLIZIZ, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r13) {
        /*
            r12 = this;
            r11 = r13
            X.0zei r11 = (X.C1908530zei) r11
            X.0zrq r3 = X.C1916670zrq.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "type:"
            r1.append(r0)
            r4 = 0
            if (r11 == 0) goto Le3
            java.lang.String r0 = r11.LIZ
        L13:
            r1.append(r0)
            java.lang.String r0 = ",ditoPage:"
            r1.append(r0)
            if (r11 == 0) goto Le0
            com.bytedance.ies.ugc.aweme.dito.data.DitoPage r0 = r11.LIZIZ
            if (r0 == 0) goto Le0
            com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo r0 = r0.getPageInfo()
            if (r0 == 0) goto Le0
            java.lang.String r0 = r0.getSessionType()
        L2b:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "DitoBtmV2Plugin"
            r3.d(r2, r0)
            r6 = 1
            r5 = 0
            if (r11 == 0) goto Ld4
            java.lang.String r1 = r11.LIZ
            java.lang.String r0 = "API_REQUEST_SUCCESS"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != r6) goto Ld4
            r7 = r12
            com.bytedance.ies.ugc.aweme.dito.core.DitoFragment r0 = r7.LIZIZ()
            if (r0 == 0) goto Ld4
            com.bytedance.ies.ugc.aweme.dito.data.DitoPage r0 = r11.LIZIZ
            if (r0 == 0) goto Ld4
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.d
            boolean r0 = r0.compareAndSet(r5, r6)
            if (r0 == 0) goto Ld4
            com.bytedance.ies.ugc.aweme.dito.data.DitoPage r0 = r11.LIZIZ
            if (r0 == 0) goto Ldd
            com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo r0 = r0.getPageInfo()
            if (r0 == 0) goto Ldd
            java.util.Map r1 = r0.getGlobalBtmParams()
            if (r1 == 0) goto Lde
            java.lang.String r0 = "btm"
            java.lang.Object r9 = r1.get(r0)
        L6e:
            boolean r0 = r9 instanceof java.lang.String
            if (r0 == 0) goto Ldb
            java.lang.String r9 = (java.lang.String) r9
        L74:
            if (r1 == 0) goto Ld9
            java.lang.String r0 = "bcm"
            java.lang.Object r10 = r1.get(r0)
        L7c:
            boolean r0 = r10 instanceof java.util.Map
            if (r0 == 0) goto Ld7
            java.util.Map r10 = (java.util.Map) r10
        L82:
            com.bytedance.ies.ugc.aweme.dito.core.DitoFragment r0 = r7.LIZIZ()
            if (r0 == 0) goto Ld5
            com.bytedance.android.btm.api.BtmSDK r1 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.model.PageFinder r0 = X.C1008860cFd.LJIIJ(r0)
            com.bytedance.android.btm.api.model.BtmPageInfo r0 = r1.getBtmPageInfo(r0)
            if (r0 == 0) goto Ld5
            java.lang.String r8 = r0.getPageBtm()
        L98:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.ies.ugc.aweme.dito.data.DitoPage r0 = r11.LIZIZ
            if (r0 == 0) goto Laa
            com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo r0 = r0.getPageInfo()
            if (r0 == 0) goto Laa
            java.lang.String r4 = r0.getPageKey()
        Laa:
            r1.append(r4)
            java.lang.String r0 = ",btm:"
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = ",bcm:"
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = ",originBtm:"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.d(r2, r0)
            com.bytedance.ies.ugc.aweme.dito.plugin.DitoBtmV2Plugin$onChanged$1 r6 = new com.bytedance.ies.ugc.aweme.dito.plugin.DitoBtmV2Plugin$onChanged$1
            r6.<init>()
            com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt.LIZIZ(r6)
        Ld4:
            return
        Ld5:
            r8 = r4
            goto L98
        Ld7:
            r10 = r4
            goto L82
        Ld9:
            r10 = r4
            goto L7c
        Ldb:
            r9 = r4
            goto L74
        Ldd:
            r1 = r4
        Lde:
            r9 = r4
            goto L6e
        Le0:
            r0 = r4
            goto L2b
        Le3:
            r0 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.plugin.DitoBtmV2Plugin.onChanged(java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(java.util.Map<java.lang.String, java.lang.Object> r12, java.lang.String r13, X.C1910320zhb r14) {
        /*
            r11 = this;
            java.lang.String r0 = "params"
            java.lang.Object r2 = r12.get(r0)
            boolean r0 = r2 instanceof java.util.Map
            r10 = 0
            if (r0 != 0) goto Lc
            r2 = r10
        Lc:
            java.lang.String r0 = "."
            java.lang.String[] r6 = new java.lang.String[]{r0}
            r7 = 0
            r9 = 6
            r5 = r13
            r8 = r7
            java.util.List r0 = kotlin.text.StringsKt.split$default(r5, r6, r7, r8, r9, r10)
            int r1 = r0.size()
            r0 = 1
            if (r1 != r0) goto Le0
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = "getDefault(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r3 = r5.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r1 = 2
            java.lang.String r0 = "c"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r3, r0, r7, r1, r10)
            if (r0 == 0) goto Le0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r5)
            java.lang.String r0 = ".d0"
            r1.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L4c:
            boolean r0 = r11.g
            if (r0 == 0) goto L5d
            kotlin.Lazy r0 = r11.h
            java.lang.Object r1 = r0.getValue()
            java.util.Set r1 = (java.util.Set) r1
            java.lang.String r0 = r14.LIZIZ
            r1.add(r0)
        L5d:
            X.0zrq r4 = X.C1916670zrq.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "componentShow:btm:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ",realBtm:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ",params:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ",nodeTag:"
            r1.append(r0)
            java.lang.String r0 = r14.LIZIZ
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DitoBtmV2Plugin"
            r4.d(r0, r1)
            com.bytedance.ies.ugc.aweme.dito.core.DitoFragment r0 = r11.LIZIZ()
            if (r0 == 0) goto Le6
            if (r2 == 0) goto L9a
            org.json.JSONObject r10 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONObject(r2)
        L9a:
            java.lang.String r6 = "life_service_btm_components_module_show"
            if (r10 != 0) goto La3
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
        La3:
            java.util.Map r0 = X.C1008860cFd.LJIIIIZZ(r0, r3)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r5 = r0.iterator()
        Laf:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Le3
            java.lang.Object r2 = r5.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r0 = r2.getValue()
            if (r0 == 0) goto Laf
            java.lang.Object r1 = r2.getKey()     // Catch: java.lang.Exception -> Ld3
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Ld3
            java.lang.Object r0 = r2.getValue()     // Catch: java.lang.Exception -> Ld3
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> Ld3
            r10.put(r1, r0)     // Catch: java.lang.Exception -> Ld3
            goto Laf
        Ld3:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.aw.p.too3.bt.btm3"
            java.lang.String r2 = "senpoie"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto Laf
        Le0:
            r3 = r5
            goto L4c
        Le3:
            X.C1002310c54.LIZLLL(r6, r10)
        Le6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.plugin.DitoBtmV2Plugin.LJIILL(java.util.Map, java.lang.String, X.0zhb):void");
    }

    public final void LJIILLIIL(BaseDitoView<?> baseDitoView, Map<String, Object> map, String str, C1910320zhb c1910320zhb, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("componentShow wait layout size，nodeTag:");
        sb.append(c1910320zhb.LIZIZ);
        sb.append(",hasCost:");
        sb.append(jCurrentTimeMillis);
        c1916670zrq.d("DitoBtmV2Plugin", StringBuilderCache.release(sb));
        if (jCurrentTimeMillis < this.f) {
            OneShotPreDrawListener.Companion.add(baseDitoView, new ALambdaS1S1500100_37(baseDitoView, this, baseDitoView, map, str, c1910320zhb, j, 0));
            return;
        }
        if (baseDitoView.LJJJ()) {
            LJIILL(map, str, c1910320zhb);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("componentShow wait layout size timeout, nodeTag:");
        sb2.append(c1910320zhb.LIZIZ);
        sb2.append(",maxWait:");
        sb2.append(this.f);
        c1916670zrq.w("DitoBtmV2Plugin", StringBuilderCache.release(sb2));
    }
}
