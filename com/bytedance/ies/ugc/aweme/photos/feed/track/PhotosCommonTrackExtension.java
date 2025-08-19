package com.bytedance.ies.ugc.aweme.photos.feed.track;

import X.C03AH;
import X.C03B7;
import X.C03CW;
import X.C0G0D;
import X.C1071630dss;
import X.C1660490tCe;
import X.C21629519e6;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PhotosCommonTrackExtension implements IExtendTrackExtension {
    public static volatile PhotosCommonTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like", "video_play", "video_play_finish", "play_time", "share_video", "favourite_video", "post_comment"});

    public static PhotosCommonTrackExtension LIZJ() {
        if (LIZIZ == null) {
            synchronized (PhotosCommonTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PhotosCommonTrackExtension();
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
        Aweme aweme;
        int i;
        Integer numValueOf;
        int i2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C03CW c03cw = (C03CW) contextGetter.get(C03CW.class);
        if (c03cw != null && (aweme = c03cw.LIZ) != null) {
            if (C21629519e6.LJJJIL(aweme)) {
                List<ImageUrlStruct> list = aweme.images;
                Integer numValueOf2 = null;
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                params.LIZJ(String.valueOf(C0G0D.LJI(numValueOf)), "pic_cnt", false, "default");
                String desc = aweme.getDesc();
                if (desc != null) {
                    numValueOf2 = Integer.valueOf(desc.length());
                }
                params.LIZJ(String.valueOf(C0G0D.LJI(numValueOf2)), "text_length", false, "default");
                C03B7.LJ(params, PhotosService.LIZIZ.LIZLLL(aweme));
                if (Intrinsics.areEqual(eventName, "like")) {
                    C1071630dss c1071630dss = (C1071630dss) contextGetter.get(C1071630dss.class);
                    if (c1071630dss == null) {
                        i2 = aweme.photosCurPos;
                    } else {
                        i2 = c1071630dss.LIZIZ.LIZLLL;
                    }
                    params.LIZJ(Integer.valueOf(i2 + 1), "pic_location", false, "default");
                }
            }
            if (Intrinsics.areEqual(eventName, "video_play_finish")) {
                if (C1660490tCe.LJIIJJI(aweme)) {
                    i = aweme.isSlidesBeat;
                } else {
                    i = ObjectExtKt.toInt(aweme.isImageBeat);
                }
                params.LIZJ(Integer.valueOf(i), "use_beat", false, "default");
            }
        }
    }
}
