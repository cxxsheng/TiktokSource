package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.ugc.aweme.creative.TextModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class TextModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<TextModel> CREATOR = new Parcelable.Creator<TextModel>() { // from class: X.0FlV
        @Override // android.os.Parcelable.Creator
        public final TextModel[] newArray(int i) {
            return new TextModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i4);
            for (int i5 = 0; i5 != i4; i5++) {
                arrayList.add(parcel.readParcelable(TextModel.class.getClassLoader()));
            }
            return new TextModel(string, i, i2, i3, arrayList);
        }
    };

    @SerializedName("end_time")
    public int endTime;

    @SerializedName("layer")
    public int layer;

    @SerializedName("start_time")
    public int startTime;

    @SerializedName("text")
    public String text;

    @SerializedName("text_extra")
    public List<TextExtraStruct> textExtra;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.text);
        dest.writeInt(this.startTime);
        dest.writeInt(this.endTime);
        dest.writeInt(this.layer);
        List<TextExtraStruct> list = this.textExtra;
        dest.writeInt(list.size());
        Iterator<TextExtraStruct> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final int getLayer() {
        return this.layer;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final String getText() {
        return this.text;
    }

    public final List<TextExtraStruct> getTextExtra() {
        return this.textExtra;
    }

    public TextModel() {
        this("", 0, 0, 0, new ArrayList());
    }

    public final void setEndTime(int i) {
        this.endTime = i;
    }

    public final void setLayer(int i) {
        this.layer = i;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public final void setTextExtra(List<TextExtraStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textExtra = list;
    }

    public TextModel(String text, int i, int i2, int i3, List<TextExtraStruct> textExtra) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textExtra, "textExtra");
        this.text = text;
        this.startTime = i;
        this.endTime = i2;
        this.layer = i3;
        this.textExtra = textExtra;
    }
}
