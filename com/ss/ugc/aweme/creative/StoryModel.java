package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.StoryModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class StoryModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<StoryModel> CREATOR = new Parcelable.Creator<StoryModel>() { // from class: X.0TOx
        @Override // android.os.Parcelable.Creator
        public final StoryModel[] newArray(int i) {
            return new StoryModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StoryModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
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
            return new StoryModel(arrayListCreateStringArrayList, boolValueOf);
        }
    };

    @SerializedName("texts")
    public List<String> texts;

    @SerializedName("usePaint")
    public Boolean usepaint;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.texts);
        Boolean bool = this.usepaint;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final List<String> getTexts() {
        return this.texts;
    }

    public final Boolean getUsepaint() {
        return this.usepaint;
    }

    public StoryModel() {
        this(new ArrayList(), null);
    }

    public final void setUsepaint(Boolean bool) {
        this.usepaint = bool;
    }

    public final void setTexts(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.texts = list;
    }

    public StoryModel(List<String> texts, Boolean bool) {
        Intrinsics.checkNotNullParameter(texts, "texts");
        this.texts = texts;
        this.usepaint = bool;
    }
}
