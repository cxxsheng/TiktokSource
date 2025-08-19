package com.bytedance.creativex.litecam.constant;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class LITECAM_CAMERA_OPTION_FLAG {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LITECAM_CAMERA_OPTION_FLAG[] $VALUES;

    @Deprecated(message = "This flag is always open for new verison VERecorder")
    public static final LITECAM_CAMERA_OPTION_FLAG LITECAM_OPTION_FLAG_FIRST_FRAME_NOT_INVERTED;
    public static final LITECAM_CAMERA_OPTION_FLAG LITECAM_OPTION_FLAG_FPS_RANGE;
    public static final LITECAM_CAMERA_OPTION_FLAG LITECAM_OPTION_FLAG_MTK_3DNR;
    public static final LITECAM_CAMERA_OPTION_FLAG LITECAM_OPTION_FLAG_PICTURE_SIZE;
    public final byte option;

    public static EnumEntries<LITECAM_CAMERA_OPTION_FLAG> getEntries() {
        return $ENTRIES;
    }

    public final byte getOption() {
        return this.option;
    }

    public static LITECAM_CAMERA_OPTION_FLAG[] values() {
        return (LITECAM_CAMERA_OPTION_FLAG[]) $VALUES.clone();
    }

    static {
        LITECAM_CAMERA_OPTION_FLAG litecam_camera_option_flag = new LITECAM_CAMERA_OPTION_FLAG("LITECAM_OPTION_FLAG_PICTURE_SIZE", 0, (byte) 1);
        LITECAM_OPTION_FLAG_PICTURE_SIZE = litecam_camera_option_flag;
        LITECAM_CAMERA_OPTION_FLAG litecam_camera_option_flag2 = new LITECAM_CAMERA_OPTION_FLAG("LITECAM_OPTION_FLAG_FPS_RANGE", 1, (byte) 2);
        LITECAM_OPTION_FLAG_FPS_RANGE = litecam_camera_option_flag2;
        LITECAM_CAMERA_OPTION_FLAG litecam_camera_option_flag3 = new LITECAM_CAMERA_OPTION_FLAG("LITECAM_OPTION_FLAG_MTK_3DNR", 2, (byte) 4);
        LITECAM_OPTION_FLAG_MTK_3DNR = litecam_camera_option_flag3;
        LITECAM_CAMERA_OPTION_FLAG litecam_camera_option_flag4 = new LITECAM_CAMERA_OPTION_FLAG("LITECAM_OPTION_FLAG_FIRST_FRAME_NOT_INVERTED", 3, (byte) 8);
        LITECAM_OPTION_FLAG_FIRST_FRAME_NOT_INVERTED = litecam_camera_option_flag4;
        LITECAM_CAMERA_OPTION_FLAG[] litecam_camera_option_flagArr = {litecam_camera_option_flag, litecam_camera_option_flag2, litecam_camera_option_flag3, litecam_camera_option_flag4};
        $VALUES = litecam_camera_option_flagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(litecam_camera_option_flagArr);
    }

    public static LITECAM_CAMERA_OPTION_FLAG valueOf(String str) {
        return (LITECAM_CAMERA_OPTION_FLAG) Enum.valueOf(LITECAM_CAMERA_OPTION_FLAG.class, str);
    }

    public LITECAM_CAMERA_OPTION_FLAG(String str, int i, byte b) {
        this.option = b;
    }
}
