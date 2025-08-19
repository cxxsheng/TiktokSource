package com.ss.ugc.aweme.sticker;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class TextStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextStyle[] $VALUES;

    @SerializedName("3")
    public static final TextStyle AlphaBackground;

    @SerializedName("2")
    public static final TextStyle Background;

    @SerializedName("0")
    public static final TextStyle None;

    @SerializedName("4")
    public static final TextStyle PlainRectangle;

    @SerializedName(ProfileManager.VERSION)
    public static final TextStyle Stroke;
    public final int value;

    public static EnumEntries<TextStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TextStyle[] values() {
        return (TextStyle[]) $VALUES.clone();
    }

    static {
        TextStyle textStyle = new TextStyle("None", 0, 0);
        None = textStyle;
        TextStyle textStyle2 = new TextStyle("Stroke", 1, 1);
        Stroke = textStyle2;
        TextStyle textStyle3 = new TextStyle("Background", 2, 2);
        Background = textStyle3;
        TextStyle textStyle4 = new TextStyle("AlphaBackground", 3, 3);
        AlphaBackground = textStyle4;
        TextStyle textStyle5 = new TextStyle("PlainRectangle", 4, 4);
        PlainRectangle = textStyle5;
        TextStyle[] textStyleArr = {textStyle, textStyle2, textStyle3, textStyle4, textStyle5};
        $VALUES = textStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(textStyleArr);
    }

    public static TextStyle valueOf(String str) {
        return (TextStyle) Enum.valueOf(TextStyle.class, str);
    }

    public TextStyle(String str, int i, int i2) {
        this.value = i2;
    }
}
