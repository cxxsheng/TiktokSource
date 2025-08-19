package com.ss.android.ugc.aweme.im.sdk.feed.videotrackextension;

import X.C03AH;
import X.C03B7;
import X.C1083780eCT;
import X.C411990Fys;
import X.C559640LqR;
import X.C928210a9Y;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbTestUnReadFeedExp;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class IMVideoTrackExtension implements IExtendTrackExtension {
    public static volatile IMVideoTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like", "video_play", "video_play_finish", "play_time"});

    public static IMVideoTrackExtension LJFF() {
        if (LIZIZ == null) {
            synchronized (IMVideoTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new IMVideoTrackExtension();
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

    public static void LIZLLL(C03B7 c03b7, Aweme aweme, String str) {
        String str2;
        if (TextUtils.equals(str, "chat")) {
            if (C559640LqR.LIZIZ(aweme)) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            c03b7.LIZJ(str2, "is_chat_feed", false, "default");
        }
    }

    public static void LJ(C03B7 c03b7, Aweme aweme, String str) {
        String str2;
        if (AbTestUnReadFeedExp.LIZ.LIZ(aweme, str)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c03b7.LIZJ(str2, "is_unread_share", false, "default");
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        Aweme aweme;
        Aweme aweme2;
        String eventType;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        FeedParam feedParamLJJ = null;
        if (Intrinsics.areEqual(eventName, "video_play")) {
            C928210a9Y c928210a9Y = (C928210a9Y) contextGetter.get(C928210a9Y.class);
            if (c928210a9Y == null || (aweme2 = c928210a9Y.LIZ.getAweme()) == null) {
                return;
            }
            VideoItemParams videoItemParams = c928210a9Y.LIZ.getVideoItemParams();
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            VideoItemParams videoItemParams2 = c928210a9Y.LIZ.getVideoItemParams();
            if (videoItemParams2 != null) {
                feedParamLJJ = videoItemParams2.LJJ();
            }
            LIZJ(eventName, params, aweme2, eventType, feedParamLJJ);
            return;
        }
        C1083780eCT c1083780eCT = (C1083780eCT) contextGetter.get(C1083780eCT.class);
        if (c1083780eCT == null || (aweme = c1083780eCT.LIZ) == null) {
            return;
        }
        LIZJ(eventName, params, aweme, c1083780eCT.LIZIZ, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZJ(String str, C03B7 c03b7, Aweme aweme, String str2, FeedParam feedParam) {
        String helloCardType;
        switch (str.hashCode()) {
            case -1877516040:
                if (str.equals("play_time")) {
                    LJ(c03b7, aweme, str2);
                    break;
                }
                break;
            case -1617968008:
                if (str.equals("video_play")) {
                    c03b7.LIZJ(C411990Fys.LIZ(aweme), "is_boost_for_share", false, "default");
                    LJ(c03b7, aweme, str2);
                    LIZLLL(c03b7, aweme, str2);
                    if (feedParam != null) {
                        helloCardType = feedParam.getHelloCardType();
                    } else {
                        helloCardType = null;
                    }
                    if (IMExtensionsKt.isNonNullOrEmpty(helloCardType)) {
                        c03b7.LIZJ(helloCardType, "card_type", false, "default");
                        break;
                    }
                }
                break;
            case -17674694:
                if (str.equals("video_play_finish")) {
                    LJ(c03b7, aweme, str2);
                    LIZLLL(c03b7, aweme, str2);
                    break;
                }
                break;
            case 3321751:
                if (str.equals("like")) {
                    LJ(c03b7, aweme, str2);
                    LIZLLL(c03b7, aweme, str2);
                    break;
                }
                break;
        }
    }
}
