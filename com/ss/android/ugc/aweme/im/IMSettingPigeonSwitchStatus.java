package com.ss.android.ugc.aweme.im;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class IMSettingPigeonSwitchStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMSettingPigeonSwitchStatus[] $VALUES;
    public static final IMSettingPigeonSwitchStatus CLOSE;
    public static final IMSettingPigeonSwitchStatus HIDE;
    public static final IMSettingPigeonSwitchStatus OPEN;
    public final int value;

    public static EnumEntries<IMSettingPigeonSwitchStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static IMSettingPigeonSwitchStatus[] values() {
        return (IMSettingPigeonSwitchStatus[]) $VALUES.clone();
    }

    static {
        IMSettingPigeonSwitchStatus iMSettingPigeonSwitchStatus = new IMSettingPigeonSwitchStatus("OPEN", 0, 2);
        OPEN = iMSettingPigeonSwitchStatus;
        IMSettingPigeonSwitchStatus iMSettingPigeonSwitchStatus2 = new IMSettingPigeonSwitchStatus("CLOSE", 1, 1);
        CLOSE = iMSettingPigeonSwitchStatus2;
        IMSettingPigeonSwitchStatus iMSettingPigeonSwitchStatus3 = new IMSettingPigeonSwitchStatus("HIDE", 2, 0);
        HIDE = iMSettingPigeonSwitchStatus3;
        IMSettingPigeonSwitchStatus[] iMSettingPigeonSwitchStatusArr = {iMSettingPigeonSwitchStatus, iMSettingPigeonSwitchStatus2, iMSettingPigeonSwitchStatus3};
        $VALUES = iMSettingPigeonSwitchStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMSettingPigeonSwitchStatusArr);
    }

    public static IMSettingPigeonSwitchStatus valueOf(String str) {
        return (IMSettingPigeonSwitchStatus) Enum.valueOf(IMSettingPigeonSwitchStatus.class, str);
    }

    public IMSettingPigeonSwitchStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
