package com.ss.android.ugc.aweme.playlet.track_extension;

import X.C032S;
import X.C03AH;
import X.C03B7;
import X.C03CW;
import X.C1692520u2J;
import X.C1697090u9g;
import X.C1697140u9l;
import X.C1698720uCJ;
import X.C1699130uCy;
import X.C269240Aa7;
import X.C8200032d;
import X.C928210a9Y;
import X.InterfaceC1697150u9m;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.payment.experiment.FeedPlayletCustomParamsSetting;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesEventExtensions extends C032S {
    public static volatile SeriesEventExtensions LIZJ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "play_time", "like", "enter_personal_detail", "follow", "favourite_video", "dislike", "post_comment", "share_video", "playlet_cell_show", "click_comment_button"});
    public C8200032d LIZIZ;

    public static SeriesEventExtensions LJ() {
        if (LIZJ == null) {
            synchronized (SeriesEventExtensions.class) {
                if (LIZJ == null) {
                    LIZJ = new SeriesEventExtensions();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    public static Aweme LJFF(String str, C03B7 c03b7, C03AH c03ah) {
        String strKey;
        ITrackContext iTrackContext = c03ah.get(C928210a9Y.class);
        C03CW c03cw = (C03CW) c03ah.get(C03CW.class);
        Aweme aweme = null;
        if (c03cw != null && (aweme = c03cw.LIZ) != null && iTrackContext == null && C1697090u9g.LJIIJJI(aweme)) {
            InterfaceC1697150u9m interfaceC1697150u9mLIZLLL = C1697140u9l.LIZLLL();
            if (interfaceC1697150u9mLIZLLL == null || (strKey = interfaceC1697150u9mLIZLLL.key()) == null) {
                strKey = "";
            }
            Map mapLJFF = MobTrackerChain.Companion.LJFF(strKey, str, aweme, true, 16);
            if (mapLJFF != null) {
                for (Map.Entry entry : mapLJFF.entrySet()) {
                    c03b7.LIZJ(entry.getValue(), (String) entry.getKey(), false, "default");
                }
            }
        }
        return aweme;
    }

    @Override // X.C032S
    public final void LIZJ(String eventName, C03B7 params, C03AH contextGetter) {
        boolean z;
        String strKey;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        super.LIZJ(eventName, params, contextGetter);
        if (Intrinsics.areEqual(eventName, "play_time") || Intrinsics.areEqual(eventName, "video_play")) {
            this.LIZIZ = (C8200032d) contextGetter.get(C8200032d.class);
        }
        int iHashCode = eventName.hashCode();
        if (iHashCode == -1642623552 ? !eventName.equals("post_comment") : !(iHashCode == -1330248535 ? eventName.equals("click_comment_button") : !(iHashCode != 409478171 || !eventName.equals("share_video")))) {
            LJFF(eventName, params, contextGetter);
            return;
        }
        String aid = null;
        if (!MobExp.LIZ()) {
            return;
        }
        C8200032d c8200032d = (C8200032d) contextGetter.get(C8200032d.class);
        if (c8200032d != null && (aweme = c8200032d.LIZ) != null) {
            aid = aweme.getAid();
        }
        if (aid != null && aid.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str = "";
        if (z) {
            aid = (String) C03B7.LIZ(params, "aweme_id", "", 4);
        }
        Aweme awemeLJFF = LJFF(eventName, params, contextGetter);
        if ((awemeLJFF == null && (awemeLJFF = AwemeService.LJIJI().getAwemeById(aid)) == null) || !C1697090u9g.LJIIJJI(awemeLJFF)) {
            return;
        }
        InterfaceC1697150u9m interfaceC1697150u9mLIZLLL = C1697140u9l.LIZLLL();
        if (interfaceC1697150u9mLIZLLL != null && (strKey = interfaceC1697150u9mLIZLLL.key()) != null) {
            str = strKey;
        }
        Map mapLJFF = MobTrackerChain.Companion.LJFF(str, eventName, awemeLJFF, true, 16);
        if (mapLJFF == null) {
            return;
        }
        for (Map.Entry entry : mapLJFF.entrySet()) {
            params.LIZJ(entry.getValue(), (String) entry.getKey(), false, "default");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Iterable, java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r25v0, types: [X.03B7, java.lang.Object] */
    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Aweme aweme2;
        boolean z;
        long currentPosition;
        int i;
        ?? EmptyList;
        int iIndexOf;
        boolean z2;
        BottomBarInfo bottomBarInfo;
        String str2;
        Map mapLJII;
        VideoItemParams videoItemParams;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        C8200032d c8200032d = this.LIZIZ;
        Aweme aweme3 = null;
        if (c8200032d != null && (aweme3 = c8200032d.LIZ) != null) {
            aweme2 = aweme3;
        } else {
            aweme2 = aweme;
        }
        if (aweme3 != null && !TextUtils.equals(aweme3.getAid(), aweme.getAid())) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("event_name", eventName);
            eventMapBuilder.appendParam("event_type", str);
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            eventMapBuilder.appendParam("origin_aweme_id", aid);
            String aid2 = aweme3.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            eventMapBuilder.appendParam("getter_aweme_id", aid2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("series_event_aweme_different", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.playlet.util.SeriesEventExtensionsUtils", "com.ss.android.ugc.aweme.playlet.util.SeriesEventExtensionsUtils", "checkAndMobSeriesEventAwemeDifferent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
        }
        if (!MobExp.LIZ() && aweme2.isSeriesAweme() && !Intrinsics.areEqual("homepage_hot", str)) {
            MobTracker mobTracker = MobTracker.INSTANCE;
            if (str == null) {
                str4 = "";
            } else {
                str4 = str;
            }
            mobTracker.getClass();
            String strLJI = MobTracker.LJI(str4, "__temp_from_playlet_id");
            if (strLJI == null) {
                strLJI = "";
            }
            if (StringExtKt.isNotNullOrEmpty(strLJI) && Intrinsics.areEqual(strLJI, aweme2.getSeriesId())) {
                str5 = ProfileManager.VERSION;
            } else {
                str5 = "0";
            }
            params.LIZJ(str5, "is_same_playlet", false, "default");
        }
        if (aweme2.isMixAweme()) {
            params.LIZJ(Integer.valueOf(C1699130uCy.LJIJ(aweme2.getMixInfo()) ? 1 : 0), "is_playlet_compilation", false, "default");
        }
        if (C1697090u9g.LJIIJJI(aweme2)) {
            if (MobExp.LIZ()) {
                if (str == null) {
                    str3 = "";
                } else {
                    str3 = str;
                }
                mapLJII = MobTrackerChain.Companion.LJFF(str3, eventName, aweme2, true, 16);
            } else {
                MobTracker mobTracker2 = MobTracker.INSTANCE;
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                mobTracker2.getClass();
                mapLJII = MobTracker.LJII(aweme2, str2, false);
            }
            if (mapLJII != null) {
                for (Map.Entry entry : mapLJII.entrySet()) {
                    params.LIZJ(entry.getValue(), (String) entry.getKey(), false, "default");
                }
            }
            z = false;
            if (!FeedPlayletCustomParamsSetting.LIZ() || (videoItemParams = feedViewHolder.getVideoItemParams()) == null || videoItemParams.LJJ() != null) {
            }
        } else {
            z = false;
        }
        VideoItemParams videoItemParams2 = feedViewHolder.getVideoItemParams();
        if (videoItemParams2 != null && videoItemParams2.getAweme() != null && !C1692520u2J.LIZIZ.LJFF(videoItemParams2.getAweme()) && videoItemParams2.getFeedPlayerAbility() != null && videoItemParams2.getFeedPlayerAbility().getFeedPlayerView() != null && videoItemParams2.mFeedContext.feedPlayerContext().LJIIJJI() != null && videoItemParams2.mFeedContext.feedPlayerContext().LJIIJJI().getVideoInfoProvider() != null) {
            currentPosition = videoItemParams2.mFeedContext.feedPlayerContext().LJIIJJI().getVideoInfoProvider().getCurrentPosition();
        } else {
            currentPosition = -1;
        }
        params.LIZJ(String.valueOf(currentPosition), "play_video_duration", z, "default");
        List<BottomBarInfo> list = aweme2.commonBarInfo;
        int iIndexOf2 = -1;
        if (list != null && (bottomBarInfo = (BottomBarInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            i = bottomBarInfo.priority;
        } else {
            i = -1;
        }
        List<BottomBarInfo> list2 = aweme2.commonBarInfo;
        if (list2 != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (BottomBarInfo bottomBarInfo2 : list2) {
                String str6 = bottomBarInfo2.id;
                if (str6 == null) {
                    str6 = "";
                }
                String str7 = bottomBarInfo2.name;
                if (str7 == null) {
                    str7 = "";
                }
                EmptyList.add(new C269240Aa7(str6, str7, bottomBarInfo2.priority));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        params.LIZJ(EmptyList, "common_bar_list", z, "default");
        params.LIZJ(Integer.valueOf(i), "common_bar_priority", z, "default");
        if (!EmptyList.isEmpty()) {
            Iterator it = EmptyList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C269240Aa7) next).LIZ, "common_mix_bar")) {
                    if (next != null) {
                        iIndexOf = EmptyList.indexOf(next);
                    }
                }
            }
            iIndexOf = -1;
            Iterator it2 = EmptyList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((C269240Aa7) next2).LIZ, "related_search_anchor")) {
                    if (next2 != null) {
                        iIndexOf2 = EmptyList.indexOf(next2);
                    }
                }
            }
            if (iIndexOf < iIndexOf2 && iIndexOf2 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            params.LIZJ(Boolean.valueOf(z2), "is_playlet_before_search", z, "default");
        }
        VideoItemParams videoItemParams3 = feedViewHolder.getVideoItemParams();
        if (videoItemParams3 != null) {
            for (Map.Entry entry2 : ((LinkedHashMap) C1698720uCJ.LIZ(videoItemParams3)).entrySet()) {
                params.LIZJ(entry2.getValue(), (String) entry2.getKey(), z, "default");
            }
        }
        HashMap<String, String> mobParams = aweme2.getMobParams();
        if (mobParams != null && mobParams.containsKey("playlet_out_play_enter_method")) {
            params.LIZJ("nature_slide", "enter_method", z, "default");
            HashMap<String, String> mobParams2 = aweme2.getMobParams();
            if (mobParams2 != null) {
                mobParams2.remove("playlet_out_play_enter_method");
            }
        }
        if (Intrinsics.areEqual(aweme.getPlaySlideMethod(), "nature_slide")) {
            for (Map.Entry<String, String> entry3 : C1698720uCJ.LIZIZ(aweme, str).entrySet()) {
                params.LIZJ(entry3.getValue(), entry3.getKey(), z, "default");
            }
        }
    }
}
