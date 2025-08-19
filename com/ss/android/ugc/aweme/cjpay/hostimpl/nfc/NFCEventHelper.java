package com.ss.android.ugc.aweme.cjpay.hostimpl.nfc;

import X.C404380Fmb;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcLaunchData;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcRouteData;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class NFCEventHelper {
    public NfcLaunchData LIZ = new NfcLaunchData(0);
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(386));

    public final void LIZ(String str, JSONObject jSONObject) {
        String string;
        Integer numValueOf;
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report: eventName=");
        sb.append(str);
        sb.append(", eventParams=");
        sb.append(jSONObject);
        aLogServiceLIZJ.i("NFCEventHelper", StringBuilderCache.release(sb));
        KtSafeMethodExtensionKt.safePut(jSONObject, "params_for_special", "tppp");
        NfcRouteData routeData = this.LIZ.getRouteData();
        KtSafeMethodExtensionKt.safePut(jSONObject, "action", routeData.getAction());
        KtSafeMethodExtensionKt.safePut(jSONObject, "tid", routeData.getTid());
        KtSafeMethodExtensionKt.safePut(jSONObject, "bid", routeData.getBid());
        KtSafeMethodExtensionKt.safePut(jSONObject, "code_id", routeData.getToken());
        KtSafeMethodExtensionKt.safePut(jSONObject, "boot_type", this.LIZ.getBootType());
        KtSafeMethodExtensionKt.safePut(jSONObject, "is_cold_launch", C404380Fmb.LJFF(this.LIZ.isColdLaunch()));
        KtSafeMethodExtensionKt.safePut(jSONObject, "is_new_intent", C404380Fmb.LJFF(this.LIZ.getLaunchFromNewIntent()));
        KtSafeMethodExtensionKt.safePut(jSONObject, "call_referrer", this.LIZ.getCallReferrer());
        KtSafeMethodExtensionKt.safePut(jSONObject, "origin_schema", routeData.getOriginSchema());
        KtSafeMethodExtensionKt.safePut(jSONObject, "launch_duration", Long.valueOf(this.LIZ.getHostLaunchDurationMs()));
        TTNetService tTNetService = (TTNetService) CJServiceManager.INSTANCE.getService(TTNetService.class);
        if (tTNetService == null || (numValueOf = Integer.valueOf(tTNetService.getEffectiveConnectionType())) == null || (string = numValueOf.toString()) == null) {
            string = "";
        }
        KtSafeMethodExtensionKt.safePut(jSONObject, "net_state", string);
        CJHelper.LIZ().onEventV3(str, jSONObject);
    }
}
