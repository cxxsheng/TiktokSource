package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.intentdata;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.intentdata.OldIntentData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class OldIntentData implements Parcelable {
    public static final Parcelable.Creator<OldIntentData> CREATOR = new Parcelable.Creator<OldIntentData>() { // from class: X.0Fm8
        @Override // android.os.Parcelable.Creator
        public final OldIntentData[] newArray(int i) {
            return new OldIntentData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final OldIntentData createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Long lValueOf;
            Long lValueOf2;
            Long lValueOf3;
            Integer numValueOf2;
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Integer numValueOf3;
            boolean z3;
            Boolean boolValueOf3;
            Integer numValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf4 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf2 = null;
            } else {
                lValueOf2 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf3 = null;
            } else {
                lValueOf3 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            boolean z4 = true;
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
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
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
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z4 = false;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            return new OldIntentData(numValueOf, lValueOf, lValueOf2, lValueOf3, numValueOf2, boolValueOf, boolValueOf2, numValueOf3, boolValueOf3, numValueOf4, string, boolValueOf4);
        }
    };
    public final Integer a;
    public final Long b;
    public final Long c;
    public final Long d;
    public final Integer e;
    public final Boolean f;
    public final Boolean g;
    public final Integer h;
    public final Boolean i;
    public final Integer j;
    public final String k;
    public final Boolean l;

    public OldIntentData() {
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
        if (!(obj instanceof OldIntentData)) {
            return false;
        }
        OldIntentData oldIntentData = (OldIntentData) obj;
        return Intrinsics.areEqual(this.a, oldIntentData.a) && Intrinsics.areEqual(this.b, oldIntentData.b) && Intrinsics.areEqual(this.c, oldIntentData.c) && Intrinsics.areEqual(this.d, oldIntentData.d) && Intrinsics.areEqual(this.e, oldIntentData.e) && Intrinsics.areEqual(this.f, oldIntentData.f) && Intrinsics.areEqual(this.g, oldIntentData.g) && Intrinsics.areEqual(this.h, oldIntentData.h) && Intrinsics.areEqual(this.i, oldIntentData.i) && Intrinsics.areEqual(this.j, oldIntentData.j) && Intrinsics.areEqual(this.k, oldIntentData.k) && Intrinsics.areEqual(this.l, oldIntentData.l);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.d;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.f;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.g;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num3 = this.h;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool3 = this.i;
        int iHashCode9 = (iHashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num4 = this.j;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.k;
        int iHashCode11 = (iHashCode10 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool4 = this.l;
        return iHashCode11 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        return "OldIntentData(isFromDraft=" + this.a + ", draftStartEditDuration=" + this.b + ", draftModifyTime=" + this.c + ", draftFileSize=" + this.d + ", draftToEditFrom=" + this.e + ", isFromOtherPlatform=" + this.f + ", isSessionEndTogether=" + this.g + ", stickPointType=" + this.h + ", isFromLive=" + this.i + ", friendLabel=" + this.j + ", performancePrePage=" + this.k + ", isFromSysShare=" + this.l + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.a;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Long l = this.b;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Long l2 = this.c;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        Long l3 = this.d;
        if (l3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l3.longValue());
        }
        Integer num2 = this.e;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Boolean bool = this.f;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.g;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Integer num3 = this.h;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Boolean bool3 = this.i;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Integer num4 = this.j;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        dest.writeString(this.k);
        Boolean bool4 = this.l;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
    }

    public final Integer LIZIZ() {
        return this.j;
    }

    public final String LIZJ() {
        return this.k;
    }

    public /* synthetic */ OldIntentData(int i) {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public static OldIntentData LIZ(OldIntentData oldIntentData, String str) {
        return new OldIntentData(oldIntentData.a, oldIntentData.b, oldIntentData.c, oldIntentData.d, oldIntentData.e, oldIntentData.f, oldIntentData.g, oldIntentData.h, oldIntentData.i, oldIntentData.j, str, oldIntentData.l);
    }

    public OldIntentData(Integer num, Long l, Long l2, Long l3, Integer num2, Boolean bool, Boolean bool2, Integer num3, Boolean bool3, Integer num4, String str, Boolean bool4) {
        this.a = num;
        this.b = l;
        this.c = l2;
        this.d = l3;
        this.e = num2;
        this.f = bool;
        this.g = bool2;
        this.h = num3;
        this.i = bool3;
        this.j = num4;
        this.k = str;
        this.l = bool4;
    }
}
