package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class DemonstrationContent implements Parcelable, Serializable {
    public static final Parcelable.Creator<DemonstrationContent> CREATOR = new Parcelable.Creator<DemonstrationContent>() { // from class: X.0FtT
        @Override // android.os.Parcelable.Creator
        public final DemonstrationContent[] newArray(int i) {
            return new DemonstrationContent[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DemonstrationContent createFromParcel(Parcel parcel) {
            Float fValueOf;
            Float fValueOf2;
            Long lValueOf;
            Long lValueOf2;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Boolean boolValueOf = null;
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() == 0) {
                fValueOf2 = null;
            } else {
                fValueOf2 = Float.valueOf(parcel.readFloat());
            }
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() == 0) {
                lValueOf2 = null;
            } else {
                lValueOf2 = Long.valueOf(parcel.readLong());
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new DemonstrationContent(string, string2, fValueOf, fValueOf2, string3, lValueOf, lValueOf2, boolValueOf);
        }
    };

    @SerializedName("cover_url")
    public String coverUrl;

    @SerializedName("cur_duration")
    public Long curDuration;

    @SerializedName("has_template_video")
    public Boolean hasTemplateVideo;

    @SerializedName("height")
    public Float height;

    @SerializedName("total_duration")
    public Long totalDuration;

    @SerializedName("video_path")
    public String videoPath;

    @SerializedName("video_url")
    public String videoUrl;

    @SerializedName("width")
    public Float width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.coverUrl);
        dest.writeString(this.videoUrl);
        Float f = this.width;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        Float f2 = this.height;
        if (f2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f2.floatValue());
        }
        dest.writeString(this.videoPath);
        Long l = this.curDuration;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Long l2 = this.totalDuration;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        Boolean bool = this.hasTemplateVideo;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final Long getCurDuration() {
        return this.curDuration;
    }

    public final Boolean getHasTemplateVideo() {
        return this.hasTemplateVideo;
    }

    public final Float getHeight() {
        return this.height;
    }

    public final Long getTotalDuration() {
        return this.totalDuration;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final Float getWidth() {
        return this.width;
    }

    public DemonstrationContent() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setCurDuration(Long l) {
        this.curDuration = l;
    }

    public final void setHasTemplateVideo(Boolean bool) {
        this.hasTemplateVideo = bool;
    }

    public final void setHeight(Float f) {
        this.height = f;
    }

    public final void setTotalDuration(Long l) {
        this.totalDuration = l;
    }

    public final void setVideoPath(String str) {
        this.videoPath = str;
    }

    public final void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public final void setWidth(Float f) {
        this.width = f;
    }

    public DemonstrationContent(String str, String str2, Float f, Float f2, String str3, Long l, Long l2, Boolean bool) {
        this.coverUrl = str;
        this.videoUrl = str2;
        this.width = f;
        this.height = f2;
        this.videoPath = str3;
        this.curDuration = l;
        this.totalDuration = l2;
        this.hasTemplateVideo = bool;
    }
}
