package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PreviewExtendArea implements Serializable, Parcelable {
    public static final Parcelable.Creator<PreviewExtendArea> CREATOR = new C445510HSg(PreviewExtendArea.class);
    public static final Companion Companion = new Companion();

    @SerializedName("button_part")
    public String buttonPart;

    @SerializedName("extend_icon")
    public LiveImageModel extendIcon;

    @SerializedName("extend_pre_text")
    public String extendPreText;

    @SerializedName("extend_text")
    public String extendText;

    @SerializedName("extend_type")
    public int extendType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;
    public boolean hasExtendAreaShown;

    @SerializedName("icon_type")
    public int icontype;

    @SerializedName("right_part")
    public List<Part> rightPart;

    @SerializedName("use_marquee")
    public int useMarquee;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.extendIcon, i);
        parcel.writeString(this.extendPreText);
        parcel.writeString(this.extendText);
        parcel.writeInt(this.extendType);
        parcel.writeInt(this.useMarquee);
        parcel.writeString(this.extra);
        parcel.writeInt(this.icontype);
        parcel.writeTypedList(this.rightPart);
        parcel.writeString(this.buttonPart);
        parcel.writeByte(this.hasExtendAreaShown ? (byte) 1 : (byte) 0);
    }

    public PreviewExtendArea() {
    }

    public final String getButtonPart() {
        return this.buttonPart;
    }

    public final LiveImageModel getExtendIcon() {
        return this.extendIcon;
    }

    public final String getExtendPreText() {
        return this.extendPreText;
    }

    public final String getExtendText() {
        return this.extendText;
    }

    public final int getExtendType() {
        return this.extendType;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final boolean getHasExtendAreaShown() {
        return this.hasExtendAreaShown;
    }

    public final int getIcontype() {
        return this.icontype;
    }

    public final List<Part> getRightPart() {
        return this.rightPart;
    }

    public final int getUseMarquee() {
        return this.useMarquee;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.extendType * 31;
        String str = this.extendText;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (i + iHashCode) * 31;
        String str2 = this.extendPreText;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i3 = (i2 + iHashCode2) * 31;
        LiveImageModel liveImageModel = this.extendIcon;
        if (liveImageModel != null) {
            iHashCode3 = liveImageModel.hashCode();
        }
        return i3 + iHashCode3;
    }

    public final void setButtonPart(String str) {
        this.buttonPart = str;
    }

    public final void setExtendIcon(LiveImageModel liveImageModel) {
        this.extendIcon = liveImageModel;
    }

    public final void setExtendPreText(String str) {
        this.extendPreText = str;
    }

    public final void setExtendText(String str) {
        this.extendText = str;
    }

    public final void setExtendType(int i) {
        this.extendType = i;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setHasExtendAreaShown(boolean z) {
        this.hasExtendAreaShown = z;
    }

    public final void setIcontype(int i) {
        this.icontype = i;
    }

    public final void setRightPart(List<Part> list) {
        this.rightPart = list;
    }

    public final void setUseMarquee(int i) {
        this.useMarquee = i;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(PreviewExtendArea.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.live.PreviewExtendArea");
        PreviewExtendArea previewExtendArea = (PreviewExtendArea) obj;
        if (this.extendType == previewExtendArea.extendType && Intrinsics.areEqual(this.extendText, previewExtendArea.extendText) && Intrinsics.areEqual(this.extendPreText, previewExtendArea.extendPreText)) {
            return true;
        }
        return false;
    }

    public PreviewExtendArea(Parcel parcel) {
        boolean z;
        this.extendIcon = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.extendPreText = parcel.readString();
        this.extendText = parcel.readString();
        this.extendType = parcel.readInt();
        this.useMarquee = parcel.readInt();
        this.extra = parcel.readString();
        this.icontype = parcel.readInt();
        this.rightPart = parcel.createTypedArrayList(Part.CREATOR);
        this.buttonPart = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasExtendAreaShown = z;
    }
}
