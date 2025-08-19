package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide;

import X.C032S;
import X.C03B7;
import X.C13K4;
import X.C20191713sm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.JumpTabInfoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedTabLandGuideVideoMob extends C032S {
    public static volatile FeedTabLandGuideVideoMob LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "video_play_finish", "play_time", "like", "follow", "click_more_button"});

    public static FeedTabLandGuideVideoMob LJ() {
        if (LIZIZ == null) {
            synchronized (FeedTabLandGuideVideoMob.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedTabLandGuideVideoMob();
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
        String strCurrentSelectTab;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (Intrinsics.areEqual(eventName, "video_play")) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            ArrayList arrayList = null;
            if (topTabAbility != null) {
                strCurrentSelectTab = topTabAbility.currentSelectTab(true);
            } else {
                strCurrentSelectTab = null;
            }
            if (Intrinsics.areEqual(strCurrentSelectTab, "homepage_hot")) {
                Lazy lazy = TabLandGuideStrategy.LIZ;
                List<JumpTabInfoStruct> list = aweme.jumpTabInfoList;
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        JumpTabInfoStruct jumpTabInfoStruct = (JumpTabInfoStruct) obj;
                        String str4 = jumpTabInfoStruct.id;
                        if (str4 != null && str4.length() != 0 && (str3 = jumpTabInfoStruct.id) != null && C13K4.LIZIZ(str3)) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        String str5 = ((JumpTabInfoStruct) it.next()).id;
                        Intrinsics.checkNotNull(str5);
                        arrayList.add(str5);
                    }
                }
                String strLJI = TabLandGuideStrategy.LJI(arrayList);
                if (strLJI == null) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                params.LIZJ(str2, "is_channel_bind", true, "default");
                if (strLJI == null) {
                    strLJI = "";
                }
                params.LIZJ(strLJI, "bind_biz_id", true, "default");
            }
        }
        if (C20191713sm.LIZJ()) {
            params.LIZJ("homepage_hot", "previous_enter_from", true, "default");
            params.LIZJ("click_trans_tab", "previous_enter_method", true, "default");
            params.LIZJ(C20191713sm.LIZJ, "from_group_id", true, "default");
        }
    }
}
