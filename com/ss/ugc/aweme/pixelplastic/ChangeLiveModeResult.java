package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.pixelplastic.ChangeLiveModeResult;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ChangeLiveModeResult implements Parcelable, Serializable {
    public static final Parcelable.Creator<ChangeLiveModeResult> CREATOR = new Parcelable.Creator<ChangeLiveModeResult>() { // from class: X.0QPx
        @Override // android.os.Parcelable.Creator
        public final ChangeLiveModeResult[] newArray(int i) {
            return new ChangeLiveModeResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ChangeLiveModeResult createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new ChangeLiveModeResult(z, parcel.readString());
        }
    };
    public final boolean success;
    public final String toastMsg;

    public final ChangeLiveModeResult copy(boolean z, String str) {
        return new ChangeLiveModeResult(z, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChangeLiveModeResult)) {
            return false;
        }
        ChangeLiveModeResult changeLiveModeResult = (ChangeLiveModeResult) obj;
        return this.success == changeLiveModeResult.success && Intrinsics.areEqual(this.toastMsg, changeLiveModeResult.toastMsg);
    }

    public int hashCode() {
        int i = (this.success ? 1231 : 1237) * 31;
        String str = this.toastMsg;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChangeLiveModeResult(success=");
        sb.append(this.success);
        sb.append(", toastMsg=");
        sb.append(this.toastMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.success ? 1 : 0);
        dest.writeString(this.toastMsg);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getToastMsg() {
        return this.toastMsg;
    }

    public ChangeLiveModeResult() {
        this(true, null);
    }

    public ChangeLiveModeResult(boolean z, String str) {
        this.success = z;
        this.toastMsg = str;
    }
}
