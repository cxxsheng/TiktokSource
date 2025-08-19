package com.ss.ugc.aweme.creation.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.camera.QuickFlashStickerUri;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class QuickFlashStickerUri implements Parcelable, Serializable {
    public static final Parcelable.Creator<QuickFlashStickerUri> CREATOR = new Parcelable.Creator<QuickFlashStickerUri>() { // from class: X.03Ub
        @Override // android.os.Parcelable.Creator
        public final QuickFlashStickerUri[] newArray(int i) {
            return new QuickFlashStickerUri[i];
        }

        @Override // android.os.Parcelable.Creator
        public final QuickFlashStickerUri createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new QuickFlashStickerUri(string, arrayListCreateStringArrayList, numValueOf, numValueOf2);
        }
    };

    @SerializedName("height")
    public Integer height;

    @SerializedName("url_list")
    public List<String> urlList;

    @SerializedName("user_uri")
    public String userUri;

    @SerializedName("width")
    public Integer width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.userUri);
        dest.writeStringList(this.urlList);
        Integer num = this.width;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.height;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final String getUserUri() {
        return this.userUri;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public QuickFlashStickerUri() {
        this(null, new ArrayList(), null, null);
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setUserUri(String str) {
        this.userUri = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public final void setUrlList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.urlList = list;
    }

    public QuickFlashStickerUri(String str, List<String> urlList, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        this.userUri = str;
        this.urlList = urlList;
        this.width = num;
        this.height = num2;
    }
}
