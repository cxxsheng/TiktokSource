package com.ss.android.ugc.aweme.im.slo;

import X.C032S;
import X.C03B7;
import X.C1847680y4Z;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.abtest.ImChatShareVideoPlaySuccessMonitorSetting;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ChatShareVideoPlayTrack extends C032S {
    public static volatile ChatShareVideoPlayTrack LIZ;

    public static ChatShareVideoPlayTrack LJ() {
        if (LIZ == null) {
            synchronized (ChatShareVideoPlayTrack.class) {
                if (LIZ == null) {
                    LIZ = new ChatShareVideoPlayTrack();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return Intrinsics.areEqual(eventName, "video_play");
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        String strLJIJI;
        String str2;
        Boolean boolValueOf;
        FeedParam feedParamLJJ;
        HashMap<String, String> map;
        String str3;
        FeedParam feedParamLJJ2;
        FeedParam feedParamLJJ3;
        HashMap<String, String> map2;
        FeedParam feedParamLJJ4;
        HashMap<String, String> map3;
        String str4;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (Intrinsics.areEqual(str, "chat") && ((Boolean) ImChatShareVideoPlaySuccessMonitorSetting.LIZ.getValue()).booleanValue()) {
            VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
            if (videoItemParams != null && (feedParamLJJ4 = videoItemParams.LJJ()) != null && (map3 = feedParamLJJ4.extra) != null && (str4 = map3.get("chat_enter_from")) != null) {
                params.LIZJ(str4, "chat_enter_from", false, "default");
            }
            VideoItemParams videoItemParams2 = feedViewHolder.getVideoItemParams();
            if (videoItemParams2 != null) {
                strLJIJI = videoItemParams2.LJIJI();
            } else {
                strLJIJI = null;
            }
            if (Intrinsics.areEqual(strLJIJI, "click")) {
                VideoItemParams videoItemParams3 = feedViewHolder.getVideoItemParams();
                if (videoItemParams3 == null || (feedParamLJJ3 = videoItemParams3.LJJ()) == null || (map2 = feedParamLJJ3.extra) == null || (str2 = map2.get("im_card_enter_video_token")) == null) {
                    str2 = "";
                }
                VideoItemParams videoItemParams4 = feedViewHolder.getVideoItemParams();
                if (videoItemParams4 != null && (feedParamLJJ2 = videoItemParams4.LJJ()) != null) {
                    boolValueOf = Boolean.valueOf(feedParamLJJ2.isShareVideo());
                } else {
                    boolValueOf = null;
                }
                VideoItemParams videoItemParams5 = feedViewHolder.getVideoItemParams();
                if (videoItemParams5 != null && (feedParamLJJ = videoItemParams5.LJJ()) != null && (map = feedParamLJJ.extra) != null && (str3 = map.get(PushMessageHelper.MESSAGE_TYPE)) != null) {
                    params.LIZJ(str3, PushMessageHelper.MESSAGE_TYPE, false, "default");
                }
                if (C1847680y4Z.LIZIZ.LJFF(str2)) {
                    params.LIZJ(boolValueOf, "is_share_video", false, "default");
                    IMModuleTag iMModuleTag = IMModuleTag.SHARE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("video_play report enter time is: ");
                    sb.append(str2);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(boolValueOf);
                sb2.append("_repeat");
                params.LIZJ(StringBuilderCache.release(sb2), "is_share_video", false, "default");
                IMModuleTag iMModuleTag2 = IMModuleTag.SHARE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("video_play report enter time repeating!!!: ");
                sb3.append(str2);
                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb3));
            }
        }
    }
}
