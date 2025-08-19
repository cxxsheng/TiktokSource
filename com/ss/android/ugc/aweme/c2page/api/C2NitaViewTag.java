package com.ss.android.ugc.aweme.c2page.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class C2NitaViewTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2NitaViewTag[] $VALUES;
    public static final C2NitaViewTag ANCHOR_NITA_VIEW;
    public static final C2NitaViewTag CARD_ITEM_NITA_VIEW;
    public static final C2NitaViewTag COVER_NITA_VIEW;
    public static final C2NitaViewTag DIGG_NITA_VIEW;
    public static final C2NitaViewTag FRAGMENT_LAYOUT_NITA_VIEW;
    public static final C2NitaViewTag INTERACTIVE_NITA_VIEW;
    public static final C2NitaViewTag REASON_NITA_VIEW;
    public static final C2NitaViewTag SELECTED_MID_BTN_VIEW;
    public static final C2NitaViewTag SELECTED_RIGHT_BTN_VIEW;
    public static final C2NitaViewTag TITLE_NITA_VIEW;
    public static final C2NitaViewTag TOP_RIGHT_NITA_VIEW;
    public static final C2NitaViewTag USER_INFO_NITA_VIEW;
    public final String tag;

    public static EnumEntries<C2NitaViewTag> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static C2NitaViewTag[] values() {
        return (C2NitaViewTag[]) $VALUES.clone();
    }

    static {
        C2NitaViewTag c2NitaViewTag = new C2NitaViewTag("FRAGMENT_LAYOUT_NITA_VIEW", 0, "C2FragmentRootLayout");
        FRAGMENT_LAYOUT_NITA_VIEW = c2NitaViewTag;
        C2NitaViewTag c2NitaViewTag2 = new C2NitaViewTag("COVER_NITA_VIEW", 1, "C2CoverNitaView");
        COVER_NITA_VIEW = c2NitaViewTag2;
        C2NitaViewTag c2NitaViewTag3 = new C2NitaViewTag("ANCHOR_NITA_VIEW", 2, "C2AnchorNitaView");
        ANCHOR_NITA_VIEW = c2NitaViewTag3;
        C2NitaViewTag c2NitaViewTag4 = new C2NitaViewTag("REASON_NITA_VIEW", 3, "C2ReasonNitaView");
        REASON_NITA_VIEW = c2NitaViewTag4;
        C2NitaViewTag c2NitaViewTag5 = new C2NitaViewTag("TITLE_NITA_VIEW", 4, "C2TitleNitaView");
        TITLE_NITA_VIEW = c2NitaViewTag5;
        C2NitaViewTag c2NitaViewTag6 = new C2NitaViewTag("INTERACTIVE_NITA_VIEW", 5, "C2InteractiveNitaView");
        INTERACTIVE_NITA_VIEW = c2NitaViewTag6;
        C2NitaViewTag c2NitaViewTag7 = new C2NitaViewTag("USER_INFO_NITA_VIEW", 6, "C2UserInfoNitaView");
        USER_INFO_NITA_VIEW = c2NitaViewTag7;
        C2NitaViewTag c2NitaViewTag8 = new C2NitaViewTag("DIGG_NITA_VIEW", 7, "C2DiggNitaView");
        DIGG_NITA_VIEW = c2NitaViewTag8;
        C2NitaViewTag c2NitaViewTag9 = new C2NitaViewTag("TOP_RIGHT_NITA_VIEW", 8, "C2TopRightNitaView");
        TOP_RIGHT_NITA_VIEW = c2NitaViewTag9;
        C2NitaViewTag c2NitaViewTag10 = new C2NitaViewTag("CARD_ITEM_NITA_VIEW", 9, "C2CardItemNitaView");
        CARD_ITEM_NITA_VIEW = c2NitaViewTag10;
        C2NitaViewTag c2NitaViewTag11 = new C2NitaViewTag("SELECTED_MID_BTN_VIEW", 10, "C2SelectedMidBtnNitaView");
        SELECTED_MID_BTN_VIEW = c2NitaViewTag11;
        C2NitaViewTag c2NitaViewTag12 = new C2NitaViewTag("SELECTED_RIGHT_BTN_VIEW", 11, "C2SelectedRightBtnNitaView");
        SELECTED_RIGHT_BTN_VIEW = c2NitaViewTag12;
        C2NitaViewTag[] c2NitaViewTagArr = {c2NitaViewTag, c2NitaViewTag2, c2NitaViewTag3, c2NitaViewTag4, c2NitaViewTag5, c2NitaViewTag6, c2NitaViewTag7, c2NitaViewTag8, c2NitaViewTag9, c2NitaViewTag10, c2NitaViewTag11, c2NitaViewTag12};
        $VALUES = c2NitaViewTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2NitaViewTagArr);
    }

    public static C2NitaViewTag valueOf(String str) {
        return (C2NitaViewTag) Enum.valueOf(C2NitaViewTag.class, str);
    }

    public C2NitaViewTag(String str, int i, String str2) {
        this.tag = str2;
    }
}
