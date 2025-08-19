package com.bytedance.ies.ugc.aweme.photos.feed.track;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.C1660490tCe;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SlidesCommonTrackExtension extends C032S {
    public static volatile SlidesCommonTrackExtension LIZ;

    public static SlidesCommonTrackExtension LJ() {
        if (LIZ == null) {
            synchronized (SlidesCommonTrackExtension.class) {
                if (LIZ == null) {
                    LIZ = new SlidesCommonTrackExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return true;
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        int size;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        C1068800doJ.LJ(params, "is_slides", Integer.valueOf(C1660490tCe.LJIIJJI(aweme) ? 1 : 0));
        C1068800doJ.LJ(params, "is_live_photo", Integer.valueOf(aweme.isLivePhoto));
        C1068800doJ.LJ(params, "is_have_new_text", Integer.valueOf(aweme.isNewTextMode));
        List<ImageUrlStruct> list = aweme.images;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        C1068800doJ.LJ(params, "pic_cnt", Integer.valueOf(size));
    }
}
