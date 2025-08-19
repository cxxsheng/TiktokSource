package com.bytedance.android.shopping.anchorv4.dto.elements;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class Mediatype {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Mediatype[] $VALUES;
    public static final Mediatype PHOTO;
    public static final Mediatype VIDEO;
    public final int type;

    public static EnumEntries<Mediatype> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static Mediatype[] values() {
        return (Mediatype[]) $VALUES.clone();
    }

    static {
        Mediatype mediatype = new Mediatype("PHOTO", 0, 0);
        PHOTO = mediatype;
        Mediatype mediatype2 = new Mediatype("VIDEO", 1, 1);
        VIDEO = mediatype2;
        Mediatype[] mediatypeArr = {mediatype, mediatype2};
        $VALUES = mediatypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediatypeArr);
    }

    public static Mediatype valueOf(String str) {
        return (Mediatype) Enum.valueOf(Mediatype.class, str);
    }

    public Mediatype(String str, int i, int i2) {
        this.type = i2;
    }
}
