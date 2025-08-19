package com.ss.android.ugc.aweme.profile.centerV2;

import X.C032M;
import X.C03AH;
import X.C03B7;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ProfileMobTrackExtension extends C032M {
    public static final ConcurrentHashMap<String, Map<String, String>> LIZIZ = new ConcurrentHashMap<>();
    public static volatile ProfileMobTrackExtension LIZJ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "play_time", "video_play_finish"});

    public static ProfileMobTrackExtension LJ() {
        if (LIZJ == null) {
            synchronized (ProfileMobTrackExtension.class) {
                if (LIZJ == null) {
                    LIZJ = new ProfileMobTrackExtension();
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
        return sourceList.contains("PROFILE_SOURCE_KEY");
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
