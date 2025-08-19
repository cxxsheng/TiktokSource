package com.ss.android.ugc.aweme.feed.vr.mob;

import X.C03B7;
import X.C1068800doJ;
import X.C21629519e6;
import X.C787702vg;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VRTrackVVHNodeExtension implements TrackNodeExtension {
    public static volatile VRTrackVVHNodeExtension a;

    public static VRTrackVVHNodeExtension LJJIIJ() {
        if (a == null) {
            synchronized (VRTrackVVHNodeExtension.class) {
                if (a == null) {
                    a = new VRTrackVVHNodeExtension();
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
        if (C21629519e6.LJJLIIIJLLLLLLLZ(aweme)) {
            C1068800doJ.LIZ(params, "is_vr", ProfileManager.VERSION, InterfaceC1992507kW.LIZ);
        }
    }
}
