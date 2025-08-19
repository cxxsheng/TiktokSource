package com.ss.android.ugc.aweme.account.shared.writer;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.account.shared.writer.PhoneInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes13.dex */
public final class PhoneInfo implements Parcelable {
    public static final Parcelable.Creator<PhoneInfo> CREATOR = new Parcelable.Creator<PhoneInfo>() { // from class: X.0VEB
        @Override // android.os.Parcelable.Creator
        public final PhoneInfo[] newArray(int i) {
            return new PhoneInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PhoneInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PhoneInfo(parcel.readString(), parcel.readString());
        }
    };
    public final String a;
    public final String b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
    }

    public PhoneInfo() {
        this(null, null);
    }

    public PhoneInfo(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean LIZ(String str, String str2) {
        if (str2 != null && str2.length() != 0 && str.length() == str2.length() && StringsKt__StringsJVMKt.regionMatches$default(str, 0, str2, 0, 3, false, 16, (Object) null) && StringsKt__StringsJVMKt.regionMatches$default(str, str.length() - 2, str2, str2.length() - 2, 2, false, 16, (Object) null)) {
            return true;
        }
        return false;
    }
}
