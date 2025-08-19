package com.bytedance.common.ultra.danmaku.util;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public interface IEventTracker {
    public static final Companion Companion = Companion.$$INSTANCE;

    void report(String str, JSONObject jSONObject);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final void initTracker(IEventTracker tracker) {
            Intrinsics.checkNotNullParameter(tracker, "tracker");
            EventTrackerKt.trackerInstance = tracker;
        }
    }
}
