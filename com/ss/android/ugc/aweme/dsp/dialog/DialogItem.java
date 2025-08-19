package com.ss.android.ugc.aweme.dsp.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.dsp.dialog.DialogItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class DialogItem implements Parcelable {
    public static final Parcelable.Creator<DialogItem> CREATOR = new Parcelable.Creator<DialogItem>() { // from class: X.0FQq
        @Override // android.os.Parcelable.Creator
        public final DialogItem[] newArray(int i) {
            return new DialogItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DialogItem createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new DialogItem(i, numValueOf, parcel.readString(), parcel.readString());
        }
    };
    public final int a;
    public final Integer b;
    public final String c;
    public final String d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        Integer num = this.b;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.c);
        dest.writeString(this.d);
    }

    public DialogItem(int i, Integer num, String str, String str2) {
        this.a = i;
        this.b = num;
        this.c = str;
        this.d = str2;
    }

    public /* synthetic */ DialogItem(int i, String str, String str2, int i2) {
        this(i, (Integer) null, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2);
    }
}
