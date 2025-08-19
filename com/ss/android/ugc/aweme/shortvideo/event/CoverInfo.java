package com.ss.android.ugc.aweme.shortvideo.event;

import X.C749710TMg;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.event.CoverInfo;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CoverInfo implements Parcelable, Serializable {
    public final CoverPublishModel coverPublishModel;
    public final String videoCoverImgPath;
    public final int videoCoverStartTime;
    public static final C749710TMg Companion = new C749710TMg();
    public static final Parcelable.Creator<CoverInfo> CREATOR = new Parcelable.Creator<CoverInfo>() { // from class: X.0TMh
        @Override // android.os.Parcelable.Creator
        public final CoverInfo[] newArray(int i) {
            return new CoverInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoverInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CoverInfo(parcel.readInt(), parcel.readString(), (CoverPublishModel) parcel.readParcelable(CoverInfo.class.getClassLoader()));
        }
    };

    @JvmStatic
    public static final CoverInfo resolveInfo(VideoPublishEditModel videoPublishEditModel) {
        Companion.getClass();
        return C749710TMg.LIZ(videoPublishEditModel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.videoCoverStartTime);
        dest.writeString(this.videoCoverImgPath);
        dest.writeParcelable(this.coverPublishModel, i);
    }

    public final CoverPublishModel getCoverPublishModel() {
        return this.coverPublishModel;
    }

    public final String getVideoCoverImgPath() {
        return this.videoCoverImgPath;
    }

    public final int getVideoCoverStartTime() {
        return this.videoCoverStartTime;
    }

    public final void fillModel(VideoPublishEditModel model) {
        MvCreateVideoData mvCreateVideoData;
        Intrinsics.checkNotNullParameter(model, "model");
        model.setVideoCoverStartTimeInMilliseconds(this.videoCoverStartTime);
        if (model.isMvThemeVideoType() && (mvCreateVideoData = model.mvCreateVideoData) != null) {
            mvCreateVideoData.videoCoverImgPath = this.videoCoverImgPath;
            model.setCoverPublishModel(this.coverPublishModel);
        } else if (model.isMultiVideoEditWithPhoto()) {
            model.multiEditVideoRecordData.coverImagePath = this.videoCoverImgPath;
        } else if (model.isVideoImageMixFastImport()) {
            model.getVideoImageMixFastImportData().setCoverPath(this.videoCoverImgPath);
        } else {
            model.setVideoCoverPath(this.videoCoverImgPath);
            model.setCoverPublishModel(this.coverPublishModel);
        }
    }

    public CoverInfo(int i, String str, CoverPublishModel coverPublishModel) {
        this.videoCoverStartTime = i;
        this.videoCoverImgPath = str;
        this.coverPublishModel = coverPublishModel;
    }
}
