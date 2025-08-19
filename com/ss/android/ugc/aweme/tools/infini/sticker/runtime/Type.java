package com.ss.android.ugc.aweme.tools.infini.sticker.runtime;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Type {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Type[] $VALUES;
    public static final Type ADV_PREVIEW;
    public static final Type AI_TEXT_TO_IMAGE_REEDIT;
    public static final Type Canvas;
    public static final Type NATIVE_TEXT_WITH_TEMPLATE_TEXT_AREA;
    public static final Type Other;
    public static final Type SHARE_TO_STORY;
    public static final Type Sticker;

    public static EnumEntries<Type> getEntries() {
        return $ENTRIES;
    }

    public static Type[] values() {
        return (Type[]) $VALUES.clone();
    }

    static {
        Type type = new Type("Sticker", 0);
        Sticker = type;
        Type type2 = new Type("Canvas", 1);
        Canvas = type2;
        Type type3 = new Type("Other", 2);
        Other = type3;
        Type type4 = new Type("SHARE_TO_STORY", 3);
        SHARE_TO_STORY = type4;
        Type type5 = new Type("NATIVE_TEXT_WITH_TEMPLATE_TEXT_AREA", 4);
        NATIVE_TEXT_WITH_TEMPLATE_TEXT_AREA = type5;
        Type type6 = new Type("AI_TEXT_TO_IMAGE_REEDIT", 5);
        AI_TEXT_TO_IMAGE_REEDIT = type6;
        Type type7 = new Type("ADV_PREVIEW", 6);
        ADV_PREVIEW = type7;
        Type[] typeArr = {type, type2, type3, type4, type5, type6, type7};
        $VALUES = typeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
    }

    public static Type valueOf(String str) {
        return (Type) Enum.valueOf(Type.class, str);
    }

    public Type(String str, int i) {
    }
}
