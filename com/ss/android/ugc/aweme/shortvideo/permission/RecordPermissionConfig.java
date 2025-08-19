package com.ss.android.ugc.aweme.shortvideo.permission;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.permission.RecordPermissionConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordPermissionConfig implements Parcelable {
    public static final Parcelable.Creator<RecordPermissionConfig> CREATOR = new Parcelable.Creator<RecordPermissionConfig>() { // from class: X.0QlA
        @Override // android.os.Parcelable.Creator
        public final RecordPermissionConfig[] newArray(int i) {
            return new RecordPermissionConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RecordPermissionConfig createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            boolean z3;
            Boolean boolValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z4 = true;
            Boolean boolValueOf4 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z4 = false;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            return new RecordPermissionConfig(boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4);
        }
    };
    public Boolean a;
    public Boolean b;
    public Boolean c;
    public Boolean d;
    public int e;

    public RecordPermissionConfig() {
        this(0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordPermissionConfig)) {
            return false;
        }
        RecordPermissionConfig recordPermissionConfig = (RecordPermissionConfig) obj;
        return Intrinsics.areEqual(this.a, recordPermissionConfig.a) && Intrinsics.areEqual(this.b, recordPermissionConfig.b) && Intrinsics.areEqual(this.c, recordPermissionConfig.c) && Intrinsics.areEqual(this.d, recordPermissionConfig.d);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.c;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.d;
        return iHashCode3 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordPermissionConfig(enableCamera=");
        sb.append(this.a);
        sb.append(", enableAudio=");
        sb.append(this.b);
        sb.append(", enableStorage=");
        sb.append(this.c);
        sb.append(", hasRequested=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.a;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.b;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.c;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.d;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RecordPermissionConfig(int i) {
        Boolean bool = Boolean.FALSE;
        this(bool, bool, bool, bool);
    }

    public RecordPermissionConfig(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.a = bool;
        this.b = bool2;
        this.c = bool3;
        this.d = bool4;
        this.e = -1;
    }
}
