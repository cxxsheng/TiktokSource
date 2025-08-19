package com.minigame.merge.miniapp.game;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class DiversionTool extends ContextService<BdpAppContext> {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public String getGroupId() {
        return getGroupId(null);
    }

    public String getAdId() {
        String str = this.k;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.k;
    }

    public String getCId() {
        String str = this.l;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.l;
    }

    public String getDetailEnterMethod() {
        String str = this.j;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.j;
    }

    public String getDetailEnterPage() {
        String str = this.i;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.i;
    }

    public String getEnterSource() {
        String str = this.g;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.g;
    }

    public String getPOIId() {
        String str = this.e;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.e;
    }

    public String getPoiEnterPage() {
        String str = this.h;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.h;
    }

    public String getRealtimeGroupId() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        return getGroupId(null);
    }

    public String getSpuId() {
        String str = this.f;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.f;
    }

    public final boolean entityIsUsefullInBdp() {
        IAppInfo appInfo;
        if (!ProcessUtil.isMiniGameProcess(HostAppInfoUtil.getHostApplication()) || (appInfo = getAppContext().getAppInfo()) == null) {
            return false;
        }
        refreshData(appInfo);
        return true;
    }

    public String getRealtimeRoomId() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp() || TextUtils.isEmpty(this.d)) {
            return "";
        }
        return this.d;
    }

    public String getAwemeId() {
        try {
            return new JSONObject(getAppContext().getAppInfo().getBdpLog()).optString("aweme_uid", null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.div1", "gawid", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public String getBlockGid() {
        if (!TextUtils.isEmpty(this.c)) {
            return this.c;
        }
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (appInfo == null) {
            return null;
        }
        refreshData(appInfo);
        if (TextUtils.isEmpty(this.c)) {
            return null;
        }
        return this.c;
    }

    public DiversionTool(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.c = "";
        this.a = "";
    }

    public String getGroupId(IAppInfo iAppInfo) {
        if (!TextUtils.isEmpty(this.a)) {
            return this.a;
        }
        if (!ProcessUtil.isMiniGameProcess(HostAppInfoUtil.getHostApplication())) {
            return "";
        }
        if (iAppInfo == null && (iAppInfo = getAppContext().getAppInfo()) == null) {
            return this.a;
        }
        refreshData(iAppInfo);
        return this.a;
    }

    public void refreshData(IAppInfo iAppInfo) {
        String bdpLog = iAppInfo.getBdpLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initBdpLog: ");
        sb.append(bdpLog);
        AppBrandLogger.d("tmg_DiversionTool", StringBuilderCache.release(sb));
        try {
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.div1", "inbdpl", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("tmg_DiversionTool", e);
        }
        if (!TextUtils.isEmpty(bdpLog)) {
            initValueFromJson(new JSONObject(bdpLog), true);
        } else {
            initValueFromJson(null, true);
        }
        if (TextUtils.isEmpty(this.b)) {
            String extraJson = iAppInfo.getExtraJson();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initExtra: ");
            sb2.append(extraJson);
            AppBrandLogger.d("tmg_DiversionTool", StringBuilderCache.release(sb2));
            try {
                if (!TextUtils.isEmpty(extraJson)) {
                    initValueFromJson(new JSONObject(extraJson).optJSONObject("event_extra"), false);
                    return;
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.gam.div1", "inex", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.e("tmg_DiversionTool", e2);
            }
            initValueFromJson(null, false);
        }
    }

    public final void initValueFromJson(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            if (z) {
                this.d = "";
                this.e = null;
                this.k = null;
                this.l = null;
                this.f = null;
                this.g = null;
                this.h = null;
                this.i = null;
                this.j = null;
                return;
            }
            this.b = "";
            return;
        }
        this.b = jSONObject.optString("group_id");
        if (TextUtils.isEmpty(this.a)) {
            this.a = this.b;
        }
        if (z) {
            if (TextUtils.isEmpty(this.c)) {
                this.c = jSONObject.optString("block_gid");
            }
            this.d = jSONObject.optString("room_id");
            this.e = jSONObject.optString("poi_id", null);
            this.k = jSONObject.optString("ad_id");
            this.l = jSONObject.optString("cid");
            this.f = jSONObject.optString("spu_id", null);
            this.g = jSONObject.optString("enter_source", null);
            this.h = jSONObject.optString("poi_enter_page", null);
            this.i = jSONObject.optString("detail_enter_page", null);
            this.j = jSONObject.optString("detail_enter_method", null);
        }
    }
}
