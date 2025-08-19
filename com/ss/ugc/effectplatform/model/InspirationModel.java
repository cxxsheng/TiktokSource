package com.ss.ugc.effectplatform.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.model.AuthorModel;
import com.ss.ugc.effectplatform.model.InspirationModel;
import com.ss.ugc.effectplatform.model.VideoModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InspirationModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<InspirationModel> CREATOR = new Parcelable.Creator<InspirationModel>() { // from class: X.0Fg9
        @Override // android.os.Parcelable.Creator
        public final InspirationModel[] newArray(int i) {
            return new InspirationModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InspirationModel createFromParcel(Parcel parcel) {
            VideoModel videoModelCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            AuthorModel authorModelCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                videoModelCreateFromParcel = null;
            } else {
                videoModelCreateFromParcel = VideoModel.CREATOR.createFromParcel(parcel);
            }
            VideoModel videoModel = videoModelCreateFromParcel;
            if (parcel.readInt() != 0) {
                authorModelCreateFromParcel = AuthorModel.CREATOR.createFromParcel(parcel);
            }
            return new InspirationModel(videoModel, authorModelCreateFromParcel);
        }
    };
    public AuthorModel author;
    public VideoModel video;

    public final InspirationModel copy(VideoModel videoModel, AuthorModel authorModel) {
        return new InspirationModel(videoModel, authorModel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InspirationModel)) {
            return false;
        }
        InspirationModel inspirationModel = (InspirationModel) obj;
        return Intrinsics.areEqual(this.video, inspirationModel.video) && Intrinsics.areEqual(this.author, inspirationModel.author);
    }

    public int hashCode() {
        VideoModel videoModel = this.video;
        int iHashCode = (videoModel == null ? 0 : videoModel.hashCode()) * 31;
        AuthorModel authorModel = this.author;
        return iHashCode + (authorModel != null ? authorModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InspirationModel(video=");
        sb.append(this.video);
        sb.append(", author=");
        sb.append(this.author);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        VideoModel videoModel = this.video;
        if (videoModel == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            videoModel.writeToParcel(out, i);
        }
        AuthorModel authorModel = this.author;
        if (authorModel == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            authorModel.writeToParcel(out, i);
        }
    }

    public final AuthorModel getAuthor() {
        return this.author;
    }

    public final VideoModel getVideo() {
        return this.video;
    }

    public InspirationModel() {
        this(null, null);
    }

    public final void setAuthor(AuthorModel authorModel) {
        this.author = authorModel;
    }

    public final void setVideo(VideoModel videoModel) {
        this.video = videoModel;
    }

    public InspirationModel(VideoModel videoModel, AuthorModel authorModel) {
        this.video = videoModel;
        this.author = authorModel;
    }
}
