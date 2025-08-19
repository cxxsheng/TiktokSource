package com.ss.android.ugc.aweme.ml.video.channel.mob;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SmallWindowMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Aweme aweme, Boolean bool, String closeType) {
        String str;
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        if (aweme == null) {
            return;
        }
        Map<String, String> mapLJFF = MLVideoCommonMobExtentionsKt.LJFF(aweme, "homepage_mediumvideo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", closeType);
        LinkedHashMap linkedHashMap = (LinkedHashMap) mapLJFF;
        eventMapBuilderNewBuilder.appendParam("enter_from", (String) linkedHashMap.get("enter_from"));
        eventMapBuilderNewBuilder.appendParam("is_medium_video_page", (String) linkedHashMap.get("is_medium_video_page"));
        if (bool != null && bool.booleanValue()) {
            str = "auto_switch_to_page";
        } else {
            str = "switch_to_page";
        }
        eventMapBuilderNewBuilder.appendParam("small_window_enter_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_small_window_mode", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.SmallWindowMobHelper", "com.ss.android.ugc.aweme.ml.video.channel.mob.SmallWindowMobHelper", "sendCloseSmallWindowModeEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Boolean;)V", "0");
    }

    public static void LIZ(Aweme aweme, Integer num, Boolean bool) {
        String str;
        if (aweme != null && num != null && bool != null) {
            Map<String, String> mapLJFF = MLVideoCommonMobExtentionsKt.LJFF(aweme, "homepage_mediumvideo");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            LinkedHashMap linkedHashMap = (LinkedHashMap) mapLJFF;
            eventMapBuilderNewBuilder.appendParam("enter_from", (String) linkedHashMap.get("enter_from"));
            eventMapBuilderNewBuilder.appendParam("is_medium_video_page", (String) linkedHashMap.get("is_medium_video_page"));
            eventMapBuilderNewBuilder.appendParam("data_type", (String) linkedHashMap.get("data_type"));
            eventMapBuilderNewBuilder.appendParam("id", (String) linkedHashMap.get("id"));
            eventMapBuilderNewBuilder.appendParam("author_id", (String) linkedHashMap.get("author_id"));
            eventMapBuilderNewBuilder.appendParam("recommend_type", (String) linkedHashMap.get("recommend_type"));
            eventMapBuilderNewBuilder.appendParam("item_duration", (String) linkedHashMap.get("item_duration"));
            eventMapBuilderNewBuilder.appendParam("show_order", num.intValue());
            if (bool.booleanValue()) {
                str = "auto_switch_to_page";
            } else {
                str = "switch_to_page";
            }
            eventMapBuilderNewBuilder.appendParam("small_window_enter_method", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_small_window_mode", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.SmallWindowMobHelper", "com.ss.android.ugc.aweme.ml.video.channel.mob.SmallWindowMobHelper", "sendClickSmallWindowModeEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "0");
        }
    }
}
