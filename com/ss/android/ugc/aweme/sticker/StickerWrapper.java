package com.ss.android.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;

/* loaded from: classes9.dex */
public class StickerWrapper implements Parcelable {
    public static final Parcelable.Creator<StickerWrapper> CREATOR = new Parcelable.Creator<StickerWrapper>() { // from class: X.0RUh
        @Override // android.os.Parcelable.Creator
        public final StickerWrapper[] newArray(int i) {
            return new StickerWrapper[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StickerWrapper createFromParcel(Parcel parcel) {
            return new StickerWrapper(parcel);
        }
    };
    public Effect a;
    public final String b;
    public int c;
    public final boolean d;
    public int e;
    public final boolean f;
    public final boolean g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public StickerWrapper() {
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.a.equals(((StickerWrapper) obj).a);
        }
        return false;
    }

    public StickerWrapper(Parcel parcel) {
        boolean z;
        boolean z2;
        this.a = (Effect) parcel.readParcelable(Effect.class.getClassLoader());
        this.b = parcel.readString();
        this.c = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        this.e = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f = z2;
        this.g = parcel.readByte() != 0;
    }

    public static StickerWrapper LIZ(Effect effect, String str) {
        boolean z;
        int i = 1;
        if (effect != null && (FileUtils.LIZJ(effect.getUnzipPath()) || effect.getEffectType() != 0)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            i = 3;
        }
        return new StickerWrapper(str, i, effect);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.e);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
    }

    public StickerWrapper(String str, int i, Effect effect) {
        this.a = effect;
        this.b = str;
        this.c = i;
    }
}
