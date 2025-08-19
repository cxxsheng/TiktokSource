package com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UrlDescription {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UrlDescription[] $VALUES;
    public static final UrlDescription Back;
    public static final UrlDescription BackThumbnail;
    public static final UrlDescription Front;
    public static final UrlDescription FrontThumbnail;

    public static EnumEntries<UrlDescription> getEntries() {
        return $ENTRIES;
    }

    public static UrlDescription[] values() {
        return (UrlDescription[]) $VALUES.clone();
    }

    static {
        UrlDescription urlDescription = new UrlDescription("Back", 0);
        Back = urlDescription;
        UrlDescription urlDescription2 = new UrlDescription("BackThumbnail", 1);
        BackThumbnail = urlDescription2;
        UrlDescription urlDescription3 = new UrlDescription("Front", 2);
        Front = urlDescription3;
        UrlDescription urlDescription4 = new UrlDescription("FrontThumbnail", 3);
        FrontThumbnail = urlDescription4;
        UrlDescription[] urlDescriptionArr = {urlDescription, urlDescription2, urlDescription3, urlDescription4};
        $VALUES = urlDescriptionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(urlDescriptionArr);
    }

    public static UrlDescription valueOf(String str) {
        return (UrlDescription) Enum.valueOf(UrlDescription.class, str);
    }

    public UrlDescription(String str, int i) {
    }
}
