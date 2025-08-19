package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache;

import X.C1002310c54;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyCacheFailReporter {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class CacheType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CacheType[] $VALUES;
        public static final CacheType DIAMOND;
        public static final CacheType FEED;
        public final int value;

        public static EnumEntries<CacheType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static CacheType[] values() {
            return (CacheType[]) $VALUES.clone();
        }

        static {
            CacheType cacheType = new CacheType("FEED", 0, 0);
            FEED = cacheType;
            CacheType cacheType2 = new CacheType("DIAMOND", 1, 1);
            DIAMOND = cacheType2;
            CacheType[] cacheTypeArr = {cacheType, cacheType2};
            $VALUES = cacheTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cacheTypeArr);
        }

        public static CacheType valueOf(String str) {
            return (CacheType) Enum.valueOf(CacheType.class, str);
        }

        public CacheType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FailReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FailReason[] $VALUES;
        public static final FailReason CITY_CODE;
        public static final FailReason FEED_STYLE;
        public static final FailReason TIMESTAMP;
        public static final FailReason USER_ID;
        public final String value;

        public static EnumEntries<FailReason> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static FailReason[] values() {
            return (FailReason[]) $VALUES.clone();
        }

        static {
            FailReason failReason = new FailReason("USER_ID", 0, "user_id");
            USER_ID = failReason;
            FailReason failReason2 = new FailReason("FEED_STYLE", 1, "feed_style");
            FEED_STYLE = failReason2;
            FailReason failReason3 = new FailReason("CITY_CODE", 2, "city_code");
            CITY_CODE = failReason3;
            FailReason failReason4 = new FailReason("TIMESTAMP", 3, "timestamp");
            TIMESTAMP = failReason4;
            FailReason[] failReasonArr = {failReason, failReason2, failReason3, failReason4};
            $VALUES = failReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(failReasonArr);
        }

        public static FailReason valueOf(String str) {
            return (FailReason) Enum.valueOf(FailReason.class, str);
        }

        public FailReason(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static void LIZ(CacheType cacheType, FailReason failReason, NearbyFeedStyle nearbyFeedStyle, NearbyFeedStyle nearbyFeedStyle2, String str, String str2, Long l) {
        int i;
        String str3;
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", cacheType.getValue());
        eventMapBuilderNewBuilder.appendParam("fail_reason", failReason.getValue());
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        if (curUserId.length() == 0) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_cur_user_id_empty", i);
        eventMapBuilderNewBuilder.appendParam("location_permission", SimpleLocationHelper.Companion.isLocationServiceEnabled() ? 1 : 0);
        String str4 = "full";
        if (nearbyFeedStyle != null) {
            if (nearbyFeedStyle.isFull()) {
                str3 = "full";
            } else {
                str3 = "dual";
            }
            eventMapBuilderNewBuilder.appendParam("cur_feed_style", str3);
        }
        if (nearbyFeedStyle2 != null) {
            if (!nearbyFeedStyle2.isFull()) {
                str4 = "dual";
            }
            eventMapBuilderNewBuilder.appendParam("cache_feed_style", str4);
        }
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("cur_city_code", str);
        }
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("cache_city_code", str2);
        }
        if (l != null) {
            eventMapBuilderNewBuilder.appendParam("timestamp_gap", l.longValue());
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("nearby_cache_fail_report", mapBuilder);
    }
}
