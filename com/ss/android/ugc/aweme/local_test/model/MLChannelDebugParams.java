package com.ss.android.ugc.aweme.local_test.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MLChannelDebugParams implements Parcelable {
    public static final Parcelable.Creator<MLChannelDebugParams> CREATOR = new Creator();

    @SerializedName("aweme_list")
    public final List<String> awemeList;

    public static final class Creator implements Parcelable.Creator<MLChannelDebugParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MLChannelDebugParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MLChannelDebugParams(parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MLChannelDebugParams[] newArray(int i) {
            return new MLChannelDebugParams[i];
        }
    }

    public final MLChannelDebugParams copy(List<String> list) {
        return new MLChannelDebugParams(list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MLChannelDebugParams) && Intrinsics.areEqual(this.awemeList, ((MLChannelDebugParams) obj).awemeList);
    }

    public int hashCode() {
        List<String> list = this.awemeList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MLChannelDebugParams(awemeList=");
        sb.append(this.awemeList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.awemeList);
    }

    public final List<String> getAwemeList() {
        return this.awemeList;
    }

    public MLChannelDebugParams() {
        this(null);
    }

    public MLChannelDebugParams(List<String> list) {
        this.awemeList = list;
    }
}
