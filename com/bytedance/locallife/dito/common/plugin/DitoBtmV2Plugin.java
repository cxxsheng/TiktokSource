package com.bytedance.locallife.dito.common.plugin;

import X.C1906380zbF;
import X.C1908520zeh;
import X.C1910330zhc;
import X.C1916390zrO;
import androidx.core.view.OneShotPreDrawListener;
import com.bytedance.locallife.dito.common.plugin.DitoBtmV2Plugin;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class DitoBtmV2Plugin extends AbsDitoLifeCyclePlugin implements Observer<C1908520zeh> {
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final boolean e = DitoCommonSettings.LIZ().getEnableBtmComponentSizeCheck();
    public final long f = DitoCommonSettings.LIZ().getBtmComponentMaxWatchLayoutTs();
    public final boolean g = true;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(43));

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null) {
            LJI().g.LJJIJIIJI().observe(ditoFragmentLJFF, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d7  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r13) {
        /*
            r12 = this;
            r11 = r13
            X.0zeh r11 = (X.C1908520zeh) r11
            X.0zrO r3 = X.C1916390zrO.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "type:"
            r1.append(r0)
            r4 = 0
            if (r11 == 0) goto Ldf
            java.lang.String r0 = r11.LIZ
        L13:
            r1.append(r0)
            java.lang.String r0 = ",ditoPage:"
            r1.append(r0)
            if (r11 == 0) goto Ldc
            com.bytedance.locallife.dito.data.DitoPage r0 = r11.LIZIZ
            if (r0 == 0) goto Ldc
            com.bytedance.locallife.dito.data.DitoPageInfo r0 = r0.getPageInfo()
            if (r0 == 0) goto Ldc
            java.lang.String r0 = r0.getSessionType()
        L2b:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "DitoBtmV2Plugin"
            r3.d(r2, r0)
            r6 = 1
            r5 = 0
            if (r11 == 0) goto Ld0
            java.lang.String r1 = r11.LIZ
            java.lang.String r0 = "API_REQUEST_SUCCESS"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != r6) goto Ld0
            r7 = r12
            com.bytedance.locallife.dito.core.DitoFragment r0 = r7.LJFF()
            if (r0 == 0) goto Ld0
            com.bytedance.locallife.dito.data.DitoPage r0 = r11.LIZIZ
            if (r0 == 0) goto Ld0
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.d
            boolean r0 = r0.compareAndSet(r5, r6)
            if (r0 == 0) goto Ld0
            com.bytedance.locallife.dito.data.DitoPage r0 = r11.LIZIZ
            if (r0 == 0) goto Ld9
            com.bytedance.locallife.dito.data.DitoPageInfo r0 = r0.getPageInfo()
            if (r0 == 0) goto Ld9
            java.util.Map r1 = r0.getGlobalBtmParams()
            if (r1 == 0) goto Lda
            java.lang.String r0 = "btm"
            java.lang.Object r9 = r1.get(r0)
        L6e:
            boolean r0 = r9 instanceof java.lang.String
            if (r0 == 0) goto Ld7
            java.lang.String r9 = (java.lang.String) r9
        L74:
            if (r1 == 0) goto Ld5
            java.lang.String r0 = "bcm"
            java.lang.Object r10 = r1.get(r0)
        L7c:
            boolean r0 = r10 instanceof java.util.Map
            if (r0 == 0) goto Ld3
            java.util.Map r10 = (java.util.Map) r10
        L82:
            com.bytedance.locallife.dito.Dito r0 = com.bytedance.locallife.dito.Dito.LIZ
            X.0zlO r1 = X.C1912680zlP.LIZIZ()
            if (r1 == 0) goto Ld1
            com.bytedance.locallife.dito.core.DitoFragment r0 = r7.LJFF()
            X.0cQd r1 = (X.C1015680cQd) r1
            java.lang.String r8 = r1.LIZIZ(r0)
        L94:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.bytedance.locallife.dito.data.DitoPage r0 = r11.LIZIZ
            if (r0 == 0) goto La6
            com.bytedance.locallife.dito.data.DitoPageInfo r0 = r0.getPageInfo()
            if (r0 == 0) goto La6
            java.lang.String r4 = r0.getPageKey()
        La6:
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
            X.0zo8 r6 = new X.0zo8
            r6.<init>()
            X.C830980Wc1.LIZJ(r6)
        Ld0:
            return
        Ld1:
            r8 = r4
            goto L94
        Ld3:
            r10 = r4
            goto L82
        Ld5:
            r10 = r4
            goto L7c
        Ld7:
            r9 = r4
            goto L74
        Ld9:
            r1 = r4
        Lda:
            r9 = r4
            goto L6e
        Ldc:
            r0 = r4
            goto L2b
        Ldf:
            r0 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.common.plugin.DitoBtmV2Plugin.onChanged(java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(java.util.Map<java.lang.String, java.lang.Object> r12, java.lang.String r13, X.C1910330zhc r14) throws org.json.JSONException {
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
            if (r1 != r0) goto La6
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = "getDefault()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r3 = r5.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r1 = 2
            java.lang.String r0 = "c"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r3, r0, r7, r1, r10)
            if (r0 == 0) goto La6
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
            X.0zrO r4 = X.C1916390zrO.LIZ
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
            com.bytedance.locallife.dito.Dito r0 = com.bytedance.locallife.dito.Dito.LIZ
            X.0zlO r1 = X.C1912680zlP.LIZIZ()
            if (r1 == 0) goto La5
            com.bytedance.locallife.dito.core.DitoFragment r0 = r11.LJFF()
            if (r2 == 0) goto La0
            org.json.JSONObject r10 = X.C1910160zhL.LJI(r2)
        La0:
            X.0cQd r1 = (X.C1015680cQd) r1
            r1.LJFF(r0, r10, r3)
        La5:
            return
        La6:
            r3 = r5
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.common.plugin.DitoBtmV2Plugin.LJIJI(java.util.Map, java.lang.String, X.0zhc):void");
    }

    public final void LJIJJ(final BaseDitoView<?> baseDitoView, final Map<String, Object> map, final String str, final C1910330zhc c1910330zhc, final long j) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("componentShow wait layout size，nodeTag:");
        sb.append(c1910330zhc.LIZIZ);
        sb.append(",hasCost:");
        sb.append(jCurrentTimeMillis);
        c1916390zrO.d("DitoBtmV2Plugin", StringBuilderCache.release(sb));
        if (jCurrentTimeMillis < this.f) {
            OneShotPreDrawListener.add(baseDitoView, new Runnable() { // from class: X.0zoC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    DitoBtmV2Plugin ditoBtmV2Plugin = this;
                    BaseDitoView baseDitoView2 = baseDitoView;
                    ditoBtmV2Plugin.getClass();
                    if (baseDitoView2.getWidth() > 0 && baseDitoView2.getHeight() > 0) {
                        this.LJIJI(map, str, c1910330zhc);
                        return;
                    }
                    final BaseDitoView baseDitoView3 = baseDitoView;
                    final DitoBtmV2Plugin ditoBtmV2Plugin2 = this;
                    final Map map2 = map;
                    final String str2 = str;
                    final C1910330zhc c1910330zhc2 = c1910330zhc;
                    final long j2 = j;
                    TimonTransmit.android_view_View_post(baseDitoView3, new Runnable() { // from class: X.0zoB
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            ditoBtmV2Plugin2.LJIJJ(baseDitoView3, map2, str2, c1910330zhc2, j2);
                        }
                    });
                }
            });
            return;
        }
        if (baseDitoView.LJJIJIIJIL()) {
            LJIJI(map, str, c1910330zhc);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("componentShow wait layout size timeout, nodeTag:");
        sb2.append(c1910330zhc.LIZIZ);
        sb2.append(",maxWait:");
        sb2.append(this.f);
        c1916390zrO.w("DitoBtmV2Plugin", StringBuilderCache.release(sb2));
    }
}
