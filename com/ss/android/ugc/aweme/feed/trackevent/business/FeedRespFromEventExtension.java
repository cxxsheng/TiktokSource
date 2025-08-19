package com.ss.android.ugc.aweme.feed.trackevent.business;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.GofeedBizStruct;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedRespFromEventExtension extends C032S {
    public static volatile FeedRespFromEventExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "play_time", "dislike"});

    public static FeedRespFromEventExtension LJ() {
        if (LIZIZ == null) {
            synchronized (FeedRespFromEventExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedRespFromEventExtension();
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
        C1068800doJ.LIZ(params, "resp_from", aweme.respFrom, InterfaceC1992507kW.LIZ);
        GofeedBizStruct gofeedBizStruct = aweme.gofeedBizFields;
        if (gofeedBizStruct != null && (str2 = gofeedBizStruct.itemRecallSource) != null) {
            C1068800doJ.LIZ(params, "item_recall_source", str2, InterfaceC1992507kW.LIZ);
        }
    }
}
