package com.bytedance.common.ultra.danmaku.util;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class EventTrackerKt {
    public static IEventTracker trackerInstance;

    public static final void report(String event, JSONObject arguments) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        IEventTracker iEventTracker = trackerInstance;
        if (iEventTracker != null) {
            iEventTracker.report(event, arguments);
        }
    }
}
