package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BubbleInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<BubbleInfo> CREATOR = new C445510HSg(BubbleInfo.class);

    @SerializedName("position")
    public final Integer position;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("task_key")
    public final String taskKey;

    @SerializedName("text")
    public final String text;

    public final BubbleInfo copy(String str, String str2, Integer num, String str3) {
        return new BubbleInfo(str, str2, num, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleInfo)) {
            return false;
        }
        BubbleInfo bubbleInfo = (BubbleInfo) obj;
        return Intrinsics.areEqual(this.text, bubbleInfo.text) && Intrinsics.areEqual(this.schema, bubbleInfo.schema) && Intrinsics.areEqual(this.position, bubbleInfo.position) && Intrinsics.areEqual(this.taskKey, bubbleInfo.taskKey);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.position;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.taskKey;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleInfo(text=");
        sb.append(this.text);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", position=");
        sb.append(this.position);
        sb.append(", taskKey=");
        sb.append(this.taskKey);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.schema);
        if (this.position == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.position.intValue());
        }
        parcel.writeString(this.taskKey);
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public final String getText() {
        return this.text;
    }

    public BubbleInfo() {
        this(null, null, 1, null);
    }

    public BubbleInfo(Parcel parcel) {
        Integer numValueOf;
        this(null, null, 1, null);
        this.text = parcel.readString();
        this.schema = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.position = numValueOf;
        this.taskKey = parcel.readString();
    }

    public BubbleInfo(String str, String str2, Integer num, String str3) {
        this.text = str;
        this.schema = str2;
        this.position = num;
        this.taskKey = str3;
    }
}
