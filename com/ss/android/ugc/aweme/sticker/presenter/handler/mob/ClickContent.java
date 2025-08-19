package com.ss.android.ugc.aweme.sticker.presenter.handler.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class ClickContent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClickContent[] $VALUES;
    public static final ClickContent ALBUM;
    public static final ClickContent DEFAULT;
    public static final ClickContent GIPHY;
    public static final ClickContent GIPHY_REUSE;
    public static final ClickContent PHOTO;

    public static EnumEntries<ClickContent> getEntries() {
        return $ENTRIES;
    }

    public static ClickContent[] values() {
        return (ClickContent[]) $VALUES.clone();
    }

    static {
        ClickContent clickContent = new ClickContent("ALBUM", 0);
        ALBUM = clickContent;
        ClickContent clickContent2 = new ClickContent("GIPHY", 1);
        GIPHY = clickContent2;
        ClickContent clickContent3 = new ClickContent("PHOTO", 2);
        PHOTO = clickContent3;
        ClickContent clickContent4 = new ClickContent("GIPHY_REUSE", 3);
        GIPHY_REUSE = clickContent4;
        ClickContent clickContent5 = new ClickContent("DEFAULT", 4);
        DEFAULT = clickContent5;
        ClickContent[] clickContentArr = {clickContent, clickContent2, clickContent3, clickContent4, clickContent5};
        $VALUES = clickContentArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clickContentArr);
    }

    public static ClickContent valueOf(String str) {
        return (ClickContent) Enum.valueOf(ClickContent.class, str);
    }

    public ClickContent(String str, int i) {
    }
}
