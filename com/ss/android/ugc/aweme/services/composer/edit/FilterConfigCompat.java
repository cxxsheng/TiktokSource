package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.filter.FilterConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class FilterConfigCompat extends FilterConfig {
    public static final Parcelable.Creator<FilterConfigCompat> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<FilterConfigCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FilterConfigCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FilterConfigCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FilterConfigCompat[] newArray(int i) {
            return new FilterConfigCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.filter.FilterConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public FilterConfigCompat() {
        super("", null);
    }
}
