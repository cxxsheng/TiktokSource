package com.ss.android.ugc.aweme.discover.model.suggest;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class AwemeVideoType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AwemeVideoType[] $VALUES;
    public static final AwemeVideoType AWEME_CUSTOM;
    public static final AwemeVideoType AWEME_VIDEO;
    public static final AwemeVideoType AWEME_VIDEO_AD;
    public static final Companion Companion;
    public static final AwemeVideoType XIGUA_VIDEO;
    public final String value;

    public static EnumEntries<AwemeVideoType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AwemeVideoType[] values() {
        return (AwemeVideoType[]) $VALUES.clone();
    }

    static {
        AwemeVideoType awemeVideoType = new AwemeVideoType("AWEME_VIDEO", 0, "aweme_video");
        AWEME_VIDEO = awemeVideoType;
        AwemeVideoType awemeVideoType2 = new AwemeVideoType("XIGUA_VIDEO", 1, "xigua_video");
        XIGUA_VIDEO = awemeVideoType2;
        AwemeVideoType awemeVideoType3 = new AwemeVideoType("AWEME_VIDEO_AD", 2, "aweme_video_ad");
        AWEME_VIDEO_AD = awemeVideoType3;
        AwemeVideoType awemeVideoType4 = new AwemeVideoType("AWEME_CUSTOM", 3, "lynx_custom");
        AWEME_CUSTOM = awemeVideoType4;
        AwemeVideoType[] awemeVideoTypeArr = {awemeVideoType, awemeVideoType2, awemeVideoType3, awemeVideoType4};
        $VALUES = awemeVideoTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(awemeVideoTypeArr);
        Companion = new Companion();
    }

    public static AwemeVideoType valueOf(String str) {
        return (AwemeVideoType) Enum.valueOf(AwemeVideoType.class, str);
    }

    public static final class Companion {
        public static AwemeVideoType LIZ(Aweme aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            if (aweme.isAd()) {
                return AwemeVideoType.AWEME_VIDEO_AD;
            }
            if (aweme.isAwemeFromXiGua()) {
                return AwemeVideoType.XIGUA_VIDEO;
            }
            return AwemeVideoType.AWEME_VIDEO;
        }
    }

    public AwemeVideoType(String str, int i, String str2) {
        this.value = str2;
    }
}
