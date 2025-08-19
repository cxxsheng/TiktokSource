package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block;

import X.C871740Y1p;
import X.C888760Yn1;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.anchor.AnchorEntranceClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.anchor.LifeAnchorEntranceClickMobEvent;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class CardAnchorUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJ(Aweme aweme) {
        String anchorType;
        SearchAnchorStruct searchAnchorStruct;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
        if (searchExtraStruct != null && (searchAnchorStruct = searchExtraStruct.getSearchAnchorStruct()) != null) {
            anchorType = searchAnchorStruct.getAnchorType();
        } else {
            anchorType = null;
        }
        return Intrinsics.areEqual(anchorType, "aweme_combo_poi");
    }

    public static boolean LJIIIIZZ(Aweme aweme) {
        Integer type;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null && (type = anchorInfo.getType()) != null && type.intValue() == 10004) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(Aweme aweme) {
        Integer type;
        String extra;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null && (type = anchorInfo.getType()) != null && type.intValue() == 2) {
            AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
            if (anchorInfo2 != null) {
                extra = anchorInfo2.getExtra();
            } else {
                extra = null;
            }
            if (!TextUtils.isEmpty(extra)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJII(Aweme aweme) {
        String anchorType;
        SearchAnchorStruct searchAnchorStruct;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (ABManager.getInstance().getIntValue(true, "search_poi_multi_column_card_opt", 31744, 0) == 1) {
            SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
            if (searchExtraStruct != null && (searchAnchorStruct = searchExtraStruct.getSearchAnchorStruct()) != null) {
                anchorType = searchAnchorStruct.getAnchorType();
            } else {
                anchorType = null;
            }
            if (Intrinsics.areEqual(anchorType, "aweme_spu_anchor")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJFF(Aweme aweme) {
        String anchorType;
        SearchExtraStruct searchExtraStruct;
        SearchAnchorStruct searchAnchorStruct;
        SearchAnchorInfo anchorInfo;
        SearchAnchorStruct searchAnchorStruct2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (ABManager.getInstance().getIntValue(true, "search_poi_multi_column_card_opt", 31744, 0) == 1) {
            SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
            if (searchExtraStruct2 != null && (searchAnchorStruct2 = searchExtraStruct2.getSearchAnchorStruct()) != null) {
                anchorType = searchAnchorStruct2.getAnchorType();
            } else {
                anchorType = null;
            }
            if (Intrinsics.areEqual(anchorType, "aweme_poi_anchor") && ((searchExtraStruct = aweme.getSearchExtraStruct()) == null || (searchAnchorStruct = searchExtraStruct.getSearchAnchorStruct()) == null || (anchorInfo = searchAnchorStruct.getAnchorInfo()) == null || anchorInfo.getSearchStyle() != 0)) {
                return true;
            }
        }
        return false;
    }

    public static boolean LJI(Aweme aweme) {
        AnchorInfo anchorInfo;
        Integer type;
        String extra;
        Integer type2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
        if ((anchorInfo2 != null && (type2 = anchorInfo2.getType()) != null && type2.intValue() == 3) || ((anchorInfo = aweme.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null && type.intValue() == 20002)) {
            AnchorInfo anchorInfo3 = aweme.getAnchorInfo();
            if (anchorInfo3 != null) {
                extra = anchorInfo3.getExtra();
            } else {
                extra = null;
            }
            if (!TextUtils.isEmpty(extra)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6, com.ss.android.ugc.aweme.search.mob.ItemMobParam r7) throws org.json.JSONException {
        /*
            if (r7 == 0) goto Lb
            kotlin.jvm.internal.ALambdaS893S0100000_9 r1 = new kotlin.jvm.internal.ALambdaS893S0100000_9
            r0 = 141(0x8d, float:1.98E-43)
            r1.<init>(r6, r0)
            r7.LJIL = r1
        Lb:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r1 = "search_id"
            java.lang.String r2 = ""
            if (r7 == 0) goto L1a
            java.lang.String r0 = r7.LJIIL     // Catch: org.json.JSONException -> L42
            if (r0 != 0) goto L1b
        L1a:
            r0 = r2
        L1b:
            r5.put(r1, r0)     // Catch: org.json.JSONException -> L42
            java.lang.String r1 = "search_result_id"
            java.lang.String r0 = r6.getAid()     // Catch: org.json.JSONException -> L42
            if (r0 != 0) goto L36
            if (r7 == 0) goto L31
            kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String> r0 = r7.LJIL     // Catch: org.json.JSONException -> L42
            if (r0 == 0) goto L31
            java.lang.Object r0 = r0.invoke(r6)     // Catch: org.json.JSONException -> L42
            goto L32
        L31:
            r0 = 0
        L32:
            if (r0 == 0) goto L37
            r2 = r0
            goto L37
        L36:
            r2 = r0
        L37:
            r5.put(r1, r2)     // Catch: org.json.JSONException -> L42
            java.lang.String r1 = "search_method"
            java.lang.String r0 = "video_card"
            r5.put(r1, r0)     // Catch: org.json.JSONException -> L42
            return r5
        L42:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.mix.vie.sta6.blo.car5"
            java.lang.String r2 = "con6seap"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.CardAnchorUtils.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.search.mob.ItemMobParam):org.json.JSONObject");
    }

    public static JSONObject LIZJ(Aweme aweme, ItemMobParam itemMobParam) {
        String str;
        String strInvoke;
        Function1<? super Aweme, String> function1;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (itemMobParam != null) {
            itemMobParam.LJIL = new ALambdaS893S0100000_9(aweme, 142);
        }
        JSONObject jSONObject = new JSONObject();
        if (itemMobParam != null) {
            try {
                str = itemMobParam.LJIIL;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.sta6.blo.car5", "con6sho1seap", "org/json/JSONException", ProfileManager.VERSION);
                return jSONObject;
            }
        } else {
            str = null;
        }
        jSONObject.put("search_id", str);
        if (itemMobParam == null || (function1 = itemMobParam.LJIL) == null || (strInvoke = function1.invoke(aweme)) == null) {
            strInvoke = "";
        }
        jSONObject.put("search_result_id", strInvoke);
        jSONObject.put("search_method", "video_card");
        return jSONObject;
    }

    public static void LJIIJ(Aweme aweme, ItemMobParam itemMobParam) {
        String str;
        String id;
        String imprId;
        String str2;
        String str3;
        LogPbBean logPbBean;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AnchorEntranceClickMobEvent anchorEntranceClickMobEvent = new AnchorEntranceClickMobEvent();
        anchorEntranceClickMobEvent.LJLJL("poi");
        String str4 = "general_search";
        if (itemMobParam == null || (str = itemMobParam.LJII) == null) {
            str = "general_search";
        }
        anchorEntranceClickMobEvent.LJJIJIIJI(str);
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        ChannelLogData channelLogData = null;
        if (anchorInfo != null) {
            id = anchorInfo.getId();
        } else {
            id = null;
        }
        anchorEntranceClickMobEvent.LJLJLJ(id);
        anchorEntranceClickMobEvent.LJJIJIL(aweme.getAid());
        anchorEntranceClickMobEvent.LJJIFFI(aweme.getAuthorUid());
        if (itemMobParam != null && (logPbBean = itemMobParam.LJIILL) != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        anchorEntranceClickMobEvent.LJJLIIIJ(imprId);
        anchorEntranceClickMobEvent.LJJJLZIJ("click_search_anchor");
        anchorEntranceClickMobEvent.LJJIIZI("dual");
        C888760Yn1 c888760Yn1 = ChannelLogData.Companion;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("is_fullscreen", "0");
        pairArr[1] = TuplesKt.to("column_type", "dual");
        String str5 = "";
        if (itemMobParam == null || (str2 = itemMobParam.LJIIL) == null) {
            str2 = "";
        }
        pairArr[2] = TuplesKt.to("search_id", str2);
        String aid = aweme.getAid();
        if (aid != null) {
            str5 = aid;
        }
        pairArr[3] = TuplesKt.to("search_result_id", str5);
        pairArr[4] = TuplesKt.to("search_style", LiveAudienceAvatarConfig.DEFAULT);
        if (itemMobParam != null && (str3 = itemMobParam.LJII) != null) {
            str4 = str3;
        }
        pairArr[5] = TuplesKt.to("enter_from", str4);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (itemMobParam != null) {
            channelLogData = itemMobParam.LJJJJI;
        }
        Set set = (Set) SettingsManager.getInstance().getValueSafely("search_card_cover_white_list", Set.class, C871740Y1p.LIZ);
        c888760Yn1.getClass();
        anchorEntranceClickMobEvent.LJL(C888760Yn1.LIZIZ(mapMutableMapOf, channelLogData, set, true));
        anchorEntranceClickMobEvent.post();
    }

    public static JSONObject LIZ(Aweme aweme, ItemMobParam itemMobParam, String scene) {
        String str;
        String strInvoke;
        String str2;
        Function1<? super Aweme, String> function1;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (itemMobParam != null) {
            itemMobParam.LJIL = new ALambdaS893S0100000_9(aweme, 140);
        }
        JSONObject jSONObject = new JSONObject();
        String str3 = null;
        if (itemMobParam != null) {
            try {
                str = itemMobParam.LJIIL;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.sta6.blo.car5", "con6poiseap", "org/json/JSONException", ProfileManager.VERSION);
                return jSONObject;
            }
        } else {
            str = null;
        }
        jSONObject.put("search_id", str);
        if (itemMobParam == null || (function1 = itemMobParam.LJIL) == null || (strInvoke = function1.invoke(aweme)) == null) {
            strInvoke = "";
        }
        jSONObject.put("search_result_id", strInvoke);
        jSONObject.put("enter_method", "click_search_anchor");
        if (itemMobParam == null || (str2 = itemMobParam.LJII) == null) {
            str2 = "general_search";
        }
        jSONObject.put("enter_from", str2);
        if (itemMobParam != null) {
            str3 = itemMobParam.LJFF;
        }
        jSONObject.put("search_keyword", str3);
        jSONObject.put("column_type", "dual");
        jSONObject.put("search_style", LiveAudienceAvatarConfig.DEFAULT);
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        return jSONObject;
    }

    public static void LJIIIZ(Aweme aweme, ItemMobParam itemMobParam, String anchorType) {
        String str;
        String id;
        String imprId;
        String str2;
        String str3;
        LogPbBean logPbBean;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(anchorType, "anchorType");
        AnchorEntranceClickMobEvent anchorEntranceClickMobEvent = new AnchorEntranceClickMobEvent();
        anchorEntranceClickMobEvent.LJLJL(anchorType);
        String str4 = "general_search";
        if (itemMobParam == null || (str = itemMobParam.LJII) == null) {
            str = "general_search";
        }
        anchorEntranceClickMobEvent.LJJIJIIJI(str);
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        ChannelLogData channelLogData = null;
        if (anchorInfo != null) {
            id = anchorInfo.getId();
        } else {
            id = null;
        }
        anchorEntranceClickMobEvent.LJLJLJ(id);
        anchorEntranceClickMobEvent.LJJIJIL(aweme.getAid());
        anchorEntranceClickMobEvent.LJJIFFI(aweme.getAuthorUid());
        if (itemMobParam != null && (logPbBean = itemMobParam.LJIILL) != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        anchorEntranceClickMobEvent.LJJLIIIJ(imprId);
        anchorEntranceClickMobEvent.LJJJLZIJ("click_search_anchor");
        anchorEntranceClickMobEvent.LJJIIZI("dual");
        C888760Yn1 c888760Yn1 = ChannelLogData.Companion;
        Pair[] pairArr = new Pair[4];
        String str5 = "";
        if (itemMobParam == null || (str2 = itemMobParam.LJIIL) == null) {
            str2 = "";
        }
        pairArr[0] = TuplesKt.to("search_id", str2);
        String aid = aweme.getAid();
        if (aid != null) {
            str5 = aid;
        }
        pairArr[1] = TuplesKt.to("search_result_id", str5);
        pairArr[2] = TuplesKt.to("search_style", LiveAudienceAvatarConfig.DEFAULT);
        if (itemMobParam != null && (str3 = itemMobParam.LJII) != null) {
            str4 = str3;
        }
        pairArr[3] = TuplesKt.to("enter_from", str4);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (itemMobParam != null) {
            channelLogData = itemMobParam.LJJJJI;
        }
        Set set = (Set) SettingsManager.getInstance().getValueSafely("search_card_cover_white_list", Set.class, C871740Y1p.LIZ);
        c888760Yn1.getClass();
        anchorEntranceClickMobEvent.LJL(C888760Yn1.LIZIZ(mapMutableMapOf, channelLogData, set, true));
        anchorEntranceClickMobEvent.post();
    }

    public static void LJIIJJI(Aweme aweme, ItemMobParam itemMobParam, String str, String scene, String str2) {
        String str3;
        String str4;
        String id;
        String imprId;
        LogPbBean logPbBean;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Pair[] pairArr = new Pair[7];
        String str7 = "";
        if (itemMobParam == null || (str3 = itemMobParam.LJIIL) == null) {
            str3 = "";
        }
        pairArr[0] = TuplesKt.to("search_id", str3);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        pairArr[1] = TuplesKt.to("search_result_id", aid);
        pairArr[2] = TuplesKt.to("is_fullscreen", "0");
        pairArr[3] = TuplesKt.to("column_type", "dual");
        if (itemMobParam != null && (str6 = itemMobParam.LJFF) != null) {
            str7 = str6;
        }
        pairArr[4] = TuplesKt.to("search_keyword", str7);
        pairArr[5] = TuplesKt.to(Scene.SCENE_SERVICE, scene);
        String str8 = "general_search";
        if (itemMobParam == null || (str4 = itemMobParam.LJII) == null) {
            str4 = "general_search";
        }
        pairArr[6] = TuplesKt.to("enter_from", str4);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        LifeAnchorEntranceClickMobEvent lifeAnchorEntranceClickMobEvent = new LifeAnchorEntranceClickMobEvent();
        if (itemMobParam != null && (str5 = itemMobParam.LJII) != null) {
            str8 = str5;
        }
        lifeAnchorEntranceClickMobEvent.LJJIJIIJI(str8);
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        ChannelLogData channelLogData = null;
        if (anchorInfo != null) {
            id = anchorInfo.getId();
        } else {
            id = null;
        }
        lifeAnchorEntranceClickMobEvent.LJLJLJ(id);
        lifeAnchorEntranceClickMobEvent.LJJIJIL(aweme.getAid());
        lifeAnchorEntranceClickMobEvent.LJJIFFI(aweme.getAuthorUid());
        if (itemMobParam != null && (logPbBean = itemMobParam.LJIILL) != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        lifeAnchorEntranceClickMobEvent.LJJLIIIJ(imprId);
        lifeAnchorEntranceClickMobEvent.LJJIIZI("dual");
        lifeAnchorEntranceClickMobEvent.LJJI("life_anchor_type", str);
        lifeAnchorEntranceClickMobEvent.LJJJJIZL(str2);
        C888760Yn1 c888760Yn1 = ChannelLogData.Companion;
        if (itemMobParam != null) {
            channelLogData = itemMobParam.LJJJJI;
        }
        Set set = (Set) SettingsManager.getInstance().getValueSafely("search_card_cover_white_list", Set.class, C871740Y1p.LIZ);
        c888760Yn1.getClass();
        lifeAnchorEntranceClickMobEvent.LJL(C888760Yn1.LIZIZ(mapMutableMapOf, channelLogData, set, true));
        if (TextUtils.equals(str, "poi_combo")) {
            lifeAnchorEntranceClickMobEvent.LJJI("life_anchor_poi_combo_id", aweme.getAid());
        }
        lifeAnchorEntranceClickMobEvent.post();
    }
}
