package com.bytedance.android.shopping.sku.common.monitor.error;

import X.C349910Dgw;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuRunCatchExtKt {
    public static final void LIZ(String str, String errorTag, Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(errorTag, "errorTag");
        Intrinsics.checkNotNullParameter(task, "task");
        LIZIZ(str, errorTag, task, AFLambdaS303S0000000_7.get$arr$(676));
    }

    public static final void LIZIZ(String str, String errorTag, Function0<Unit> task, Function0<Unit> errorCatchTask) {
        Intrinsics.checkNotNullParameter(errorTag, "errorTag");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(errorCatchTask, "errorCatchTask");
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            task.invoke();
            return;
        }
        try {
            task.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.com.mon.er.sku39", "rucat1", "java/lang/Throwable", ProfileManager.VERSION);
            if (str == null) {
                str = "";
            }
            C349910Dgw c349910Dgw = (C349910Dgw) ((LinkedHashMap) C349910Dgw.LIZIZ).get(str);
            if (c349910Dgw == null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                jSONObject.put("EVENT_PAGE_TECHNOLOGY", "YATA_Android");
                c349910Dgw = new C349910Dgw(jSONObject);
            }
            SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.CRASH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 12304);
            sb.append(errorTag);
            sb.append("】: ");
            sb.append(th.getMessage());
            c349910Dgw.LIZ(skuErrorMonitorType, StringBuilderCache.release(sb), null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Sku组件化-");
            sb2.append(errorTag);
            ECExceptionMonitor.ensureNotReachHere(th, StringBuilderCache.release(sb2));
            errorCatchTask.invoke();
        }
    }
}
