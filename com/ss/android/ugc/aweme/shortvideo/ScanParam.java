package com.ss.android.ugc.aweme.shortvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.external.ui.ShootScanConfig;
import com.ss.android.ugc.aweme.shortvideo.ScanParam;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanParam implements Parcelable {
    public static final Parcelable.Creator<ScanParam> CREATOR = new Parcelable.Creator<ScanParam>() { // from class: X.0RLp
        @Override // android.os.Parcelable.Creator
        public final ScanParam[] newArray(int i) {
            return new ScanParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ScanParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ScanParam();
        }
    };
    public boolean a;
    public String c;
    public String j;
    public String k;
    public String l;
    public String b = "";
    public String d = "";
    public boolean e = true;
    public boolean f = true;
    public boolean g = true;
    public boolean h = true;
    public boolean i = true;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final void LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    @JvmStatic
    public static final ScanParam LIZ(ShootScanConfig scanConfig) {
        Intrinsics.checkNotNullParameter(scanConfig, "scanConfig");
        ScanParam scanParam = new ScanParam();
        scanParam.a = scanConfig.getEnterScan();
        scanParam.LIZIZ(scanConfig.getEnterScanFrom());
        scanParam.c = scanConfig.getEnterFrom();
        scanParam.e = scanConfig.getEnableObject();
        scanParam.f = scanConfig.getEnableArImage();
        scanParam.g = scanConfig.getEnablePublish();
        scanParam.h = scanConfig.getEnableAlbum();
        scanParam.i = scanConfig.getEnableBackMain();
        scanParam.j = scanConfig.getExtra();
        scanParam.l = scanConfig.getLandingTab();
        return scanParam;
    }
}
