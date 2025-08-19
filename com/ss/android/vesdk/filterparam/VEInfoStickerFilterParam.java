package com.ss.android.vesdk.filterparam;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.filterparam.VEInfoStickerFilterParam;
import java.util.Arrays;

/* loaded from: classes30.dex */
public class VEInfoStickerFilterParam extends VEBaseFilterParam {
    public static final Parcelable.Creator<VEInfoStickerFilterParam> CREATOR = new Parcelable.Creator<VEInfoStickerFilterParam>() { // from class: X.0vhu
        @Override // android.os.Parcelable.Creator
        public final VEInfoStickerFilterParam[] newArray(int i) {
            return new VEInfoStickerFilterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEInfoStickerFilterParam createFromParcel(Parcel parcel) {
            return new VEInfoStickerFilterParam(parcel);
        }
    };
    public final String a;
    public final String[] b;
    public final boolean c;
    public final float d;
    public final float e;
    public final float f;
    public final int g;
    public final int h;
    public final float i;
    public final float j;
    public final int k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f14113m;
    public final VEStickerAnimationParam n;

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static class VEStickerAnimationParam implements Parcelable {
        public static final Parcelable.Creator<VEStickerAnimationParam> CREATOR = new Parcelable.Creator<VEStickerAnimationParam>() { // from class: X.0vhv
            @Override // android.os.Parcelable.Creator
            public final VEInfoStickerFilterParam.VEStickerAnimationParam[] newArray(int i) {
                return new VEInfoStickerFilterParam.VEStickerAnimationParam[i];
            }

            @Override // android.os.Parcelable.Creator
            public final VEInfoStickerFilterParam.VEStickerAnimationParam createFromParcel(Parcel parcel) {
                return new VEInfoStickerFilterParam.VEStickerAnimationParam(parcel);
            }
        };
        public final boolean a;
        public final String b;
        public final int c;
        public final int d;
        public final int e;
        public final String f;
        public final int g;
        public final String h;
        public final int i;
        public final String j;
        public final String k;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public VEStickerAnimationParam() {
            this.b = "";
            this.f = "";
            this.h = "";
            this.j = "";
            this.k = "";
        }

        public VEStickerAnimationParam(Parcel parcel) {
            boolean z;
            this.b = "";
            this.f = "";
            this.h = "";
            this.j = "";
            this.k = "";
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.a = z;
            this.b = parcel.readString();
            this.c = parcel.readInt();
            this.d = parcel.readInt();
            this.e = parcel.readInt();
            this.f = parcel.readString();
            this.g = parcel.readInt();
            this.h = parcel.readString();
            this.i = parcel.readInt();
            this.j = parcel.readString();
            this.k = parcel.readString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
            parcel.writeString(this.b);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e);
            parcel.writeString(this.f);
            parcel.writeInt(this.g);
            parcel.writeString(this.h);
            parcel.writeInt(this.i);
            parcel.writeString(this.j);
            parcel.writeString(this.k);
        }
    }

    public VEInfoStickerFilterParam() {
        this.a = "";
        this.i = 1.0f;
        this.j = 1.0f;
        this.filterName = "info sticker";
        this.filterType = 9;
        this.filterDurationType = 1;
        this.a = "";
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEInfoStickerFilterParam{resPath='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", param=");
        sb.append(Arrays.toString(this.b));
        sb.append(", useRichText=");
        sb.append(this.c);
        sb.append(", offsetX=");
        sb.append(this.d);
        sb.append(", offsetY=");
        sb.append(this.e);
        sb.append(", degree=");
        sb.append(this.f);
        sb.append(", startTime=");
        sb.append(this.g);
        sb.append(", endTime=");
        sb.append(this.h);
        sb.append(", scale=");
        sb.append(this.i);
        sb.append(", alpha=");
        sb.append(this.j);
        sb.append(", layer=");
        sb.append(this.k);
        sb.append(", flipX=");
        sb.append(this.l);
        sb.append(", flipY=");
        sb.append(this.f14113m);
        sb.append(", animationParam=");
        sb.append(this.n);
        sb.append(", filterType=");
        sb.append(this.filterType);
        sb.append(", filterName='");
        sb.append(this.filterName);
        sb.append('\'');
        sb.append(", filterDurationType=");
        sb.append(this.filterDurationType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VEInfoStickerFilterParam(Parcel parcel) {
        boolean z;
        boolean z2;
        super(parcel);
        this.a = "";
        this.i = 1.0f;
        this.j = 1.0f;
        this.a = parcel.readString();
        this.b = parcel.createStringArray();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        this.d = parcel.readFloat();
        this.e = parcel.readFloat();
        this.f = parcel.readFloat();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        this.i = parcel.readFloat();
        this.j = parcel.readFloat();
        this.k = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        this.f14113m = parcel.readByte() != 0;
        this.n = (VEStickerAnimationParam) parcel.readParcelable(VEStickerAnimationParam.class.getClassLoader());
    }

    @Override // com.ss.android.vesdk.filterparam.VEBaseFilterParam, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.a);
        parcel.writeStringArray(this.b);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.d);
        parcel.writeFloat(this.e);
        parcel.writeFloat(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        parcel.writeFloat(this.i);
        parcel.writeFloat(this.j);
        parcel.writeInt(this.k);
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f14113m ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.n, i);
    }
}
