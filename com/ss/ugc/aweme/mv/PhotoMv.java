package com.ss.ugc.aweme.mv;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.mv.PhotoMv;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class PhotoMv implements Parcelable, Serializable {
    public static final Parcelable.Creator<PhotoMv> CREATOR = new Parcelable.Creator<PhotoMv>() { // from class: X.0GqC
        @Override // android.os.Parcelable.Creator
        public final PhotoMv[] newArray(int i) {
            return new PhotoMv[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PhotoMv createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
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
            return new PhotoMv(string, arrayListCreateStringArrayList, boolValueOf);
        }
    };

    @SerializedName("can_use_high_quality")
    public Boolean canUseHighQuality;

    @SerializedName("image_list")
    public List<String> imageList;

    @SerializedName("mv_res_id")
    public String mvResId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.mvResId);
        dest.writeStringList(this.imageList);
        Boolean bool = this.canUseHighQuality;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final Boolean getCanUseHighQuality() {
        return this.canUseHighQuality;
    }

    public final List<String> getImageList() {
        return this.imageList;
    }

    public final String getMvResId() {
        return this.mvResId;
    }

    public PhotoMv() {
        this(null, new ArrayList(), null);
    }

    public final void setCanUseHighQuality(Boolean bool) {
        this.canUseHighQuality = bool;
    }

    public final void setMvResId(String str) {
        this.mvResId = str;
    }

    public final void setImageList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.imageList = list;
    }

    public PhotoMv(String str, List<String> imageList, Boolean bool) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        this.mvResId = str;
        this.imageList = imageList;
        this.canUseHighQuality = bool;
    }
}
