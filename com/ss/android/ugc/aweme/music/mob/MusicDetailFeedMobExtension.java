package com.ss.android.ugc.aweme.music.mob;

import X.C03B7;
import X.C1068800doJ;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MusicDetailFeedMobExtension extends DetailFeedMobExtension<DetailFeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        FeedParam feedParamLJJIL = getDetailFeedContext().LJJIL();
        C1068800doJ.LIZJ(trackParams, "from_group_id", feedParamLJJIL.getFromGroupId(), "default");
        HashMap<String, String> logExtra = feedParamLJJIL.logExtra;
        Intrinsics.checkNotNullExpressionValue(logExtra, "logExtra");
        for (Map.Entry<String, String> entry : logExtra.entrySet()) {
            String key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            trackParams.LIZJ(entry.getValue(), key, false, "default");
        }
    }
}
