package com.tt.miniapp.event.external.search;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.Event;
import com.tt.miniapphost.util.TimeMeter;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SearchEventHelper {
    public static volatile JSONObject sGdExtJson;
    public static volatile long sLoadFinishedTime;
    public static volatile long sLoadTime;
    public static volatile boolean sNeedReportStayPage;

    public static String failReasonClient(String str) {
        return "SDK ERROR";
    }

    public static JSONObject checkIsNeedReport() {
        if (sGdExtJson == null) {
            return null;
        }
        synchronized ("SearchEventHelper") {
            if (sGdExtJson == null) {
                return null;
            }
            return sGdExtJson;
        }
    }

    public static void setGdExtJson(JSONObject jSONObject) {
        synchronized ("SearchEventHelper") {
            sGdExtJson = jSONObject;
        }
    }

    public static void onLoadStart(BdpAppContext bdpAppContext) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("SearchEventHelper", "onLoadStart: ");
        }
        loadDetailEvent(bdpAppContext, true, false, 0L, 2, "TIMEOUT ERROR");
    }

    public static void onRelaunched(BdpAppContext bdpAppContext) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("SearchEventHelper", "onRelaunched: ");
        }
        loadDetailEvent(bdpAppContext, false, true, 0L, 1, CharacterUtils.empty());
    }

    public static void onLoadSucceed(BdpAppContext bdpAppContext, long j) {
        sLoadTime = j;
        sLoadFinishedTime = TimeMeter.currentMillis();
        sNeedReportStayPage = true;
        stayPageEvent(bdpAppContext, true);
    }

    public static void init(String str, SchemaInfo schemaInfo) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init: ");
            sb.append(str);
            sb.append(", ");
            sb.append(schemaInfo);
            BdpLogger.d("SearchEventHelper", StringBuilderCache.release(sb));
        }
        setGdExtJson(null);
        if (!"search_result".equals(str) && !"search_aladdin".equals(str) && !"toutiao_search".equals(str) && !"byte_search".equals(str) && !"search".equals(str)) {
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init need not: ");
                sb2.append(str);
                BdpLogger.d("SearchEventHelper", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        if (schemaInfo == null) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("SearchEventHelper", "init need not: empty Schema");
                return;
            }
            return;
        }
        String customField = schemaInfo.getCustomField("gd_ext_json");
        if (TextUtils.isEmpty(customField)) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("SearchEventHelper", "init need not: no gd_ext_json");
                return;
            }
            return;
        }
        try {
            setGdExtJson(new JSONObject(customField));
            sNeedReportStayPage = false;
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("SearchEventHelper", "init need report");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.ev.ext.sea.sea227", "in", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("SearchEventHelper", "init exp: build json", e);
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("SearchEventHelper", "init finished: " + sGdExtJson);
        }
    }

    public static void stayPageEvent(BdpAppContext bdpAppContext, boolean z) {
        long jNowDiff;
        JSONObject jSONObjectCheckIsNeedReport = checkIsNeedReport();
        if (jSONObjectCheckIsNeedReport != null && sNeedReportStayPage) {
            if (!z) {
                sNeedReportStayPage = false;
                setGdExtJson(null);
                jNowDiff = TimeMeter.nowDiff(sLoadFinishedTime);
            } else {
                jNowDiff = 0;
            }
            Event.Builder builder = Event.builder("stay_page", bdpAppContext, null, null);
            builder.addKVJsonObject(jSONObjectCheckIsNeedReport);
            builder.kv("group_from", 2);
            builder.kv("load_time", Long.valueOf(sLoadTime));
            builder.kv("read_time", Long.valueOf(jNowDiff));
            builder.kv("stay_time", Long.valueOf(sLoadTime + jNowDiff));
            if (z) {
                builder.kv("__inner_handled", Boolean.TRUE);
            } else if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("SearchEventHelper", "stayPageEvent: reported");
            }
            builder.flush();
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stayPageEvent: need not: isInner=");
            sb.append(z);
            BdpLogger.d("SearchEventHelper", StringBuilderCache.release(sb));
        }
    }

    public static void loadDetailEvent(BdpAppContext bdpAppContext, boolean z, boolean z2, long j, int i, String str) {
        JSONObject jSONObjectCheckIsNeedReport = checkIsNeedReport();
        if (jSONObjectCheckIsNeedReport == null) {
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadDetailEvent: need not: ");
                sb.append(z);
                sb.append(", ");
                sb.append(z2);
                sb.append(", ");
                sb.append(j);
                sb.append(", ");
                sb.append(i);
                sb.append(", ");
                sb.append(str);
                BdpLogger.d("SearchEventHelper", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        Event.Builder builder = Event.builder("load_detail", bdpAppContext, null, null);
        builder.addKVJsonObject(jSONObjectCheckIsNeedReport);
        builder.kv("group_from", 2);
        builder.kv("load_time", Long.valueOf(j));
        builder.kv("load_success", Integer.valueOf(i));
        builder.kv("fail_reason", str);
        builder.kv("load_type", Integer.valueOf(z2 ? 1 : 0));
        if (z) {
            builder.kv("__inner_handled", Boolean.TRUE);
        } else if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("SearchEventHelper", "loadDetailEvent: reported");
        }
        builder.flush();
        if (!z && i == 1) {
            onLoadSucceed(bdpAppContext, j);
        }
    }
}
