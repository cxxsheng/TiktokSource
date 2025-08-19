package com.ss.android.ugc.aweme.search.tag.mob;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.VSearchTagStruct;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VSearchCommonTrackExtension extends C032S {
    public static volatile VSearchCommonTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_pause"});

    public static VSearchCommonTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (VSearchCommonTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new VSearchCommonTrackExtension();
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
        String str2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        VSearchTagStruct vSearchTagStruct = aweme.vtagSearch;
        if (vSearchTagStruct != null && vSearchTagStruct.defaultVtagEnable) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        C1068800doJ.LIZ(params, "group_intent", str2, InterfaceC1992507kW.LIZ);
    }
}
