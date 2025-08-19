package com.bytedance.bdp.app.interactgame.event;

import X.C482270Iow;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.core.UnisusIniter;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.CoreEventService;
import com.bytedance.bdp.appbase.util.MiniAppSchemaParseHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractEventService extends CoreEventService {
    @Override // com.bytedance.bdp.appbase.event.CoreEventService
    public BdpAppEvent.EventSender getEventSender() {
        return C482270Iow.LIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractEventService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.appbase.event.CoreEventService
    public JSONObject getCommonParams(JSONObject jSONObject) throws JSONException, NumberFormatException {
        IBaseBundleVersionInfo currentVersionInfo;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            BaseBundleModel baseBundle = ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).getBaseBundle();
            if (baseBundle != null) {
                currentVersionInfo = baseBundle.getBaseBundleModel().getVersionInfo();
            } else {
                currentVersionInfo = null;
            }
            if (currentVersionInfo == null) {
                currentVersionInfo = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo();
            }
            String updateVersionStr = currentVersionInfo.getUpdateVersionStr();
            Intrinsics.checkNotNullExpressionValue(updateVersionStr, "versionInfo.updateVersionStr");
            jSONObject.put("lib_version", updateVersionStr);
            jSONObject.put("miniapp_sdk_version", MiniAppVersionHelper.INSTANCE.getFullAppSdkVersion());
            jSONObject.put("report_timestamp", System.currentTimeMillis());
            jSONObject.put("plugin_ver", ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getPluginVersion());
            jSONObject.put("settings_time", MiniAppSettingsHelper.getSettingTime());
            jSONObject.put("unisus_version", UnisusIniter.getUnisusVersion());
            SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
            if (schemeInfo != null) {
                MiniAppSchemaParseHelper miniAppSchemaParseHelper = MiniAppSchemaParseHelper.INSTANCE;
                jSONObject.put("location", miniAppSchemaParseHelper.getLocation(schemeInfo));
                jSONObject.put("biz_location", miniAppSchemaParseHelper.getBizLocation(schemeInfo));
            }
            jSONObject.put("unique_id", getAppContext().getUniqueId());
            String uniqueId = getAppContext().getUniqueId();
            String str = "";
            if (uniqueId == null) {
                uniqueId = "";
            }
            jSONObject.put("session_id", uniqueId);
            DiversionTool diversionTool = (DiversionTool) getAppContext().getService(DiversionTool.class);
            jSONObject.put("group_id", diversionTool.getRealtimeGroupId());
            String realtimeRoomId = diversionTool.getRealtimeRoomId();
            if (realtimeRoomId != null) {
                str = realtimeRoomId;
            }
            jSONObject.put("room_id", str);
            jSONObject.put("poi_id", diversionTool.getPOIId());
            jSONObject.put("ad_id", diversionTool.getAdId());
            jSONObject.put("cid", diversionTool.getCId());
            String spuId = diversionTool.getSpuId();
            if (TextUtils.isEmpty(spuId)) {
                spuId = diversionTool.getProductId();
            }
            jSONObject.put("entrance_spu_id", spuId);
            jSONObject.put("entrance_product_id", spuId);
            jSONObject.put("enter_source", diversionTool.getEnterSource());
            jSONObject.put("poi_enter_page", diversionTool.getPoiEnterPage());
            jSONObject.put("detail_enter_page", diversionTool.getDetailEnterMethod());
            jSONObject.put("detail_enter_method", diversionTool.getDetailEnterPage());
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.ev.int128", "gint4comp", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("InteractEventService", "getInteractCommonParams error:", e);
            return jSONObject;
        }
    }
}
