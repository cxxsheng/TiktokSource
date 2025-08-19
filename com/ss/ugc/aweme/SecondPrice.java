package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SecondPrice implements Serializable, Parcelable {
    public static final Parcelable.Creator<SecondPrice> CREATOR = new C445510HSg(SecondPrice.class);
    public final String long_text;

    public final SecondPrice copy(String str) {
        return new SecondPrice(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SecondPrice) && Intrinsics.areEqual(this.long_text, ((SecondPrice) obj).long_text);
    }

    public int hashCode() {
        String str = this.long_text;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SecondPrice(long_text=");
        sb.append(this.long_text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.long_text);
    }

    public final String getLong_text() {
        return this.long_text;
    }

    public SecondPrice() {
        this((String) null);
    }

    public SecondPrice(String str) {
        this.long_text = str;
    }

    public SecondPrice(Parcel parcel) {
        this((String) null);
        this.long_text = parcel.readString();
    }
}
