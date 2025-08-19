package com.ss.android.ugc.awemepushlib.interaction;

import X.C15GE;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.awemepushapi.IPushReportService;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PushReportService implements IPushReportService {
    public static volatile PushReportService LIZ;

    public static PushReportService LIZIZ() {
        if (LIZ == null) {
            synchronized (PushReportService.class) {
                if (LIZ == null) {
                    LIZ = new PushReportService();
                }
            }
        }
        return LIZ;
    }

    public static IPushReportService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPushReportService.class, false);
        if (serviceFromMap != null) {
            return (IPushReportService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushReportService
    public final void reportDialogEvent(String enterFrom, String guideType, String eventType, String notifyType, String showReason, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(notifyType, "notifyType");
        Intrinsics.checkNotNullParameter(showReason, "showReason");
        if (map == null) {
            map = new HashMap<>();
        }
        if (!map.containsKey("show_reason")) {
            map.put("show_reason", showReason);
        }
        C15GE.LIZ(enterFrom, guideType, eventType, notifyType, map);
    }
}
