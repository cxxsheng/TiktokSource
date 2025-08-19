package com.ss.android.ugc.aweme.shortvideo.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class AtMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AtMethod[] $VALUES;
    public static final AtMethod RELATION;
    public static final AtMethod STICKER;
    public static final AtMethod TEXT;
    public final String method;

    public static EnumEntries<AtMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getMethod() {
        return this.method;
    }

    public static AtMethod[] values() {
        return (AtMethod[]) $VALUES.clone();
    }

    static {
        AtMethod atMethod = new AtMethod("STICKER", 0, "sticker");
        STICKER = atMethod;
        AtMethod atMethod2 = new AtMethod("TEXT", 1, "text");
        TEXT = atMethod2;
        AtMethod atMethod3 = new AtMethod("RELATION", 2, "relation");
        RELATION = atMethod3;
        AtMethod[] atMethodArr = {atMethod, atMethod2, atMethod3};
        $VALUES = atMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(atMethodArr);
    }

    public static AtMethod valueOf(String str) {
        return (AtMethod) Enum.valueOf(AtMethod.class, str);
    }

    public AtMethod(String str, int i, String str2) {
        this.method = str2;
    }
}
