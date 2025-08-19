package com.ss.android.ugc.aweme.socialrelation.event;

import X.C032S;
import X.C03AH;
import X.C03B7;
import X.C03CW;
import X.C1DCZ;
import X.C8209032m;
import X.C928210a9Y;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RelationDislikeMobTrackExtension extends C032S {
    public static volatile RelationDislikeMobTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsJVMKt.setOf("dislike");

    public static RelationDislikeMobTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (RelationDislikeMobTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new RelationDislikeMobTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZJ(String eventName, C03B7 params, C03AH contextGetter) {
        C03CW c03cw;
        Aweme aweme;
        User author;
        IFeedViewHolder iFeedViewHolder;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C928210a9Y c928210a9Y = (C928210a9Y) contextGetter.get(C928210a9Y.class);
        if ((c928210a9Y == null || (iFeedViewHolder = c928210a9Y.LIZ) == null || (aweme2 = iFeedViewHolder.getAweme()) == null || (author = aweme2.getAuthor()) == null) && ((c03cw = (C03CW) contextGetter.get(C03CW.class)) == null || (aweme = c03cw.LIZ) == null || (author = aweme.getAuthor()) == null)) {
            return;
        }
        for (Map.Entry<String, String> entry : C1DCZ.LIZIZ.getMobService().LIZ(author, C8209032m.LIZIZ).entrySet()) {
            params.LIZJ(entry.getValue(), entry.getKey(), false, "default");
        }
    }
}
