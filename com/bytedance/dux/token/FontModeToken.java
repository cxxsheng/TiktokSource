package com.bytedance.dux.token;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class FontModeToken {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FontModeToken[] $VALUES;
    public static final FontModeToken LARGE;
    public static final FontModeToken MIDDLE;
    public static final FontModeToken NORMAL;
    public static final FontModeToken SMALL;
    public final String value;

    public static EnumEntries<FontModeToken> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static FontModeToken[] values() {
        return (FontModeToken[]) $VALUES.clone();
    }

    static {
        FontModeToken fontModeToken = new FontModeToken("SMALL", 0, "small");
        SMALL = fontModeToken;
        FontModeToken fontModeToken2 = new FontModeToken("NORMAL", 1, LiveAudienceAvatarConfig.DEFAULT);
        NORMAL = fontModeToken2;
        FontModeToken fontModeToken3 = new FontModeToken("MIDDLE", 2, "middle");
        MIDDLE = fontModeToken3;
        FontModeToken fontModeToken4 = new FontModeToken("LARGE", 3, "large");
        LARGE = fontModeToken4;
        FontModeToken[] fontModeTokenArr = {fontModeToken, fontModeToken2, fontModeToken3, fontModeToken4};
        $VALUES = fontModeTokenArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fontModeTokenArr);
    }

    public static FontModeToken valueOf(String str) {
        return (FontModeToken) Enum.valueOf(FontModeToken.class, str);
    }

    /* renamed from: final, reason: not valid java name */
    public final FontModeToken m397final(boolean z) {
        if (z && compareTo(LARGE) >= 0) {
            return MIDDLE;
        }
        return this;
    }

    public FontModeToken(String str, int i, String str2) {
        this.value = str2;
    }
}
