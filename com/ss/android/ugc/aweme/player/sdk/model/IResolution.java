package com.ss.android.ugc.aweme.player.sdk.model;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* loaded from: classes36.dex */
public enum IResolution {
    Undefine("", "", 0),
    Standard("360p", "medium", 360),
    High("480p", "higher", 480),
    SuperHigh("720p", "highest", OpenOptimizeTakePhotoMaxW.OPTION_W),
    ExtremelyHigh("1080p", "original", 1080),
    FourK("4k", "", 2160),
    HDR("hdr", "", 4096),
    Auto("auto", "", 0),
    L_Standard("240p", "", ReportExperiment.MASK_REPORT),
    H_High("540p", "", 540),
    TwoK("2k", "", 1080),
    ExtremelyHigh_50F("1080p 50fps", "", 1080),
    TwoK_50F("2k 50fps", "", 1080),
    FourK_50F("4k 50fps", "", 2160),
    ExtremelyHigh_60F("1080p 60fps", "", 1080),
    TwoK_60F("2k 60fps", "", 1080),
    FourK_60F("4k 60fps", "", 2160),
    ExtremelyHigh_120F("1080p 120fps", "", 1080),
    TwoK_120F("2k 120fps", "", 1080),
    FourK_120F("4k 120fps", "", 2160),
    QuadHigh("1440p", "", 1440),
    UltraHigh("2160p", "", 2160);

    public final String audioQuality;
    public final String resolution;
    public final int resolutionInt;

    public int getResolutionInt() {
        return this.resolutionInt;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.resolution;
    }

    public static IResolution fromStr(String str) {
        if (TextUtils.isEmpty(str)) {
            return Undefine;
        }
        IResolution iResolution = Standard;
        if (str.equals(iResolution.toString())) {
            return iResolution;
        }
        IResolution iResolution2 = High;
        if (str.equals(iResolution2.toString())) {
            return iResolution2;
        }
        IResolution iResolution3 = SuperHigh;
        if (str.equals(iResolution3.toString())) {
            return iResolution3;
        }
        IResolution iResolution4 = ExtremelyHigh;
        if (str.equals(iResolution4.toString())) {
            return iResolution4;
        }
        IResolution iResolution5 = FourK;
        if (str.equals(iResolution5.toString())) {
            return iResolution5;
        }
        IResolution iResolution6 = HDR;
        if (str.equals(iResolution6.toString())) {
            return iResolution6;
        }
        IResolution iResolution7 = Auto;
        if (str.equals(iResolution7.toString())) {
            return iResolution7;
        }
        IResolution iResolution8 = L_Standard;
        if (str.equals(iResolution8.toString())) {
            return iResolution8;
        }
        IResolution iResolution9 = H_High;
        if (str.equals(iResolution9.toString())) {
            return iResolution9;
        }
        IResolution iResolution10 = TwoK;
        if (str.equals(iResolution10.toString())) {
            return iResolution10;
        }
        IResolution iResolution11 = ExtremelyHigh_50F;
        if (str.equals(iResolution11.toString())) {
            return iResolution11;
        }
        IResolution iResolution12 = TwoK_50F;
        if (str.equals(iResolution12.toString())) {
            return iResolution12;
        }
        IResolution iResolution13 = FourK_50F;
        if (str.equals(iResolution13.toString())) {
            return iResolution13;
        }
        IResolution iResolution14 = ExtremelyHigh_60F;
        if (str.equals(iResolution14.toString())) {
            return iResolution14;
        }
        IResolution iResolution15 = TwoK_60F;
        if (str.equals(iResolution15.toString())) {
            return iResolution15;
        }
        IResolution iResolution16 = FourK_60F;
        if (str.equals(iResolution16.toString())) {
            return iResolution16;
        }
        IResolution iResolution17 = ExtremelyHigh_120F;
        if (str.equals(iResolution17.toString())) {
            return iResolution17;
        }
        IResolution iResolution18 = TwoK_120F;
        if (str.equals(iResolution18.toString())) {
            return iResolution18;
        }
        IResolution iResolution19 = FourK_120F;
        if (str.equals(iResolution19.toString())) {
            return iResolution19;
        }
        IResolution iResolution20 = QuadHigh;
        if (str.equals(iResolution20.toString())) {
            return iResolution20;
        }
        IResolution iResolution21 = UltraHigh;
        if (str.equals(iResolution21.toString())) {
            return iResolution21;
        }
        return Undefine;
    }

    IResolution(String str, String str2, int i) {
        this.resolution = str;
        this.audioQuality = str2;
        this.resolutionInt = i;
    }
}
