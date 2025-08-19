package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ButtonType[] $VALUES;
    public static final ButtonType CENTER;
    public static final ButtonType LEFT;
    public static final ButtonType RIGHT;
    public final String type;

    public static EnumEntries<ButtonType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ButtonType[] values() {
        return (ButtonType[]) $VALUES.clone();
    }

    static {
        ButtonType buttonType = new ButtonType("LEFT", 0, ProfileManager.VERSION);
        LEFT = buttonType;
        ButtonType buttonType2 = new ButtonType("CENTER", 1, "2");
        CENTER = buttonType2;
        ButtonType buttonType3 = new ButtonType("RIGHT", 2, "3");
        RIGHT = buttonType3;
        ButtonType[] buttonTypeArr = {buttonType, buttonType2, buttonType3};
        $VALUES = buttonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buttonTypeArr);
    }

    public static ButtonType valueOf(String str) {
        return (ButtonType) Enum.valueOf(ButtonType.class, str);
    }

    public ButtonType(String str, int i, String str2) {
        this.type = str2;
    }
}
