package com.bytedance.bdp.appbase.base.schema;

import X.C0J07;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.schema.BdpSchemaEncodeService;
import com.bytedance.bdp.bdpbase.service.schema.SchemaActionEnum;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpSchemaEncodeServiceImpl implements BdpSchemaEncodeService {
    public static final C0J07 Companion = new Object() { // from class: X.0J07
    };

    @Override // com.bytedance.bdp.bdpbase.service.schema.BdpSchemaEncodeService
    public String generateUniqId(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        String str = new SimpleDateFormat("yyyyMMddHHmmssSSS", Locale.getDefault()).format(new Date());
        String deviceId = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getDeviceId(appId);
        String strRandomString = SafetyUtil.RandomString(6);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('A');
        sb.append(str);
        sb.append(deviceId);
        sb.append(strRandomString);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.bdp.bdpbase.service.schema.BdpSchemaEncodeService
    public void sendMpSchemaEncodeResultEvent(final SchemaInfo schemaInfo, final SchemaActionEnum schemaAction, final String callStack, boolean z, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(schemaAction, "schemaAction");
        Intrinsics.checkNotNullParameter(callStack, "callStack");
        final String schema = schemaInfo.toSchema();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMpSchemaEncodeResultEvent, schema: ");
        sb.append(schema);
        sb.append(", callStack: ");
        sb.append(callStack);
        BdpLogger.i("BdpSchemaEncodeServiceImpl", StringBuilderCache.release(sb));
        BdpAppEvent.Builder builder = BdpAppEvent.builder("mp_schema_encode_result", schemaInfo, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0J06
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public final void lazyParams() {
                int length;
                kv("schema", schema);
                kv("schema_length", Integer.valueOf(schema.length()));
                String customField = schemaInfo.getCustomField("bdp_log");
                int length2 = 0;
                if (customField != null) {
                    length = customField.length();
                } else {
                    length = 0;
                }
                kv("bdplog_length", Integer.valueOf(length));
                String startPage = schemaInfo.getStartPage();
                if (startPage != null) {
                    length2 = startPage.length();
                }
                kv("start_page_length", Integer.valueOf(length2));
                kv("send_side", "android");
                kv("schema_action", Integer.valueOf(schemaAction.getValue()));
                kv("call_stack", callStack);
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        kv(next, jSONObject2.opt(next));
                    }
                }
            }
        });
        builder.build().flush();
    }
}
