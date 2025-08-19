package com.ss.android.ugc.aweme.pinch.pip.statistic;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.C1072610duS;
import X.C1659760tBT;
import X.C1683230tnK;
import X.InterfaceC1992507kW;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PIPTrackExtension extends C032S {
    public static volatile PIPTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_pause", "video_play_pause", "click_video_play", "video_play", "video_play_finish", "play_time"});

    public static PIPTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (PIPTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PIPTrackExtension();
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
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        FragmentActivity activity;
        String str2;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        switch (eventName.hashCode()) {
            case -1877516040:
                if (!eventName.equals("play_time")) {
                    return;
                }
                break;
            case -1617968008:
                if (!eventName.equals("video_play")) {
                    return;
                }
                break;
            case -17674694:
                if (!eventName.equals("video_play_finish")) {
                    return;
                }
                break;
            case 474681231:
                if (!eventName.equals("click_video_play")) {
                    return;
                }
                break;
            case 839717743:
                if (!eventName.equals("video_play_pause")) {
                    return;
                }
                break;
            case 1382290738:
                if (!eventName.equals("video_pause")) {
                    return;
                }
                break;
            default:
                return;
        }
        List<Integer> list = C1659760tBT.g;
        VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        C1659760tBT c1659760tBTLIZ = C1072610duS.LIZ(activity);
        C1683230tnK c1683230tnK = C1683230tnK.LIZIZ;
        if (c1683230tnK.LJIIL() || (c1659760tBTLIZ != null && c1659760tBTLIZ.Zk1())) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        C1068800doJ.LIZ(params, "is_small_window", str2, InterfaceC1992507kW.LIZ);
        if (!c1683230tnK.LJIIL()) {
            return;
        }
        C1068800doJ.LIZ(params, "small_window_type", "portrait", InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(params, "is_background_mode", ProfileManager.VERSION, InterfaceC1992507kW.LIZ);
        String strLJJ = c1683230tnK.LJJ();
        if (strLJJ == null) {
            strLJJ = "switch_to_background";
        }
        C1068800doJ.LIZ(params, "small_window_enter_method", strLJJ, InterfaceC1992507kW.LIZ);
    }
}
