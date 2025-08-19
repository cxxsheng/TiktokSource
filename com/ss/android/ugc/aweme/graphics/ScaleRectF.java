package com.ss.android.ugc.aweme.graphics;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.graphics.ScaleRectF;

/* loaded from: classes10.dex */
public class ScaleRectF extends RectF {
    public static final Parcelable.Creator<ScaleRectF> CREATOR = new Parcelable.Creator<ScaleRectF>() { // from class: X.0SZA
        @Override // android.os.Parcelable.Creator
        public final ScaleRectF[] newArray(int i) {
            return new ScaleRectF[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ScaleRectF createFromParcel(Parcel parcel) {
            ScaleRectF scaleRectF = new ScaleRectF();
            scaleRectF.readFromParcel(parcel);
            return scaleRectF;
        }
    };
    public float a;

    public ScaleRectF() {
    }

    @Override // android.graphics.RectF
    public final int hashCode() {
        int iFloatToIntBits;
        int iHashCode = super.hashCode() * 31;
        if (((RectF) this).bottom != 0.0f) {
            iFloatToIntBits = Float.floatToIntBits(this.a);
        } else {
            iFloatToIntBits = 0;
        }
        return iHashCode + iFloatToIntBits;
    }

    @Override // android.graphics.RectF
    public final void readFromParcel(Parcel parcel) {
        super.readFromParcel(parcel);
        this.a = parcel.readFloat();
    }

    @Override // android.graphics.RectF
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ScaleRectF) && super.equals(obj) && Float.compare(((ScaleRectF) obj).a, this.a) == 0) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.RectF, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.a);
    }

    @Override // android.graphics.RectF
    public final boolean contains(float f, float f2) {
        float f3 = ((RectF) this).left;
        float f4 = ((RectF) this).right;
        if (f3 < f4) {
            float f5 = ((RectF) this).top;
            float f6 = ((RectF) this).bottom;
            if (f5 < f6 && f >= f3 && f <= f4 && f2 >= f5 && f2 <= f6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public ScaleRectF(float f, float f2, float f3, float f4, float f5) {
        super(f, f2, f3, f4);
        this.a = f5;
    }
}
