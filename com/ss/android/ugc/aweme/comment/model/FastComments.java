package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes12.dex */
public class FastComments implements Serializable, Parcelable {
    public static final Parcelable.Creator<FastComments> CREATOR = new C445510HSg(FastComments.class);

    @SerializedName("has_function")
    public boolean hasFunction;

    @SerializedName("max_count")
    public int maxCount;

    @SerializedName("max_words")
    public int maxWords;

    @SerializedName("texts")
    public List<FastCommentText> texts;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.texts);
        parcel.writeInt(this.maxCount);
        parcel.writeInt(this.maxWords);
        parcel.writeByte(this.hasFunction ? (byte) 1 : (byte) 0);
    }

    public FastComments() {
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public int getMaxWords() {
        return this.maxWords;
    }

    public List<FastCommentText> getTexts() {
        return this.texts;
    }

    public boolean isHasFunction() {
        return this.hasFunction;
    }

    public void setHasFunction(boolean z) {
        this.hasFunction = z;
    }

    public void setMaxCount(int i) {
        this.maxCount = i;
    }

    public void setMaxWords(int i) {
        this.maxWords = i;
    }

    public void setTexts(List<FastCommentText> list) {
        this.texts = list;
    }

    public FastComments(Parcel parcel) {
        boolean z;
        this.texts = parcel.createTypedArrayList(FastCommentText.CREATOR);
        this.maxCount = parcel.readInt();
        this.maxWords = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasFunction = z;
    }
}
