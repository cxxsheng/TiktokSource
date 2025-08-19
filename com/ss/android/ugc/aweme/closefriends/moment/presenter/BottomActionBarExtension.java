package com.ss.android.ugc.aweme.closefriends.moment.presenter;

import X.C032M;
import X.C03AH;
import X.C03B7;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BottomActionBarExtension extends C032M {
    public static final ConcurrentHashMap<String, Map<String, String>> LIZ = new ConcurrentHashMap<>();
    public static volatile BottomActionBarExtension LIZIZ;

    public static BottomActionBarExtension LJ() {
        if (LIZIZ == null) {
            synchronized (BottomActionBarExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new BottomActionBarExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.C032M
    public final boolean LIZLLL(List<String> sourceList) {
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        return sourceList.contains("SOCIAL_MOMENT_REPLAY_SOURCE_KEY");
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return ArraysKt___ArraysKt.contains(new String[]{"send_message", "send_message_response"}, eventName);
    }

    @Override // X.C032M
    public final void LIZJ(String eventName, List<String> sourceList, C03B7 params, C03AH contextGetter) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        Map<String, String> map = LIZ.get(eventName);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                params.LIZJ(entry.getValue(), entry.getKey(), false, "default");
            }
        }
    }
}
