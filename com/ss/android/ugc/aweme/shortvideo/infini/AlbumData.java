package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.AlbumData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AlbumData implements Parcelable, Serializable {
    public static final Parcelable.Creator<AlbumData> CREATOR = new Parcelable.Creator<AlbumData>() { // from class: X.0TeO
        @Override // android.os.Parcelable.Creator
        public final AlbumData[] newArray(int i) {
            return new AlbumData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AlbumData createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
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
            return new AlbumData(boolValueOf);
        }
    };

    @CCG(draftName = "isCategoryTagRecommended", owner = "duandi")
    public Boolean isCategoryTagRecommended;

    public final AlbumData copy(Boolean bool) {
        return new AlbumData(bool);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AlbumData) && Intrinsics.areEqual(this.isCategoryTagRecommended, ((AlbumData) obj).isCategoryTagRecommended);
    }

    public int hashCode() {
        Boolean bool = this.isCategoryTagRecommended;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumData(isCategoryTagRecommended=");
        sb.append(this.isCategoryTagRecommended);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.isCategoryTagRecommended;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final Boolean isCategoryTagRecommended() {
        return this.isCategoryTagRecommended;
    }

    public AlbumData() {
        this(null);
    }

    public final void setCategoryTagRecommended(Boolean bool) {
        this.isCategoryTagRecommended = bool;
    }

    public AlbumData(Boolean bool) {
        this.isCategoryTagRecommended = bool;
    }
}
