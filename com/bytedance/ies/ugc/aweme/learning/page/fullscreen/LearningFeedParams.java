package com.bytedance.ies.ugc.aweme.learning.page.fullscreen;

import X.C03B7;
import X.C1068800doJ;
import X.C19258510Fw;
import X.C787702vg;
import X.C928940aAj;
import X.InterfaceC1992507kW;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LearningFeedParams implements TrackNodeExtension {
    public static volatile LearningFeedParams a;

    public static LearningFeedParams LJJIIJ() {
        if (a == null) {
            synchronized (LearningFeedParams.class) {
                if (a == null) {
                    a = new LearningFeedParams();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension
    public final void LJIILL(C03B7 params, Aweme aweme, IFeedViewHolder viewHolder) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (fragment instanceof C19258510Fw) && Intrinsics.areEqual(viewHolder.getVideoItemParams().LJJ().getEventType(), "homepage_learn")) {
            C1068800doJ.LIZ(params, "outer_type", "single_column", InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(params, "inner_rank", String.valueOf(viewHolder.getVideoItemParams().LJIJ()), InterfaceC1992507kW.LIZ);
            C928940aAj.LIZ(aweme, new LearningFeedParams$appendVVHNodeParam$1(params));
        }
    }
}
