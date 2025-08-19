package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.mob;

import X.C032S;
import X.C03B7;
import X.C1068800doJ;
import X.C14EW;
import X.C14EZ;
import X.C1AS2;
import X.C20273814Ej;
import X.C20274014El;
import X.C20274214En;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.model.AwemeFeedTabGuideModel;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.LabelCandidate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedTabGuideMonitorHelper extends C032S {
    public static volatile FeedTabGuideMonitorHelper LIZ;

    public static FeedTabGuideMonitorHelper LJ() {
        if (LIZ == null) {
            synchronized (FeedTabGuideMonitorHelper.class) {
                if (LIZ == null) {
                    LIZ = new FeedTabGuideMonitorHelper();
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
        boolean z;
        String str2;
        C20274214En c20274214En;
        List<C20274014El> list;
        C14EZ c14ez;
        List<C14EW> list2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        List<CommonBtnInfoStruct> listLIZJ = C20273814Ej.LIZJ(aweme);
        if (listLIZJ != null && !((ArrayList) listLIZJ).isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String str3 = "0";
        if (z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        C1068800doJ.LIZ(params, "has_hp_tab_guide_btn", str2, InterfaceC1992507kW.LIZ);
        List<LabelCandidate> listLJFF = C20273814Ej.LJFF(aweme);
        if (listLJFF != null && !((ArrayList) listLJFF).isEmpty()) {
            str3 = ProfileManager.VERSION;
        }
        C1068800doJ.LIZ(params, "has_hp_tab_guide_label", str3, InterfaceC1992507kW.LIZ);
        AwemeFeedTabGuideModel awemeFeedTabGuideModelLIZ = C20273814Ej.LIZ(aweme, str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (awemeFeedTabGuideModelLIZ != null && (c14ez = awemeFeedTabGuideModelLIZ.LIZIZ) != null && (list2 = c14ez.LIZLLL) != null) {
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                C14EW c14ew = (C14EW) it.next();
                String str4 = c14ew.LIZIZ.LIZIZ;
                String str5 = c14ew.LIZJ;
                linkedHashMap.put(str4, str5);
                if (str4 != null && str4.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tab_guide_btn_status_");
                    sb.append(str4);
                    C1068800doJ.LIZ(params, StringBuilderCache.release(sb), str5, InterfaceC1992507kW.LIZ);
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (awemeFeedTabGuideModelLIZ != null && (c20274214En = awemeFeedTabGuideModelLIZ.LIZJ) != null && (list = c20274214En.LIZJ) != null) {
            Iterator it2 = ((ArrayList) list).iterator();
            while (it2.hasNext()) {
                C20274014El c20274014El = (C20274014El) it2.next();
                String str6 = c20274014El.LIZIZ.LIZIZ;
                String str7 = c20274014El.LIZJ;
                linkedHashMap2.put(str6, str7);
                if (str6 != null && str6.length() != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("tab_guide_label_status_");
                    sb2.append(str6);
                    C1068800doJ.LIZ(params, StringBuilderCache.release(sb2), str7, InterfaceC1992507kW.LIZ);
                }
            }
        }
        C1AS2 c1as2 = C1AS2.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("appendFeedEventParams eventName ");
        sb3.append(eventName);
        sb3.append(", eventType ");
        sb3.append(str);
        sb3.append(" aid: ");
        sb3.append(aweme.getAid());
        sb3.append(", hasMountBtn ");
        sb3.append(str2);
        sb3.append(", hasMountLabel ");
        sb3.append(str3);
        sb3.append(", btnMap ");
        sb3.append(linkedHashMap);
        sb3.append(", labelMap ");
        sb3.append(linkedHashMap2);
        c1as2.LIZLLL("FeedTabGuideMonitorHelper", StringBuilderCache.release(sb3));
    }
}
