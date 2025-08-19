package com.bytedance.minigame.stark;

import X.C483820IrR;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.helper.SettingsHelper;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.origin.OriginHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class StarkNavigateToGame {
    public static final StarkNavigateToGame INSTANCE = new StarkNavigateToGame();

    public final void navigateToGame(BdpAppContext bdpAppContext, String appId, JSONArray query, String extraData) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnNavigateToGame : ");
        sb.append(extraData);
        int i = 0;
        BdpLogger.d("StarkNavigateToGame", StringBuilderCache.release(sb));
        if (bdpAppContext == null) {
            BdpLogger.e("StarkNavigateToGame", "UcAppContext is null");
            return;
        }
        SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            BdpLogger.e("StarkNavigateToGame", "schema is null");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", schemeInfo.getAppId());
            jSONObject.put("extraData", extraData);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.sta.sta33", "nav2tga", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("referInfo put error:");
            sb2.append(e.getMessage());
            BdpLogger.e("StarkNavigateToGame", StringBuilderCache.release(sb2));
        }
        JSONObject jSONObject2 = new JSONObject();
        int length = query.length();
        if (length >= 0) {
            while (true) {
                try {
                    JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(query, i);
                    jSONObject2.put(JSONObjectProtectorUtils.getString(jSONObject3, "key"), JSONObjectProtectorUtils.getString(jSONObject3, "value"));
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.mi.sta.sta33", "nav2tga", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                if (i == length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        JSONObject originJson = ((OriginHelper) bdpAppContext.getService(OriginHelper.class)).getOriginJson();
        if (originJson == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(originJson)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.appId(appId);
        builder.host(SchemaInfo.Host.MICROGAME);
        builder.protocol("sslocal");
        builder.scene(SettingsHelper.INSTANCE.getSdkSettingsScene("in_mp"));
        builder.versionType(SchemaInfo.VersionType.current);
        builder.refererInfo(jSONObject);
        builder.query(jSONObject2);
        builder.customField("origin_entrance", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        builder.customField("tech_type", "7");
        builder.bdpLogLaunchFrom("in_mp");
        builder.bdpLogLocation("define");
        builder.bdpLogBizLocation(schemeInfo.getAppId());
        C483820IrR.LJFF(String.valueOf(builder.build()), true, bdpAppContext);
    }
}
