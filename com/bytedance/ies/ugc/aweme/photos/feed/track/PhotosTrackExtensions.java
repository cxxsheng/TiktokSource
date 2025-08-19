package com.bytedance.ies.ugc.aweme.photos.feed.track;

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
public final class PhotosTrackExtensions implements TrackNodeExtension {
    public static volatile PhotosTrackExtensions a;

    public static PhotosTrackExtensions LJJIIJ() {
        if (a == null) {
            synchronized (PhotosTrackExtensions.class) {
                if (a == null) {
                    a = new PhotosTrackExtensions();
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
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (!C21629519e6.LJJJIL(aweme)) {
            return;
        }
        if (C21629519e6.LJJJJJ(aweme)) {
            C1068800doJ.LIZ(params, "is_goods", ProfileManager.VERSION, InterfaceC1992507kW.LIZ);
        }
        C1068800doJ.LIZ(params, "is_live_photo", String.valueOf(aweme.isLivePhoto), InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(params, "is_have_new_text", String.valueOf(aweme.isNewTextMode), InterfaceC1992507kW.LIZ);
        if (!C21629519e6.LJJJJ(aweme)) {
            i = 0;
        } else {
            i = aweme.specialImageInfo.imageType;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        C1068800doJ.LJ(params, "pic_from_source", numValueOf);
        C1068800doJ.LJ(params, "special_image_extra_info", C21629519e6.LJIIIZ(aweme));
    }
}
