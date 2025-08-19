package com.bytedance.classroom.hostapi.dependency.video;

import android.text.TextUtils;

/* loaded from: classes36.dex */
public enum IEPVideoResolution {
    Undefine("", ""),
    Standard("360p", "medium"),
    High("480p", "higher"),
    SuperHigh("720p", "highest"),
    ExtremelyHigh("1080p", "original"),
    FourK("4k", ""),
    HDR("hdr", ""),
    Auto("auto", ""),
    L_Standard("240p", ""),
    H_High("540p", ""),
    TwoK("2k", ""),
    ExtremelyHigh_50F("1080p 50fps", ""),
    TwoK_50F("2k 50fps", ""),
    FourK_50F("4k 50fps", ""),
    ExtremelyHigh_60F("1080p 60fps", ""),
    TwoK_60F("2k 60fps", ""),
    FourK_60F("4k 60fps", ""),
    ExtremelyHigh_120F("1080p 120fps", ""),
    TwoK_120F("2k 120fps", ""),
    FourK_120F("4k 120fps", "");

    public final String audioQuality;
    public final String resolution;

    @Override // java.lang.Enum
    public String toString() {
        return this.resolution;
    }

    public static IEPVideoResolution fromStr(String str) {
        if (TextUtils.isEmpty(str)) {
            return Undefine;
        }
        IEPVideoResolution iEPVideoResolution = Standard;
        if (str.equals(iEPVideoResolution.toString())) {
            return iEPVideoResolution;
        }
        IEPVideoResolution iEPVideoResolution2 = High;
        if (str.equals(iEPVideoResolution2.toString())) {
            return iEPVideoResolution2;
        }
        IEPVideoResolution iEPVideoResolution3 = SuperHigh;
        if (str.equals(iEPVideoResolution3.toString())) {
            return iEPVideoResolution3;
        }
        IEPVideoResolution iEPVideoResolution4 = ExtremelyHigh;
        if (str.equals(iEPVideoResolution4.toString())) {
            return iEPVideoResolution4;
        }
        IEPVideoResolution iEPVideoResolution5 = FourK;
        if (str.equals(iEPVideoResolution5.toString())) {
            return iEPVideoResolution5;
        }
        IEPVideoResolution iEPVideoResolution6 = HDR;
        if (str.equals(iEPVideoResolution6.toString())) {
            return iEPVideoResolution6;
        }
        IEPVideoResolution iEPVideoResolution7 = Auto;
        if (str.equals(iEPVideoResolution7.toString())) {
            return iEPVideoResolution7;
        }
        IEPVideoResolution iEPVideoResolution8 = L_Standard;
        if (str.equals(iEPVideoResolution8.toString())) {
            return iEPVideoResolution8;
        }
        IEPVideoResolution iEPVideoResolution9 = H_High;
        if (str.equals(iEPVideoResolution9.toString())) {
            return iEPVideoResolution9;
        }
        IEPVideoResolution iEPVideoResolution10 = TwoK;
        if (str.equals(iEPVideoResolution10.toString())) {
            return iEPVideoResolution10;
        }
        IEPVideoResolution iEPVideoResolution11 = ExtremelyHigh_50F;
        if (str.equals(iEPVideoResolution11.toString())) {
            return iEPVideoResolution11;
        }
        IEPVideoResolution iEPVideoResolution12 = TwoK_50F;
        if (str.equals(iEPVideoResolution12.toString())) {
            return iEPVideoResolution12;
        }
        IEPVideoResolution iEPVideoResolution13 = FourK_50F;
        if (str.equals(iEPVideoResolution13.toString())) {
            return iEPVideoResolution13;
        }
        IEPVideoResolution iEPVideoResolution14 = ExtremelyHigh_60F;
        if (str.equals(iEPVideoResolution14.toString())) {
            return iEPVideoResolution14;
        }
        IEPVideoResolution iEPVideoResolution15 = TwoK_60F;
        if (str.equals(iEPVideoResolution15.toString())) {
            return iEPVideoResolution15;
        }
        IEPVideoResolution iEPVideoResolution16 = FourK_60F;
        if (str.equals(iEPVideoResolution16.toString())) {
            return iEPVideoResolution16;
        }
        IEPVideoResolution iEPVideoResolution17 = ExtremelyHigh_120F;
        if (str.equals(iEPVideoResolution17.toString())) {
            return iEPVideoResolution17;
        }
        IEPVideoResolution iEPVideoResolution18 = TwoK_120F;
        if (str.equals(iEPVideoResolution18.toString())) {
            return iEPVideoResolution18;
        }
        IEPVideoResolution iEPVideoResolution19 = FourK_120F;
        if (str.equals(iEPVideoResolution19.toString())) {
            return iEPVideoResolution19;
        }
        return Undefine;
    }

    IEPVideoResolution(String str, String str2) {
        this.resolution = str;
        this.audioQuality = str2;
    }
}
