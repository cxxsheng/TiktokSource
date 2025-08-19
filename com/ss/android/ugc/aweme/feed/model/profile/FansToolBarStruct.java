package com.ss.android.ugc.aweme.feed.model.profile;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FansToolBarStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<FansToolBarStruct> CREATOR = new C445510HSg(FansToolBarStruct.class);

    @SerializedName("text")
    public String text;

    @SerializedName("type")
    public int type;

    public final FansToolBarStruct copy(String str, int i) {
        return new FansToolBarStruct(str, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FansToolBarStruct)) {
            return false;
        }
        FansToolBarStruct fansToolBarStruct = (FansToolBarStruct) obj;
        return Intrinsics.areEqual(this.text, fansToolBarStruct.text) && this.type == fansToolBarStruct.type;
    }

    public int hashCode() {
        String str = this.text;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansToolBarStruct(text=");
        sb.append(this.text);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeInt(this.type);
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public FansToolBarStruct() {
        this("", 0);
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public FansToolBarStruct(Parcel parcel) {
        this("", 0);
        this.text = parcel.readString();
        this.type = parcel.readInt();
    }

    public FansToolBarStruct(String str, int i) {
        this.text = str;
        this.type = i;
    }
}
