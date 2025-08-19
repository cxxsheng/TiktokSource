package com.ss.android.ugc.aweme.c2recommend;

import X.C03B7;
import X.C1068800doJ;
import X.C1BCM;
import X.C787702vg;
import X.C788130Up6;
import X.InterfaceC1678570tfo;
import X.InterfaceC1682730tmW;
import X.InterfaceC1992507kW;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class C2RecommendExtension implements TrackNodeExtension {
    public static volatile C2RecommendExtension a;

    public static C2RecommendExtension LJJIIJ() {
        if (a == null) {
            synchronized (C2RecommendExtension.class) {
                if (a == null) {
                    a = new C2RecommendExtension();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension
    public final void LJIILL(C03B7 params, Aweme aweme, IFeedViewHolder viewHolder) {
        String strOptString;
        int iHashCode;
        Fragment fragment;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        String eventType = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        }
        if (eventType != null && ((iHashCode = eventType.hashCode()) == -896835954 ? eventType.equals("homepage_square") : iHashCode == 836621491 ? eventType.equals("homepage_video_hotsoon") : !(iHashCode != 1013336645 || !eventType.equals("homepage_search_home")))) {
            Aweme aweme2 = viewHolder.getAweme();
            if (aweme2 != null) {
                VideoItemParams videoItemParams2 = viewHolder.getVideoItemParams();
                if (videoItemParams2 != null && (fragment = videoItemParams2.fragment) != null && fragment.isAdded()) {
                    C788130Up6.LIZ.getClass();
                    InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) C788130Up6.LJFF(InterfaceC1678570tfo.class, fragment);
                    if (interfaceC1682730tmW != null && (numValueOf = Integer.valueOf(interfaceC1682730tmW.q11(aweme2))) != null) {
                        if (numValueOf.intValue() == 0) {
                            C1068800doJ.LIZ(params, "is_outer", ProfileManager.VERSION, InterfaceC1992507kW.LIZ);
                            Boolean bool = (Boolean) aweme2.getOtherParam("IS_FROM_PREVIEW_DIRECT_CLICK_AND_IN_OUTER");
                            if (bool != null && bool.booleanValue()) {
                                C1068800doJ.LIZ(params, "dual_is_direct_click", ProfileManager.VERSION, InterfaceC1992507kW.LIZ);
                                aweme2.putOtherParams("IS_FROM_PREVIEW_DIRECT_CLICK_AND_IN_OUTER", Boolean.FALSE);
                            }
                            if (C1BCM.LJIJ(aweme2)) {
                                C1068800doJ.LIZ(params, "is_from_feed_cache", ProfileManager.VERSION, InterfaceC1992507kW.LIZ);
                            }
                        } else {
                            C1068800doJ.LIZ(params, "is_outer", "0", InterfaceC1992507kW.LIZ);
                            C2VariableStore.INSTANCE.getClass();
                            C1068800doJ.LIZ(params, "from_gid", C2VariableStore.LJIIIZ(eventType).LIZIZ, InterfaceC1992507kW.LIZ);
                        }
                        C1068800doJ.LIZ(params, "item_rank", String.valueOf(numValueOf.intValue() + 1), InterfaceC1992507kW.LIZ);
                    } else {
                        Ensure.ensureNotReachHere(new Throwable(), "find_aweme_index_error");
                    }
                    C1068800doJ.LIZ(params, "flow_type", ProfileManager.VERSION, InterfaceC1992507kW.LIZ);
                }
                if (C1BCM.LJI(aweme2) && C1BCM.LJII(aweme2)) {
                    C1068800doJ.LIZ(params, "is_auto_play", ProfileManager.VERSION, InterfaceC1992507kW.LIZ);
                }
            }
            C1068800doJ.LIZ(params, "process_id", C2VariableStore.INSTANCE.getProcessId(eventType), InterfaceC1992507kW.LIZ);
            if (Intrinsics.areEqual(C2VariableStore.LJIIIZ(eventType).LIZJ, Boolean.TRUE)) {
                C1068800doJ.LIZ(params, "is_from_c2_tidy", ProfileManager.VERSION, InterfaceC1992507kW.LIZ);
            }
        }
        if (Intrinsics.areEqual(eventType, "homepage_square")) {
            C2VariableStore.INSTANCE.getClass();
            C1068800doJ.LIZ(params, "dual_scene_enter_method", C2VariableStore.LJIIJJI(eventType), InterfaceC1992507kW.LIZ);
        }
        JSONObject extraInfoJson = aweme.getExtraInfoJson();
        if (extraInfoJson != null && (strOptString = extraInfoJson.optString("search_dual_params")) != null && strOptString.length() > 0) {
            C1068800doJ.LIZ(params, "search_dual_params", strOptString, InterfaceC1992507kW.LIZ);
        }
    }
}
