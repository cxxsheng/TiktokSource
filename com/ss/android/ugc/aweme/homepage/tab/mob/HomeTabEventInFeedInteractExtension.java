package com.ss.android.ugc.aweme.homepage.tab.mob;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.C2386501INp;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class HomeTabEventInFeedInteractExtension extends C032S {
    public static final ConcurrentHashMap<String, C2386501INp> LIZIZ = new ConcurrentHashMap<>();
    public static volatile HomeTabEventInFeedInteractExtension LIZJ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "like", "favourite_video", "post_comment", "share_video_success"});

    public static HomeTabEventInFeedInteractExtension LJ() {
        if (LIZJ == null) {
            synchronized (HomeTabEventInFeedInteractExtension.class) {
                if (LIZJ == null) {
                    LIZJ = new HomeTabEventInFeedInteractExtension();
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

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        String strRQ;
        C2386501INp c2386501INp;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strRQ = bottomTabAbility.rQ()) == null || (c2386501INp = LIZIZ.get(strRQ)) == null) {
            return;
        }
        C1068800doJ.LIZ(params, "hp_enter_method", c2386501INp.LIZJ, InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(params, "hp_tab_id", c2386501INp.LIZ, InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(params, "hp_has_red_dot", String.valueOf(c2386501INp.LJIIIZ), InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(params, "hp_last_bubble_time", String.valueOf(c2386501INp.LJIILL), InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(params, "hp_bubble_id", c2386501INp.LJIILIIL, InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(params, "hp_dot_id", c2386501INp.LJIIJ, InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(params, "hp_last_dot_time", String.valueOf(c2386501INp.LJIIL), InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(params, "hp_dot_type", c2386501INp.LJIJJLI, InterfaceC1992507kW.LIZ);
    }
}
