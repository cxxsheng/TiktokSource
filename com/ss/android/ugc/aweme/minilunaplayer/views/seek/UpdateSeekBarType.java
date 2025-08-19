package com.ss.android.ugc.aweme.minilunaplayer.views.seek;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class UpdateSeekBarType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateSeekBarType[] $VALUES;
    public static final UpdateSeekBarType ENTITLEMENT_CHANGED;
    public static final UpdateSeekBarType INIT;
    public static final UpdateSeekBarType LABEL_INFO_CHANGED;
    public static final UpdateSeekBarType LOAD_STATE_CHANGED;
    public static final UpdateSeekBarType PLAYBACK_TIME_CHANGED;
    public static final UpdateSeekBarType REFRESH;
    public static final UpdateSeekBarType SECONDARY_PROGRESS;

    public static EnumEntries<UpdateSeekBarType> getEntries() {
        return $ENTRIES;
    }

    public static UpdateSeekBarType[] values() {
        return (UpdateSeekBarType[]) $VALUES.clone();
    }

    static {
        UpdateSeekBarType updateSeekBarType = new UpdateSeekBarType("INIT", 0);
        INIT = updateSeekBarType;
        UpdateSeekBarType updateSeekBarType2 = new UpdateSeekBarType("ENTITLEMENT_CHANGED", 1);
        ENTITLEMENT_CHANGED = updateSeekBarType2;
        UpdateSeekBarType updateSeekBarType3 = new UpdateSeekBarType("PLAYBACK_TIME_CHANGED", 2);
        PLAYBACK_TIME_CHANGED = updateSeekBarType3;
        UpdateSeekBarType updateSeekBarType4 = new UpdateSeekBarType("LOAD_STATE_CHANGED", 3);
        LOAD_STATE_CHANGED = updateSeekBarType4;
        UpdateSeekBarType updateSeekBarType5 = new UpdateSeekBarType("REFRESH", 4);
        REFRESH = updateSeekBarType5;
        UpdateSeekBarType updateSeekBarType6 = new UpdateSeekBarType("SECONDARY_PROGRESS", 5);
        SECONDARY_PROGRESS = updateSeekBarType6;
        UpdateSeekBarType updateSeekBarType7 = new UpdateSeekBarType("LABEL_INFO_CHANGED", 6);
        LABEL_INFO_CHANGED = updateSeekBarType7;
        UpdateSeekBarType[] updateSeekBarTypeArr = {updateSeekBarType, updateSeekBarType2, updateSeekBarType3, updateSeekBarType4, updateSeekBarType5, updateSeekBarType6, updateSeekBarType7};
        $VALUES = updateSeekBarTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateSeekBarTypeArr);
    }

    public static UpdateSeekBarType valueOf(String str) {
        return (UpdateSeekBarType) Enum.valueOf(UpdateSeekBarType.class, str);
    }

    public UpdateSeekBarType(String str, int i) {
    }
}
