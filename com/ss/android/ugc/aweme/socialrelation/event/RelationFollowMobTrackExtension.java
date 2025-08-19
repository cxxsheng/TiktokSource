package com.ss.android.ugc.aweme.socialrelation.event;

import X.C032R;
import X.C03AH;
import X.C03B7;
import X.C1DCZ;
import X.C8209032m;
import X.C928210a9Y;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RelationFollowMobTrackExtension implements IExtendTrackExtension {
    public static volatile RelationFollowMobTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsJVMKt.setOf("follow");

    public static RelationFollowMobTrackExtension LIZJ() {
        if (LIZIZ == null) {
            synchronized (RelationFollowMobTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new RelationFollowMobTrackExtension();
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

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        IFeedViewHolder iFeedViewHolder;
        Aweme aweme;
        User author;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C928210a9Y c928210a9Y = (C928210a9Y) contextGetter.get(C928210a9Y.class);
        C032R c032r = (C032R) contextGetter.get(C032R.class);
        if ((c032r == null || (author = c032r.LIZ) == null) && (c928210a9Y == null || (iFeedViewHolder = c928210a9Y.LIZ) == null || (aweme = iFeedViewHolder.getAweme()) == null || (author = aweme.getAuthor()) == null)) {
            return;
        }
        for (Map.Entry<String, String> entry : C1DCZ.LIZIZ.getMobService().LIZ(author, C8209032m.LIZIZ).entrySet()) {
            params.LIZJ(entry.getValue(), entry.getKey(), false, "default");
        }
    }
}
