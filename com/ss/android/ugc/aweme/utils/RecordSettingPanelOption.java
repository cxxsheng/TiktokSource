package com.ss.android.ugc.aweme.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class RecordSettingPanelOption {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecordSettingPanelOption[] $VALUES;
    public static final RecordSettingPanelOption ChangeRatio;
    public static final RecordSettingPanelOption FrontCamMirror;
    public static final RecordSettingPanelOption MaxRecordDuration;
    public static final RecordSettingPanelOption MultiCamZoom;
    public static final RecordSettingPanelOption Net;
    public static final RecordSettingPanelOption TakePhotoMode;
    public static final RecordSettingPanelOption VolumeKeyRecord;

    public static EnumEntries<RecordSettingPanelOption> getEntries() {
        return $ENTRIES;
    }

    public static RecordSettingPanelOption[] values() {
        return (RecordSettingPanelOption[]) $VALUES.clone();
    }

    static {
        RecordSettingPanelOption recordSettingPanelOption = new RecordSettingPanelOption("ChangeRatio", 0);
        ChangeRatio = recordSettingPanelOption;
        RecordSettingPanelOption recordSettingPanelOption2 = new RecordSettingPanelOption("MaxRecordDuration", 1);
        MaxRecordDuration = recordSettingPanelOption2;
        RecordSettingPanelOption recordSettingPanelOption3 = new RecordSettingPanelOption("TakePhotoMode", 2);
        TakePhotoMode = recordSettingPanelOption3;
        RecordSettingPanelOption recordSettingPanelOption4 = new RecordSettingPanelOption("VolumeKeyRecord", 3);
        VolumeKeyRecord = recordSettingPanelOption4;
        RecordSettingPanelOption recordSettingPanelOption5 = new RecordSettingPanelOption("FrontCamMirror", 4);
        FrontCamMirror = recordSettingPanelOption5;
        RecordSettingPanelOption recordSettingPanelOption6 = new RecordSettingPanelOption("MultiCamZoom", 5);
        MultiCamZoom = recordSettingPanelOption6;
        RecordSettingPanelOption recordSettingPanelOption7 = new RecordSettingPanelOption("Net", 6);
        Net = recordSettingPanelOption7;
        RecordSettingPanelOption[] recordSettingPanelOptionArr = {recordSettingPanelOption, recordSettingPanelOption2, recordSettingPanelOption3, recordSettingPanelOption4, recordSettingPanelOption5, recordSettingPanelOption6, recordSettingPanelOption7};
        $VALUES = recordSettingPanelOptionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recordSettingPanelOptionArr);
    }

    public static RecordSettingPanelOption valueOf(String str) {
        return (RecordSettingPanelOption) Enum.valueOf(RecordSettingPanelOption.class, str);
    }

    public RecordSettingPanelOption(String str, int i) {
    }
}
