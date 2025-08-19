package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo;

import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes7.dex */
public final class VideoViewAdaptHelper {
    public static final VideoViewAdaptHelper LIZ = new VideoViewAdaptHelper();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RESOLUTION {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RESOLUTION[] $VALUES;
        public static final RESOLUTION NULL;
        public static final RESOLUTION R_1080P;
        public static final RESOLUTION R_360P;
        public static final RESOLUTION R_480P;
        public static final RESOLUTION R_540P;
        public static final RESOLUTION R_720P;
        public final int value;

        public static EnumEntries<RESOLUTION> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static RESOLUTION[] values() {
            return (RESOLUTION[]) $VALUES.clone();
        }

        static {
            RESOLUTION resolution = new RESOLUTION("NULL", 0, 0);
            NULL = resolution;
            RESOLUTION resolution2 = new RESOLUTION("R_360P", 1, 360);
            R_360P = resolution2;
            RESOLUTION resolution3 = new RESOLUTION("R_480P", 2, 480);
            R_480P = resolution3;
            RESOLUTION resolution4 = new RESOLUTION("R_540P", 3, 540);
            R_540P = resolution4;
            RESOLUTION resolution5 = new RESOLUTION("R_720P", 4, OpenOptimizeTakePhotoMaxW.OPTION_W);
            R_720P = resolution5;
            RESOLUTION resolution6 = new RESOLUTION("R_1080P", 5, 1080);
            R_1080P = resolution6;
            RESOLUTION[] resolutionArr = {resolution, resolution2, resolution3, resolution4, resolution5, resolution6};
            $VALUES = resolutionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(resolutionArr);
        }

        public static RESOLUTION valueOf(String str) {
            return (RESOLUTION) Enum.valueOf(RESOLUTION.class, str);
        }

        public RESOLUTION(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
