package com.ss.android.ugc.aweme.feed.danmaku.utils;

import X.C19818112Zc;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CommercializeTrack {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DanmakuPosition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DanmakuPosition[] $VALUES;
        public static final DanmakuPosition LIST;
        public static final DanmakuPosition VIDEO;
        public final int value;

        public static EnumEntries<DanmakuPosition> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static DanmakuPosition[] values() {
            return (DanmakuPosition[]) $VALUES.clone();
        }

        static {
            DanmakuPosition danmakuPosition = new DanmakuPosition("VIDEO", 0, 1);
            VIDEO = danmakuPosition;
            DanmakuPosition danmakuPosition2 = new DanmakuPosition("LIST", 1, 2);
            LIST = danmakuPosition2;
            DanmakuPosition[] danmakuPositionArr = {danmakuPosition, danmakuPosition2};
            $VALUES = danmakuPositionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(danmakuPositionArr);
        }

        public static DanmakuPosition valueOf(String str) {
            return (DanmakuPosition) Enum.valueOf(DanmakuPosition.class, str);
        }

        public DanmakuPosition(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static void LIZ(Aweme aweme, String str, DanmakuPosition position) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(position, "position");
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcOnAdEventWithRefer = iAdLogServiceLJI.onAdEventWithRefer("draw_ad", "like_cancel", awemeRawAdLIZIZ, "barrage");
        c19818112ZcOnAdEventWithRefer.LIZJ(str, "barrage_id");
        c19818112ZcOnAdEventWithRefer.LIZJ(Integer.valueOf(position.getValue()), "barrage_entrance");
        c19818112ZcOnAdEventWithRefer.LJIIIZ();
    }

    public static void LIZIZ(Aweme aweme, String str, DanmakuPosition position) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(position, "position");
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcOnAdEventWithRefer = iAdLogServiceLJI.onAdEventWithRefer("draw_ad", "realtime_click", awemeRawAdLIZIZ, "barrage");
        c19818112ZcOnAdEventWithRefer.LIZJ(str, "barrage_id");
        c19818112ZcOnAdEventWithRefer.LIZJ(Integer.valueOf(position.getValue()), "barrage_entrance");
        c19818112ZcOnAdEventWithRefer.LJIIIZ();
    }

    public static void LIZJ(Aweme aweme, String str, DanmakuPosition position) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(position, "position");
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcOnAdEventWithRefer = iAdLogServiceLJI.onAdEventWithRefer("draw_ad", "othershow", awemeRawAdLIZIZ, "barrage");
        c19818112ZcOnAdEventWithRefer.LIZJ(str, "barrage_id");
        c19818112ZcOnAdEventWithRefer.LIZJ(Integer.valueOf(position.getValue()), "barrage_entrance");
        c19818112ZcOnAdEventWithRefer.LJIIIZ();
    }

    public static void LIZLLL(Aweme aweme, String str, DanmakuPosition position) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(position, "position");
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcOnAdEventWithRefer = iAdLogServiceLJI.onAdEventWithRefer("draw_ad", "dislike", awemeRawAdLIZIZ, "barrage");
        c19818112ZcOnAdEventWithRefer.LIZJ(str, "barrage_id");
        c19818112ZcOnAdEventWithRefer.LIZJ(Integer.valueOf(position.getValue()), "barrage_entrance");
        c19818112ZcOnAdEventWithRefer.LJIIIZ();
    }

    public static void LJ(Aweme aweme, String str, DanmakuPosition position) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(position, "position");
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcOnAdEventWithRefer = iAdLogServiceLJI.onAdEventWithRefer("draw_ad", "like", awemeRawAdLIZIZ, "barrage");
        c19818112ZcOnAdEventWithRefer.LIZJ(str, "barrage_id");
        c19818112ZcOnAdEventWithRefer.LIZJ(Integer.valueOf(position.getValue()), "barrage_entrance");
        c19818112ZcOnAdEventWithRefer.LJIIIZ();
    }
}
