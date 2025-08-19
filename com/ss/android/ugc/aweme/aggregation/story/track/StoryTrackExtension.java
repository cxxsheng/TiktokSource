package com.ss.android.ugc.aweme.aggregation.story.track;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.C1658560t9X;
import X.C21629519e6;
import X.InterfaceC1657860t8P;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StoryTrackExtension extends C032S {
    public static volatile StoryTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play_finish", "video_play", "play_time"});

    public static StoryTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (StoryTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new StoryTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (this.LIZ.contains(eventName) && AggregatedPlayerRefactorExperiment.LJFF()) {
            return true;
        }
        return false;
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (str == null || (fragment = feedViewHolder.getVideoItemParams().fragment) == null || !fragment.isAdded() || !aweme.isStory()) {
            return;
        }
        InterfaceC1657860t8P interfaceC1657860t8PLJIIL = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, str);
        if (!C21629519e6.LJJLIIIJLJLI(aweme) && (!C21629519e6.LJJLI(aweme) || (aweme = interfaceC1657860t8PLJIIL.Y01(aweme.getStoryWrappedAwemeId())) == null)) {
            return;
        }
        C1658560t9X c1658560t9XAC = interfaceC1657860t8PLJIIL.aC(aweme);
        int i = c1658560t9XAC.LIZ;
        if (i >= 0) {
            C1068800doJ.LIZ(params, "from_index", String.valueOf(i), InterfaceC1992507kW.LIZ);
        }
        int i2 = c1658560t9XAC.LIZIZ;
        if (i2 >= 0) {
            C1068800doJ.LIZ(params, "current_index", String.valueOf(i2), InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(c1658560t9XAC.LIZJ)) {
            C1068800doJ.LIZ(params, "folder_id", c1658560t9XAC.LIZJ, InterfaceC1992507kW.LIZ);
        }
    }
}
