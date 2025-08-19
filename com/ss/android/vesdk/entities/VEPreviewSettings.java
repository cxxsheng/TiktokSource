package com.ss.android.vesdk.entities;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.vesdk.VEPreviewRadio;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.entities.VEPreviewSettings;

/* loaded from: classes30.dex */
public class VEPreviewSettings implements Parcelable {
    public static final Parcelable.Creator<VEPreviewSettings> CREATOR = new Parcelable.Creator<VEPreviewSettings>() { // from class: X.0vrP
        @Override // android.os.Parcelable.Creator
        public final VEPreviewSettings[] newArray(int i) {
            return new VEPreviewSettings[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEPreviewSettings createFromParcel(Parcel parcel) {
            return new VEPreviewSettings(parcel);
        }
    };
    public int a;
    public int b;
    public VEPreviewFitMode c;
    public int d;
    public int e;
    public int f;
    public long g;
    public float h;
    public VEPreviewRadio i;
    public VESize j;
    public VESize k;
    public VESize l;

    /* renamed from: m, reason: collision with root package name */
    public VESize f14111m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final float q;
    public final float r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public VEPreviewEffect f14112t;
    public float u;

    public enum VEPreviewEffect {
        NONE,
        GAUSSIAN_BLUR
    }

    public enum VEPreviewFitMode {
        SCALE_MODE_CENTER_CROP,
        SCALE_MODE_CENTER_INSIDE,
        SCALE_MODE_FIT_FULL,
        SCALE_MODE_USER_DEF
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static final class Builder {
        public final VEPreviewSettings LIZ;

        public VEPreviewSettings build() {
            return this.LIZ;
        }

        public Builder() {
            this.LIZ = new VEPreviewSettings(0);
        }

        public Builder(VEPreviewSettings vEPreviewSettings) {
            this.LIZ = vEPreviewSettings;
        }

        public Builder setFitMode(VEPreviewFitMode vEPreviewFitMode) {
            this.LIZ.c = vEPreviewFitMode;
            return this;
        }
    }

    public VEPreviewSettings() {
        this.c = VEPreviewFitMode.SCALE_MODE_CENTER_INSIDE;
        this.i = VEPreviewRadio.RADIO_9_16;
        this.j = new VESize(0, 0);
        this.k = new VESize(0, 0);
        this.l = new VESize(0, 0);
        this.f14111m = new VESize(0, 0);
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = 1.0f;
        this.r = 1.0f;
        this.f14112t = VEPreviewEffect.NONE;
        this.u = 0.0f;
    }

    public /* synthetic */ VEPreviewSettings(int i) {
        this();
    }

    public VEPreviewSettings(Parcel parcel) {
        VEPreviewFitMode vEPreviewFitMode;
        this.c = VEPreviewFitMode.SCALE_MODE_CENTER_INSIDE;
        this.i = VEPreviewRadio.RADIO_9_16;
        this.j = new VESize(0, 0);
        this.k = new VESize(0, 0);
        this.l = new VESize(0, 0);
        this.f14111m = new VESize(0, 0);
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = 1.0f;
        this.r = 1.0f;
        this.f14112t = VEPreviewEffect.NONE;
        this.u = 0.0f;
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        int i = parcel.readInt();
        if (i == -1) {
            vEPreviewFitMode = null;
        } else {
            vEPreviewFitMode = VEPreviewFitMode.values()[i];
        }
        this.c = vEPreviewFitMode;
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.h = parcel.readFloat();
        int i2 = parcel.readInt();
        this.i = i2 != -1 ? VEPreviewRadio.values()[i2] : null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iOrdinal;
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        VEPreviewFitMode vEPreviewFitMode = this.c;
        int iOrdinal2 = -1;
        if (vEPreviewFitMode == null) {
            iOrdinal = -1;
        } else {
            iOrdinal = vEPreviewFitMode.ordinal();
        }
        parcel.writeInt(iOrdinal);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeLong(this.g);
        parcel.writeFloat(this.h);
        VEPreviewRadio vEPreviewRadio = this.i;
        if (vEPreviewRadio != null) {
            iOrdinal2 = vEPreviewRadio.ordinal();
        }
        parcel.writeInt(iOrdinal2);
    }
}
