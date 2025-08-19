package com.ss.android.ugc.aweme.search.mob.anchor;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class NormalAnchorMobEvent extends BaseAnchorMobEvent<NormalAnchorMobEvent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalAnchorMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public final void LJLJLLL(Aweme aweme, ItemMobParam itemMobParam, NormalAnchorInfo.TrackInfo trackInfo, HashMap map) {
        String str;
        String aid;
        String str2;
        String str3;
        String str4;
        String btm;
        String str5;
        String string;
        String anchorCardName;
        SearchExtraStruct searchExtraStruct;
        NormalAnchorInfo normalAnchorInfo;
        String authorUid;
        Object obj;
        String string2;
        Object obj2;
        Object obj3;
        Object obj4;
        String string3;
        Integer numIsBizAccount;
        User author;
        String str6;
        String str7 = "";
        if (itemMobParam == null || (str = itemMobParam.LJIIL) == null) {
            str = "";
        }
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        if (itemMobParam != null && (str6 = itemMobParam.LJFF) != null) {
            str7 = str6;
        }
        Pair[] pairArr = new Pair[9];
        String str8 = "general_search";
        if (itemMobParam == null || (str2 = itemMobParam.LJII) == null) {
            str2 = "general_search";
        }
        int iIntValue = 0;
        pairArr[0] = TuplesKt.to("enter_from", str2);
        pairArr[1] = TuplesKt.to("search_id", str);
        pairArr[2] = TuplesKt.to("search_result_id", aid);
        pairArr[3] = TuplesKt.to("is_fullscreen", "0");
        pairArr[4] = TuplesKt.to("search_keyword", str7);
        if (itemMobParam == null || (str3 = itemMobParam.LJII) == null) {
            str3 = "general_search";
        }
        pairArr[5] = TuplesKt.to("search_enter_from", str3);
        pairArr[6] = TuplesKt.to("search_enter_from_second", UGCMonitor.TYPE_VIDEO);
        pairArr[7] = TuplesKt.to("search_method", "video_card");
        pairArr[8] = TuplesKt.to("search_style", LiveAudienceAvatarConfig.DEFAULT);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        String aid2 = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            str4 = author.accountCertInfo;
        } else {
            str4 = null;
        }
        UserCertInfo userCertInfoFromJsonString = UserCertInfo.Companion.fromJsonString(str4);
        if (userCertInfoFromJsonString != null && (numIsBizAccount = userCertInfoFromJsonString.isBizAccount()) != null) {
            iIntValue = numIsBizAccount.intValue();
        }
        if (trackInfo != null) {
            btm = trackInfo.getBtm();
        } else {
            btm = null;
        }
        LJJIIJ(btm);
        if (map != null && (obj4 = map.get("enter_from")) != null && (string3 = obj4.toString()) != null) {
            str8 = string3;
        } else if (itemMobParam != null && (str5 = itemMobParam.LJII) != null) {
            str8 = str5;
        }
        LJJIJIIJI(str8);
        if (map == null || (obj3 = map.get("enter_method")) == null || (string = obj3.toString()) == null) {
            string = "click_search_anchor";
        }
        LJJJLZIJ(string);
        if (map == null || (obj2 = map.get("anchor_type")) == null || (anchorCardName = obj2.toString()) == null) {
            if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) != null) {
                anchorCardName = normalAnchorInfo.getAnchorCardName();
            } else {
                anchorCardName = null;
            }
        }
        LJLJL(anchorCardName);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        LJJIFFI(authorUid);
        if (map != null && (obj = map.get("group_id")) != null && (string2 = obj.toString()) != null) {
            aid2 = string2;
        } else if (aweme != null) {
            aid2 = aweme.getAid();
        }
        LJJIJIL(aid2);
        LJJLL(str);
        LJLI(aid);
        LJJZ(str7);
        LJJJJZ(String.valueOf(iIntValue));
        LJL(mapMutableMapOf);
    }
}
