package com.bytedance.ies.ugc.aweme.photos.feed.track;

import X.C03AH;
import X.C03B7;
import X.C03CW;
import X.C1660490tCe;
import X.C21629519e6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SlidesEventTrackExtension implements IExtendTrackExtension {
    public static volatile SlidesEventTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like", "video_play", "video_play_finish", "play_time", "share_video", "favourite_video"});

    public static SlidesEventTrackExtension LIZJ() {
        if (LIZIZ == null) {
            synchronized (SlidesEventTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SlidesEventTrackExtension();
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
        int size;
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C03CW c03cw = (C03CW) contextGetter.get(C03CW.class);
        if (c03cw != null && (aweme = c03cw.LIZ) != null && C21629519e6.LJJJIL(aweme)) {
            List listLIZIZ = C1660490tCe.LIZIZ(aweme);
            if (listLIZIZ != null) {
                size = listLIZIZ.size();
            } else {
                size = 0;
            }
            if (size > 0) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            int i = aweme.mediaType;
            if (Intrinsics.areEqual("video_play", eventName) && aweme.mediaType == 0 && ((Intrinsics.areEqual(c03cw.LIZIZ, "homepage_square") || Intrinsics.areEqual(c03cw.LIZIZ, "homepage_hangout")) && C21629519e6.LJJJLL(aweme))) {
                i = 42;
            }
            params.LIZJ(String.valueOf(i), "media_type", false, "default");
            params.LIZJ(String.valueOf(size), "dynamic_cnt", false, "default");
            params.LIZJ(str, "is_dynamic_content", false, "default");
        }
    }
}
