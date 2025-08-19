package com.tt.miniapphost.util;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.monitor.BdpExceptionMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.CoreEventService;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ExceptionUtils {
    public static void reportCustomException(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, String str, Throwable th, JSONObject jSONObject) {
        reportCustomException(bdpAppContext, schemaInfo, metaInfo, str, null, null, th, jSONObject);
    }

    public static void reportExceptionEvent(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, String str, String str2, String str3, String str4) {
        MetaInfo metaInfo2 = metaInfo;
        SchemaInfo schemeInfo = schemaInfo;
        if (schemeInfo == null && bdpAppContext != null) {
            schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        }
        if (metaInfo2 == null && bdpAppContext != null) {
            metaInfo2 = bdpAppContext.getAppInfo().getMetaInfo();
        }
        BdpAppEvent.EventSender eventSender = null;
        JSONObject jSONObjectLIZ = EcoCoreEvent.LIZ(bdpAppContext, schemeInfo, metaInfo2, null);
        if (bdpAppContext != null) {
            eventSender = ((CoreEventService) bdpAppContext.getService(CoreEventService.class)).getEventSender();
        }
        BdpExceptionMonitor.reportExceptionEvent(schemeInfo, metaInfo2, str, str2, str3, str4, jSONObjectLIZ, eventSender);
    }

    public static void reportCustomException(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, String str, String str2, String str3, Throwable th, JSONObject jSONObject) {
        MetaInfo metaInfo2 = metaInfo;
        SchemaInfo schemeInfo = schemaInfo;
        if (schemeInfo == null && bdpAppContext != null) {
            schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        }
        if (metaInfo2 == null && bdpAppContext != null) {
            metaInfo2 = bdpAppContext.getAppInfo().getMetaInfo();
        }
        BdpAppEvent.EventSender eventSender = null;
        JSONObject jSONObjectLIZ = EcoCoreEvent.LIZ(bdpAppContext, schemeInfo, metaInfo2, null);
        if (bdpAppContext != null) {
            eventSender = ((CoreEventService) bdpAppContext.getService(CoreEventService.class)).getEventSender();
        }
        BdpExceptionMonitor.reportCustomException(schemeInfo, metaInfo2, str, str2, str3, th, jSONObject, jSONObjectLIZ, eventSender);
    }

    public static void reportIPCCustomException(BdpAppContext bdpAppContext, SchemaInfo schemaInfo, MetaInfo metaInfo, String str, String str2, String str3, Throwable th, JSONObject jSONObject) {
        MetaInfo metaInfo2 = metaInfo;
        SchemaInfo schemeInfo = schemaInfo;
        if (schemeInfo == null && bdpAppContext != null) {
            schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        }
        if (metaInfo2 == null && bdpAppContext != null) {
            metaInfo2 = bdpAppContext.getAppInfo().getMetaInfo();
        }
        BdpExceptionMonitor.reportIPCCustomException(schemeInfo, metaInfo2, str, str2, str3, th, jSONObject, EcoCoreEvent.LIZ(bdpAppContext, schemeInfo, metaInfo2, null));
    }
}
