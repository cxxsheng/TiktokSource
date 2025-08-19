package com.ss.android.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.SavePhotoStickerInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SavePhotoStickerInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<SavePhotoStickerInfo> CREATOR = new Parcelable.Creator<SavePhotoStickerInfo>() { // from class: X.0Fu4
        @Override // android.os.Parcelable.Creator
        public final SavePhotoStickerInfo[] newArray(int i) {
            return new SavePhotoStickerInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SavePhotoStickerInfo createFromParcel(Parcel parcel) {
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
            return new SavePhotoStickerInfo(arrayListCreateStringArrayList, string, string2, boolValueOf);
        }
    };

    @SerializedName(alternate = {"c"}, value = "capturedPhotoDir")
    public String capturedPhotoDir;

    @SerializedName(alternate = {"a"}, value = "capturedPhotoPaths")
    public List<String> capturedPhotoPaths;

    @SerializedName(alternate = {"d"}, value = "shouldRemoveLabel")
    public Boolean shouldRemoveLabel;

    @SerializedName(alternate = {"b"}, value = "stickerToast")
    public final String stickerToast;

    public final SavePhotoStickerInfo copy(List<String> list, String str, String str2, Boolean bool) {
        return new SavePhotoStickerInfo(list, str, str2, bool);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SavePhotoStickerInfo)) {
            return false;
        }
        SavePhotoStickerInfo savePhotoStickerInfo = (SavePhotoStickerInfo) obj;
        return Intrinsics.areEqual(this.capturedPhotoPaths, savePhotoStickerInfo.capturedPhotoPaths) && Intrinsics.areEqual(this.stickerToast, savePhotoStickerInfo.stickerToast) && Intrinsics.areEqual(this.capturedPhotoDir, savePhotoStickerInfo.capturedPhotoDir) && Intrinsics.areEqual(this.shouldRemoveLabel, savePhotoStickerInfo.shouldRemoveLabel);
    }

    public int hashCode() {
        List<String> list = this.capturedPhotoPaths;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.stickerToast;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.capturedPhotoDir;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.shouldRemoveLabel;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SavePhotoStickerInfo(capturedPhotoPaths=");
        sb.append(this.capturedPhotoPaths);
        sb.append(", stickerToast=");
        sb.append(this.stickerToast);
        sb.append(", capturedPhotoDir=");
        sb.append(this.capturedPhotoDir);
        sb.append(", shouldRemoveLabel=");
        sb.append(this.shouldRemoveLabel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.capturedPhotoPaths);
        dest.writeString(this.stickerToast);
        dest.writeString(this.capturedPhotoDir);
        Boolean bool = this.shouldRemoveLabel;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final String getCapturedPhotoDir() {
        return this.capturedPhotoDir;
    }

    public final List<String> getCapturedPhotoPaths() {
        return this.capturedPhotoPaths;
    }

    public final Boolean getShouldRemoveLabel() {
        return this.shouldRemoveLabel;
    }

    public final String getStickerToast() {
        return this.stickerToast;
    }

    public final void setCapturedPhotoDir(String str) {
        this.capturedPhotoDir = str;
    }

    public final void setCapturedPhotoPaths(List<String> list) {
        this.capturedPhotoPaths = list;
    }

    public final void setShouldRemoveLabel(Boolean bool) {
        this.shouldRemoveLabel = bool;
    }

    public SavePhotoStickerInfo(List<String> list, String str, String str2, Boolean bool) {
        this.capturedPhotoPaths = list;
        this.stickerToast = str;
        this.capturedPhotoDir = str2;
        this.shouldRemoveLabel = bool;
    }
}
