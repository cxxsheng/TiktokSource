package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.monitor.UcMonitor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MonitorModule implements IBridgeModule {
    public IAppInfo LIZ;

    @UNBridgeMethod
    public void flush() {
        if (UcMonitor.LIZ != null) {
            UcMonitor.LIZ.flushBuffer();
        }
    }

    public MonitorModule() {
        BdpLogger.d("MonitorModule", "Init monitor");
    }

    public MonitorModule(IAppInfo iAppInfo) {
        String str;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Init monitor appinfo is ");
        sb.append(iAppInfo);
        if (StringBuilderCache.release(sb) == null) {
            str = "null";
        } else {
            str = "not null";
        }
        objArr[0] = str;
        BdpLogger.d("MonitorModule", objArr);
        this.LIZ = iAppInfo;
    }

    public void UpdateAppInfo(IAppInfo iAppInfo) {
        String str;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateAppInfo appinfo is ");
        sb.append(iAppInfo);
        if (StringBuilderCache.release(sb) == null) {
            str = "null";
        } else {
            str = "not null";
        }
        objArr[0] = str;
        BdpLogger.d("MonitorModule", objArr);
        this.LIZ = iAppInfo;
    }

    @UNBridgeMethod
    public void log(String str, JSONObject jSONObject) {
        UcMonitor.LJFF(this.LIZ, str, jSONObject);
    }

    @UNBridgeMethod
    public void duration(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        UcMonitor.LIZ(this.LIZ, str, jSONObject, jSONObject2);
    }

    @UNBridgeMethod
    public void statusRate(String str, int i, JSONObject jSONObject) {
        SchemaInfo schemeInfo;
        IAppInfo iAppInfo = this.LIZ;
        MetaInfo metaInfo = null;
        if (iAppInfo != null) {
            schemeInfo = iAppInfo.getSchemeInfo();
            metaInfo = iAppInfo.getMetaInfo();
        } else {
            schemeInfo = null;
        }
        UcMonitor.LJIIJ(schemeInfo, metaInfo, str, i, jSONObject);
    }

    @UNBridgeMethod
    public void reportError(String str, String str2, String str3) throws JSONException {
        SchemaInfo schemeInfo;
        IAppInfo iAppInfo = this.LIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("err_msg", str2);
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("extra_info", str3);
            MetaInfo metaInfo = null;
            if (iAppInfo != null) {
                schemeInfo = iAppInfo.getSchemeInfo();
                metaInfo = iAppInfo.getMetaInfo();
            } else {
                schemeInfo = null;
            }
            UcMonitor.LJIIJ(schemeInfo, metaInfo, "mp_special_error", 9400, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.se.mon.ucm", "rer", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.d("UcMonitor", e);
        }
    }

    @UNBridgeMethod
    public void event(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        UcMonitor.LIZIZ(this.LIZ, str, jSONObject, jSONObject2, jSONObject3);
    }

    @UNBridgeMethod
    public void statusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        UcMonitor.LJIIIZ(this.LIZ, str, i, jSONObject, jSONObject2);
    }
}
