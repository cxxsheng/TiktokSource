package com.ss.android.ugc.aweme.legoImp.task.kmp.basic_ability;

import com.bytedance.kmp.applog.IKmpApplogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class KmpApplogServiceImpl implements IKmpApplogService {
    public static volatile KmpApplogServiceImpl LIZ;

    public static KmpApplogServiceImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (KmpApplogServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new KmpApplogServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.kmp.applog.IKmpApplogService
    public final void LJJJI(String event, String params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        TrackerAttributionWrapper.LJ(event, "com.ss.android.ugc.aweme.legoImp.task.kmp.basic_ability.KmpApplogServiceImpl", "com.ss.android.ugc.aweme.legoImp.task.kmp.basic_ability.KmpApplogServiceImpl", "onEventJsonString", "(Ljava/lang/String;Ljava/lang/String;)V", "0", new JSONObject(params));
    }

    @Override // com.bytedance.kmp.applog.IKmpApplogService
    public void onEvent(String event, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, params, "com.ss.android.ugc.aweme.legoImp.task.kmp.basic_ability.KmpApplogServiceImpl", "com.ss.android.ugc.aweme.legoImp.task.kmp.basic_ability.KmpApplogServiceImpl", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
