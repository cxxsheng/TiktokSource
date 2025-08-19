package com.ss.android.ugc.aweme.aicreation.lora;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationLoraImageCheckResult implements Parcelable {
    public static final Parcelable.Creator<AICreationLoraImageCheckResult> CREATOR = new Parcelable.Creator<AICreationLoraImageCheckResult>() { // from class: X.0GJ9
        @Override // android.os.Parcelable.Creator
        public final AICreationLoraImageCheckResult[] newArray(int i) {
            return new AICreationLoraImageCheckResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationLoraImageCheckResult createFromParcel(Parcel parcel) {
            boolean z;
            AICreationLoraImageCheckResult.BBox bBoxCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            int i = parcel.readInt();
            String string2 = parcel.readString();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            double d = parcel.readDouble();
            if (parcel.readInt() == 0) {
                bBoxCreateFromParcel = null;
            } else {
                bBoxCreateFromParcel = AICreationLoraImageCheckResult.BBox.CREATOR.createFromParcel(parcel);
            }
            return new AICreationLoraImageCheckResult(z, string, i, string2, i2, i3, d, bBoxCreateFromParcel, parcel.readString());
        }
    };
    public final boolean a;
    public final String b;
    public final int c;
    public String d;
    public final int e;
    public final int f;
    public final double g;
    public final BBox h;
    public String i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationLoraImageCheckResult)) {
            return false;
        }
        AICreationLoraImageCheckResult aICreationLoraImageCheckResult = (AICreationLoraImageCheckResult) obj;
        return this.a == aICreationLoraImageCheckResult.a && Intrinsics.areEqual(this.b, aICreationLoraImageCheckResult.b) && this.c == aICreationLoraImageCheckResult.c && Intrinsics.areEqual(this.d, aICreationLoraImageCheckResult.d) && this.e == aICreationLoraImageCheckResult.e && this.f == aICreationLoraImageCheckResult.f && Double.compare(this.g, aICreationLoraImageCheckResult.g) == 0 && Intrinsics.areEqual(this.h, aICreationLoraImageCheckResult.h) && Intrinsics.areEqual(this.i, aICreationLoraImageCheckResult.i);
    }

    public final int hashCode() {
        int iHashCode = (((((((((((this.a ? 1231 : 1237) * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode()) * 31) + this.e) * 31) + this.f) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.g);
        int i = (iHashCode + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        BBox bBox = this.h;
        int iHashCode2 = (i + (bBox == null ? 0 : bBox.hashCode())) * 31;
        String str = this.i;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationLoraImageCheckResult(invalid=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", trackId=");
        sb.append(this.c);
        sb.append(", path=");
        sb.append(this.d);
        sb.append(", gender=");
        sb.append(this.e);
        sb.append(", age=");
        sb.append(this.f);
        sb.append(", faceAngle=");
        sb.append(this.g);
        sb.append(", bbox=");
        sb.append(this.h);
        sb.append(", uri=");
        sb.append(this.i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a ? 1 : 0);
        dest.writeString(this.b);
        dest.writeInt(this.c);
        dest.writeString(this.d);
        dest.writeInt(this.e);
        dest.writeInt(this.f);
        dest.writeDouble(this.g);
        BBox bBox = this.h;
        if (bBox == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            bBox.writeToParcel(dest, i);
        }
        dest.writeString(this.i);
    }

    public static AICreationLoraImageCheckResult LIZ(AICreationLoraImageCheckResult aICreationLoraImageCheckResult) {
        int i = aICreationLoraImageCheckResult.c;
        String path = aICreationLoraImageCheckResult.d;
        int i2 = aICreationLoraImageCheckResult.e;
        int i3 = aICreationLoraImageCheckResult.f;
        double d = aICreationLoraImageCheckResult.g;
        BBox bBox = aICreationLoraImageCheckResult.h;
        String str = aICreationLoraImageCheckResult.i;
        Intrinsics.checkNotNullParameter(path, "path");
        return new AICreationLoraImageCheckResult(true, "非同一人", i, path, i2, i3, d, bBox, str);
    }

    public static final class BBox implements Parcelable {
        public static final Parcelable.Creator<BBox> CREATOR = new Parcelable.Creator<BBox>() { // from class: X.0GJ8
            @Override // android.os.Parcelable.Creator
            public final AICreationLoraImageCheckResult.BBox[] newArray(int i) {
                return new AICreationLoraImageCheckResult.BBox[i];
            }

            @Override // android.os.Parcelable.Creator
            public final AICreationLoraImageCheckResult.BBox createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AICreationLoraImageCheckResult.BBox(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
            }
        };
        public final int a;
        public final int b;
        public final int c;
        public final int d;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d)};
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BBox) {
                return CheckNpe.checkEqual(((BBox) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("AICreationLoraImageCheckResult$BBox:%s,%s,%s,%s", LIZ());
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.a);
            dest.writeInt(this.b);
            dest.writeInt(this.c);
            dest.writeInt(this.d);
        }

        public BBox(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }
    }

    public /* synthetic */ AICreationLoraImageCheckResult(boolean z, String str, int i, String str2, int i2, int i3, double d, BBox bBox) {
        this(z, str, i, str2, i2, i3, d, bBox, null);
    }

    public AICreationLoraImageCheckResult(boolean z, String message, int i, String path, int i2, int i3, double d, BBox bBox, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(path, "path");
        this.a = z;
        this.b = message;
        this.c = i;
        this.d = path;
        this.e = i2;
        this.f = i3;
        this.g = d;
        this.h = bBox;
        this.i = str;
    }
}
