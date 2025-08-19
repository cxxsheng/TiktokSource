package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostThemeCCGModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class GeneralPostThemeCCGModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<GeneralPostThemeCCGModel> CREATOR = new Parcelable.Creator<GeneralPostThemeCCGModel>() { // from class: X.0TlH
        @Override // android.os.Parcelable.Creator
        public final GeneralPostThemeCCGModel[] newArray(int i) {
            return new GeneralPostThemeCCGModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GeneralPostThemeCCGModel createFromParcel(Parcel parcel) {
            boolean z;
            GeneralPostMobData generalPostMobDataCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                generalPostMobDataCreateFromParcel = null;
            } else {
                generalPostMobDataCreateFromParcel = GeneralPostMobData.CREATOR.createFromParcel(parcel);
            }
            return new GeneralPostThemeCCGModel(z, string, string2, string3, generalPostMobDataCreateFromParcel);
        }
    };

    @SerializedName("category_id")
    public String categoryId;

    @SerializedName("from_remote_video")
    public boolean fromRemoteVideo;

    @SerializedName("mob_data")
    public GeneralPostMobData mobData;

    @SerializedName("mv_source")
    public String mvSource;

    @SerializedName("theme_id")
    public String themeId;

    public final GeneralPostThemeCCGModel copy(boolean z, String mvSource, String str, String str2, GeneralPostMobData generalPostMobData) {
        Intrinsics.checkNotNullParameter(mvSource, "mvSource");
        return new GeneralPostThemeCCGModel(z, mvSource, str, str2, generalPostMobData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneralPostThemeCCGModel)) {
            return false;
        }
        GeneralPostThemeCCGModel generalPostThemeCCGModel = (GeneralPostThemeCCGModel) obj;
        return this.fromRemoteVideo == generalPostThemeCCGModel.fromRemoteVideo && Intrinsics.areEqual(this.mvSource, generalPostThemeCCGModel.mvSource) && Intrinsics.areEqual(this.themeId, generalPostThemeCCGModel.themeId) && Intrinsics.areEqual(this.categoryId, generalPostThemeCCGModel.categoryId) && Intrinsics.areEqual(this.mobData, generalPostThemeCCGModel.mobData);
    }

    public int hashCode() {
        int iHashCode = (((this.fromRemoteVideo ? 1231 : 1237) * 31) + this.mvSource.hashCode()) * 31;
        String str = this.themeId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.categoryId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        GeneralPostMobData generalPostMobData = this.mobData;
        return iHashCode3 + (generalPostMobData != null ? generalPostMobData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralPostThemeCCGModel(fromRemoteVideo=");
        sb.append(this.fromRemoteVideo);
        sb.append(", mvSource=");
        sb.append(this.mvSource);
        sb.append(", themeId=");
        sb.append(this.themeId);
        sb.append(", categoryId=");
        sb.append(this.categoryId);
        sb.append(", mobData=");
        sb.append(this.mobData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.fromRemoteVideo ? 1 : 0);
        dest.writeString(this.mvSource);
        dest.writeString(this.themeId);
        dest.writeString(this.categoryId);
        GeneralPostMobData generalPostMobData = this.mobData;
        if (generalPostMobData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            generalPostMobData.writeToParcel(dest, i);
        }
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final boolean getFromRemoteVideo() {
        return this.fromRemoteVideo;
    }

    public final GeneralPostMobData getMobData() {
        return this.mobData;
    }

    public final String getMvSource() {
        return this.mvSource;
    }

    public final String getThemeId() {
        return this.themeId;
    }

    public GeneralPostThemeCCGModel() {
        this(false, "general_post", null, null, null);
    }

    public final void setCategoryId(String str) {
        this.categoryId = str;
    }

    public final void setFromRemoteVideo(boolean z) {
        this.fromRemoteVideo = z;
    }

    public final void setMobData(GeneralPostMobData generalPostMobData) {
        this.mobData = generalPostMobData;
    }

    public final void setThemeId(String str) {
        this.themeId = str;
    }

    public final void setMvSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mvSource = str;
    }

    public GeneralPostThemeCCGModel(boolean z, String mvSource, String str, String str2, GeneralPostMobData generalPostMobData) {
        Intrinsics.checkNotNullParameter(mvSource, "mvSource");
        this.fromRemoteVideo = z;
        this.mvSource = mvSource;
        this.themeId = str;
        this.categoryId = str2;
        this.mobData = generalPostMobData;
    }
}
