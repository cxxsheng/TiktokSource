package com.bytedance.android.shopping.orderlist.common.monitor.error;

import X.C359490DwO;
import X.InterfaceC359500DwP;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS37S2000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class OrderCommonErrorUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(InterfaceC359500DwP interfaceC359500DwP, String errorTag, Function0 originTask, Function0 errorCatchTask) {
        Intrinsics.checkNotNullParameter(errorTag, "errorTag");
        Intrinsics.checkNotNullParameter(originTask, "originTask");
        Intrinsics.checkNotNullParameter(errorCatchTask, "errorCatchTask");
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            originTask.invoke();
            return;
        }
        try {
            originTask.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ord1.com.mon.er.ord27", "rucat1", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(errorTag);
            sb.append(": ");
            sb.append(th.getMessage());
            LIZ(interfaceC359500DwP, "CRASH", StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Yata订单列表组件化-");
            sb2.append(errorTag);
            ECExceptionMonitor.ensureNotReachHere(th, StringBuilderCache.release(sb2));
            errorCatchTask.invoke();
        }
    }

    public static void LIZ(InterfaceC359500DwP interfaceC359500DwP, String str, String str2, Map extraParams) throws JSONException {
        Map<String, Object> mapLIZJ;
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZIZ("OrderCommonErrorUtils", new ALambdaS37S2000000_7(str, str2, 7));
        JSONObject jSONObject = new JSONObject();
        if (interfaceC359500DwP != null && (mapLIZJ = interfaceC359500DwP.LIZJ()) != null) {
            for (Map.Entry<String, Object> entry : mapLIZJ.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : extraParams.entrySet()) {
            jSONObject.put((String) entry2.getKey(), entry2.getValue());
        }
        if (interfaceC359500DwP != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry3 : C359490DwO.LIZ.entrySet()) {
                linkedHashMap.put(entry3.getKey(), entry3.getValue());
            }
            linkedHashMap.put(PushMessageHelper.ERROR_TYPE, str);
            linkedHashMap.put("error_msg", str2);
            linkedHashMap.put(MiPushMessage.KEY_EXTRA, jSONObject);
            interfaceC359500DwP.LIZ("yata_order_list_monitor", linkedHashMap);
            return;
        }
        ECEventService eCEventService = ECEventService.INSTANCE;
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, String> entry4 : C359490DwO.LIZ.entrySet()) {
            jSONObject2.put(entry4.getKey(), entry4.getValue());
        }
        jSONObject2.put(PushMessageHelper.ERROR_TYPE, str);
        jSONObject2.put("error_msg", str2);
        jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
        eCEventService.logV3("yata_order_list_monitor", jSONObject2);
    }
}
