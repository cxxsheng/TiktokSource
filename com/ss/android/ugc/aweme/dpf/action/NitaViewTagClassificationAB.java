package com.ss.android.ugc.aweme.dpf.action;

import X.C554701zC;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("nita_view_tag_class")
/* loaded from: classes.dex */
public final class NitaViewTagClassificationAB {

    @Group("线上24年7月统计")
    public static final JsonObject LIZ = C554701zC.LIZ(new Gson(), "{\n    \"biz_im\": [\"CHAT_ROOM_SCROLL_PRELOAD\", \"emoticon_panel_item_small\", \"chat_room_vh_layout\", \"IMRipsNewSessionNitaTag\", \"chat_room_input\", \"emoticon_panel_indicator_item\", \"chat_room_action_bar\", \"emoticon_panel_item_big_opt\", \"IMTopRecommendOnlineUserItemNitaView\", \"IMRipsSessionNoticeNitaTag\", \"emoticon_panel_title_item\", \"notice_page\", \"R.layout.familiar_msg_topbar_cf_layout\", \"IMTopRecommendOnlineUserLargeNewItemNitaView\", \"IMTopRecommendOnlineSkylightNitaView\"],\n    \"biz_comment\": [\"comment_item_first\", \"comment_list\", \"comment_page\", \"comment_list_input_bar\", \"comment_item_status\"],\n    \"infra_detail\": [\"DetailActOtherNitaView\", \"DetailActNitaView\"],\n    \"biz_live\": [\"TTLIVE_FRAGMENT_LIVE_PLAY\", \"GIFT\", \"MORE\", \"INTERACTION\", \"TTLIVE_FRAGMENT_LIVE_ROOM\", \"SeatAnimationView8\", \"TTLIVE_FRAGMENT_PORTRAIT_INTERACTION\", \"COMMERCE\", \"LIVE_ACTIVITY_LIVE_PLAY\", \"COMMERCE_LIVE_AD\", \"TTLIVE_FRAGMENT_LANDSCAPE_INTERACTION\", \"GAME_GUESS\", \"GAME_PROMOTE_AUDIENCE\", \"WELFARE\", \"INTERACTION_AUDIENCE\", \"AUDIO_TOGGLE\", \"TICKET_SALE\", \"OPEN_PLATFORM_LYNX_GAME\", \"OPEN_PLATFORM_GAME\", \"OPEN_PLATFORM_MINI_APP\", \"OPEN_PLATFORM_MINI_GAME\", \"EASTER_EGG\", \"USER_FIRST_RECHARGE\", \"SWITCH_SCREEN_ORIENTATION\", \"AIRDROP_GIFT\", \"CASH_EXCHANGE\"],\n    \"biz_tool\": [\"VideoCameraRoomWindowAdapterV2_holder_empty\", \"RecordNitaViewTag\", \"ToolbarItemNitaViewTag\", \"AUDIO_TOGGLE\"],\n    \"biz_ad\": [\"FeedAd_AdMaskManager\", \"FeedAd_PopupWindow\", \"FeedAd_ButtonAdBottomLabelView\", \"rifle_layout_default_view\", \"rifle_common_root_container\"],\n    \"biz_nearby\": [\"diamond_loading_view\"],\n    \"biz_familiar\": [\"feed_familiar_comment\"],\n    \"infra_main\": [\"MainRootFragmentNitaView\", \"FeedFragmentNitaView\", \"MainFragmentNitaView\", \"MainFragmentPageNitaView\", \"HomeTopTabNitaView\", \"RecommendTabNitaView\", \"HomeBottomTabContainerNitaView\", \"HomeBottomTabNitaView\", \"HomeTopTabContainerNitaView\"],\n    \"biz_anchor\": [\"feed_anchor\"],\n    \"biz_homepage\": [\"TopCornerEntranceNitaView\"],\n    \"biz_mall\": [\"homepage_tab_layout_preload_homepage_mall\"]\n}");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((NitaViewTagClassificationAB$value$2) new Function0<JsonObject>() { // from class: com.ss.android.ugc.aweme.dpf.action.NitaViewTagClassificationAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JsonObject invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = (JsonObject) ABManager.getInstance().getValueSafely(true, "nita_view_tag_class", 31744, JsonObject.class, NitaViewTagClassificationAB.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dp.act1.NitaViewTagClassificationAB$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            JsonObject jsonObject = new JsonObject();
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = jsonObject;
            }
            return (JsonObject) objCreateFailure;
        }
    });

    public static List LIZ(String key) {
        JsonArray asJsonArray;
        Object objEmptyList = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(objEmptyList, "default");
        try {
            ArrayList arrayList = new ArrayList();
            JsonObject jsonObject = (JsonObject) LIZIZ.getValue();
            if (jsonObject != null && (asJsonArray = jsonObject.getAsJsonArray(key)) != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray, 10));
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Boolean.valueOf(arrayList.add(it.next().getAsString())));
                }
                return arrayList;
            }
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dp.act1.nit6", "gbk", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                objEmptyList = objCreateFailure;
            }
            return (List) objEmptyList;
        }
    }
}
