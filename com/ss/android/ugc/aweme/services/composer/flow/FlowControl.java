package com.ss.android.ugc.aweme.services.composer.flow;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class FlowControl implements Parcelable, Serializable {
    public static final Parcelable.Creator<FlowControl> CREATOR = new Creator();

    @SerializedName("service_params")
    public Serializable actionParams;

    @SerializedName("service_tag")
    public String actionTag;

    @SerializedName("btn_text")
    public String btnText;

    @SerializedName("dynamic_next_btn")
    public Boolean dynamicNextBtn;

    @SerializedName("empty")
    public Boolean emptyBottom;

    @SerializedName("enable")
    public Boolean enable;

    @SerializedName("enable_preview_select_btn")
    public Boolean enablePreviewSelectBtn;

    @SerializedName("force_compile_live_photo")
    public Boolean forceCompileLivePhoto;

    @SerializedName("force_dynamic_sticker_to_image")
    public Boolean forceDynamicStickerToImage;
    public PublishNoLandingStack publishNoLandingStack;

    @SerializedName("ui_tag")
    public String uiTag;

    public static final class Creator implements Parcelable.Creator<FlowControl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowControl createFromParcel(Parcel parcel) {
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
            String string = parcel.readString();
            Serializable serializable = parcel.readSerializable();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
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
            if (parcel.readInt() != 0) {
                boolValueOf6 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FlowControl(boolValueOf, string, serializable, string2, string3, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, boolValueOf6, (PublishNoLandingStack) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowControl[] newArray(int i) {
            return new FlowControl[i];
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
        dest.writeString(this.actionTag);
        dest.writeSerializable(this.actionParams);
        dest.writeString(this.btnText);
        dest.writeString(this.uiTag);
        Boolean bool2 = this.emptyBottom;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.dynamicNextBtn;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.enablePreviewSelectBtn;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.forceDynamicStickerToImage;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        Boolean bool6 = this.forceCompileLivePhoto;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
        dest.writeSerializable(this.publishNoLandingStack);
    }

    public final Serializable getActionParams() {
        return this.actionParams;
    }

    public final String getActionTag() {
        return this.actionTag;
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final Boolean getDynamicNextBtn() {
        return this.dynamicNextBtn;
    }

    public final Boolean getEmptyBottom() {
        return this.emptyBottom;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final Boolean getEnablePreviewSelectBtn() {
        return this.enablePreviewSelectBtn;
    }

    public final Boolean getForceCompileLivePhoto() {
        return this.forceCompileLivePhoto;
    }

    public final Boolean getForceDynamicStickerToImage() {
        return this.forceDynamicStickerToImage;
    }

    public final PublishNoLandingStack getPublishNoLandingStack() {
        return this.publishNoLandingStack;
    }

    public final String getUiTag() {
        return this.uiTag;
    }

    public FlowControl() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setActionParams(Serializable serializable) {
        this.actionParams = serializable;
    }

    public final void setActionTag(String str) {
        this.actionTag = str;
    }

    public final void setBtnText(String str) {
        this.btnText = str;
    }

    public final void setDynamicNextBtn(Boolean bool) {
        this.dynamicNextBtn = bool;
    }

    public final void setEmptyBottom(Boolean bool) {
        this.emptyBottom = bool;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setEnablePreviewSelectBtn(Boolean bool) {
        this.enablePreviewSelectBtn = bool;
    }

    public final void setForceCompileLivePhoto(Boolean bool) {
        this.forceCompileLivePhoto = bool;
    }

    public final void setForceDynamicStickerToImage(Boolean bool) {
        this.forceDynamicStickerToImage = bool;
    }

    public final void setPublishNoLandingStack(PublishNoLandingStack publishNoLandingStack) {
        this.publishNoLandingStack = publishNoLandingStack;
    }

    public final void setUiTag(String str) {
        this.uiTag = str;
    }

    public FlowControl(Boolean bool, String str, Serializable serializable, String str2, String str3, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, PublishNoLandingStack publishNoLandingStack) {
        this.enable = bool;
        this.actionTag = str;
        this.actionParams = serializable;
        this.btnText = str2;
        this.uiTag = str3;
        this.emptyBottom = bool2;
        this.dynamicNextBtn = bool3;
        this.enablePreviewSelectBtn = bool4;
        this.forceDynamicStickerToImage = bool5;
        this.forceCompileLivePhoto = bool6;
        this.publishNoLandingStack = publishNoLandingStack;
    }
}
