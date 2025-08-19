package com.tt.miniapphost.ad.banner.pangle;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.ad.callback.AdRequestCallback;
import com.tt.miniapp.ad.manager.AdViewManager;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapphost.ad.banner.AdView;
import com.tt.miniapphost.ad.util.TimeLineHelper;
import kotlin.jvm.internal.ALambdaS184S0400000_47;
import kotlin.jvm.internal.ALambdaS356S0300000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class MicroAppPangleBannerView extends AdView<View> {
    public static final Companion Companion = new Companion();
    public static Long cacheValidTime;
    public static boolean enableCacheRitId;

    public static final class Companion {
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public boolean canRefreshAd() {
        return true;
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public void requestAd(AdRequestCallback adRequestCallback, boolean z) {
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public void hide() {
        BdpLogger.d("MicroAppTTAdBannerView", "hide");
        this.mView.setVisibility(8);
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public void show() {
        BdpLogger.d("MicroAppTTAdBannerView", "show");
        this.mView.setVisibility(0);
    }

    static {
        boolean z;
        enableCacheRitId = true;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_ad_enable_config_new");
        if (settings != null) {
            if (settings.optInt("enable_pangle_rit_id_cache", 1) == 1) {
                z = true;
            } else {
                z = false;
            }
            enableCacheRitId = z;
            if (settings.has("pangle_rit_id_cache_valid_time")) {
                cacheValidTime = Long.valueOf(settings.optLong("pangle_rit_id_cache_valid_time"));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init settings, enableCacheRitId=");
        sb.append(enableCacheRitId);
        sb.append(", cacheValidTime=");
        sb.append(cacheValidTime);
        BdpLogger.i("MicroAppTTAdBannerView", StringBuilderCache.release(sb));
    }

    public final String buildUserDataJsonString() {
        String str;
        String strOptString;
        JSONObject bdpLog;
        JSONArray jSONArray = new JSONArray();
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        String str2 = "";
        if (metaInfo == null || (str = metaInfo.ttId) == null) {
            str = "";
        }
        jSONArray.put(buildJsonPair("micro_tt_id", str));
        String str3 = this.mCallback.getAdViewModel().unitId;
        Intrinsics.checkNotNullExpressionValue(str3, "mCallback.adViewModel.unitId");
        jSONArray.put(buildJsonPair("micro_ad_unit_id", str3));
        jSONArray.put(buildJsonPair("micro_scene", getAppContext().getAppInfo().getScene()));
        jSONArray.put(buildJsonPair("micro_launch_from", getAppContext().getAppInfo().getLaunchFrom()));
        jSONArray.put(buildJsonPair("micro_location", getAppContext().getAppInfo().getLocation()));
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (bdpLog = schemeInfo.getBdpLog()) == null || (strOptString = bdpLog.optString("group_id")) == null) {
            strOptString = "";
        }
        jSONArray.put(buildJsonPair("micro_gid", strOptString));
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        jSONArray.put(buildJsonPair("micro_mp_id", appId));
        String deviceId = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getDeviceId("");
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInst().getService(Bdp….hostInfo.getDeviceId(\"\")");
        jSONArray.put(buildJsonPair("device_id", deviceId));
        String str4 = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().userId;
        if (str4 != null) {
            str2 = str4;
        }
        jSONArray.put(buildJsonPair("micro_user_id", str2));
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "JSONArray().apply {\n    … ?: \"\"))\n    }.toString()");
        return string;
    }

    public MicroAppPangleBannerView(AdViewManager.Callback callback) {
        super(callback);
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public View createAdView(Context context) {
        BdpLogger.e("MicroAppTTAdBannerView", "not support create view sync");
        return null;
    }

    private final JSONObject buildJsonPair(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", str);
        jSONObject.put("value", str2);
        return jSONObject;
    }

    @Override // com.tt.miniapphost.ad.banner.AdView
    public void createAdViewAsync(Context context, AdViewManager.CreateAdViewCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpLogger.d("MicroAppTTAdBannerView", "createAdView");
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        String type = this.mCallback.getAdViewModel().getType();
        Intrinsics.checkNotNullExpressionValue(type, "this.mCallback.adViewModel.type");
        TimeLineHelper timeLineHelper = new TimeLineHelper(appContext, type);
        timeLineHelper.startCreate();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        chainCreate.map(new ALambdaS356S0300000_47(this, callback, timeLineHelper, 9)).map(new ALambdaS184S0400000_47(this, context, callback, timeLineHelper, 3)).start();
    }

    public final int[] parseCorrectedSize(int i, int i2, int i3) {
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(i, UIUtils.getDeviceWidth(getAppContext().getApplicationContext())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 300, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return new int[]{iCoerceAtLeast, (int) (iCoerceAtLeast / (i2 / i3))};
    }
}
