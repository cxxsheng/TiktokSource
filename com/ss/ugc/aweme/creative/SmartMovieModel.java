package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.ugc.aweme.creative.SmartMovieModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class SmartMovieModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<SmartMovieModel> CREATOR = new Parcelable.Creator<SmartMovieModel>() { // from class: X.0Fkc
        @Override // android.os.Parcelable.Creator
        public final SmartMovieModel[] newArray(int i) {
            return new SmartMovieModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SmartMovieModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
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
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(SmartMovieModel.class.getClassLoader()));
            }
            return new SmartMovieModel(string, boolValueOf, arrayList);
        }
    };

    @SerializedName("is_smart_movie_mode")
    public Boolean isSmartMovieMode;

    @SerializedName("nle_draft_path")
    public String nleDraftPath;

    @SerializedName("sm_selected_media")
    public List<MediaModel> smSelectedMedia;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.nleDraftPath);
        Boolean bool = this.isSmartMovieMode;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
        List<MediaModel> list = this.smSelectedMedia;
        dest.writeInt(list.size());
        Iterator<MediaModel> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
    }

    public final String getNleDraftPath() {
        return this.nleDraftPath;
    }

    public final List<MediaModel> getSmSelectedMedia() {
        return this.smSelectedMedia;
    }

    public final Boolean isSmartMovieMode() {
        return this.isSmartMovieMode;
    }

    public SmartMovieModel() {
        this(null, null, new ArrayList());
    }

    public final void setNleDraftPath(String str) {
        this.nleDraftPath = str;
    }

    public final void setSmartMovieMode(Boolean bool) {
        this.isSmartMovieMode = bool;
    }

    public final void setSmSelectedMedia(List<MediaModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.smSelectedMedia = list;
    }

    public SmartMovieModel(String str, Boolean bool, List<MediaModel> smSelectedMedia) {
        Intrinsics.checkNotNullParameter(smSelectedMedia, "smSelectedMedia");
        this.nleDraftPath = str;
        this.isSmartMovieMode = bool;
        this.smSelectedMedia = smSelectedMedia;
    }
}
