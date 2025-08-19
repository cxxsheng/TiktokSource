package com.ss.android.ugc.aweme.feed.statistics;

import X.C03B7;
import X.C1068800doJ;
import X.C787702vg;
import X.InterfaceC1992507kW;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FamiliarSourceMobExtension implements TrackNodeExtension {
    public static volatile FamiliarSourceMobExtension a;

    public static FamiliarSourceMobExtension LJJIIJ() {
        if (a == null) {
            synchronized (FamiliarSourceMobExtension.class) {
                if (a == null) {
                    a = new FamiliarSourceMobExtension();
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
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (fragment instanceof FeedFamiliarFragment)) {
            HashMap<String, String> mobParams = aweme.getMobParams();
            if (mobParams != null) {
                str = mobParams.get("familiar_source");
            } else {
                str = null;
            }
            C1068800doJ.LIZ(params, "familiar_source", str, InterfaceC1992507kW.LIZ);
        }
    }
}
