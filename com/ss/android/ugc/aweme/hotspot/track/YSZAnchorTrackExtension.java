package com.ss.android.ugc.aweme.hotspot.track;

import X.C032M;
import X.C03AH;
import X.C03B7;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class YSZAnchorTrackExtension extends C032M {
    public static final ConcurrentHashMap<String, Map<String, String>> LIZIZ = new ConcurrentHashMap<>();
    public static volatile YSZAnchorTrackExtension LIZJ;
    public final Set<String> LIZ = SetsKt__SetsJVMKt.setOf("play_time");

    public static YSZAnchorTrackExtension LJ() {
        if (LIZJ == null) {
            synchronized (YSZAnchorTrackExtension.class) {
                if (LIZJ == null) {
                    LIZJ = new YSZAnchorTrackExtension();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // X.C032M
    public final boolean LIZLLL(List<String> sourceList) {
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        return sourceList.contains("HOT_SPOT_SOURCE_KEY");
    }

    @Override // X.C032M
    public final void LIZJ(String eventName, List<String> sourceList, C03B7 params, C03AH contextGetter) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(sourceList, "sourceList");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        Map<String, String> map = LIZIZ.get(eventName);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                params.LIZJ(entry.getValue(), entry.getKey(), false, "default");
            }
        }
    }
}
