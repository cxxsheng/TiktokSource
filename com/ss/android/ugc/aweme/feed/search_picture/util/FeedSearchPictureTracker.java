package com.ss.android.ugc.aweme.feed.search_picture.util;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FeedSearchPictureTracker {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UnShownReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UnShownReason[] $VALUES;
        public static final UnShownReason EMPTY_FRAME_IMAGE;
        public static final UnShownReason GOV_MEDIA_SHIELD;
        public static final UnShownReason HARD_AD_SHIELD;
        public static final UnShownReason NET_ERROR;
        public static final UnShownReason OTHER;
        public static final UnShownReason VIDEO_DECONSTRUCT_SHIELD;
        public final String value;

        public static EnumEntries<UnShownReason> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static UnShownReason[] values() {
            return (UnShownReason[]) $VALUES.clone();
        }

        static {
            UnShownReason unShownReason = new UnShownReason("NET_ERROR", 0, "net_error");
            NET_ERROR = unShownReason;
            UnShownReason unShownReason2 = new UnShownReason("EMPTY_FRAME_IMAGE", 1, "empty_frame_image");
            EMPTY_FRAME_IMAGE = unShownReason2;
            UnShownReason unShownReason3 = new UnShownReason("GOV_MEDIA_SHIELD", 2, "gov_media_shield");
            GOV_MEDIA_SHIELD = unShownReason3;
            UnShownReason unShownReason4 = new UnShownReason("VIDEO_DECONSTRUCT_SHIELD", 3, "video_deconstruct_avoid");
            VIDEO_DECONSTRUCT_SHIELD = unShownReason4;
            UnShownReason unShownReason5 = new UnShownReason("HARD_AD_SHIELD", 4, "hard_ad_shield");
            HARD_AD_SHIELD = unShownReason5;
            UnShownReason unShownReason6 = new UnShownReason("OTHER", 5, "other");
            OTHER = unShownReason6;
            UnShownReason[] unShownReasonArr = {unShownReason, unShownReason2, unShownReason3, unShownReason4, unShownReason5, unShownReason6};
            $VALUES = unShownReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(unShownReasonArr);
        }

        public static UnShownReason valueOf(String str) {
            return (UnShownReason) Enum.valueOf(UnShownReason.class, str);
        }

        public UnShownReason(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static void LIZ(Aweme aweme, String str, String str2, UnShownReason reason) {
        String aid;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Pair[] pairArr = new Pair[4];
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[0] = TuplesKt.to("group_id", aid);
        pairArr[1] = TuplesKt.to("enter_from", str);
        pairArr[2] = TuplesKt.to("enter_method", str2);
        pairArr[3] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason.getValue());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("visual_long_press_entrance_unshown", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureTracker", "com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureTracker", "trackEntranceUnShown", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/search_picture/util/FeedSearchPictureTracker$UnShownReason;)V", "0");
    }

    public static void LIZJ(Aweme aweme, String str, String str2, String str3, String str4, String str5) {
        String aid;
        String authorUid;
        Integer numValueOf;
        Pair[] pairArr = new Pair[7];
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[0] = TuplesKt.to("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        pairArr[1] = TuplesKt.to("author_id", authorUid);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        pairArr[2] = TuplesKt.to("aweme_type", String.valueOf(numValueOf));
        pairArr[3] = TuplesKt.to("enter_from", str);
        pairArr[4] = TuplesKt.to("enter_method", str2);
        pairArr[5] = TuplesKt.to("words_content", str3);
        pairArr[6] = TuplesKt.to("intent", null);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (str4 != null && str4.length() != 0) {
            mapMutableMapOf.put("column_type", str4);
        }
        if (str5.length() != 0) {
            mapMutableMapOf.put("words_intent", str5);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_search_icon", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureTracker", "com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureTracker", "trackSearchIconShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(Aweme aweme, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Integer num2, String str8, int i) {
        String aid;
        String authorUid;
        Integer numValueOf = null;
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            str5 = null;
        }
        if ((i & 64) != 0) {
            str6 = null;
        }
        if ((i & 128) != 0) {
            str7 = null;
        }
        if ((i & 256) != 0) {
            num = null;
        }
        if ((i & 512) != 0) {
            num2 = null;
        }
        if ((i & 1024) != 0) {
            str8 = null;
        }
        Pair[] pairArr = new Pair[5];
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[0] = TuplesKt.to("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        pairArr[1] = TuplesKt.to("author_id", authorUid);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        }
        pairArr[2] = TuplesKt.to("aweme_type", String.valueOf(numValueOf));
        pairArr[3] = TuplesKt.to("enter_from", str);
        pairArr[4] = TuplesKt.to("enter_method", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (str3 != null && str3.length() != 0) {
            mapMutableMapOf.put("reality_tag_name", str3);
        }
        if (str4 != null && str4.length() != 0) {
            mapMutableMapOf.put("tag_uid", str4);
        }
        if (str5 != null && str5.length() != 0) {
            mapMutableMapOf.put("intent", str5);
        }
        if (str6 != null && str6.length() != 0) {
            mapMutableMapOf.put("words_content", str6);
        }
        if (str7 != null && str7.length() != 0) {
            mapMutableMapOf.put("column_type", str7);
        }
        if (num != null) {
            mapMutableMapOf.put("click_trans_video_time", num.toString());
        }
        if (num2 != null) {
            mapMutableMapOf.put("click_trans_play_pic", num2.toString());
        }
        if (str8 != null && str8.length() != 0) {
            mapMutableMapOf.put("words_intent", str8);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_search_icon", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureTracker", "com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureTracker", "trackSearchIconClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }
}
