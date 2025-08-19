package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction;

import X.C427220GiL;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BottomActionTracker {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(294));

    public static void LIZLLL(String btnName, Aweme aweme, String str, String str2, Map map, boolean z, String str3) {
        String str4 = str2;
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        if (str4 == null && (str4 = (String) ((Map) LIZ.getValue()).get(btnName)) == null) {
            str4 = "";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_button_show", (Map<String, String>) LIZ(btnName, str3, str4, aweme, str, null, map, z), "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker", "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker", "trackFeedButtonShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/String;)V", "0");
    }

    public static Map LIZ(String str, String str2, String str3, Aweme aweme, String str4, String str5, Map map, boolean z) {
        String aid;
        String authorUid;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        String str6 = "";
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put("enter_from", str4);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        linkedHashMap.put("group_id", aid);
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            str6 = authorUid;
        }
        linkedHashMap.put("author_id", str6);
        linkedHashMap.put("btn_type", str3);
        linkedHashMap.put("btn_name", str);
        if (str2 != null) {
            linkedHashMap.put("btn_group", str2);
        }
        linkedHashMap.put("if_template", C427220GiL.LIZ(z));
        if (str5 != null) {
            linkedHashMap.put("enter_method", str5);
        }
        return linkedHashMap;
    }

    public static void LIZIZ(String btnName, Aweme aweme, String str, String str2, String str3, Map map, boolean z, boolean z2, String str4) {
        String str5;
        String str6 = str3;
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        if (str6 == null && (str6 = (String) ((Map) LIZ.getValue()).get(btnName)) == null) {
            str6 = "";
        }
        Map mapLIZ = LIZ(btnName, str4, str6, aweme, str, str2, map, z);
        if (z2) {
            str5 = "feed_button_dislike_click";
        } else {
            str5 = "feed_button_click";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str5, (Map<String, String>) mapLIZ, "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker", "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker", "trackFeedButtonClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZZLjava/lang/String;)V", "0");
    }
}
