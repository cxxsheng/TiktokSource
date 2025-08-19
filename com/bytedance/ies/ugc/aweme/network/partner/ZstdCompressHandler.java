package com.bytedance.ies.ugc.aweme.network.partner;

import X.C1288920jXL;
import X.C1291460jbR;
import X.C1291480jbT;
import X.C894903Uy;
import X.InterfaceC1115790f26;
import X.InterfaceC1291470jbS;
import X.InterfaceC1291490jbU;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ZstdCompressHandler implements InterfaceC1291470jbS, InterfaceC1115790f26, InterfaceC1291490jbU {
    public static final ZstdCompressHandler LIZ = new ZstdCompressHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    @Override // X.InterfaceC1291470jbS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest r6, com.bytedance.frameworks.baselib.netx.partner.NetworkChain r7) {
        /*
            r5 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.frameworks.baselib.netx.partner.mutable.MutableUrl r0 = r6.LIZIZ
            X.03UC r0 = r0.LJFF
            java.lang.String r4 = r0.LIZ()
            X.0jcC r2 = X.C1291930jcC.LIZ
            monitor-enter(r2)
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)     // Catch: java.lang.Throwable -> L70
            java.util.Map<java.lang.String, java.lang.String> r0 = X.C1291930jcC.LJ     // Catch: java.lang.Throwable -> L70
            r1 = 0
            if (r0 == 0) goto L27
            java.lang.Object r3 = r0.get(r4)     // Catch: java.lang.Throwable -> L70
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L70
            if (r3 != 0) goto L31
        L27:
            com.bytedance.keva.Keva r0 = X.C1291930jcC.LIZJ     // Catch: java.lang.Throwable -> L70
            java.lang.String r3 = r0.getString(r4, r1)     // Catch: java.lang.Throwable -> L70
            if (r3 != 0) goto L31
            monitor-exit(r2)
            return
        L31:
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r3)     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L51
            r0.intValue()     // Catch: java.lang.Throwable -> L70
            com.bytedance.keva.Keva r0 = X.C1291930jcC.LIZIZ     // Catch: java.lang.Throwable -> L70
            java.lang.String r1 = r0.getString(r3, r1)     // Catch: java.lang.Throwable -> L70
            if (r1 == 0) goto L4e
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L70
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L70
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L4e
            goto L55
        L4e:
            java.lang.String r3 = ""
            goto L55
        L51:
            java.lang.String r3 = ""
            monitor-exit(r2)
            goto L56
        L55:
            monitor-exit(r2)
        L56:
            r7.LIZIZ(r5, r3)
            X.0jXL r2 = r6.LIZJ
            java.lang.String r1 = "accept-encoding"
            java.lang.String r0 = "gzip, deflate, br, ttzip"
            r2.LIZ(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L6f
            X.0jXL r1 = r6.LIZJ
            java.lang.String r0 = "ttzip-version"
            r1.LIZ(r0, r3)
        L6f:
            return
        L70:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.network.partner.ZstdCompressHandler.LJI(com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest, com.bytedance.frameworks.baselib.netx.partner.NetworkChain):void");
    }

    @Override // X.InterfaceC1115790f26
    public final void LIZJ(C1291480jbT<?> response, NetworkChain chain) {
        String str;
        RetrofitMetrics retrofitMetrics;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Object objLIZ = C1291460jbR.LIZ(this, chain);
        if (!(objLIZ instanceof String) || (str = (String) objLIZ) == null || (retrofitMetrics = chain.LIZIZ) == null) {
            return;
        }
        C1288920jXL c1288920jXL = response.LIZLLL;
        String strLIZJ = c1288920jXL.LIZJ("x-tt-logid");
        String strLIZJ2 = c1288920jXL.LIZJ("ttzip-version");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, response.LIZ.LJFF.LIZ());
        eventJsonBuilderNewBuilder.addValuePair("logid", strLIZJ);
        eventJsonBuilderNewBuilder.addValuePair("request_ttzip_version", str);
        eventJsonBuilderNewBuilder.addValuePair("response_ttzip_version", strLIZJ2);
        eventJsonBuilderNewBuilder.addValuePair("stream_read_size", retrofitMetrics.extra.get("streamReadByteCount"));
        eventJsonBuilderNewBuilder.addValuePair("received_size", retrofitMetrics.extra.get("receivedByteCount"));
        eventJsonBuilderNewBuilder.addValuePair("stream_read_time", retrofitMetrics.extra.get("streamReadTime"));
        eventJsonBuilderNewBuilder.addValuePair("err_code", retrofitMetrics.extra.get("zstd_err_code"));
        TerminalMonitor.monitorCommonLog("zstd_api_all", eventJsonBuilderNewBuilder.build());
    }

    @Override // X.InterfaceC1291490jbU
    public final boolean LJ(MutableRequest request, NetworkChain chain, Throwable throwable, int i, boolean z) {
        String str;
        RetrofitMetrics retrofitMetrics;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Object objLIZ = C1291460jbR.LIZ(this, chain);
        if (objLIZ instanceof String) {
            str = (String) objLIZ;
        } else {
            str = null;
        }
        if (str == null || (retrofitMetrics = chain.LIZIZ) == null) {
            return false;
        }
        C1288920jXL c1288920jXL = request.LIZJ;
        String strLIZJ = c1288920jXL.LIZJ("x-tt-logid");
        String strLIZJ2 = c1288920jXL.LIZJ("ttzip-version");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, request.LIZIZ.LJFF.LIZ());
        eventJsonBuilderNewBuilder.addValuePair("logid", strLIZJ);
        eventJsonBuilderNewBuilder.addValuePair("request_ttzip_version", str);
        eventJsonBuilderNewBuilder.addValuePair("response_ttzip_version", strLIZJ2);
        eventJsonBuilderNewBuilder.addValuePair("stream_read_size", retrofitMetrics.extra.get("streamReadByteCount"));
        eventJsonBuilderNewBuilder.addValuePair("received_size", retrofitMetrics.extra.get("receivedByteCount"));
        eventJsonBuilderNewBuilder.addValuePair("stream_read_time", retrofitMetrics.extra.get("streamReadTime"));
        eventJsonBuilderNewBuilder.addValuePair("err_code", retrofitMetrics.extra.get("zstd_err_code"));
        eventJsonBuilderNewBuilder.addValuePair("err_msg", throwable.getMessage());
        TerminalMonitor.monitorCommonLog("zstd_api_all", eventJsonBuilderNewBuilder.build());
        return false;
    }
}
