package com.ss.android.ugc.aweme.feed.trackextension;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.settings.AwemeDetailActionTypeSettings;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AwemeDetailActionTypeExtension extends C032S {
    public static volatile AwemeDetailActionTypeExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "play_time", "video_play_finish"});

    public static AwemeDetailActionTypeExtension LJ() {
        if (LIZIZ == null) {
            synchronized (AwemeDetailActionTypeExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AwemeDetailActionTypeExtension();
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
        VideoItemParams videoItemParams;
        FeedParam feedParamLJJ;
        String enterMethodValue;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (!CollectionsKt___CollectionsKt.contains((List) AwemeDetailActionTypeSettings.LIZIZ.getValue(), str) || (videoItemParams = feedViewHolder.getVideoItemParams()) == null || (feedParamLJJ = videoItemParams.LJJ()) == null || !Intrinsics.areEqual(feedParamLJJ.getFrom(), "from_feeds_operate_optimized")) {
            return;
        }
        HashMap<String, String> extra = feedParamLJJ.getExtra();
        String str2 = null;
        if (extra != null) {
            str2 = extra.get("aweme_id");
        }
        HashMap<String, String> extra2 = feedParamLJJ.getExtra();
        if (extra2 == null || (enterMethodValue = extra2.get("action_type")) == null || !Intrinsics.areEqual(aweme.getAid(), str2)) {
            HashMap<String, String> extra3 = feedParamLJJ.getExtra();
            if (extra3 != null) {
                extra3.remove("action_type");
            }
            enterMethodValue = feedParamLJJ.getEnterMethodValue();
        }
        C1068800doJ.LIZ(params, "action_type", enterMethodValue, InterfaceC1992507kW.LIZ);
    }
}
