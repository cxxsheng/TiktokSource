package com.ss.android.ugc.aweme.hotspot.track;

import X.C032S;
import X.C03AH;
import X.C03B7;
import X.C03CW;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HotSpotMobTrackExtension extends C032S {
    public static volatile HotSpotMobTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.mutableSetOf("favourite_video", "cancel_favourite_video", "share_video", "share_video_to_chat", "share_video_success", "video_play", "video_play_finish", "play_time");

    public static HotSpotMobTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (HotSpotMobTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HotSpotMobTrackExtension();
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

    @Override // X.C032S
    public final void LIZJ(String eventName, C03B7 params, C03AH contextGetter) {
        Aweme aweme;
        HotListStruct hotListStruct;
        HashMap<String, String> extra;
        Aweme aweme2;
        HotListStruct hotListStruct2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        if (Intrinsics.areEqual(eventName, "share_video") || Intrinsics.areEqual(eventName, "share_video_to_chat")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(eventName);
            sb.append("2  ");
            C03CW c03cw = (C03CW) contextGetter.get(C03CW.class);
            HashMap<String, String> extra2 = null;
            if (c03cw != null && (aweme2 = c03cw.LIZ) != null && (hotListStruct2 = aweme2.getHotListStruct()) != null) {
                extra2 = hotListStruct2.getExtra();
            }
            sb.append(extra2);
            StringBuilderCache.release(sb);
            C03CW c03cw2 = (C03CW) contextGetter.get(C03CW.class);
            if (c03cw2 != null && (aweme = c03cw2.LIZ) != null && (hotListStruct = aweme.getHotListStruct()) != null && (extra = hotListStruct.getExtra()) != null) {
                C03B7.LJ(params, extra);
            }
        }
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        HashMap<String, String> extra;
        HashMap<String, String> extra2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(eventName);
        sb.append("1  ");
        HotListStruct hotListStruct = aweme.getHotListStruct();
        if (hotListStruct != null) {
            extra = hotListStruct.getExtra();
        } else {
            extra = null;
        }
        sb.append(extra);
        StringBuilderCache.release(sb);
        HotListStruct hotListStruct2 = aweme.getHotListStruct();
        if (hotListStruct2 != null && (extra2 = hotListStruct2.getExtra()) != null) {
            C03B7.LJ(params, extra2);
            params.LIZJ(FormatExtensionKtKt.toJSONString(extra2), "hotspot_params", false, "default");
        }
    }
}
