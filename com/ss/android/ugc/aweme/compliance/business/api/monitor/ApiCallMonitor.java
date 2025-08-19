package com.ss.android.ugc.aweme.compliance.business.api.monitor;

import X.C025V;
import android.text.TextUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public abstract class ApiCallMonitor {
    public static final Lazy<ApiCallMonitorImpl> LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<ApiCallMonitorImpl>() { // from class: com.ss.android.ugc.aweme.compliance.business.api.monitor.ApiCallMonitor$Companion$instance$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ApiCallMonitorImpl invoke() {
            return new ApiCallMonitorImpl();
        }
    });

    public abstract void consume(C025V c025v);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static C025V LIZ(Map map) {
        String string;
        String name;
        String string2;
        String string3;
        long jCurrentTimeMillis;
        Long l;
        Object obj = map.get("className");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        Object obj2 = map.get("apiId");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj2).intValue();
        Object obj3 = map.get("threadName");
        if (obj3 != null) {
            name = obj3.toString();
        } else {
            name = null;
        }
        if (TextUtils.isEmpty(name)) {
            name = ThreadMethodProxy.currentThread().getName();
        }
        Intrinsics.checkNotNull(string);
        Object obj4 = map.get("memberName");
        if (obj4 == null || (string2 = obj4.toString()) == null) {
            string2 = "Null";
        }
        Object obj5 = map.get("resourceId");
        if (obj5 == null || (string3 = obj5.toString()) == null) {
            string3 = "unKnown";
        }
        Intrinsics.checkNotNull(name);
        Object obj6 = map.get("invokeTime");
        if ((obj6 instanceof Long) && (l = (Long) obj6) != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        C025V c025v = new C025V(iIntValue, string, string2, string3, name, jCurrentTimeMillis);
        Object obj7 = map.get("isIntercept");
        if (obj7 != null) {
            c025v.LJIIIIZZ = (Boolean) obj7;
        }
        Object obj8 = map.get("isReflection");
        if (obj8 != null) {
            c025v.LJII = ((Boolean) obj8).booleanValue();
        }
        Object obj9 = map.get("throwable");
        if (obj9 != null) {
            c025v.LJIIIZ = (Throwable) obj9;
        }
        switch (iIntValue) {
            case 102003:
            case 102004:
                Object obj10 = map.get("extra_parameter_key");
                if (obj10 != null && !StringsKt__StringsJVMKt.startsWith$default(obj10.toString(), "getprop ", false, 2, null)) {
                    c025v.LIZ("key", obj10.toString());
                    return c025v;
                }
                return c025v;
            case 102600:
            case 102601:
                Object obj11 = map.get("extra_parameter_permissions");
                if (obj11 != null) {
                    c025v.LIZ("permissions", obj11.toString());
                    return c025v;
                }
                return c025v;
            case 102900:
                Object obj12 = map.get("extra_parameter_cmd");
                if (obj12 != null) {
                    c025v.LIZ("cmd", obj12.toString());
                    return c025v;
                }
                return c025v;
            case 240004:
                Object obj13 = map.get("extra_parameter_authority");
                if (obj13 != null) {
                    c025v.LIZ("authority", obj13.toString());
                    return c025v;
                }
                return c025v;
            default:
                return c025v;
        }
    }
}
