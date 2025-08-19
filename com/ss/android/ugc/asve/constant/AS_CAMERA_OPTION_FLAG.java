package com.ss.android.ugc.asve.constant;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class AS_CAMERA_OPTION_FLAG {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AS_CAMERA_OPTION_FLAG[] $VALUES;

    @Deprecated(message = "This flag is always open for new verison VERecorder")
    public static final AS_CAMERA_OPTION_FLAG AS_OPTION_FLAG_FIRST_FRAME_NOT_INVERTED;
    public static final AS_CAMERA_OPTION_FLAG AS_OPTION_FLAG_FPS_RANGE;
    public static final AS_CAMERA_OPTION_FLAG AS_OPTION_FLAG_MTK_3DNR;
    public static final AS_CAMERA_OPTION_FLAG AS_OPTION_FLAG_PICTURE_SIZE;
    public final byte option;

    public static EnumEntries<AS_CAMERA_OPTION_FLAG> getEntries() {
        return $ENTRIES;
    }

    public final byte getOption() {
        return this.option;
    }

    public static AS_CAMERA_OPTION_FLAG[] values() {
        return (AS_CAMERA_OPTION_FLAG[]) $VALUES.clone();
    }

    static {
        AS_CAMERA_OPTION_FLAG as_camera_option_flag = new AS_CAMERA_OPTION_FLAG("AS_OPTION_FLAG_PICTURE_SIZE", 0, (byte) 1);
        AS_OPTION_FLAG_PICTURE_SIZE = as_camera_option_flag;
        AS_CAMERA_OPTION_FLAG as_camera_option_flag2 = new AS_CAMERA_OPTION_FLAG("AS_OPTION_FLAG_FPS_RANGE", 1, (byte) 2);
        AS_OPTION_FLAG_FPS_RANGE = as_camera_option_flag2;
        AS_CAMERA_OPTION_FLAG as_camera_option_flag3 = new AS_CAMERA_OPTION_FLAG("AS_OPTION_FLAG_MTK_3DNR", 2, (byte) 4);
        AS_OPTION_FLAG_MTK_3DNR = as_camera_option_flag3;
        AS_CAMERA_OPTION_FLAG as_camera_option_flag4 = new AS_CAMERA_OPTION_FLAG("AS_OPTION_FLAG_FIRST_FRAME_NOT_INVERTED", 3, (byte) 8);
        AS_OPTION_FLAG_FIRST_FRAME_NOT_INVERTED = as_camera_option_flag4;
        AS_CAMERA_OPTION_FLAG[] as_camera_option_flagArr = {as_camera_option_flag, as_camera_option_flag2, as_camera_option_flag3, as_camera_option_flag4};
        $VALUES = as_camera_option_flagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(as_camera_option_flagArr);
    }

    public static AS_CAMERA_OPTION_FLAG valueOf(String str) {
        return (AS_CAMERA_OPTION_FLAG) Enum.valueOf(AS_CAMERA_OPTION_FLAG.class, str);
    }

    public AS_CAMERA_OPTION_FLAG(String str, int i, byte b) {
        this.option = b;
    }
}
