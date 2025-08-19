package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MomentTopAdaptionStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MomentTopAdaptionStyle[] $VALUES;
    public static final MomentTopAdaptionStyle SHOW_ABOVE_PHOTO;
    public static final MomentTopAdaptionStyle SHOW_IN_PHOTO;

    public static EnumEntries<MomentTopAdaptionStyle> getEntries() {
        return $ENTRIES;
    }

    public static MomentTopAdaptionStyle[] values() {
        return (MomentTopAdaptionStyle[]) $VALUES.clone();
    }

    static {
        MomentTopAdaptionStyle momentTopAdaptionStyle = new MomentTopAdaptionStyle("SHOW_IN_PHOTO", 0);
        SHOW_IN_PHOTO = momentTopAdaptionStyle;
        MomentTopAdaptionStyle momentTopAdaptionStyle2 = new MomentTopAdaptionStyle("SHOW_ABOVE_PHOTO", 1);
        SHOW_ABOVE_PHOTO = momentTopAdaptionStyle2;
        MomentTopAdaptionStyle[] momentTopAdaptionStyleArr = {momentTopAdaptionStyle, momentTopAdaptionStyle2};
        $VALUES = momentTopAdaptionStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(momentTopAdaptionStyleArr);
    }

    public static MomentTopAdaptionStyle valueOf(String str) {
        return (MomentTopAdaptionStyle) Enum.valueOf(MomentTopAdaptionStyle.class, str);
    }

    public MomentTopAdaptionStyle(String str, int i) {
    }
}
