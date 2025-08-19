package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.event;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LandscapePlayerTrackExtension extends C032S {
    public static volatile LandscapePlayerTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play_finish", "play_time", "video_play"});

    public static LandscapePlayerTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (LandscapePlayerTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LandscapePlayerTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        String string;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        Integer num = aweme.horizontalType;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        C1068800doJ.LIZ(params, "horizontal_type", string, InterfaceC1992507kW.LIZ);
    }
}
