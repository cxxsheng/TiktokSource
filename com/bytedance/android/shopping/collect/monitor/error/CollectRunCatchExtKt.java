package com.bytedance.android.shopping.collect.monitor.error;

import X.C352090DkS;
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
public final class CollectRunCatchExtKt {
    public static final void LIZ(String str, String errorTag, Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(errorTag, "errorTag");
        Intrinsics.checkNotNullParameter(task, "task");
        AFLambdaS303S0000000_7 errorCatchTask = AFLambdaS303S0000000_7.get$arr$(356);
        Intrinsics.checkNotNullParameter(errorCatchTask, "errorCatchTask");
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            task.invoke();
            return;
        }
        try {
            task.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.col.mon.er.col54", "rucat1", "java/lang/Throwable", ProfileManager.VERSION);
            if (str == null) {
                str = "";
            }
            C352090DkS c352090DkS = (C352090DkS) ((LinkedHashMap) C352090DkS.LIZIZ).get(str);
            if (c352090DkS == null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                jSONObject.put("EVENT_PAGE_TECHNOLOGY", "YATA_Android");
                c352090DkS = new C352090DkS(jSONObject);
            }
            CollectErrorMonitorType collectErrorMonitorType = CollectErrorMonitorType.CRASH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 12304);
            sb.append(errorTag);
            sb.append("】: ");
            sb.append(th.getMessage());
            c352090DkS.LIZIZ(collectErrorMonitorType, StringBuilderCache.release(sb), null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("collect组件化-");
            sb2.append(errorTag);
            ECExceptionMonitor.ensureNotReachHere(th, StringBuilderCache.release(sb2));
            errorCatchTask.invoke();
        }
    }
}
