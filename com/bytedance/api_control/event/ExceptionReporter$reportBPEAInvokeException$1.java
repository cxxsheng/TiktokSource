package com.bytedance.api_control.event;

import X.C1246840iRT;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timonbase.report.TMDataCollector;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes21.dex */
public final class ExceptionReporter$reportBPEAInvokeException$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ CertContext $certContext;
    public final /* synthetic */ String $eventType;
    public final /* synthetic */ String $threadName;
    public final /* synthetic */ Throwable $throwable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExceptionReporter$reportBPEAInvokeException$1(Throwable th, String str, CertContext certContext, String str2) {
        super(0);
        this.$throwable = th;
        this.$eventType = str;
        this.$certContext = certContext;
        this.$threadName = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        boolean z;
        String str;
        String strCertToken;
        String strCertToken2;
        ALambdaS858S0100000_27 aLambdaS858S0100000_27 = new ALambdaS858S0100000_27(this, 10);
        HashMap map = new HashMap();
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        int apiId = this.$certContext.getApiId();
        heliosEnvImpl.getClass();
        C1246840iRT.LJ.getClass();
        if (C1246840iRT.LIZ(apiId) != null) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        Intrinsics.checkExpressionValueIsNotNull(boolValueOf, "HeliosEnvImpl.get().isCoverAPI(certContext.apiId)");
        if (boolValueOf.booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("coverByMonitor", str);
        map.put("apiId", String.valueOf(this.$certContext.getApiId()));
        String entryToken = this.$certContext.getEntryToken();
        if (entryToken != null) {
            map.put("entryToken", entryToken);
        }
        Cert cert = this.$certContext.getCert();
        if (cert != null && (strCertToken2 = cert.certToken()) != null) {
            map.put("certToken", strCertToken2);
        }
        String[] entryDataTypes = this.$certContext.getEntryDataTypes();
        if (entryDataTypes != null) {
            map.put("dataTypes", entryDataTypes.toString());
        }
        Integer entryCategory = this.$certContext.getEntryCategory();
        if (entryCategory != null) {
            map.put("entryCategory", String.valueOf(entryCategory.intValue()));
        }
        HashMap map2 = new HashMap();
        map2.put("EventType", this.$eventType);
        TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
        String str2 = this.$eventType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.$eventType);
        sb.append(" failed api_id: ");
        sb.append(this.$certContext.getApiId());
        sb.append(", certToken: ");
        Cert cert2 = this.$certContext.getCert();
        if (cert2 != null) {
            strCertToken = cert2.certToken();
        } else {
            strCertToken = null;
        }
        sb.append(strCertToken);
        String strRelease = StringBuilderCache.release(sb);
        String threadName = this.$threadName;
        Intrinsics.checkExpressionValueIsNotNull(threadName, "threadName");
        tMDataCollector.reportException(str2, (Function0<String>) aLambdaS858S0100000_27, strRelease, "api_control_log_type", "EnsureNotReachHere", threadName, false, (Map<String, String>) map, (Map<String, String>) map2, false);
        return Unit.INSTANCE;
    }
}
