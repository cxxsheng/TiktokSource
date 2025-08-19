package com.bytedance.api_control.event;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.api.consumer.BPEAInfo;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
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
public final class ExceptionReporter$reportMonitorInvokeException$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ PrivacyEventLegacy $event;
    public final /* synthetic */ String $eventType;
    public final /* synthetic */ String $threadName;
    public final /* synthetic */ Throwable $throwable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExceptionReporter$reportMonitorInvokeException$1(Throwable th, String str, PrivacyEventLegacy privacyEventLegacy, String str2) {
        super(0);
        this.$throwable = th;
        this.$eventType = str;
        this.$event = privacyEventLegacy;
        this.$threadName = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        Object obj;
        String certToken;
        String entryToken;
        ALambdaS858S0100000_27 aLambdaS858S0100000_27 = new ALambdaS858S0100000_27(this, 11);
        HashMap map = new HashMap();
        BPEAInfo bPEAInfo = this.$event.v2;
        String str = ProfileManager.VERSION;
        if (bPEAInfo == null) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("coverByBPEA", obj);
        map.put("apiId", String.valueOf(this.$event.K));
        BPEAInfo bPEAInfo2 = this.$event.v2;
        if (bPEAInfo2 != null && (entryToken = bPEAInfo2.getEntryToken()) != null) {
            map.put("entryToken", entryToken);
        }
        BPEAInfo bPEAInfo3 = this.$event.v2;
        if (bPEAInfo3 != null && (certToken = bPEAInfo3.getCertToken()) != null) {
            map.put("certToken", certToken);
        }
        map.put("dataTypes", this.$event.b2.toString());
        Object obj2 = this.$event.u1.getInterceptResult().first;
        Intrinsics.checkExpressionValueIsNotNull(obj2, "event.controlExtra.interceptResult.first");
        if (!((Boolean) obj2).booleanValue()) {
            str = "0";
        }
        map.put("isIntercept", str);
        HashMap map2 = new HashMap();
        map2.put("EventType", this.$eventType);
        TMDataCollector tMDataCollector = TMDataCollector.INSTANCE;
        String str2 = this.$eventType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.$eventType);
        sb.append(" api_id: ");
        sb.append(this.$event.K);
        sb.append('}');
        String strRelease = StringBuilderCache.release(sb);
        String threadName = this.$threadName;
        Intrinsics.checkExpressionValueIsNotNull(threadName, "threadName");
        tMDataCollector.reportException(str2, (Function0<String>) aLambdaS858S0100000_27, strRelease, "api_control_log_type", "EnsureNotReachHere", threadName, false, (Map<String, String>) map, (Map<String, String>) map2, false);
        return Unit.INSTANCE;
    }
}
