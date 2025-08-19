package com.bytedance.android.ug.expore.widget.incentive;

import X.C0I3G;
import X.C1114080ezL;
import X.C1117480f4p;
import X.C464550I3m;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.keva.AppWidgetKevaHelper;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class TaskPageAppWidgetHelper {
    public static String LIZIZ;
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("task_page_app_widget_helper_repo", 1);
    public static final Map<AppWidgetKey, String> LIZJ = new LinkedHashMap();

    public static boolean LIZ() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || ComplianceServiceProvider.businessService().isGuestMode()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJII() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = "/aweme/ug/incentive/luckyapi/v1/awemeug/coin_widget/refresh";
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "/luckycat/aweme/v1/widget/refresh";
        }
        return (String) callScope.getCallResult().value;
    }

    public static void LIZJ(AppWidgetKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task_page_app_widget_install_time");
        sb.append(key.getValue());
        keva.erase(StringBuilderCache.release(sb));
    }

    public static Bundle LJ(AppWidgetKey widgetKey) {
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        Bundle bundle = new Bundle();
        bundle.putString("pop_type", "none_guide");
        bundle.putString("guide_mid_type", "add_pop");
        String str = (String) ((LinkedHashMap) LIZJ).get(widgetKey);
        if (str == null) {
            str = "";
        }
        bundle.putString("enter_from", str);
        bundle.putString("scene_name", "ug_incentive");
        return bundle;
    }

    public static String LJFF(AppWidgetKey widgetKey) {
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task_page_app_widget_last_request_time");
        sb.append(widgetKey.getValue());
        String string = keva.getString(StringBuilderCache.release(sb), "0");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static String LJIIIIZZ(AppWidgetKey widgetKey) {
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task_page_app_widget_coin_status");
        sb.append(widgetKey.getValue());
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static String LJIIIZ(AppWidgetKey widgetKey) {
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task_page_app_widget_coin_style");
        sb.append(widgetKey.getValue());
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static String LJIIJ(AppWidgetKey widgetKey) {
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task_page_app_widget_coin_type");
        sb.append(widgetKey.getValue());
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static void LJIJ(AppWidgetKey widgetKey) {
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        long j = 1000;
        long jLIZ = C1114080ezL.LIZ() / j;
        if (jLIZ <= 0) {
            jLIZ = System.currentTimeMillis() / j;
        }
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task_page_app_widget_last_request_time");
        sb.append(widgetKey.getValue());
        keva.storeString(StringBuilderCache.release(sb), String.valueOf(jLIZ));
    }

    public static String LJIIJJI(AppWidgetKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task_page_app_widget_install_time");
        sb.append(key.getValue());
        String string = keva.getString(StringBuilderCache.release(sb), "");
        if (Intrinsics.areEqual(string, "")) {
            string = String.valueOf(C1114080ezL.LIZ() / 1000);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("task_page_app_widget_install_time");
            sb2.append(key.getValue());
            keva.storeString(StringBuilderCache.release(sb2), string);
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static void LJIIL(List urlList, Function1 callback) {
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new TaskPageAppWidgetHelper$loadImage$1(urlList, callback, null), 2, null);
    }

    public static void LIZIZ(Context context, AppWidgetKey key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        C464550I3m.LIZIZ(context, key);
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZ().getClass();
        C0I3G.LIZIZ(context, key);
        Keva kevaLIZ = AppWidgetKevaHelper.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("alarm_");
        sb.append(key);
        kevaLIZ.erase(StringBuilderCache.release(sb));
    }

    public static void LJIILIIL(AppWidgetKey widgetKey, C1117480f4p c1117480f4p) {
        String strLIZIZ;
        String strLIZLLL;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task_page_app_widget_coin_status");
        sb.append(widgetKey.getValue());
        String strRelease = StringBuilderCache.release(sb);
        String str = "";
        if (c1117480f4p == null || (strLIZIZ = c1117480f4p.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        keva.storeString(strRelease, strLIZIZ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("task_page_app_widget_coin_type");
        sb2.append(widgetKey.getValue());
        String strRelease2 = StringBuilderCache.release(sb2);
        if (c1117480f4p == null || (strLIZLLL = c1117480f4p.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        keva.storeString(strRelease2, strLIZLLL);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("task_page_app_widget_coin_style");
        sb3.append(widgetKey.getValue());
        String strRelease3 = StringBuilderCache.release(sb3);
        if (c1117480f4p != null && (strLIZJ = c1117480f4p.LIZJ()) != null) {
            str = strLIZJ;
        }
        keva.storeString(strRelease3, str);
    }

    public static void LJIJI(Context context, AppWidgetKey key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("alarm_");
        sb.append(key);
        String strRelease = StringBuilderCache.release(sb);
        if (!AppWidgetKevaHelper.LIZ().getBoolean(strRelease, false)) {
            C464550I3m.LIZIZ(context, key);
            AppWidgetUtils.LIZ.getClass();
            AppWidgetUtils.LIZ().getClass();
            C0I3G.LIZIZ(context, key);
            AppWidgetUtils.LIZ().getClass();
            C0I3G.LIZ(context, key, true);
            AppWidgetKevaHelper.LIZ().storeBoolean(strRelease, true);
        }
    }

    public static Bundle LJI(Uri uri, String tag) {
        int i;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Bundle bundle = new Bundle();
        if (uri != null) {
            try {
                String queryParameter = uri.getQueryParameter("client_trace");
                if (queryParameter != null) {
                    JSONObject jSONObject = new JSONObject(URLDecoder.decode(queryParameter, "UTF-8"));
                    bundle.putString("coin_status", jSONObject.optString("coin_status", "default"));
                    bundle.putString("coin_style", jSONObject.optString("coin_style", "default"));
                    bundle.putString("coin_type", jSONObject.optString("coin_type", "default"));
                    bundle.putString("reward_amount", jSONObject.optString("reward_amount", "0"));
                    bundle.putString("reward_type", jSONObject.optString("reward_type", "0"));
                    bundle.putString(MiPushMessage.KEY_EXTRA, jSONObject.optString(MiPushMessage.KEY_EXTRA, ""));
                    bundle.putString("text", jSONObject.optString("text", ""));
                } else {
                    bundle.putString("coin_status", "default");
                    bundle.putString("coin_style", "default");
                    bundle.putString("coin_type", "default");
                    bundle.putString("reward_amount", "0");
                    bundle.putString("reward_type", "0");
                    bundle.putString(MiPushMessage.KEY_EXTRA, "");
                    bundle.putString("text", "");
                }
                if (AccountProxyService.userService().isLogin()) {
                    i = 1;
                } else {
                    i = 0;
                }
                bundle.putInt("is_login", i);
                return bundle;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.tas21", "gmexp", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e(tag, String.valueOf(e.getMessage()));
            }
        }
        return bundle;
    }

    public static Bitmap LIZLLL(String tag, Bitmap bitmap, float f) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Paint paint = new Paint(1);
            RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
            canvas.drawRoundRect(rectF, f, f, paint);
            bitmap.recycle();
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.tas21", "dracirfobit", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("drawCircleForBitmap error, msg=");
            sb.append(e.getMessage());
            ALog.e(tag, StringBuilderCache.release(sb));
            return bitmap;
        }
    }

    public static void LJIILLIIL(AppWidgetKey key, boolean z, String triggerEnterFrom, String eventEnterFrom) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(triggerEnterFrom, "triggerEnterFrom");
        Intrinsics.checkNotNullParameter(eventEnterFrom, "eventEnterFrom");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_success", z ? 1 : 0);
        jSONObject.put("widget_name", key.getValue());
        jSONObject.put("trigger_enter_from", triggerEnterFrom);
        jSONObject.put("event_enter_from", eventEnterFrom);
        EventCenter.enqueueEvent(new Event("goldWidgetInstalledResult", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }

    public static void LJIIZILJ(String widgetType, String widgetStyle, C1117480f4p c1117480f4p, String dataFrom, String errMsg) {
        String strLIZJ;
        String strLJFF;
        String strLJI;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(widgetStyle, "widgetStyle");
        Intrinsics.checkNotNullParameter(dataFrom, "dataFrom");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("widget_type", widgetType);
        eventMapBuilderNewBuilder.appendParam("widget_style", widgetStyle);
        eventMapBuilderNewBuilder.appendParam("error_msg", errMsg);
        String str = "default";
        if (c1117480f4p == null || (strLIZJ = c1117480f4p.LIZJ()) == null) {
            strLIZJ = "default";
        }
        eventMapBuilderNewBuilder.appendParam("coin_style", strLIZJ);
        if (c1117480f4p != null && (strLIZLLL = c1117480f4p.LIZLLL()) != null) {
            str = strLIZLLL;
        }
        eventMapBuilderNewBuilder.appendParam("coin_type", str);
        String str2 = "0";
        if (c1117480f4p == null || (strLJFF = c1117480f4p.LJFF()) == null) {
            strLJFF = "0";
        }
        eventMapBuilderNewBuilder.appendParam("reward_amount", strLJFF);
        if (c1117480f4p != null && (strLJI = c1117480f4p.LJI()) != null) {
            str2 = strLJI;
        }
        eventMapBuilderNewBuilder.appendParam("reward_type", str2);
        eventMapBuilderNewBuilder.appendParam("data_from", dataFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lite_coin_widget_style_update_err", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.incentive.TaskPageAppWidgetHelper", "com.bytedance.android.ug.expore.widget.incentive.TaskPageAppWidgetHelper", "sendWidgetStyleUpdateEvent", "(Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/android/ug/expore/widget/ClientTrace;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIILJJIL(String coinStyle, String coinStatus, String coinType, String refreshScene, String widgetType, boolean z, String rewardAmount, String rewardType, String extra, String text) {
        int i;
        Intrinsics.checkNotNullParameter(coinStyle, "coinStyle");
        Intrinsics.checkNotNullParameter(coinStatus, "coinStatus");
        Intrinsics.checkNotNullParameter(coinType, "coinType");
        Intrinsics.checkNotNullParameter(refreshScene, "refreshScene");
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(rewardAmount, "rewardAmount");
        Intrinsics.checkNotNullParameter(rewardType, "rewardType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(text, "text");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("coin_style", coinStyle);
        eventMapBuilderNewBuilder.appendParam("coin_status", coinStatus);
        eventMapBuilderNewBuilder.appendParam("coin_type", coinType);
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_login", i);
        eventMapBuilderNewBuilder.appendParam("refresh_scene", refreshScene);
        eventMapBuilderNewBuilder.appendParam("widget_type", widgetType);
        eventMapBuilderNewBuilder.appendParam("reward_amount", rewardAmount);
        eventMapBuilderNewBuilder.appendParam("reward_type", rewardType);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, extra);
        eventMapBuilderNewBuilder.appendParam("text", text);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_widget_refresh", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.incentive.TaskPageAppWidgetHelper", "com.bytedance.android.ug.expore.widget.incentive.TaskPageAppWidgetHelper", "sendCoinWidgetRefreshEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
