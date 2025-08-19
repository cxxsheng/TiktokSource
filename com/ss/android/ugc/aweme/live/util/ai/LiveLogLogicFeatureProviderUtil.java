package com.ss.android.ugc.aweme.live.util.ai;

import X.InterfaceC952880anL;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveLogLogicFeatureProviderUtil {
    public static final ConcurrentHashMap<String, List<Function2<JSONObject, Long, Unit>>> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(String eventName, InterfaceC952880anL provider) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(provider, "provider");
        List<Function2<JSONObject, Long, Unit>> list = LIZ.get(eventName);
        if (list != null) {
            list.add(new LiveLogLogicFeatureProviderUtil$addLogFeatureEventCallback$1(provider));
        }
    }
}
