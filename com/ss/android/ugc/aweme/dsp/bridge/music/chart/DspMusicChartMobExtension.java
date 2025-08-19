package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import X.C03B7;
import X.C1339180kqP;
import X.C1339190kqQ;
import X.C427220GiL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DspMusicChartMobExtension extends DetailFeedMobExtension<FeedParam> {
    public static final C1339180kqP Companion = new Object() { // from class: X.0kqP
    };
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 209));
    public final Lazy heatStyle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 207));

    private final int getHeatStyle() {
        return ((Number) this.heatStyle$delegate.getValue()).intValue();
    }

    private final MusicChartDetailViewModel getViewModel() {
        return (MusicChartDetailViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v42, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v47, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        Music music;
        Long lValueOf;
        boolean z;
        String musicName;
        String uid;
        String aid;
        Integer num;
        User author;
        String aid2;
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        int iIntValue = -1;
        String aid3 = null;
        Integer numValueOf = null;
        if (getHeatStyle() == 0) {
            List list = (List) getViewModel().f.getValue();
            if (list != null) {
                Iterator it = list.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        String aid4 = ((Aweme) it.next()).getAid();
                        Aweme aweme2 = (Aweme) getViewModel().j.getValue();
                        if (aweme2 != null) {
                            aid2 = aweme2.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (Intrinsics.areEqual(aid4, aid2)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                numValueOf = Integer.valueOf(i);
            }
            if (Intrinsics.areEqual(getFeedParam().getFrom(), "from_video_cut_detail")) {
                trackParams.LIZJ(ProfileManager.VERSION, "is_template", false, "default");
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            }
            z = false;
            trackParams.LIZJ(String.valueOf(iIntValue + 1), "order", false, "default");
            HashMap<String, String> logExtra = getFeedParam().logExtra;
            Intrinsics.checkNotNullExpressionValue(logExtra, "logExtra");
            for (Map.Entry<String, String> entry : logExtra.entrySet()) {
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                trackParams.LIZJ(entry.getValue(), key, false, "default");
            }
        } else {
            C1339190kqQ c1339190kqQ = (C1339190kqQ) getViewModel().l.getValue();
            if (c1339190kqQ != null) {
                music = c1339190kqQ.LIZ;
            } else {
                music = null;
            }
            Aweme aweme3 = (Aweme) getViewModel().j.getValue();
            HashMap<String, String> logExtra2 = getFeedParam().logExtra;
            Intrinsics.checkNotNullExpressionValue(logExtra2, "logExtra");
            for (Map.Entry<String, String> entry2 : logExtra2.entrySet()) {
                String key2 = entry2.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                trackParams.LIZJ(entry2.getValue(), key2, false, "default");
            }
            if (music != null) {
                lValueOf = Long.valueOf(music.getId());
            } else {
                lValueOf = null;
            }
            z = false;
            trackParams.LIZJ(lValueOf, "music_id", false, "default");
            if (music != null) {
                musicName = music.getMusicName();
            } else {
                musicName = null;
            }
            trackParams.LIZJ(musicName, "music_name", false, "default");
            if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            trackParams.LIZJ(uid, "author_id", false, "default");
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            trackParams.LIZJ(aid, "group_id", false, "default");
            trackParams.LIZJ(getViewModel().Yk1(), "video_order", false, "default");
            C1339190kqQ c1339190kqQ2 = (C1339190kqQ) getViewModel().l.getValue();
            if (c1339190kqQ2 != null && (num = c1339190kqQ2.LIZJ) != null) {
                iIntValue = num.intValue();
            }
            trackParams.LIZJ(Integer.valueOf(iIntValue), "song_order", false, "default");
            MusicChartDetailViewModel viewModel = getViewModel();
            String str = viewModel.s;
            Aweme aweme4 = (Aweme) viewModel.j.getValue();
            if (aweme4 != null) {
                aid3 = aweme4.getAid();
            }
            trackParams.LIZJ(C427220GiL.LIZ(Intrinsics.areEqual(str, aid3)), "is_from_hot_music_list", false, "default");
        }
        trackParams.LIZJ(getFeedParam().getEnterFrom(), "enter_from", z, "default");
    }
}
