package com.ss.android.ugc.aweme.net;

import android.net.Uri;
import android.os.Looper;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class FrescoTeaManager {
    public static final String[] LIZ = {"recycleCount", "timing_dns", "timing_connect", "timing_ssl", "timing_send", "timing_wait", "timing_receive", "timing_total", "timing_isSocketReused", "timing_totalSendBytes", "timing_totalReceivedBytes"};
    public static final String[] LIZIZ = {"BitmapMemoryCacheGetProducer", "BackgroundThreadHandoffProducer", "BitmapMemoryCacheProducer", "EncodedMemoryCacheProducer", "DiskCacheProducer", "NetworkFetchProducer", "DiskCacheWriteProducer", "DecodeProducer"};
    public static final String[] LIZJ = {"image_origin", "decode_queue_duration", "image_status", "disk_cache_type", "is_request_network", "http_status", "retry_count", "queue_duration", "download_duration", "file_size", "content_length", "file_consistent", "hit_cdn_cache", "is_prefetch_image", "image_type", "applied_image_size", "intended_image_size", "isCrop", "sampleSize", "decode_duration", "image_ram_size", "image_count", "extra_bitmap_config", "image_quality", "heic_sys_first", "heic_custom_decoder", "duration", "load_status", "image_sdk_version", "retry_open", "source_uri_type", "network_quality", "biz_tag", "image_origin_source", "applied_image_px_count", "intended_image_px_count", "view_needed_image_px_count", "view_size", "cache_seek_duration", "uri"};
    public static final String[] LIZLLL = {"view_width", "view_height", "image_width", "image_height", "duration", "from", "image_type", "image_sdk_version", "image_count", "uri", "page_tag", "exception_tag", "hit_cache", "hit_type", "biz_tag", "scene_tag"};
    public static final String[] LJ = {"url", "image_type", "bigimage_reason", MiPushMessage.KEY_DESC, "biz_tag", "scene_tag", "page_tag", "file_size", "view_width", "view_height", "image_width", "image_height", "ram_size", "contrast", "image_sdk_version"};

    public static void LIZJ(JSONObject jSONObject) {
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZIZ(jSONObject);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FrescoTeaManager$reportExceedLimitV2LogOnIOThread$1(jSONObject, null), 2, null);
        }
    }

    public static void LJ(JSONObject jSONObject) {
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZLLL(jSONObject);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FrescoTeaManager$reportSensibleMonitorLogOnIOThread$1(jSONObject, null), 2, null);
        }
    }

    public static void LIZIZ(JSONObject jSONObject) {
        Uri uri;
        if (jSONObject == null) {
            return;
        }
        try {
            if (!ABFrescoTeaMonitorEnable.LIZ()) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            for (String str : LJ) {
                Object objOpt = jSONObject.opt(str);
                if (objOpt != null) {
                    jSONObject2.put(str, objOpt);
                }
            }
            String strOptString = jSONObject2.optString("url");
            if (strOptString != null && (uri = Uri.parse(strOptString)) != null) {
                jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
                jSONObject2.put("host", uri.getHost());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("image_monitor_exceed_limit_v2", jSONObject2, "com.ss.android.ugc.aweme.net.FrescoTeaManager", "com.ss.android.ugc.aweme.net.FrescoTeaManager", "reportExceedLimitV2Log", "(Lorg/json/JSONObject;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ne.FrescoTeaManager", "reportExceedLimitV2Log", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(JSONObject jSONObject) {
        Uri uri;
        if (jSONObject == null) {
            return;
        }
        try {
            if (!ABFrescoTeaMonitorEnable.LIZ()) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            for (String str : LIZLLL) {
                Object objOpt = jSONObject.opt(str);
                if (objOpt != null) {
                    jSONObject2.put(str, objOpt);
                }
            }
            String strOptString = jSONObject2.optString("uri");
            if (strOptString != null && (uri = Uri.parse(strOptString)) != null) {
                jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
                jSONObject2.put("host", uri.getHost());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("image_sensible_monitor", jSONObject2, "com.ss.android.ugc.aweme.net.FrescoTeaManager", "com.ss.android.ugc.aweme.net.FrescoTeaManager", "reportSensibleMonitorLog", "(Lorg/json/JSONObject;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ne.FrescoTeaManager", "reportSensibleMonitorLog", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZ(JSONObject jSONObject) {
        Uri uri;
        JSONObject jSONObjectOptJSONObject;
        Object objOpt;
        try {
            if (jSONObject == null) {
                Log.INSTANCE.d("FrescoTeaManager", "params is null");
                return;
            }
            if (!ABFrescoTeaMonitorEnable.LIZ()) {
                Log.INSTANCE.d("FrescoTeaManager", "disable tea monitor");
            }
            JSONObject jSONObject2 = new JSONObject();
            for (String str : LIZJ) {
                Object objOpt2 = jSONObject.opt(str);
                if (objOpt2 != null) {
                    jSONObject2.put(str, objOpt2);
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("net_timing_detail");
            for (String str2 : LIZ) {
                if (jSONObjectOptJSONObject2 != null && (objOpt = jSONObjectOptJSONObject2.opt(str2)) != null) {
                    jSONObject2.put(str2, objOpt);
                }
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("image_monitor_data");
            for (String str3 : LIZIZ) {
                if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(str3)) != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("producer_start", -1);
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("producer_end", -1);
                    if (iOptInt != -1 && iOptInt2 != -1 && iOptInt2 > iOptInt) {
                        jSONObject2.put(str3, iOptInt2 - iOptInt);
                    }
                }
            }
            String strOptString = jSONObject2.optString("uri");
            if (strOptString != null && (uri = Uri.parse(strOptString)) != null) {
                jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
                jSONObject2.put("host", uri.getHost());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("image_monitor_v2", jSONObject2, "com.ss.android.ugc.aweme.net.FrescoTeaManager", "com.ss.android.ugc.aweme.net.FrescoTeaManager", "report", "(Lorg/json/JSONObject;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ne.FrescoTeaManager", "r", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
