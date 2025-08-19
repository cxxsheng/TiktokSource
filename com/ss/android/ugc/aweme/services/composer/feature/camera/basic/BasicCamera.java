package com.ss.android.ugc.aweme.services.composer.feature.camera.basic;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class BasicCamera implements Parcelable, Serializable {
    public static final Parcelable.Creator<BasicCamera> CREATOR = new Creator();

    @SerializedName("block_edit_finish")
    public Boolean blockEditFinish;

    @SerializedName("click_photo_long_video")
    public Boolean clickPhotoLongVideo;

    @SerializedName("click_photo_long_video_hint_show_duration")
    public Long clickPhotoLongVideoHintShowDuration;

    @SerializedName("click_photo_long_video_show_mic_button")
    public Boolean clickPhotoLongVideoShowMicButton;

    @SerializedName("disable_clear_draft")
    public Boolean disableClearDraft;

    @SerializedName("max_duration")
    public Float maxDuration;

    @SerializedName("media_type")
    public BasicCameraMediaType mediaType;

    @SerializedName("min_duration")
    public Float minDuration;

    @SerializedName("position")
    public BasicCameraPosition position;

    @SerializedName("record_need_mic")
    public Boolean recordNeedMic;

    @SerializedName("segment")
    public Boolean segment;

    @SerializedName("click_photo_long_video_hint_show")
    public Boolean showClickPhotoLongVideoHint;

    public static final class Creator implements Parcelable.Creator<BasicCamera> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicCamera createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Boolean boolValueOf5;
            Boolean boolValueOf6;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            BasicCameraMediaType basicCameraMediaType = (BasicCameraMediaType) parcel.readParcelable(BasicCamera.class.getClassLoader());
            Boolean boolValueOf7 = null;
            BasicCameraPosition basicCameraPositionValueOf = parcel.readInt() == 0 ? null : BasicCameraPosition.valueOf(parcel.readString());
            Float fValueOf = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
            Float fValueOf2 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            if (parcel.readInt() == 0) {
                boolValueOf5 = null;
            } else {
                boolValueOf5 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf6 = null;
            } else {
                boolValueOf6 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                boolValueOf7 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new BasicCamera(basicCameraMediaType, basicCameraPositionValueOf, fValueOf, fValueOf2, boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, lValueOf, boolValueOf5, boolValueOf6, boolValueOf7);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BasicCamera[] newArray(int i) {
            return new BasicCamera[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.mediaType, i);
        BasicCameraPosition basicCameraPosition = this.position;
        if (basicCameraPosition == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(basicCameraPosition.name());
        }
        Float f = this.maxDuration;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        Float f2 = this.minDuration;
        if (f2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f2.floatValue());
        }
        Boolean bool = this.clickPhotoLongVideo;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.segment;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.disableClearDraft;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.recordNeedMic;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Long l = this.clickPhotoLongVideoHintShowDuration;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Boolean bool5 = this.clickPhotoLongVideoShowMicButton;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        Boolean bool6 = this.showClickPhotoLongVideoHint;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
        Boolean bool7 = this.blockEditFinish;
        if (bool7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool7.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getBlockEditFinish() {
        return this.blockEditFinish;
    }

    public final Boolean getClickPhotoLongVideo() {
        return this.clickPhotoLongVideo;
    }

    public final Long getClickPhotoLongVideoHintShowDuration() {
        return this.clickPhotoLongVideoHintShowDuration;
    }

    public final Boolean getClickPhotoLongVideoShowMicButton() {
        return this.clickPhotoLongVideoShowMicButton;
    }

    public final Boolean getDisableClearDraft() {
        return this.disableClearDraft;
    }

    public final Float getMaxDuration() {
        return this.maxDuration;
    }

    public final BasicCameraMediaType getMediaType() {
        return this.mediaType;
    }

    public final Float getMinDuration() {
        return this.minDuration;
    }

    public final BasicCameraPosition getPosition() {
        return this.position;
    }

    public final Boolean getRecordNeedMic() {
        return this.recordNeedMic;
    }

    public final Boolean getSegment() {
        return this.segment;
    }

    public final Boolean getShowClickPhotoLongVideoHint() {
        return this.showClickPhotoLongVideoHint;
    }

    public BasicCamera() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setBlockEditFinish(Boolean bool) {
        this.blockEditFinish = bool;
    }

    public final void setClickPhotoLongVideo(Boolean bool) {
        this.clickPhotoLongVideo = bool;
    }

    public final void setClickPhotoLongVideoHintShowDuration(Long l) {
        this.clickPhotoLongVideoHintShowDuration = l;
    }

    public final void setClickPhotoLongVideoShowMicButton(Boolean bool) {
        this.clickPhotoLongVideoShowMicButton = bool;
    }

    public final void setDisableClearDraft(Boolean bool) {
        this.disableClearDraft = bool;
    }

    public final void setMaxDuration(Float f) {
        this.maxDuration = f;
    }

    public final void setMediaType(BasicCameraMediaType basicCameraMediaType) {
        this.mediaType = basicCameraMediaType;
    }

    public final void setMinDuration(Float f) {
        this.minDuration = f;
    }

    public final void setPosition(BasicCameraPosition basicCameraPosition) {
        this.position = basicCameraPosition;
    }

    public final void setRecordNeedMic(Boolean bool) {
        this.recordNeedMic = bool;
    }

    public final void setSegment(Boolean bool) {
        this.segment = bool;
    }

    public final void setShowClickPhotoLongVideoHint(Boolean bool) {
        this.showClickPhotoLongVideoHint = bool;
    }

    public BasicCamera(BasicCameraMediaType basicCameraMediaType, BasicCameraPosition basicCameraPosition, Float f, Float f2, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Long l, Boolean bool5, Boolean bool6, Boolean bool7) {
        this.mediaType = basicCameraMediaType;
        this.position = basicCameraPosition;
        this.maxDuration = f;
        this.minDuration = f2;
        this.clickPhotoLongVideo = bool;
        this.segment = bool2;
        this.disableClearDraft = bool3;
        this.recordNeedMic = bool4;
        this.clickPhotoLongVideoHintShowDuration = l;
        this.clickPhotoLongVideoShowMicButton = bool5;
        this.showClickPhotoLongVideoHint = bool6;
        this.blockEditFinish = bool7;
    }
}
