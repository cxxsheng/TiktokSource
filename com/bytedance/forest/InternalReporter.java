package com.bytedance.forest;

import X.C1530670ppG;
import X.C1530850ppY;
import X.C1530900ppd;
import X.C1530910ppe;
import X.C1530920ppf;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.delegates.ReportDelegate;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.MainThreadExecutor;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class InternalReporter {
    public final C1530850ppY LIZ;
    public static final C1530900ppd LIZJ = new Object() { // from class: X.0ppd
    };
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(106));

    public final JSONObject LIZJ() throws JSONException {
        String strRemoveSuffix;
        long jLongValue;
        JSONObject jSONObject = new JSONObject();
        try {
            ConcurrentHashMap<String, Long> concurrentHashMap = this.LIZ.LIZLLL;
            Set<Map.Entry<String, Long>> setEntrySet = concurrentHashMap.entrySet();
            Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "performance.entries");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Intrinsics.checkExpressionValueIsNotNull(key, "it.key");
                String str = (String) key;
                boolean z = false;
                String str2 = "_finish";
                if (StringsKt__StringsJVMKt.endsWith$default(str, "_start", false, 2, null)) {
                    strRemoveSuffix = StringsKt__StringsKt.removeSuffix(str, (CharSequence) "_start");
                    z = true;
                } else {
                    strRemoveSuffix = StringsKt__StringsKt.removeSuffix(str, (CharSequence) "_finish");
                }
                if (jSONObject.opt(strRemoveSuffix) == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRemoveSuffix);
                    if (!z) {
                        str2 = "_start";
                    }
                    sb.append(str2);
                    String strRelease = StringBuilderCache.release(sb);
                    if (concurrentHashMap.containsKey(strRelease)) {
                        if (z) {
                            Long l = concurrentHashMap.get(strRelease);
                            if (l == null) {
                                Intrinsics.throwNpe();
                            }
                            long jLongValue2 = l.longValue();
                            Object value = entry.getValue();
                            Intrinsics.checkExpressionValueIsNotNull(value, "it.value");
                            jLongValue = jLongValue2 - ((Number) value).longValue();
                        } else {
                            long jLongValue3 = ((Number) entry.getValue()).longValue();
                            Long l2 = concurrentHashMap.get(strRelease);
                            if (l2 == null) {
                                Intrinsics.throwNpe();
                            }
                            Intrinsics.checkExpressionValueIsNotNull(l2, "performance[reverse]!!");
                            jLongValue = jLongValue3 - l2.longValue();
                        }
                        jSONObject.put(strRemoveSuffix, jLongValue);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.for2.InternalReporter", "transform2MetricsJSONObject", "java/lang/Exception", ProfileManager.VERSION);
            C1530670ppG.LIZ(this.LIZ.LJI, 6, "ResourceReporter", "assemble duration error", false, e, null, 40);
        }
        return jSONObject;
    }

    public InternalReporter(C1530850ppY c1530850ppY) {
        this.LIZ = c1530850ppY;
    }

    public static void LIZIZ(Response response, Throwable th) {
        MainThreadExecutor mainThreadExecutor = ThreadUtils.LIZ;
        ThreadUtils.LIZIZ(new ALambdaS556S0200000_31(response, th, 7));
    }

    public final void LIZ(String str, JSONObject jSONObject, Response response, JSONObject jSONObject2, Map<String, Map<String, Object>> map, int i) throws JSONException {
        JSONObject jSONObjectLIZJ;
        Object objCreateFailure;
        Request request = response.LJIILLIIL;
        C1530920ppf c1530920ppf = C1530910ppe.LIZ;
        if (c1530920ppf.LIZIZ.get()) {
            jSONObjectLIZJ = LIZJ();
            c1530920ppf.LIZ(str, jSONObject, jSONObjectLIZJ, jSONObject2);
        } else {
            jSONObjectLIZJ = null;
        }
        if (request.isPreload()) {
            if (jSONObjectLIZJ == null) {
                jSONObjectLIZJ = LIZJ();
            }
            ResourceReporter resourceReporter = ResourceReporter.INSTANCE;
            C1530850ppY c1530850ppY = this.LIZ;
            resourceReporter.getClass();
            ResourceReporter.LIZ(response, str, jSONObject, jSONObjectLIZJ, jSONObject2, i, c1530850ppY);
            return;
        }
        Map<String, ? extends Object> customParams = request.getCustomParams();
        ResourceReporter resourceReporter2 = ResourceReporter.INSTANCE;
        C1530850ppY c1530850ppY2 = this.LIZ;
        resourceReporter2.getClass();
        List<ReportDelegate> list = ResourceReporter.LIZ;
        synchronized (list) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                try {
                    ((ReportDelegate) it.next()).onReportResult(str, map, customParams, response);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.for2.ResourceReporter", "onReportResult$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C1530670ppG.LIZ(c1530850ppY2.LJI, 6, "ResourceReporter", "custom report error", false, thM1869exceptionOrNullimpl, null, 40);
                }
            }
        }
    }
}
