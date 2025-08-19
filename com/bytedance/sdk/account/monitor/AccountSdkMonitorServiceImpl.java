package com.bytedance.sdk.account.monitor;

import X.C0VIP;
import X.C0VZU;
import X.C440020H7d;
import X.InterfaceC802540VTl;
import android.content.Context;
import com.bytedance.common.utility.StringUtils;
import com.ss.android.TTAccountConfig;
import com.ss.android.account.TTAccountInit;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class AccountSdkMonitorServiceImpl implements IAccountSdkMonitorService {
    @Override // com.bytedance.sdk.account.monitor.IAccountSdkMonitorService
    public boolean isDebug() {
        return false;
    }

    @Override // com.bytedance.sdk.account.monitor.IAccountSdkMonitorService
    public Map<String, Object> getOverrideCommonParams(String str) {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("params_for_special", "uc_login"));
    }

    @Override // com.bytedance.sdk.account.monitor.IAccountSdkMonitorService
    public Map<String, Object> getMonitorCommonParams(String str) throws IOException {
        Context applicationContext;
        String str2 = C0VIP.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        Pair[] pairArr = {TuplesKt.to("passport-sdk-version", 601138), TuplesKt.to("passport_sdk_version", 601138)};
        do {
            Pair pair = pairArr[i];
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
            i++;
        } while (i < 2);
        TTAccountConfig tTAccountConfig = TTAccountInit.LIZIZ;
        if (tTAccountConfig != null) {
            applicationContext = tTAccountConfig.getApplicationContext();
        } else {
            applicationContext = null;
        }
        String strLIZ = "";
        if (applicationContext != null) {
            String str3 = C440020H7d.LIZ;
            if (!StringUtils.isEmpty(str3)) {
                strLIZ = str3;
            } else if (!C440020H7d.LIZIZ) {
                C440020H7d.LIZIZ = true;
                strLIZ = C440020H7d.LIZ(applicationContext);
            }
        }
        linkedHashMap.put("process_name", strLIZ);
        if (C0VZU.LIZ(str2)) {
            linkedHashMap.put("trace_id", str2);
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.sdk.account.monitor.IAccountSdkMonitorService, X.C14W1
    public boolean onEvent(String str, JSONObject jSONObject) {
        InterfaceC802540VTl monitor;
        TTAccountConfig tTAccountConfig = TTAccountInit.LIZIZ;
        if (tTAccountConfig != null && (monitor = tTAccountConfig.getMonitor()) != null) {
            monitor.onEvent(str, jSONObject);
            if (Unit.INSTANCE != null) {
                return true;
            }
            return false;
        }
        return false;
    }
}
