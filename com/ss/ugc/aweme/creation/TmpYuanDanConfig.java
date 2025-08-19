package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.TmpYuanDanConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class TmpYuanDanConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<TmpYuanDanConfig> CREATOR = new Parcelable.Creator<TmpYuanDanConfig>() { // from class: X.0FoQ
        @Override // android.os.Parcelable.Creator
        public final TmpYuanDanConfig[] newArray(int i) {
            return new TmpYuanDanConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TmpYuanDanConfig createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Integer numValueOf;
            boolean z3;
            Boolean boolValueOf3;
            boolean z4;
            Boolean boolValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z5 = true;
            Boolean boolValueOf5 = null;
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
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z5 = false;
                }
                boolValueOf5 = Boolean.valueOf(z5);
            }
            return new TmpYuanDanConfig(boolValueOf, boolValueOf2, numValueOf, boolValueOf3, boolValueOf4, boolValueOf5);
        }
    };

    @SerializedName("auto_display_editor_preview")
    public Boolean autoDisplayEditorPreview;

    @SerializedName("disable_add_video")
    public Boolean disableAddVideo;

    @SerializedName("disable_edit_page_copy_photo")
    public Boolean disableEditPageCopyPhoto;

    @SerializedName("disable_resource_add")
    public Boolean disableResourceAdd;

    @SerializedName("display_red_packet")
    public Boolean displayRedPacket;

    @SerializedName("memory_type")
    public Integer memoryType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.disableResourceAdd;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.autoDisplayEditorPreview;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Integer num = this.memoryType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool3 = this.disableAddVideo;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.displayRedPacket;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.disableEditPageCopyPhoto;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getAutoDisplayEditorPreview() {
        return this.autoDisplayEditorPreview;
    }

    public final Boolean getDisableAddVideo() {
        return this.disableAddVideo;
    }

    public final Boolean getDisableEditPageCopyPhoto() {
        return this.disableEditPageCopyPhoto;
    }

    public final Boolean getDisableResourceAdd() {
        return this.disableResourceAdd;
    }

    public final Boolean getDisplayRedPacket() {
        return this.displayRedPacket;
    }

    public final Integer getMemoryType() {
        return this.memoryType;
    }

    public TmpYuanDanConfig() {
        this(null, null, null, null, null, null);
    }

    public final void setAutoDisplayEditorPreview(Boolean bool) {
        this.autoDisplayEditorPreview = bool;
    }

    public final void setDisableAddVideo(Boolean bool) {
        this.disableAddVideo = bool;
    }

    public final void setDisableEditPageCopyPhoto(Boolean bool) {
        this.disableEditPageCopyPhoto = bool;
    }

    public final void setDisableResourceAdd(Boolean bool) {
        this.disableResourceAdd = bool;
    }

    public final void setDisplayRedPacket(Boolean bool) {
        this.displayRedPacket = bool;
    }

    public final void setMemoryType(Integer num) {
        this.memoryType = num;
    }

    public TmpYuanDanConfig(Boolean bool, Boolean bool2, Integer num, Boolean bool3, Boolean bool4, Boolean bool5) {
        this.disableResourceAdd = bool;
        this.autoDisplayEditorPreview = bool2;
        this.memoryType = num;
        this.disableAddVideo = bool3;
        this.displayRedPacket = bool4;
        this.disableEditPageCopyPhoto = bool5;
    }
}
