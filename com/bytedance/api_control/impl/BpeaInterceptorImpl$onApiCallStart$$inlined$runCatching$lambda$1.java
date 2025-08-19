package com.bytedance.api_control.impl;

import X.C1237540iCT;
import X.C1243840iMd;
import X.C1243880iMh;
import X.C1243890iMi;
import X.C1244150iN8;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.bpea.impl.util.AppLogReportUtil;
import com.bytedance.timonbase.utils.TMThreadUtils;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class BpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1 extends Lambda implements Function0<C1243840iMd> {
    public final /* synthetic */ long $bpeaCheckerCost;
    public final /* synthetic */ CertContext $certContext$inlined;
    public final /* synthetic */ long $startTime;
    public final /* synthetic */ BpeaInterceptorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BpeaInterceptorImpl$onApiCallStart$$inlined$runCatching$lambda$1(long j, long j2, BpeaInterceptorImpl bpeaInterceptorImpl, CertContext certContext) {
        super(0);
        this.$startTime = j;
        this.$bpeaCheckerCost = j2;
        this.this$0 = bpeaInterceptorImpl;
        this.$certContext$inlined = certContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, X.0iMh] */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ C1243840iMd invoke() throws JSONException {
        String strCertToken;
        String strCertToken2;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Throwable th = new Throwable();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LIZ = C1243890iMi.LIZ(this.$certContext$inlined, true);
        objectRef.element = LIZ;
        booleanRef.element = LIZ.LIZJ;
        Cert cert = this.$certContext$inlined.getCert();
        String str = null;
        if (cert != null) {
            strCertToken = cert.certToken();
        } else {
            strCertToken = null;
        }
        C1244150iN8.LIZIZ(LIZ, th, "Bpea", strCertToken, this.$certContext$inlined.getApiId());
        C1244150iN8.LIZ(LIZ, th, this.$certContext$inlined);
        if (!booleanRef.element) {
            Lazy lazy = TMThreadUtils.LIZ;
            TMThreadUtils.LIZ(new ALambdaS552S0200000_27(this, th, 4));
        }
        long jNanoTime = System.nanoTime() - this.$startTime;
        JSONObject jSONObjectPut = new JSONObject().put("cover_status", "bpea");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bpea_checker_duration", Float.valueOf(this.$bpeaCheckerCost / 1000000.0f));
        float f = jNanoTime / 1000000.0f;
        C1237540iCT.LIZIZ(null, jSONObjectPut, jSONObject.put("bpea_entry_start_duration", Float.valueOf(f)), this.this$0.LIZ);
        ThreadLocal<JSONObject> threadLocal = AppLogReportUtil.LIZ;
        AppLogReportUtil.LIZJ(booleanRef.element, "bpea", f, this.$bpeaCheckerCost / 1000000.0f);
        if (booleanRef.element) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invokeFailed，intercept by BPEA, cert: ");
            Cert cert2 = this.$certContext$inlined.getCert();
            if (cert2 != null) {
                strCertToken2 = cert2.certToken();
            } else {
                strCertToken2 = null;
            }
            sb.append(strCertToken2);
            sb.append(", entry_token: ");
            sb.append(this.$certContext$inlined.getEntryToken());
            sb.append(", rule: ");
            C1243880iMh c1243880iMh = (C1243880iMh) objectRef.element;
            if (c1243880iMh != null) {
                str = c1243880iMh.LIZIZ;
            }
            sb.append(str);
            return new C1243840iMd(-100, StringBuilderCache.release(sb));
        }
        return new C1243840iMd(0, "invokeSuccess");
    }
}
