package com.bytedance.bdp.serviceapi.defaults.event;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.bdpbase.util.PreloadRecordUtil;
import com.tt.miniapphost.entity.OatVerifyEntity;
import kotlin.Deprecated;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpPageTimelineService extends IBdpService {
    void bdpPluginReady(String str, long j);

    void bdpShowAndOpen(String str, SchemaInfo schemaInfo, long j, String str2);

    void launchSuccess(String str);

    @Deprecated(message = "使用带BdpLoadErrorCodeEvent的方法替换")
    void loadFailed(String str, BdpLoadFailedType bdpLoadFailedType, String str2);

    @Deprecated(message = "使用带BdpLoadErrorCodeEvent的方法替换")
    void loadFailed(String str, BdpLoadFailedType bdpLoadFailedType, String str2, JSONObject jSONObject);

    void loadFailed(String str, IErrorCodeEvent iErrorCodeEvent);

    void openActivity(String str, String str2, BdpRouteType bdpRouteType, long j, OatVerifyEntity oatVerifyEntity);

    void routeStart(String str, SchemaInfo schemaInfo, long j, PreloadRecordUtil.RecordData recordData);

    void schemaError(String str, long j, String str2, String str3);

    void ttWebViewDownload(String str, long j);
}
