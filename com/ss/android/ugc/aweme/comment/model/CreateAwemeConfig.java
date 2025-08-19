package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes5.dex */
public final class CreateAwemeConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<CreateAwemeConfig> CREATOR = new C445510HSg(CreateAwemeConfig.class);

    @SerializedName("create_aweme_button_text")
    public String buttonText;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("create_aweme_toast")
    public String guideToast;

    @SerializedName("create_aweme_toast_type")
    public Integer guideType;

    @SerializedName("text")
    public String text;

    @SerializedName("text_extra")
    public List<CreateAwemeTextExtra> textExtra;

    @SerializedName("text_prefix_end")
    public Integer textPrefixEnd;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.text);
        parcel.writeString(this.content);
        parcel.writeTypedList(this.textExtra);
        if (this.textPrefixEnd == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.textPrefixEnd.intValue());
        }
        parcel.writeString(this.buttonText);
        parcel.writeString(this.guideToast);
        if (this.guideType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.guideType.intValue());
        }
    }

    public CreateAwemeConfig() {
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getGuideToast() {
        return this.guideToast;
    }

    public final Integer getGuideType() {
        return this.guideType;
    }

    public final String getText() {
        return this.text;
    }

    public final List<CreateAwemeTextExtra> getTextExtra() {
        return this.textExtra;
    }

    public final Integer getTextPrefixEnd() {
        return this.textPrefixEnd;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setGuideToast(String str) {
        this.guideToast = str;
    }

    public final void setGuideType(Integer num) {
        this.guideType = num;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextExtra(List<CreateAwemeTextExtra> list) {
        this.textExtra = list;
    }

    public final void setTextPrefixEnd(Integer num) {
        this.textPrefixEnd = num;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public CreateAwemeConfig(Parcel parcel) {
        this.title = parcel.readString();
        this.text = parcel.readString();
        this.content = parcel.readString();
        this.textExtra = parcel.createTypedArrayList(CreateAwemeTextExtra.CREATOR);
        if (parcel.readByte() == 0) {
            this.textPrefixEnd = null;
        } else {
            this.textPrefixEnd = Integer.valueOf(parcel.readInt());
        }
        this.buttonText = parcel.readString();
        this.guideToast = parcel.readString();
        if (parcel.readByte() == 0) {
            this.guideType = null;
        } else {
            this.guideType = Integer.valueOf(parcel.readInt());
        }
    }
}
