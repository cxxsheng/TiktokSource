package com.ss.android.ugc.aweme.aigc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.AILivePhotoLocalRequestParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AILivePhotoLocalRequestParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<AILivePhotoLocalRequestParams> CREATOR = new Parcelable.Creator<AILivePhotoLocalRequestParams>() { // from class: X.0GI8
        @Override // android.os.Parcelable.Creator
        public final AILivePhotoLocalRequestParams[] newArray(int i) {
            return new AILivePhotoLocalRequestParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AILivePhotoLocalRequestParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AILivePhotoLocalRequestParams(parcel.readString());
        }
    };
    public final String regenerateLastTaskId;

    public final AILivePhotoLocalRequestParams copy(String str) {
        return new AILivePhotoLocalRequestParams(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AILivePhotoLocalRequestParams) && Intrinsics.areEqual(this.regenerateLastTaskId, ((AILivePhotoLocalRequestParams) obj).regenerateLastTaskId);
    }

    public int hashCode() {
        String str = this.regenerateLastTaskId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AILivePhotoLocalRequestParams(regenerateLastTaskId=");
        sb.append(this.regenerateLastTaskId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.regenerateLastTaskId);
    }

    public final String getRegenerateLastTaskId() {
        return this.regenerateLastTaskId;
    }

    public AILivePhotoLocalRequestParams() {
        this(null);
    }

    public AILivePhotoLocalRequestParams(String str) {
        this.regenerateLastTaskId = str;
    }
}
