package com.ss.android.ugc.aweme.dsp;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class MDPageKey implements Parcelable {
    public static final Parcelable.Creator<MDPageKey> CREATOR = new Parcelable.Creator<MDPageKey>() { // from class: X.14dZ
        @Override // android.os.Parcelable.Creator
        public final MDPageKey[] newArray(int i) {
            return new MDPageKey[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MDPageKey createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            String string = source.readString();
            if (string == null) {
                string = "";
            }
            return new MDPageKey(string);
        }
    };
    public final String a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public MDPageKey(String pageKeyCode) {
        Intrinsics.checkNotNullParameter(pageKeyCode, "pageKeyCode");
        this.a = pageKeyCode;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.MDPageKey");
        if (Intrinsics.areEqual(this.a, ((MDPageKey) obj).a)) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
    }
}
