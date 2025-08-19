package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.util;

import android.net.Uri;
import android.os.CountDownTimer;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.bytedance.caijing.sdk.infra.base.api.plugin.event.ICJReporter;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManagerKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class TimeoutManager implements ICJTag {
    public static final Companion l = new Companion(0);

    /* renamed from: m, reason: collision with root package name */
    public static final Lazy<Map<Integer, Map<String, TimeoutManager>>> f7458m = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(98));
    public TimeoutCountDownTimer b;
    public boolean c;
    public int d;
    public int e;
    public Function0<Unit> h;
    public boolean i;
    public boolean j;
    public Uri k;
    public String a = "";
    public long f = 2000;
    public String g = "";

    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        return "TimeoutManager";
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }

        public static Map LIZ() {
            return TimeoutManager.f7458m.getValue();
        }

        public static void LIZIZ(String eventName, String sessionId) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("id", sessionId);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    linkedHashMap2.put(key, value);
                }
            }
            ICJReporter iCJReporter = (ICJReporter) CJServiceManagerKt.getCJService(ICJReporter.class);
            if (iCJReporter != null) {
                iCJReporter.reportBizEvent(eventName, linkedHashMap, System.currentTimeMillis(), false);
                iCJReporter.reportMonitorEvent(eventName, linkedHashMap2, System.currentTimeMillis(), true);
            }
        }
    }

    public static final class TimeoutCountDownTimer extends CountDownTimer {
        public final Function0<Unit> LIZ;
        public final long LIZIZ;
        public long LIZJ;
        public AsyncContext _async_context;

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                this.LIZ.invoke();
                this.LIZJ = this.LIZIZ;
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            this.LIZJ = this.LIZIZ - j;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TimeoutCountDownTimer(long j, Function0 timeoutCallback) {
            super(j, 10L);
            Intrinsics.checkNotNullParameter(timeoutCallback, "timeoutCallback");
            this.LIZ = timeoutCallback;
            this.LIZIZ = j;
        }
    }

    public final void LIZIZ() {
        long j;
        if (!this.c) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(" timeout timer is interrupted");
        ICJTagKt.i(this, StringBuilderCache.release(sb));
        this.j = true;
        TimeoutCountDownTimer timeoutCountDownTimer = this.b;
        if (timeoutCountDownTimer != null) {
            j = timeoutCountDownTimer.LIZJ;
            timeoutCountDownTimer.cancel();
        } else {
            j = 0;
        }
        this.b = null;
        this.c = false;
        LIZJ(this.d, j, this.g, false);
    }

    public final void LIZLLL() {
        if (this.e == 0) {
            return;
        }
        if (this.i && this.j) {
            return;
        }
        if (this.c) {
            this.d++;
            return;
        }
        this.d = 1;
        TimeoutCountDownTimer timeoutCountDownTimer = this.b;
        if (timeoutCountDownTimer != null) {
            timeoutCountDownTimer.cancel();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(" timeout timer start, timeout in: ");
        sb.append(this.f);
        ICJTagKt.i(this, StringBuilderCache.release(sb));
        TimeoutCountDownTimer timeoutCountDownTimer2 = new TimeoutCountDownTimer(this.f, new ALambdaS862S0100000_31(this, 81));
        this.b = timeoutCountDownTimer2;
        CallbackContextCarrier.captureAndSet(timeoutCountDownTimer2);
        timeoutCountDownTimer2.start();
        this.c = true;
    }

    public final void LIZJ(int i, long j, String str, boolean z) {
        Set<String> queryParameterNames;
        Object objFirstOrNull;
        List<String> queryParameters;
        JSONObject jSONObject = new JSONObject();
        Uri uri = this.k;
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
            for (String str2 : queryParameterNames) {
                Uri uri2 = this.k;
                if (uri2 != null && (queryParameters = uri2.getQueryParameters(str2)) != null) {
                    if (queryParameters.size() > 1) {
                        jSONObject.put(str2, queryParameters);
                    } else {
                        objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) queryParameters);
                        if (objFirstOrNull == null) {
                        }
                        jSONObject.put(str2, objFirstOrNull);
                    }
                }
                objFirstOrNull = "";
                jSONObject.put(str2, objFirstOrNull);
            }
        }
        String strOptString = jSONObject.optString("cj_session_id");
        String strOptString2 = jSONObject.optString("bank_name");
        String strOptString3 = jSONObject.optString("biz_source");
        String strOptString4 = jSONObject.optString("biz_sub_source");
        String strOptString5 = jSONObject.optString("biz_scene");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_timeout", Boolean.valueOf(z));
        linkedHashMap.put("clicking_count", Integer.valueOf(i));
        linkedHashMap.put("elapsed_time", Long.valueOf(j));
        linkedHashMap.put("id", strOptString);
        linkedHashMap.put("bank_name", strOptString2);
        linkedHashMap.put("biz_source", strOptString3);
        linkedHashMap.put("biz_sub_source", strOptString4);
        linkedHashMap.put("biz_scene", strOptString5);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                linkedHashMap2.put(key, value);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(" report event: ");
        sb.append(str);
        sb.append(", biz params: ");
        sb.append(linkedHashMap);
        sb.append(", monitor params: ");
        sb.append(linkedHashMap2);
        ICJTagKt.i(this, StringBuilderCache.release(sb));
        ICJReporter iCJReporter = (ICJReporter) CJServiceManagerKt.getCJService(ICJReporter.class);
        if (iCJReporter != null) {
            iCJReporter.reportBizEvent(str, linkedHashMap, System.currentTimeMillis(), false);
            iCJReporter.reportMonitorEvent(str, linkedHashMap2, System.currentTimeMillis(), true);
        }
    }

    public final void LIZ(Uri uri, String tag, int i, long j, String eventName, Function0 function0) {
        String str;
        String string;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.k = uri;
        this.a = tag;
        this.e = i;
        this.f = j;
        this.i = true;
        this.g = eventName;
        this.h = function0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(" timeout mode: ");
        int i2 = this.e;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    str = "undefined behavior";
                } else {
                    str = "report and close";
                }
            } else {
                str = "report only";
            }
        } else {
            str = "disable";
        }
        sb.append(str);
        sb.append(", timeout duration: ");
        sb.append(this.f);
        sb.append(", report event name: ");
        sb.append(this.g);
        sb.append(", schema: ");
        if (uri != null) {
            string = uri.toString();
        } else {
            string = null;
        }
        sb.append(string);
        ICJTagKt.i(this, StringBuilderCache.release(sb));
        TimeoutCountDownTimer timeoutCountDownTimer = this.b;
        if (timeoutCountDownTimer != null) {
            timeoutCountDownTimer.cancel();
        }
        this.b = null;
        this.c = false;
        this.d = 0;
        this.j = false;
    }
}
