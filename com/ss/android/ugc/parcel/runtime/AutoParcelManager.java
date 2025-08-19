package com.ss.android.ugc.parcel.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes40.dex */
public class AutoParcelManager {
    public static volatile AutoParcelManager LIZ;

    public static AutoParcelManager getInstance() {
        if (LIZ != null) {
            return LIZ;
        }
        synchronized (AutoParcelManager.class) {
            if (LIZ != null) {
                return LIZ;
            }
            LIZ = new AutoParcelManager();
            return LIZ;
        }
    }

    public final Object LIZIZ(Parcel parcel) {
        return parcel.readValue(getClass().getClassLoader());
    }

    public static boolean LIZ(Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        if (parcel.readInt() < 0) {
            return false;
        }
        parcel.setDataPosition(iDataPosition);
        return true;
    }

    public byte[] parcel(Object obj) {
        if (obj instanceof Parcelable) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeParcelable((Parcelable) obj, 0);
                return parcelObtain.marshall();
            } finally {
                parcelObtain.recycle();
            }
        }
        throw new IllegalArgumentException("the data must be parcelable");
    }

    public <T> T unparcel(byte[] bArr, Class<T> cls) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return (T) parcelObtain.readParcelable(cls.getClassLoader());
        } finally {
            parcelObtain.recycle();
        }
    }

    public static void LIZJ(Object obj, int i, Parcel parcel) {
        if (obj instanceof Parcelable[]) {
            parcel.writeParcelableArray((Parcelable[]) obj, i);
        } else {
            parcel.writeValue(obj);
        }
    }
}
