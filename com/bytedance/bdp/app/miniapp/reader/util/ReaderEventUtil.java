package com.bytedance.bdp.app.miniapp.reader.util;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.Event;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class ReaderEventUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final int i, final long j, final String bookId, final String contentId, final String contentType, final String result, final long j2, final BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(result, "result");
        BdpPool.executeQuickly(new Function0<Unit>() { // from class: com.bytedance.bdp.app.miniapp.reader.util.ReaderEventUtil$mobLayout$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("size", i);
                    jSONObject.put("duration", j);
                    jSONObject.put("book_id", bookId);
                    jSONObject.put("content_id", contentId);
                    jSONObject.put("content_type", contentType);
                    jSONObject.put("result", result);
                    jSONObject.put("waiting_time", j2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.uti.ReaderEventUtil$mobLayout$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("ReaderEventUtil", e);
                }
                BdpLogger.i("ReaderEventUtil", "mp_novel_layout: " + jSONObject);
                Event.Builder builder = Event.builder("mp_novel_layout", appContext, null, null);
                builder.addKVJsonObject(jSONObject);
                builder.flush();
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZJ(final int i, final long j, final long j2, final long j3, final int i2, final int i3, final String contentType, final String bookId, final String contentId, final int i4, final String errMsg, final BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        BdpPool.executeQuickly(new Function0<Unit>() { // from class: com.bytedance.bdp.app.miniapp.reader.util.ReaderEventUtil$mobTextDetect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("text_length", i);
                    jSONObject.put("duration", j);
                    jSONObject.put("duration_traffic_driving", j2);
                    jSONObject.put("duration_sensitive", j3);
                    jSONObject.put("sensitive_matched_num", i2);
                    jSONObject.put("traffic_match_num", i3);
                    jSONObject.put("content_type", contentType);
                    jSONObject.put("book_id", bookId);
                    jSONObject.put("content_id", contentId);
                    jSONObject.put("err_code", i4);
                    jSONObject.put("err_msg", errMsg);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.uti.ReaderEventUtil$mobTextDetect$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("ReaderEventUtil", e);
                }
                BdpLogger.i("ReaderEventUtil", "mp_novel_text_detect: " + jSONObject);
                Event.Builder builder = Event.builder("mp_novel_text_detect", appContext, null, null);
                builder.addKVJsonObject(jSONObject);
                builder.flush();
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(final BdpAppContext appContext, final String cacheType, final String dataType, final long j, final long j2, final long j3, final String dataOperation, final boolean z, final long j4, final long j5, final long j6, final long j7, final long j8, final long j9, final String bookId) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(dataOperation, "dataOperation");
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        BdpPool.executeQuickly(new Function0<Unit>() { // from class: com.bytedance.bdp.app.miniapp.reader.util.ReaderEventUtil$mobStorage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                String str;
                JSONObject jSONObject = new JSONObject();
                String appId = appContext.getAppInfo().getAppId();
                try {
                    jSONObject.put("cache_type", cacheType);
                    jSONObject.put("data_type", dataType);
                    jSONObject.put("size", j);
                    jSONObject.put("total_duration", j2);
                    jSONObject.put("lru_duration", j3);
                    jSONObject.put("data_operation", dataOperation);
                    if (z) {
                        str = "valid";
                    } else {
                        str = "invalid";
                    }
                    jSONObject.put("data_valid", str);
                    jSONObject.put("start_timestamp", j4);
                    jSONObject.put("lru_start_timestamp", j5);
                    jSONObject.put("end_timestamp", j6);
                    jSONObject.put(Constants.APP_ID, appId);
                    jSONObject.put("total_size", j7);
                    jSONObject.put("write_duration", j8);
                    jSONObject.put("intelligence_duration", j9);
                    jSONObject.put("book_id", bookId);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.uti.ReaderEventUtil$mobStorage$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("ReaderEventUtil", e);
                }
                BdpLogger.i("ReaderEventUtil", "mp_novel_storage: " + jSONObject);
                Event.Builder builder = Event.builder("mp_novel_storage", appContext, null, null);
                builder.addKVJsonObject(jSONObject);
                builder.flush();
                return Unit.INSTANCE;
            }
        });
    }
}
