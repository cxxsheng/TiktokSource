package com.ss.android.ugc.aweme.player.sdk.model;

import X.C20186213rt;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* loaded from: classes36.dex */
public enum ManualResolution {
    Manual_Undefine("", "Unknown", 0),
    Manual_Extremely_High("2160p", "Extremely_High", 2160),
    Manual_Super_High("1440p", "Super_High", 1440),
    Manual_High("1080p", "High", 1080),
    Manual_Sub_High("720p", "Sub_High", OpenOptimizeTakePhotoMaxW.OPTION_W),
    Manual_Standard("540p", "Standard", 540),
    Manual_SubStand("480p", "Standard", 480),
    Manual_Low("360p", "Standard", 360),
    Manual_Auto("auto", "Auto", 0);

    public final String desc;
    public final String resolution;
    public final int resolutionInt;

    public String getDesc() {
        return this.desc;
    }

    public int getResolutionInt() {
        return this.resolutionInt;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.resolution;
    }

    public static int toEventInt(ManualResolution manualResolution) {
        if (manualResolution == null) {
            return -1;
        }
        switch (C20186213rt.LIZ[manualResolution.ordinal()]) {
        }
        return -1;
    }

    public static ManualResolution fromStr(String str) {
        if (TextUtils.isEmpty(str)) {
            return Manual_Undefine;
        }
        ManualResolution manualResolution = Manual_Auto;
        if (str.equals(manualResolution.toString())) {
            return manualResolution;
        }
        ManualResolution manualResolution2 = Manual_Low;
        if (str.equals(manualResolution2.toString())) {
            return manualResolution2;
        }
        ManualResolution manualResolution3 = Manual_SubStand;
        if (str.equals(manualResolution3.toString())) {
            return manualResolution3;
        }
        ManualResolution manualResolution4 = Manual_Standard;
        if (str.equals(manualResolution4.toString())) {
            return manualResolution4;
        }
        ManualResolution manualResolution5 = Manual_Sub_High;
        if (str.equals(manualResolution5.toString())) {
            return manualResolution5;
        }
        ManualResolution manualResolution6 = Manual_High;
        if (str.equals(manualResolution6.toString())) {
            return manualResolution6;
        }
        ManualResolution manualResolution7 = Manual_Super_High;
        if (str.equals(manualResolution7.toString())) {
            return manualResolution7;
        }
        ManualResolution manualResolution8 = Manual_Extremely_High;
        if (str.equals(manualResolution8.toString())) {
            return manualResolution8;
        }
        return Manual_Undefine;
    }

    public static ManualResolution fromResolutionInt(int i, boolean z) {
        if (i <= 540) {
            if (z) {
                return Manual_Sub_High;
            }
            return Manual_Standard;
        }
        if (i <= 720) {
            if (z) {
                return Manual_High;
            }
            return Manual_Sub_High;
        }
        if (i <= 1080) {
            if (z) {
                return Manual_Super_High;
            }
            return Manual_High;
        }
        if (i <= 1440) {
            return Manual_Super_High;
        }
        if (i <= 2160) {
            return Manual_Extremely_High;
        }
        return Manual_Undefine;
    }

    public static ManualResolution fromResolution(IResolution iResolution, boolean z) {
        if (iResolution == null) {
            return Manual_Undefine;
        }
        switch (C20186213rt.LIZIZ[iResolution.ordinal()]) {
            case 1:
            case 2:
            case 3:
                if (!z) {
                    break;
                } else {
                    break;
                }
            case 4:
                if (!z) {
                    break;
                } else {
                    break;
                }
            case 5:
            case 6:
            case 7:
            case 8:
                if (!z) {
                    break;
                } else {
                    break;
                }
        }
        return Manual_Undefine;
    }

    ManualResolution(String str, String str2, int i) {
        this.resolution = str;
        this.desc = str2;
        this.resolutionInt = i;
    }
}
