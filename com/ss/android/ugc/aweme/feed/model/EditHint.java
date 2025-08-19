package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes30.dex */
public class EditHint implements Serializable, Parcelable {
    public static final Parcelable.Creator<EditHint> CREATOR = new C445510HSg(EditHint.class);

    @SerializedName("hint")
    public String hint;

    @SerializedName("language")
    public String language;

    @SerializedName("weight")
    public int weight;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.language);
        parcel.writeString(this.hint);
        parcel.writeInt(this.weight);
    }

    public EditHint() {
    }

    public String getHint() {
        return this.hint;
    }

    public String getLanguage() {
        return this.language;
    }

    public int getWeight() {
        return this.weight;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditHint{language='");
        sb.append(this.language);
        sb.append('\'');
        sb.append(", hint='");
        sb.append(this.hint);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setHint(String str) {
        this.hint = str;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public void setWeight(int i) {
        this.weight = i;
    }

    public EditHint(Parcel parcel) {
        this.language = parcel.readString();
        this.hint = parcel.readString();
        this.weight = parcel.readInt();
    }
}
