package com.ss.android.ugc.aweme.ml.feature;

import X.C470720IRf;
import X.C470830IRq;
import X.C812002zb;
import com.ss.android.ugc.aweme.feature.api.SmartFullEventService;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SmartFullEventServiceImpl extends SmartFullEventService {
    public static volatile SmartFullEventServiceImpl LIZ;

    public static SmartFullEventServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (SmartFullEventServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SmartFullEventServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feature.api.SmartFullEventService, com.ss.android.ugc.aweme.feature.api.ISmartFullEventService
    public void onAppLogEvent(String event, JSONObject params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        C470720IRf c470720IRf = C470720IRf.LIZ;
        if (C470720IRf.LIZJ) {
            Set<String> set = C812002zb.LIZ;
            if (C812002zb.LIZ.contains(event)) {
                c470720IRf.onEvent(event, C470830IRq.LIZ(params));
            }
        }
    }
}
