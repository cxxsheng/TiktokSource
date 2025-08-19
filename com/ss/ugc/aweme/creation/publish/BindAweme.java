package com.ss.ugc.aweme.creation.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.publish.BindAweme;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class BindAweme implements Parcelable, Serializable {
    public static final Parcelable.Creator<BindAweme> CREATOR = new Parcelable.Creator<BindAweme>() { // from class: X.0FgM
        @Override // android.os.Parcelable.Creator
        public final BindAweme[] newArray(int i) {
            return new BindAweme[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BindAweme createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(BindAweme.class.getClassLoader()));
            }
            return new BindAweme(string, arrayList, parcel.readString());
        }
    };

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("time_models")
    public List<FrameTimeModel> timeModels;

    @SerializedName("video_url")
    public String videoUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.awemeId);
        List<FrameTimeModel> list = this.timeModels;
        dest.writeInt(list.size());
        Iterator<FrameTimeModel> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeString(this.videoUrl);
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final List<FrameTimeModel> getTimeModels() {
        return this.timeModels;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public BindAweme() {
        this(null, new ArrayList(), null);
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public final void setTimeModels(List<FrameTimeModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.timeModels = list;
    }

    public BindAweme(String str, List<FrameTimeModel> timeModels, String str2) {
        Intrinsics.checkNotNullParameter(timeModels, "timeModels");
        this.awemeId = str;
        this.timeModels = timeModels;
        this.videoUrl = str2;
    }
}
