package com.ss.android.ugc.aweme.feed.trackevent.business;

import X.C03B7;
import X.C1068800doJ;
import X.C1690690tzM;
import X.C787702vg;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ActionMomentEventExtension implements TrackNodeExtension {
    public static volatile ActionMomentEventExtension a;

    public static ActionMomentEventExtension LJJIIJ() {
        if (a == null) {
            synchronized (ActionMomentEventExtension.class) {
                if (a == null) {
                    a = new ActionMomentEventExtension();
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
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        C1068800doJ.LIZ(params, "action_moment", String.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition()), InterfaceC1992507kW.LIZ);
    }
}
