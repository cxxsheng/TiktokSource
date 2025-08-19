package com.bytedance.forest;

import X.C1530670ppG;
import X.C1530850ppY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.delegates.ReportDelegate;
import com.bytedance.forest.model.Response;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ResourceReporter {
    public static final ResourceReporter INSTANCE = new ResourceReporter();
    public static final List<ReportDelegate> LIZ = new ArrayList();

    public final void registerReportDelegate(ReportDelegate reportDelegate) {
        List<ReportDelegate> list = LIZ;
        synchronized (list) {
            ((ArrayList) list).add(reportDelegate);
        }
    }

    public static void LIZ(Response response, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i, C1530850ppY c1530850ppY) {
        Object objCreateFailure;
        List<ReportDelegate> list = LIZ;
        synchronized (list) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ReportDelegate reportDelegate = (ReportDelegate) it.next();
                try {
                    String originUrl = response.LJIILLIIL.getOriginUrl();
                    String groupId = response.LJIILLIIL.getGroupId();
                    if (groupId.length() <= 0) {
                        Object obj = null;
                        if (0 == 0) {
                            Object obj2 = response.LJIILLIIL.getCustomParams().get("rl_container_uuid");
                            if (obj2 instanceof String) {
                                obj = obj2;
                            }
                            groupId = (String) obj;
                        }
                    }
                    reportDelegate.customReport(response, str, originUrl, null, groupId, jSONObject, jSONObject2, jSONObject3, i);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.for2.ResourceReporter", "customReport$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C1530670ppG.LIZ(c1530850ppY.LJI, 6, "ResourceReporter", "custom report error", false, thM1869exceptionOrNullimpl, null, 40);
                }
            }
        }
    }
}
