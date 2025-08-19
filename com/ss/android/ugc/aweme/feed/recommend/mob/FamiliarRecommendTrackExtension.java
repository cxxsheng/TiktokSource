package com.ss.android.ugc.aweme.feed.recommend.mob;

import X.C03AH;
import X.C03B7;
import X.C03CW;
import X.C2253641D2p;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.FriendRecommendInfoStruct;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FamiliarRecommendTrackExtension implements IExtendTrackExtension {
    public static volatile FamiliarRecommendTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "play_time", "video_play_finish", "like", "post_comment"});

    public static FamiliarRecommendTrackExtension LIZJ() {
        if (LIZIZ == null) {
            synchronized (FamiliarRecommendTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FamiliarRecommendTrackExtension();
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
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C03CW c03cw = (C03CW) contextGetter.get(C03CW.class);
        if (c03cw != null && (aweme = c03cw.LIZ) != null) {
            if (Intrinsics.areEqual(eventName, "video_play")) {
                FriendRecommendInfoStruct friendRecommendInfoStruct = aweme.friendRecommendInfo;
                String str2 = null;
                if (friendRecommendInfoStruct != null) {
                    str = friendRecommendInfoStruct.isFriendRecommend;
                } else {
                    str = null;
                }
                if (StringExtKt.isNotNullOrEmpty(str)) {
                    FriendRecommendInfoStruct friendRecommendInfoStruct2 = aweme.friendRecommendInfo;
                    if (friendRecommendInfoStruct2 != null) {
                        str2 = friendRecommendInfoStruct2.isFriendRecommend;
                    }
                    params.LIZJ(str2, "is_friend_watching_video", false, "default");
                }
            }
            for (Map.Entry entry : ((LinkedHashMap) FamiliarRecommendMobUtils.LJ(aweme)).entrySet()) {
                params.LIZJ(entry.getValue(), (String) entry.getKey(), false, "default");
            }
            for (Map.Entry entry2 : ((LinkedHashMap) FamiliarRecommendMobUtils.LJFF(aweme, false)).entrySet()) {
                params.LIZJ(entry2.getValue(), (String) entry2.getKey(), false, "default");
            }
            String strLJJZ = C2253641D2p.LIZIZ.LJJZ(aweme);
            if (strLJJZ != null) {
                params.LIZJ(strLJJZ, "is_friend_watching", false, "default");
            }
        }
    }
}
