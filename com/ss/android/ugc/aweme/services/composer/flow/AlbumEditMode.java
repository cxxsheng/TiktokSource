package com.ss.android.ugc.aweme.services.composer.flow;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AlbumEditMode implements Parcelable, Serializable {
    public static final Parcelable.Creator<AlbumEditMode> CREATOR = new Creator();

    @SerializedName("edit_next_btn_text")
    public String editNextBtnText;

    @SerializedName("enable")
    public Boolean enable;

    @SerializedName("enable_live_photo_edit")
    public Boolean enableLivePhotoEdit;

    @SerializedName("enable_photo_edit")
    public Boolean enablePhotoEdit;

    @SerializedName("enable_video_edit")
    public Boolean enableVideoEdit;

    @SerializedName("is_edit_canvas_white")
    public Boolean isEditCanvasWhite;

    @SerializedName("show_origin_pic")
    public Boolean showOriginPic;

    public static final class Creator implements Parcelable.Creator<AlbumEditMode> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumEditMode createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Boolean boolValueOf5;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf6 = null;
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
            if (parcel.readInt() == 0) {
                boolValueOf5 = null;
            } else {
                boolValueOf5 = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                boolValueOf6 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new AlbumEditMode(boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, string, boolValueOf6);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumEditMode[] newArray(int i) {
            return new AlbumEditMode[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.enable;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.enablePhotoEdit;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.enableVideoEdit;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.enableLivePhotoEdit;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.showOriginPic;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.editNextBtnText);
        Boolean bool6 = this.isEditCanvasWhite;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
    }

    public final String getEditNextBtnText() {
        return this.editNextBtnText;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final Boolean getEnableLivePhotoEdit() {
        return this.enableLivePhotoEdit;
    }

    public final Boolean getEnablePhotoEdit() {
        return this.enablePhotoEdit;
    }

    public final Boolean getEnableVideoEdit() {
        return this.enableVideoEdit;
    }

    public final Boolean getShowOriginPic() {
        return this.showOriginPic;
    }

    public final Boolean isEditCanvasWhite() {
        return this.isEditCanvasWhite;
    }

    public AlbumEditMode() {
        this(null, null, null, null, null, null, null);
    }

    public final void setEditCanvasWhite(Boolean bool) {
        this.isEditCanvasWhite = bool;
    }

    public final void setEditNextBtnText(String str) {
        this.editNextBtnText = str;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setEnableLivePhotoEdit(Boolean bool) {
        this.enableLivePhotoEdit = bool;
    }

    public final void setEnablePhotoEdit(Boolean bool) {
        this.enablePhotoEdit = bool;
    }

    public final void setEnableVideoEdit(Boolean bool) {
        this.enableVideoEdit = bool;
    }

    public final void setShowOriginPic(Boolean bool) {
        this.showOriginPic = bool;
    }

    public AlbumEditMode(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, String str, Boolean bool6) {
        this.enable = bool;
        this.enablePhotoEdit = bool2;
        this.enableVideoEdit = bool3;
        this.enableLivePhotoEdit = bool4;
        this.showOriginPic = bool5;
        this.editNextBtnText = str;
        this.isEditCanvasWhite = bool6;
    }
}
