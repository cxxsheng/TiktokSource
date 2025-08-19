package com.ss.android.ugc.aweme.comment.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RiskRemindInfo implements Parcelable {
    public static final Parcelable.Creator<RiskRemindInfo> CREATOR = new Creator();

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    public final RiskRemindInfo copy(String str) {
        return new RiskRemindInfo(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RiskRemindInfo) && Intrinsics.areEqual(this.content, ((RiskRemindInfo) obj).content);
    }

    public int hashCode() {
        String str = this.content;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RiskRemindInfo(content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.content);
    }

    public final String getContent() {
        return this.content;
    }

    public static final class Creator implements Parcelable.Creator<RiskRemindInfo> {
        @Override // android.os.Parcelable.Creator
        public final RiskRemindInfo[] newArray(int i) {
            return new RiskRemindInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RiskRemindInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RiskRemindInfo(parcel.readString());
        }
    }

    public RiskRemindInfo(String str) {
        this.content = str;
    }
}
