package com.bytedance.user.engagement.common.ability;

import X.C0HI4;
import X.C463080Hz5;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class MonitorAbility extends BaseJson {
    public static final MonitorAbility a = new MonitorAbility();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(113));

    public final void monitorEvent(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        String str;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        try {
            String BRAND = Build.BRAND;
            Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = BRAND.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            add(jSONObject, "device_brand", lowerCase);
            if (C0HI4.LJIIIIZZ()) {
                str = "harmony";
            } else {
                str = "android";
            }
            add(jSONObject, "os_detail_type", str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitorEvent:{\"serviceName\":\"");
            sb.append(serviceName);
            sb.append("\",\"category\":");
            sb.append(jSONObject);
            sb.append(",\"metric\":");
            sb.append(jSONObject2);
            sb.append(",\"extra\":");
            sb.append((Object) null);
            sb.append('}');
            C463080Hz5.LIZ("MonitorAbility", StringBuilderCache.release(sb));
            Object value = b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-sdkMonitor>(...)");
            ((SDKMonitor) value).monitorEvent(serviceName, jSONObject, jSONObject2, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.com.abi.mon26", "moe", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error when monitorEvent:{\"serviceName\":\"");
            sb2.append(serviceName);
            sb2.append("\",\"category\":");
            sb2.append(jSONObject);
            sb2.append(",\"metric\":");
            sb2.append(jSONObject2);
            sb2.append(",\"extra\":");
            sb2.append((Object) null);
            sb2.append("},e:");
            sb2.append((Object) th.getLocalizedMessage());
            C463080Hz5.LIZIZ("MonitorAbility", StringBuilderCache.release(sb2));
        }
    }
}
