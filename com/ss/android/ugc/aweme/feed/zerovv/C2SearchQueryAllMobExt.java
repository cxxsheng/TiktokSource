package com.ss.android.ugc.aweme.feed.zerovv;

import X.C03B7;
import X.C1068800doJ;
import X.C1671410tUG;
import X.C787702vg;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class C2SearchQueryAllMobExt implements TrackNodeExtension {
    public static volatile C2SearchQueryAllMobExt a;

    public static C2SearchQueryAllMobExt LJJIIJ() {
        if (a == null) {
            synchronized (C2SearchQueryAllMobExt.class) {
                if (a == null) {
                    a = new C2SearchQueryAllMobExt();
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
        String eventType;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        if (videoItemParams != null && (eventType = videoItemParams.getEventType()) != null) {
            int iHashCode = eventType.hashCode();
            if (iHashCode != -896835954) {
                if (iHashCode != 625896011) {
                    if (iHashCode != 1691937916 || !eventType.equals("homepage_hot")) {
                        return;
                    }
                } else if (!eventType.equals("homepage_hangout")) {
                    return;
                }
            } else if (!eventType.equals("homepage_square")) {
                return;
            }
            String strLJFF = C1671410tUG.LJFF(viewHolder.getAweme());
            if (strLJFF != null) {
                C1068800doJ.LIZ(params, "search_query_all", strLJFF, InterfaceC1992507kW.LIZ);
            }
            String strLJI = C1671410tUG.LJI(viewHolder.getAweme());
            if (strLJI != null) {
                C1068800doJ.LIZ(params, "sim_score", strLJI, InterfaceC1992507kW.LIZ);
            }
            String strLJ = C1671410tUG.LJ(viewHolder.getAweme());
            if (strLJ != null) {
                C1068800doJ.LIZ(params, "keyphrase_recall_type", strLJ, InterfaceC1992507kW.LIZ);
            }
            String strLIZ = C1671410tUG.LIZ(viewHolder.getAweme());
            if (strLIZ == null) {
                return;
            }
            C1068800doJ.LIZ(params, "content_understand_info", strLIZ, InterfaceC1992507kW.LIZ);
        }
    }
}
