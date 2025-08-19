package com.ss.android.ugc.aweme.shortvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.DuetSwitchMainContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DuetSwitchMainContext implements Parcelable {
    public static final Parcelable.Creator<DuetSwitchMainContext> CREATOR = new Parcelable.Creator<DuetSwitchMainContext>() { // from class: X.0R9U
        @Override // android.os.Parcelable.Creator
        public final DuetSwitchMainContext[] newArray(int i) {
            return new DuetSwitchMainContext[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DuetSwitchMainContext createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            DuetContext duetContext = (DuetContext) parcel.readParcelable(DuetSwitchMainContext.class.getClassLoader());
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            return new DuetSwitchMainContext(z, duetContext, z2);
        }
    };
    public final boolean a;
    public final DuetContext b;
    public final boolean c;

    public DuetSwitchMainContext() {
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
        if (!(obj instanceof DuetSwitchMainContext)) {
            return false;
        }
        DuetSwitchMainContext duetSwitchMainContext = (DuetSwitchMainContext) obj;
        return this.a == duetSwitchMainContext.a && Intrinsics.areEqual(this.b, duetSwitchMainContext.b) && this.c == duetSwitchMainContext.c;
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        DuetContext duetContext = this.b;
        return ((i + (duetContext == null ? 0 : duetContext.hashCode())) * 31) + (this.c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuetSwitchMainContext(support=");
        sb.append(this.a);
        sb.append(", duetContext=");
        sb.append(this.b);
        sb.append(", defaultMain=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a ? 1 : 0);
        dest.writeParcelable(this.b, i);
        dest.writeInt(this.c ? 1 : 0);
    }

    public /* synthetic */ DuetSwitchMainContext(int i) {
        this(false, null, false);
    }

    public DuetSwitchMainContext(boolean z, DuetContext duetContext, boolean z2) {
        this.a = z;
        this.b = duetContext;
        this.c = z2;
    }
}
