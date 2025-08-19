package com.ss.ugc.aweme.creation.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.camera.AutoPlayType;
import com.ss.ugc.aweme.creation.camera.CameraMusic;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class CameraMusic implements Parcelable, Serializable {
    public static final Parcelable.Creator<CameraMusic> CREATOR = new Parcelable.Creator<CameraMusic>() { // from class: X.0LKX
        @Override // android.os.Parcelable.Creator
        public final CameraMusic[] newArray(int i) {
            return new CameraMusic[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CameraMusic createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Float fValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            boolean z2 = true;
            AutoPlayType autoPlayTypeValueOf = null;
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
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() != 0) {
                autoPlayTypeValueOf = AutoPlayType.valueOf(parcel.readString());
            }
            return new CameraMusic(string, boolValueOf, string2, boolValueOf2, fValueOf, autoPlayTypeValueOf, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("auto_apply")
    public Boolean autoApply;

    @SerializedName("auto_play_type")
    public AutoPlayType autoPlayType;

    @SerializedName("follow_item_id")
    public String followItemId;

    @SerializedName("id")
    public String id;

    @SerializedName("material_info")
    public String materialInfo;

    @SerializedName("music_begin_time")
    public Float musicBeginTime;

    @SerializedName("music_selected_from")
    public String musicSelectedFrom;

    @SerializedName("original_clip_id")
    public String originalClipId;

    @SerializedName("ui_visible")
    public Boolean uiVisible;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        Boolean bool = this.uiVisible;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.musicSelectedFrom);
        Boolean bool2 = this.autoApply;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Float f = this.musicBeginTime;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        AutoPlayType autoPlayType = this.autoPlayType;
        if (autoPlayType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(autoPlayType.name());
        }
        dest.writeString(this.materialInfo);
        dest.writeString(this.followItemId);
        dest.writeString(this.originalClipId);
    }

    public final Boolean getAutoApply() {
        return this.autoApply;
    }

    public final AutoPlayType getAutoPlayType() {
        return this.autoPlayType;
    }

    public final String getFollowItemId() {
        return this.followItemId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMaterialInfo() {
        return this.materialInfo;
    }

    public final Float getMusicBeginTime() {
        return this.musicBeginTime;
    }

    public final String getMusicSelectedFrom() {
        return this.musicSelectedFrom;
    }

    public final String getOriginalClipId() {
        return this.originalClipId;
    }

    public final Boolean getUiVisible() {
        return this.uiVisible;
    }

    public CameraMusic() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final void setAutoApply(Boolean bool) {
        this.autoApply = bool;
    }

    public final void setAutoPlayType(AutoPlayType autoPlayType) {
        this.autoPlayType = autoPlayType;
    }

    public final void setFollowItemId(String str) {
        this.followItemId = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setMaterialInfo(String str) {
        this.materialInfo = str;
    }

    public final void setMusicBeginTime(Float f) {
        this.musicBeginTime = f;
    }

    public final void setMusicSelectedFrom(String str) {
        this.musicSelectedFrom = str;
    }

    public final void setOriginalClipId(String str) {
        this.originalClipId = str;
    }

    public final void setUiVisible(Boolean bool) {
        this.uiVisible = bool;
    }

    public CameraMusic(String str, Boolean bool, String str2, Boolean bool2, Float f, AutoPlayType autoPlayType, String str3, String str4, String str5) {
        this.id = str;
        this.uiVisible = bool;
        this.musicSelectedFrom = str2;
        this.autoApply = bool2;
        this.musicBeginTime = f;
        this.autoPlayType = autoPlayType;
        this.materialInfo = str3;
        this.followItemId = str4;
        this.originalClipId = str5;
    }
}
