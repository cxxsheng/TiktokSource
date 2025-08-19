package com.bytedance.pia.core.plugins;

import X.AbstractC2332661GCn;
import X.C2332321GBf;
import X.C2332391GBm;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class NsrPlugin extends AbstractC2332661GCn {
    @Override // X.AbstractC2332661GCn
    public final String LIZ() {
        return "nsr";
    }

    @Override // X.AbstractC2332661GCn
    public final void LIZIZ() {
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0091  */
    @Override // X.AbstractC2332661GCn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0WAR LIZLLL(X.InterfaceC1526160phz r11) {
        /*
            r10 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            X.1GBg r1 = X.C2332331GBg.LIZ
            android.net.Uri r0 = r11.getUrl()
            java.lang.String r7 = r0.toString()
            X.1GBm r6 = r10.LIZIZ
            java.lang.String r0 = "runtime"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            r1.getClass()
            com.google.gson.Gson r0 = X.C2332321GBf.LJI
            X.1GBf r0 = X.C2332271GBa.LIZ(r6, r7)
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L4c
            boolean r0 = r0.LJFF
            if (r0 != r3) goto L4c
            r0 = 1
        L28:
            r5 = 0
            if (r0 == 0) goto L4b
            X.1GBk r2 = r6.LJIIIZ
            com.bytedance.pia.core.metrics.PvEventType r1 = com.bytedance.pia.core.metrics.PvEventType.NSR_HIT
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r2.onPvEvent(r1, r0)
            kotlin.Lazy<com.bytedance.pia.core.setting.Settings> r0 = com.bytedance.pia.core.setting.Settings.LJJIII
            com.bytedance.pia.core.setting.Settings r0 = X.C19869612hv.LIZ()
            boolean r0 = r0.LJIIJJI()
            java.lang.String r8 = "nsr_render"
            if (r0 != 0) goto L4e
            X.1GBk r1 = r6.LJIIIZ
            r0 = 1007(0x3ef, float:1.411E-42)
            r1.LIZ(r8, r0)
        L4b:
            return r5
        L4c:
            r0 = 0
            goto L28
        L4e:
            com.bytedance.pia.nsr.RecordsCache r4 = X.C2332331GBg.LIZIZ
            r4.LIZ()
            X.0i6I r9 = X.C1250800iXr.LIZ(r7)
            if (r9 == 0) goto Le1
            java.util.Map<X.0i6I, X.0iW3> r0 = r4.LIZIZ
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r1 = r0.iterator()
        L65:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Ldf
            java.lang.Object r2 = r1.next()
            r0 = r2
            X.0i6I r0 = (X.C1233710i6I) r0
            boolean r0 = r0.LIZ(r9)
            if (r0 == 0) goto L65
        L78:
            X.0i6I r2 = (X.C1233710i6I) r2
            if (r2 == 0) goto Le1
            java.util.Map<X.0i6I, X.0iW3> r0 = r4.LIZIZ
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r1 = r0.get(r2)
            X.0iW3 r1 = (X.C1249680iW3) r1
            if (r1 == 0) goto Le1
            boolean r0 = r1.LIZ
            if (r0 != r3) goto L91
            r4.LIZIZ(r2)
            if (r1 == 0) goto Le1
        L91:
            java.lang.String r4 = r1.LIZIZ
            if (r4 == 0) goto Le1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[NSR] Get NSR HTML (URL: "
            r1.append(r0)
            r1.append(r7)
            r0 = 41
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 6
            X.C1GBK.LJIIIZ(r0, r1, r5)
            X.1GBk r2 = r6.LJIIIZ
            com.bytedance.pia.core.metrics.PvEventType r1 = com.bytedance.pia.core.metrics.PvEventType.NSR_HIT
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.onPvEvent(r1, r0)
            android.webkit.WebResourceResponse r3 = new android.webkit.WebResourceResponse
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream
            byte[] r1 = r4.getBytes(r0)
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.<init>(r1)
            java.lang.String r1 = "text/html"
            java.lang.String r0 = "utf-8"
            r3.<init>(r1, r0, r2)
            com.bytedance.pia.core.api.resource.LoadFrom r1 = com.bytedance.pia.core.api.resource.LoadFrom.Auto
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.0WA4 r0 = new X.0WA4
            r0.<init>(r3, r1)
            return r0
        Ldf:
            r2 = r5
            goto L78
        Le1:
            X.1GBk r1 = r6.LJIIIZ
            r0 = 1008(0x3f0, float:1.413E-42)
            r1.LIZ(r8, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pia.core.plugins.NsrPlugin.LIZLLL(X.0phz):X.0WAR");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NsrPlugin(C2332391GBm runtime, C2332321GBf manifest) {
        super(runtime);
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(manifest, "manifest");
    }
}
