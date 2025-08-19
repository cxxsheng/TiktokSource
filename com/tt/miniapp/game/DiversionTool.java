package com.tt.miniapp.game;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class DiversionTool extends ContextService<BdpAppContext> {
    public String mAdId;
    public String mBlockGid;
    public String mCId;
    public String mColdLaunchGroupId;
    public String mDetailEnterMethod;
    public String mDetailEnterPage;
    public String mEnterSource;
    public String mPoiEnterPage;
    public String mPoiId;
    public String mProductId;
    public String mRealtimeGroupId;
    public String mRealtimeRoomId;
    public String mSpuId;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public String getGroupId() {
        return getGroupId(null);
    }

    public String getAdId() {
        String str = this.mAdId;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.mAdId;
    }

    public String getCId() {
        String str = this.mCId;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.mCId;
    }

    public String getDetailEnterMethod() {
        String str = this.mDetailEnterMethod;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.mDetailEnterMethod;
    }

    public String getDetailEnterPage() {
        String str = this.mDetailEnterPage;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.mDetailEnterPage;
    }

    public String getEnterSource() {
        String str = this.mEnterSource;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.mEnterSource;
    }

    public String getPOIId() {
        String str = this.mPoiId;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.mPoiId;
    }

    public String getPoiEnterPage() {
        String str = this.mPoiEnterPage;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.mPoiEnterPage;
    }

    public String getProductId() {
        String str = this.mProductId;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.mProductId;
    }

    public String getRealtimeGroupId() {
        String str = this.mRealtimeGroupId;
        if (str != null) {
            return str;
        }
        return getGroupId(null);
    }

    public String getSpuId() {
        String str = this.mSpuId;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp()) {
            return null;
        }
        return this.mSpuId;
    }

    private boolean entityIsUsefullInBdp() {
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (appInfo == null) {
            return false;
        }
        refreshData(appInfo);
        return true;
    }

    public String getRealtimeRoomId() {
        String str = this.mRealtimeRoomId;
        if (str != null) {
            return str;
        }
        if (!entityIsUsefullInBdp() || TextUtils.isEmpty(this.mRealtimeRoomId)) {
            return "";
        }
        return this.mRealtimeRoomId;
    }

    public String getAwemeId() {
        try {
            return new JSONObject(getAppContext().getAppInfo().getBdpLog()).optString("aweme_uid", null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.gam.div1", "gawid", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public String getBlockGid() {
        if (!TextUtils.isEmpty(this.mBlockGid)) {
            return this.mBlockGid;
        }
        IAppInfo appInfo = getAppContext().getAppInfo();
        if (appInfo == null) {
            return null;
        }
        refreshData(appInfo);
        if (TextUtils.isEmpty(this.mBlockGid)) {
            return null;
        }
        return this.mBlockGid;
    }

    public DiversionTool(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mBlockGid = "";
        this.mColdLaunchGroupId = "";
    }

    public String getGroupId(IAppInfo iAppInfo) {
        if (!TextUtils.isEmpty(this.mColdLaunchGroupId)) {
            return this.mColdLaunchGroupId;
        }
        if (iAppInfo == null && (iAppInfo = getAppContext().getAppInfo()) == null) {
            return this.mColdLaunchGroupId;
        }
        refreshData(iAppInfo);
        return this.mColdLaunchGroupId;
    }

    public void refreshData(IAppInfo iAppInfo) {
        initBdpLog(iAppInfo.getBdpLog());
        if (TextUtils.isEmpty(this.mRealtimeGroupId) || TextUtils.isEmpty(iAppInfo.getBdpLog())) {
            initExtra(iAppInfo.getExtraJson());
        }
    }

    private void initBdpLog(String str) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initBdpLog: ");
            sb.append(str);
            BdpLogger.d("tma_DiversionTool", StringBuilderCache.release(sb));
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                initValueFromJson(new JSONObject(str), true);
                return;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.gam.div1", "inbdpl", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("tma_DiversionTool", e);
        }
        initValueFromJson(null, true);
    }

    private void initExtra(String str) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initExtra: ");
            sb.append(str);
            BdpLogger.d("tma_DiversionTool", StringBuilderCache.release(sb));
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                initValueFromJson(new JSONObject(str).optJSONObject("event_extra"), false);
                return;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.gam.div1", "inex", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("tma_DiversionTool", e);
        }
        initValueFromJson(null, false);
    }

    private void initValueFromJson(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            if (z) {
                this.mRealtimeRoomId = "";
                this.mPoiId = null;
                this.mAdId = null;
                this.mCId = null;
                this.mSpuId = null;
                this.mProductId = null;
                this.mEnterSource = null;
                this.mPoiEnterPage = null;
                this.mDetailEnterPage = null;
                this.mDetailEnterMethod = null;
                return;
            }
            this.mRealtimeGroupId = "";
            return;
        }
        this.mRealtimeGroupId = jSONObject.optString("group_id");
        if (TextUtils.isEmpty(this.mColdLaunchGroupId)) {
            this.mColdLaunchGroupId = this.mRealtimeGroupId;
        }
        if (z) {
            if (TextUtils.isEmpty(this.mBlockGid)) {
                this.mBlockGid = jSONObject.optString("block_gid");
            }
            this.mRealtimeRoomId = jSONObject.optString("room_id");
            this.mPoiId = jSONObject.optString("poi_id", null);
            this.mAdId = jSONObject.optString("ad_id");
            this.mCId = jSONObject.optString("cid");
            this.mSpuId = jSONObject.optString("spu_id", null);
            this.mProductId = jSONObject.optString("product_id", null);
            this.mEnterSource = jSONObject.optString("enter_source", null);
            this.mPoiEnterPage = jSONObject.optString("poi_enter_page", null);
            this.mDetailEnterPage = jSONObject.optString("detail_enter_page", null);
            this.mDetailEnterMethod = jSONObject.optString("detail_enter_method", null);
        }
    }
}
