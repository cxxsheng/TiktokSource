package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.RemoteMediaData;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ReeditData implements Parcelable {
    public static final Parcelable.Creator<ReeditData> CREATOR = new Parcelable.Creator<ReeditData>() { // from class: X.0GpM
        @Override // android.os.Parcelable.Creator
        public final ReeditData[] newArray(int i) {
            return new ReeditData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ReeditData createFromParcel(Parcel parcel) {
            boolean z;
            Integer numValueOf;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            UrlModel urlModel = (UrlModel) parcel.readSerializable();
            RemoteMediaData remoteMediaData = (RemoteMediaData) parcel.readSerializable();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            PaymentReeditData paymentReeditData = (PaymentReeditData) parcel.readSerializable();
            int i = parcel.readInt();
            Long lValueOf = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string2 = parcel.readString();
            Serializable serializable = parcel.readSerializable();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            return new ReeditData(string, urlModel, remoteMediaData, z, paymentReeditData, i, numValueOf, string2, serializable, z2, z3, lValueOf, string3, z4, z5);
        }
    };
    public final String a;
    public final UrlModel b;
    public final RemoteMediaData c;
    public final boolean d;
    public final PaymentReeditData e;
    public final int f;
    public final Integer g;
    public final String h;
    public final Serializable i;
    public final boolean j;
    public final boolean k;
    public final Long l;

    /* renamed from: m, reason: collision with root package name */
    public final String f12503m;
    public final boolean n;
    public final boolean o;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeSerializable(this.b);
        dest.writeSerializable(this.c);
        dest.writeInt(this.d ? 1 : 0);
        dest.writeSerializable(this.e);
        dest.writeInt(this.f);
        Integer num = this.g;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.h);
        dest.writeSerializable(this.i);
        dest.writeInt(this.j ? 1 : 0);
        dest.writeInt(this.k ? 1 : 0);
        Long l = this.l;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.f12503m);
        dest.writeInt(this.n ? 1 : 0);
        dest.writeInt(this.o ? 1 : 0);
    }

    public ReeditData(String str, UrlModel urlModel, RemoteMediaData remoteMediaData, boolean z, PaymentReeditData paymentReeditData, int i, Integer num, String str2, Serializable serializable, boolean z2, boolean z3, Long l, String str3, boolean z4, boolean z5) {
        this.a = str;
        this.b = urlModel;
        this.c = remoteMediaData;
        this.d = z;
        this.e = paymentReeditData;
        this.f = i;
        this.g = num;
        this.h = str2;
        this.i = serializable;
        this.j = z2;
        this.k = z3;
        this.l = l;
        this.f12503m = str3;
        this.n = z4;
        this.o = z5;
    }

    public /* synthetic */ ReeditData(String str, UrlModel urlModel, RemoteMediaData remoteMediaData, boolean z, PaymentReeditData paymentReeditData, int i, Integer num, String str2, EditAwemeModel editAwemeModel, boolean z2, boolean z3, Long l, String str3, boolean z4, boolean z5, int i2) {
        this(str, urlModel, remoteMediaData, z, (i2 & 16) != 0 ? null : paymentReeditData, i, (i2 & 64) != 0 ? null : num, (i2 & 128) != 0 ? null : str2, (i2 & 256) != 0 ? null : editAwemeModel, z2, z3, (i2 & 2048) != 0 ? null : l, (i2 & 4096) == 0 ? str3 : null, (i2 & 8192) != 0 ? false : z4, (i2 & 16384) != 0 ? false : z5);
    }
}
