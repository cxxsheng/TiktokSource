package com.bytedance.timon.foundation.impl;

import X.C1287960jVn;
import android.app.Application;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class EventMonitorImp$monitorInstance$2 extends Lambda implements Function0<SDKMonitor> {
    public final /* synthetic */ String $channel;
    public final /* synthetic */ Application $context;
    public final /* synthetic */ int $hostAId;
    public final /* synthetic */ C1287960jVn this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventMonitorImp$monitorInstance$2(C1287960jVn c1287960jVn, int i, String str, Application application) {
        super(0);
        this.this$0 = c1287960jVn;
        this.$hostAId = i;
        this.$channel = str;
        this.$context = application;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ SDKMonitor invoke() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("device_id", this.this$0.LIZIZ);
        jSONObject.put("host_aid", this.$hostAId);
        jSONObject.put("channel", this.$channel);
        this.this$0.getClass();
        jSONObject.put("sdk_version", "4.0.28");
        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, this.this$0.LIZJ);
        jSONObject.put("update_version_code", this.this$0.LIZLLL);
        this.this$0.getClass();
        SDKMonitorUtils.setConfigUrl("356881", CollectionsKt__CollectionsJVMKt.listOf("https://mon.snssdk.com/monitor/appmonitor/v2/settings"));
        this.this$0.getClass();
        SDKMonitorUtils.setDefaultReportUrl("356881", CollectionsKt__CollectionsJVMKt.listOf("https://mon.snssdk.com/monitor/collect/"));
        Application application = this.$context;
        this.this$0.getClass();
        SDKMonitorUtils.initMonitor(application, "356881", jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.0jVo
            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final String getSessionId() {
                return null;
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public final Map<String, String> getCommonParams() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("device_id", this.LIZ.this$0.LIZIZ);
                linkedHashMap.put("host_aid", String.valueOf(this.LIZ.$hostAId));
                linkedHashMap.put("channel", this.LIZ.$channel);
                return linkedHashMap;
            }
        });
        this.this$0.getClass();
        return SDKMonitorUtils.getInstance("356881");
    }
}
