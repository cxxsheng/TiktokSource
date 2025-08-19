package com.tt.miniapp.trade;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.StartUpParam;
import com.tt.miniapp.lynx.model.ContainerType;
import com.tt.miniapphost.util.TimeMeter;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class TradeEvaluationHelper {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final Lazy tradeDetailPageConfig$delegate;

    public static final class Companion {
    }

    private final JSONObject getTradeDetailPageConfig() {
        return (JSONObject) this.tradeDetailPageConfig$delegate.getValue();
    }

    public final void reportAboutViewTradeEvaluationShown() {
        Event.builder("mp_about_review_show", this.appContext, null, null).flush();
    }

    public TradeEvaluationHelper(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.tradeDetailPageConfig$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS307S0000000_11.get$arr$(625));
    }

    public final long getStartTime(BdpAppContext appContext) {
        long millisAfterStart;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        TimeMeter startTime = ((RevisitGuideService) appContext.getService(RevisitGuideService.class)).getStartTime();
        if (startTime != null) {
            millisAfterStart = startTime.getMillisAfterStart();
        } else {
            millisAfterStart = 0;
        }
        return millisAfterStart / 1000;
    }

    public final void reportMenuDialogTradeEvaluationClick(String clickPosition) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Event.Builder builder = Event.builder("mp_review_click", this.appContext, null, null);
        builder.kv("click_position", clickPosition);
        builder.flush();
    }

    public final void reportMenuDialogTradeEvaluationShown(boolean z) {
        String str;
        Event.Builder builder = Event.builder("mp_review_score_show", this.appContext, null, null);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        builder.kv("review_selected_show", str);
        builder.flush();
    }

    public final void reportTradeEvaluationCacheMonitor(int i) {
        Event.Builder builder = Event.builder("mp_trade_evaluation_cache_monitor", this.appContext, null, null);
        builder.kv("status", Integer.valueOf(i));
        builder.flush();
    }

    public final void toDetailPage(BdpAppContext appContext, String page, boolean z, String str) {
        boolean z2;
        String str2;
        Object objCreateFailure;
        String strOptString;
        String strOptString2;
        String strOptString3;
        JSONObject tradeDetailPageConfig;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(page, "page");
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        JSONObject bdpLog = null;
        if (z2 && ((tradeDetailPageConfig = getTradeDetailPageConfig()) == null || (str = tradeDetailPageConfig.optString("comment_list_page_url")) == null || str.length() == 0)) {
            str = "aweme://lynxview/?url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2F10181%2Findustry%2Findustry_trade%2Findustry_trade_live%2Fpages%2Fmp_rate_detail%2Ftemplate.js&hide_nav_bar=true&status_bar_bg_color=%23F8F8F8&bdhm_bid=open_industry_lynx&status_font_mode=dark";
        }
        if (z) {
            str2 = "rate";
        } else {
            str2 = "list";
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("mp_rate_page_status", str2);
        String appId = appContext.getAppInfo().getAppId();
        Object obj = "";
        if (appId == null) {
            appId = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter(Constants.APP_ID, appId).appendQueryParameter("can_show_rate", ProfileManager.VERSION).appendQueryParameter("open_rate_type", ProfileManager.VERSION).appendQueryParameter("mp_stay_duration", String.valueOf(getStartTime(appContext)));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("_param_for_special", "micro_app");
            String appId2 = appContext.getAppInfo().getAppId();
            if (appId2 == null) {
                appId2 = "";
            }
            jSONObject.put("mp_id", appId2);
            jSONObject.put("mp_name", appContext.getAppInfo().getAppName());
            SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
            if (schemeInfo != null) {
                bdpLog = schemeInfo.getBdpLog();
            }
            if (bdpLog == null || (strOptString = bdpLog.optString("entrance_form")) == null) {
                strOptString = "";
            }
            jSONObject.put("entrance_form", strOptString);
            if (bdpLog == null || (strOptString2 = bdpLog.optString("enter_from_merge")) == null) {
                strOptString2 = "";
            }
            jSONObject.put("enter_from_merge", strOptString2);
            if (bdpLog == null || (strOptString3 = bdpLog.optString("enter_position")) == null) {
                strOptString3 = "";
            }
            jSONObject.put("enter_position", strOptString3);
            jSONObject.put("last_page", page);
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.tra16.tra39", "tdetpag", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Uri uriBuild = builderAppendQueryParameter2.appendQueryParameter("event_params", (String) obj).build();
        BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
        String value = ContainerType.LYNX_PAGE.getValue();
        String string = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        bdpBulletService.openMiniAppDynamicContainer(appContext, new StartUpParam("comment_list_page", value, null, string, null, null, false), new IBulletLifecycleListener() { // from class: com.tt.miniapp.trade.TradeEvaluationHelper.toDetailPage.1
            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onOpen() {
                BdpLogger.i("TradeEvaluationRouter", "onOpen");
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onLoadFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                BdpLogger.e("TradeEvaluationRouter", "onLoadFailed", throwable);
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onClose(String containerId) {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onClose containerId=");
                sb.append(containerId);
                BdpLogger.i("TradeEvaluationRouter", StringBuilderCache.release(sb));
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onLoadFailed(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                BdpLogger.e("TradeEvaluationRouter", "onLoadFailed", msg);
            }

            @Override // com.tt.miniapp.lynx.IBulletLifecycleListener
            public void onLoadSuccess(String containerId) {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadSuccess containerId=");
                sb.append(containerId);
                BdpLogger.i("TradeEvaluationRouter", StringBuilderCache.release(sb));
            }
        });
    }
}
