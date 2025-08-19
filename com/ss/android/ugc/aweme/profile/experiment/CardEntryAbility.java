package com.ss.android.ugc.aweme.profile.experiment;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class CardEntryAbility {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardEntryAbility[] $VALUES;
    public static final CardEntryAbility BIND_ALPHA_GIF_IMAGE;
    public static final CardEntryAbility BIND_IMAGE;
    public static final CardEntryAbility CUSTOM_SUBTITLE;
    public static final CardEntryAbility DYNAMIC_ICON;
    public static final CardEntryAbility HIDE_CARD;
    public static final CardEntryAbility ICON_URL;
    public static final CardEntryAbility SET_ICON_BORDER;
    public static final CardEntryAbility SET_IMAGE_DRAWABLE;
    public static final CardEntryAbility SET_IMAGE_RESOURCE;
    public static final CardEntryAbility SET_SUBTITLE_CLICK;
    public static final CardEntryAbility SET_TEXT_COLOR;
    public static final CardEntryAbility SET_VISIBILITY;
    public static final CardEntryAbility SHAKE_ICON;
    public static final CardEntryAbility TITLE;
    public final String value;

    public static EnumEntries<CardEntryAbility> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CardEntryAbility[] values() {
        return (CardEntryAbility[]) $VALUES.clone();
    }

    static {
        CardEntryAbility cardEntryAbility = new CardEntryAbility("DYNAMIC_ICON", 0, "dynamic_icon");
        DYNAMIC_ICON = cardEntryAbility;
        CardEntryAbility cardEntryAbility2 = new CardEntryAbility("CUSTOM_SUBTITLE", 1, "custom_subtitle");
        CUSTOM_SUBTITLE = cardEntryAbility2;
        CardEntryAbility cardEntryAbility3 = new CardEntryAbility("TITLE", 2, MiPushMessage.KEY_TITLE);
        TITLE = cardEntryAbility3;
        CardEntryAbility cardEntryAbility4 = new CardEntryAbility("ICON_URL", 3, "icon_url");
        ICON_URL = cardEntryAbility4;
        CardEntryAbility cardEntryAbility5 = new CardEntryAbility("HIDE_CARD", 4, "hide_card");
        HIDE_CARD = cardEntryAbility5;
        CardEntryAbility cardEntryAbility6 = new CardEntryAbility("SHAKE_ICON", 5, "shake_icon");
        SHAKE_ICON = cardEntryAbility6;
        CardEntryAbility cardEntryAbility7 = new CardEntryAbility("BIND_ALPHA_GIF_IMAGE", 6, "bind_alpha_gif_image");
        BIND_ALPHA_GIF_IMAGE = cardEntryAbility7;
        CardEntryAbility cardEntryAbility8 = new CardEntryAbility("SET_IMAGE_DRAWABLE", 7, "set_image_drawable");
        SET_IMAGE_DRAWABLE = cardEntryAbility8;
        CardEntryAbility cardEntryAbility9 = new CardEntryAbility("BIND_IMAGE", 8, "bind_image");
        BIND_IMAGE = cardEntryAbility9;
        CardEntryAbility cardEntryAbility10 = new CardEntryAbility("SET_IMAGE_RESOURCE", 9, "set_image_resource");
        SET_IMAGE_RESOURCE = cardEntryAbility10;
        CardEntryAbility cardEntryAbility11 = new CardEntryAbility("SET_ICON_BORDER", 10, "set_icon_border");
        SET_ICON_BORDER = cardEntryAbility11;
        CardEntryAbility cardEntryAbility12 = new CardEntryAbility("SET_TEXT_COLOR", 11, "set_text_color");
        SET_TEXT_COLOR = cardEntryAbility12;
        CardEntryAbility cardEntryAbility13 = new CardEntryAbility("SET_SUBTITLE_CLICK", 12, "set_subtitle_click");
        SET_SUBTITLE_CLICK = cardEntryAbility13;
        CardEntryAbility cardEntryAbility14 = new CardEntryAbility("SET_VISIBILITY", 13, "set_visibility");
        SET_VISIBILITY = cardEntryAbility14;
        CardEntryAbility[] cardEntryAbilityArr = {cardEntryAbility, cardEntryAbility2, cardEntryAbility3, cardEntryAbility4, cardEntryAbility5, cardEntryAbility6, cardEntryAbility7, cardEntryAbility8, cardEntryAbility9, cardEntryAbility10, cardEntryAbility11, cardEntryAbility12, cardEntryAbility13, cardEntryAbility14};
        $VALUES = cardEntryAbilityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardEntryAbilityArr);
    }

    public static CardEntryAbility valueOf(String str) {
        return (CardEntryAbility) Enum.valueOf(CardEntryAbility.class, str);
    }

    public CardEntryAbility(String str, int i, String str2) {
        this.value = str2;
    }
}
