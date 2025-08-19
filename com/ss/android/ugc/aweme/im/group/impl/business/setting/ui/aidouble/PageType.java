package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class PageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageType[] $VALUES;
    public static final PageType CHAT_INVITE;
    public static final PageType DEFAULT;
    public static final PageType INVITE;
    public static final PageType MANAGE;

    public static EnumEntries<PageType> getEntries() {
        return $ENTRIES;
    }

    public static PageType[] values() {
        return (PageType[]) $VALUES.clone();
    }

    static {
        PageType pageType = new PageType("MANAGE", 0);
        MANAGE = pageType;
        PageType pageType2 = new PageType("INVITE", 1);
        INVITE = pageType2;
        PageType pageType3 = new PageType("CHAT_INVITE", 2);
        CHAT_INVITE = pageType3;
        PageType pageType4 = new PageType("DEFAULT", 3);
        DEFAULT = pageType4;
        PageType[] pageTypeArr = {pageType, pageType2, pageType3, pageType4};
        $VALUES = pageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageTypeArr);
    }

    public static PageType valueOf(String str) {
        return (PageType) Enum.valueOf(PageType.class, str);
    }

    public PageType(String str, int i) {
    }
}
