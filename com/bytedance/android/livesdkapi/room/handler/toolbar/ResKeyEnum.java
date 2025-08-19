package com.bytedance.android.livesdkapi.room.handler.toolbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ResKeyEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResKeyEnum[] $VALUES;
    public static final ResKeyEnum GUIDE_ANIM_ICON;
    public static final ResKeyEnum IM_AUDIENCE;
    public static final ResKeyEnum IM_MANAGER;
    public static final ResKeyEnum INTRO_CARD_HIDE_ANIM;
    public static final ResKeyEnum INTRO_CARD_SHOW_ANIM;
    public static final ResKeyEnum MULTI_CAMERA;
    public static final ResKeyEnum STATIC_ICON;
    public final String key;

    public static EnumEntries<ResKeyEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static ResKeyEnum[] values() {
        return (ResKeyEnum[]) $VALUES.clone();
    }

    static {
        ResKeyEnum resKeyEnum = new ResKeyEnum("STATIC_ICON", 0, "static");
        STATIC_ICON = resKeyEnum;
        ResKeyEnum resKeyEnum2 = new ResKeyEnum("GUIDE_ANIM_ICON", 1, "guide_anim");
        GUIDE_ANIM_ICON = resKeyEnum2;
        ResKeyEnum resKeyEnum3 = new ResKeyEnum("MULTI_CAMERA", 2, "multi_camera");
        MULTI_CAMERA = resKeyEnum3;
        ResKeyEnum resKeyEnum4 = new ResKeyEnum("INTRO_CARD_SHOW_ANIM", 3, "intro_card_show_anim");
        INTRO_CARD_SHOW_ANIM = resKeyEnum4;
        ResKeyEnum resKeyEnum5 = new ResKeyEnum("INTRO_CARD_HIDE_ANIM", 4, "intro_card_hide_anim");
        INTRO_CARD_HIDE_ANIM = resKeyEnum5;
        ResKeyEnum resKeyEnum6 = new ResKeyEnum("IM_MANAGER", 5, "im_manager");
        IM_MANAGER = resKeyEnum6;
        ResKeyEnum resKeyEnum7 = new ResKeyEnum("IM_AUDIENCE", 6, "im_audience");
        IM_AUDIENCE = resKeyEnum7;
        ResKeyEnum[] resKeyEnumArr = {resKeyEnum, resKeyEnum2, resKeyEnum3, resKeyEnum4, resKeyEnum5, resKeyEnum6, resKeyEnum7};
        $VALUES = resKeyEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resKeyEnumArr);
    }

    public static ResKeyEnum valueOf(String str) {
        return (ResKeyEnum) Enum.valueOf(ResKeyEnum.class, str);
    }

    public ResKeyEnum(String str, int i, String str2) {
        this.key = str2;
    }
}
