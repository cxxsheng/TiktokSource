package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.SavePhotoPropData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class SavePhotoPropData implements Parcelable, Serializable {
    public static final Parcelable.Creator<SavePhotoPropData> CREATOR = new Parcelable.Creator<SavePhotoPropData>() { // from class: X.0TR7
        @Override // android.os.Parcelable.Creator
        public final SavePhotoPropData[] newArray(int i) {
            return new SavePhotoPropData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SavePhotoPropData createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string = parcel.readString();
            String string2 = parcel.readString();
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
            return new SavePhotoPropData(arrayListCreateStringArrayList, string, string2, boolValueOf);
        }
    };

    @SerializedName("save_photos")
    public List<String> savePhotos;

    @SerializedName("should_remove_label")
    public Boolean shouldRemoveLabel;

    @SerializedName("toast_text")
    public String toastText;

    @SerializedName("water_mark_path")
    public String waterMarkPath;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.savePhotos);
        dest.writeString(this.toastText);
        dest.writeString(this.waterMarkPath);
        Boolean bool = this.shouldRemoveLabel;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final List<String> getSavePhotos() {
        return this.savePhotos;
    }

    public final Boolean getShouldRemoveLabel() {
        return this.shouldRemoveLabel;
    }

    public final String getToastText() {
        return this.toastText;
    }

    public final String getWaterMarkPath() {
        return this.waterMarkPath;
    }

    public SavePhotoPropData() {
        this(new ArrayList(), null, null, null);
    }

    public final void setShouldRemoveLabel(Boolean bool) {
        this.shouldRemoveLabel = bool;
    }

    public final void setToastText(String str) {
        this.toastText = str;
    }

    public final void setWaterMarkPath(String str) {
        this.waterMarkPath = str;
    }

    public final void setSavePhotos(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.savePhotos = list;
    }

    public SavePhotoPropData(List<String> savePhotos, String str, String str2, Boolean bool) {
        Intrinsics.checkNotNullParameter(savePhotos, "savePhotos");
        this.savePhotos = savePhotos;
        this.toastText = str;
        this.waterMarkPath = str2;
        this.shouldRemoveLabel = bool;
    }
}
