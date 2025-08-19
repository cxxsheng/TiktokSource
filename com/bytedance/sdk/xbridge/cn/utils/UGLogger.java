package com.bytedance.sdk.xbridge.cn.utils;

import X.C1502060p57;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS10S3200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

@Deprecated(message = "该类已经废弃，请使用HybridLogger进行日志打印")
/* loaded from: classes26.dex */
public final class UGLogger {
    public static final UGLogger INSTANCE = new UGLogger();
    public static IALog LIZ = new IALog() { // from class: X.0p58
        @Override // com.bytedance.sdk.xbridge.cn.utils.UGLogger.IALog
        public final long getALogSimpleWriteFuncAddr() {
            return ALog.getALogSimpleWriteFuncAddr();
        }

        @Override // com.bytedance.sdk.xbridge.cn.utils.UGLogger.IALog
        public final void d(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALog.d(tag, msg);
        }

        @Override // com.bytedance.sdk.xbridge.cn.utils.UGLogger.IALog
        public final void e(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALog.e(tag, msg);
        }

        @Override // com.bytedance.sdk.xbridge.cn.utils.UGLogger.IALog
        public final void i(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALog.i(tag, msg);
        }

        @Override // com.bytedance.sdk.xbridge.cn.utils.UGLogger.IALog
        public final void v(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALog.v(tag, msg);
        }

        @Override // com.bytedance.sdk.xbridge.cn.utils.UGLogger.IALog
        public final void w(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALog.w(tag, msg);
        }

        @Override // com.bytedance.sdk.xbridge.cn.utils.UGLogger.IALog
        public final void e(String tag, String msg, Throwable tr) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(tr, "tr");
            ALog.e(tag, msg, tr);
        }

        @Override // com.bytedance.sdk.xbridge.cn.utils.UGLogger.IALog
        public final void w(String tag, String msg, Throwable tr) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(tr, "tr");
            ALog.w(tag, msg, tr);
        }
    };
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(98));

    public interface IALog {
        void d(String str, String str2);

        void e(String str, String str2);

        void e(String str, String str2, Throwable th);

        long getALogSimpleWriteFuncAddr();

        void i(String str, String str2);

        void v(String str, String str2);

        void w(String str, String str2);

        void w(String str, String str2, Throwable th);
    }

    public final void setALog(IALog iALog) {
        Intrinsics.checkNotNullParameter(iALog, "<set-?>");
        LIZ = iALog;
    }

    public static void LIZ(final Function0 function0) {
        ((Handler) LIZIZ.getValue()).post(new Runnable(function0) { // from class: X.0p4V
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(function0, "function");
                this.a = function0;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
    }

    public static final class Context {
        public final List<C1502060p57> LIZ = new ArrayList();

        public final void pushStage(String name, String sessionId) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            ((ArrayList) this.LIZ).add(new C1502060p57(name, sessionId));
        }
    }

    public static String LIZJ(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (!StringsKt__StringsKt.isBlank(str2)) {
            sb.append("_");
            sb.append(str2);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    public static String LIZIZ(String str, Map map, Context context) {
        List<C1502060p57> list;
        List<C1502060p57> list2;
        if ((map == null || map.isEmpty()) && context == null) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(str);
        if (map != null && !map.isEmpty()) {
            stringBuffer.append("|xParam:");
            stringBuffer.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
        }
        if (context != null && (list = context.LIZ) != null && !list.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            if (context != null && (list2 = context.LIZ) != null) {
                Iterator it = ((ArrayList) list2).iterator();
                while (it.hasNext()) {
                    C1502060p57 c1502060p57 = (C1502060p57) it.next();
                    jSONObject.put(c1502060p57.LIZ, c1502060p57.LIZIZ);
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("stages", jSONObject);
            stringBuffer.append("|xContext:");
            stringBuffer.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    public final void e(String tag, String msg, String str, Map<String, ? extends Object> map, Context context) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZ(new ALambdaS10S3200000_31(tag, str, msg, (String) map, (Map<String, ? extends Object>) context, (Context) 3));
    }

    public final void d(String tag, String msg, String str, Map<String, ? extends Object> map, Context context) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        XBridge.INSTANCE.getClass();
        if (XBridge.LIZIZ) {
            return;
        }
        LIZ(new ALambdaS10S3200000_31(tag, str, msg, (String) map, (Map<String, ? extends Object>) context, (Context) 2));
    }

    public final void i(String tag, String msg, String str, Map<String, ? extends Object> map, Context context) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        XBridge.INSTANCE.getClass();
        if (XBridge.LIZIZ) {
            return;
        }
        LIZ(new ALambdaS10S3200000_31(tag, str, msg, (String) map, (Map<String, ? extends Object>) context, (Context) 4));
    }
}
