package com.bytedance.ies.ugc.aweme.hangout.service;

import android.os.BaseBundle;
import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedApi;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask;
import com.ss.android.ugc.aweme.c2page.api.PreloadTaskPriority;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HangoutWidgetLaunchPreloadTask implements IC2LaunchPreloadTask {
    public static volatile HangoutWidgetLaunchPreloadTask LIZIZ;

    public static HangoutWidgetLaunchPreloadTask LIZJ() {
        if (LIZIZ == null) {
            synchronized (HangoutWidgetLaunchPreloadTask.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HangoutWidgetLaunchPreloadTask();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final int priority() {
        return PreloadTaskPriority.HANGOUT_WIDGET_LAUNCH_PRELOAD.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final void LIZ(Map<String, ? extends Object> paramsMap) {
        BaseBundle baseBundle;
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Object obj = paramsMap.get("preload_bundle");
        if ((obj instanceof Bundle) && (baseBundle = (BaseBundle) obj) != null) {
            HangoutFeedApi.LIZLLL(baseBundle.getString("insert_items"));
        }
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final boolean LIZIZ(C2PreloadType preloadType, Map<String, ? extends Object> paramsMap) {
        BaseBundle baseBundle;
        String string;
        Intrinsics.checkNotNullParameter(preloadType, "preloadType");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        if (preloadType != C2PreloadType.COLD_LANDING_C2) {
            return false;
        }
        Object obj = paramsMap.get("preload_bundle");
        if (!(obj instanceof Bundle) || (baseBundle = (BaseBundle) obj) == null || (string = baseBundle.getString("tabid")) == null || !Intrinsics.areEqual(string, "homepage_hangout") || !Intrinsics.areEqual(baseBundle.getString("is_from_widget"), "true")) {
            return false;
        }
        if (!HangoutWidgetGuideServiceImpl.a.LIZJ(baseBundle.getString("widget_type"))) {
            return false;
        }
        return true;
    }
}
