package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class XiguaGuide extends Message<XiguaGuide, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("guide")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 1)
    public boolean guide;

    @SerializedName("guide_popup")
    @WireField(adapter = "com.ss.ugc.aweme.XiguaGuidePopup#ADAPTER", tag = 7)
    public XiguaGuidePopup guidePopup;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel icon;

    @SerializedName("label_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String labelText;

    @SerializedName("min_ratio")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String minRatio;

    @SerializedName("play_done_control")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int playDoneControl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String title;
    public static final Parcelable.Creator<XiguaGuide> CREATOR = new C445510HSg(XiguaGuide.class);
    public static final ProtoAdapter<XiguaGuide> ADAPTER = new ProtoAdapter_XiguaGuide();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.guide ? (byte) 1 : (byte) 0);
        parcel.writeString(this.minRatio);
        parcel.writeString(this.labelText);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.title);
        parcel.writeInt(this.playDoneControl);
        parcel.writeParcelable(this.guidePopup, i);
    }

    public static final class ProtoAdapter_XiguaGuide extends ProtoAdapter<XiguaGuide> {
        public ProtoAdapter_XiguaGuide() {
            super(FieldEncoding.LENGTH_DELIMITED, XiguaGuide.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(XiguaGuide xiguaGuide) {
            int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(xiguaGuide.guide));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, xiguaGuide.minRatio) + protoAdapter.encodedSizeWithTag(3, xiguaGuide.labelText) + UrlModel.ADAPTER.encodedSizeWithTag(4, xiguaGuide.icon) + protoAdapter.encodedSizeWithTag(5, xiguaGuide.title) + ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(xiguaGuide.playDoneControl)) + XiguaGuidePopup.ADAPTER.encodedSizeWithTag(7, xiguaGuide.guidePopup) + xiguaGuide.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public XiguaGuide decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.guide(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 2:
                            builder.min_ratio(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.label_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.play_done_control(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.guide_popup(XiguaGuidePopup.ADAPTER.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, XiguaGuide xiguaGuide) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(xiguaGuide.guide));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, xiguaGuide.minRatio);
            protoAdapter.encodeWithTag(protoWriter, 3, xiguaGuide.labelText);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 4, xiguaGuide.icon);
            protoAdapter.encodeWithTag(protoWriter, 5, xiguaGuide.title);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(xiguaGuide.playDoneControl));
            XiguaGuidePopup.ADAPTER.encodeWithTag(protoWriter, 7, xiguaGuide.guidePopup);
            protoWriter.writeBytes(xiguaGuide.unknownFields());
        }
    }

    public XiguaGuide() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<XiguaGuide, Builder> {
        public boolean guide;
        public XiguaGuidePopup guide_popup;
        public UrlModel icon;
        public String label_text;
        public String min_ratio;
        public int play_done_control;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public XiguaGuide build() {
            return new XiguaGuide(Boolean.valueOf(this.guide), this.min_ratio, this.label_text, this.icon, this.title, Integer.valueOf(this.play_done_control), this.guide_popup, buildUnknownFields());
        }

        public Builder guide_popup(XiguaGuidePopup xiguaGuidePopup) {
            this.guide_popup = xiguaGuidePopup;
            return this;
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder label_text(String str) {
            this.label_text = str;
            return this;
        }

        public Builder min_ratio(String str) {
            this.min_ratio = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder guide(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.guide = bool.booleanValue();
            return this;
        }

        public Builder play_done_control(Integer num) {
            if (num == null) {
                return this;
            }
            this.play_done_control = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.guide = this.guide;
        builder.min_ratio = this.minRatio;
        builder.label_text = this.labelText;
        builder.icon = this.icon;
        builder.title = this.title;
        builder.play_done_control = this.playDoneControl;
        builder.guide_popup = this.guidePopup;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.guide), this.minRatio, this.labelText, this.icon, this.title, Integer.valueOf(this.playDoneControl), this.guidePopup);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", guide=");
        sb.append(this.guide);
        if (this.minRatio != null) {
            sb.append(", min_ratio=");
            sb.append(this.minRatio);
        }
        if (this.labelText != null) {
            sb.append(", label_text=");
            sb.append(this.labelText);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        sb.append(", play_done_control=");
        sb.append(this.playDoneControl);
        if (this.guidePopup != null) {
            sb.append(", guide_popup=");
            sb.append(this.guidePopup);
        }
        sb.replace(0, 2, "XiguaGuide{");
        sb.append('}');
        return sb.toString();
    }

    public XiguaGuide(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.guide = z;
        this.minRatio = parcel.readString();
        this.labelText = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
        this.playDoneControl = parcel.readInt();
        this.guidePopup = (XiguaGuidePopup) parcel.readParcelable(XiguaGuidePopup.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof XiguaGuide)) {
            return false;
        }
        XiguaGuide xiguaGuide = (XiguaGuide) obj;
        if (unknownFields().equals(xiguaGuide.unknownFields()) && Internal.equals(Boolean.valueOf(this.guide), Boolean.valueOf(xiguaGuide.guide)) && Internal.equals(this.minRatio, xiguaGuide.minRatio) && Internal.equals(this.labelText, xiguaGuide.labelText) && Internal.equals(this.icon, xiguaGuide.icon) && Internal.equals(this.title, xiguaGuide.title) && Internal.equals(Integer.valueOf(this.playDoneControl), Integer.valueOf(xiguaGuide.playDoneControl)) && Internal.equals(this.guidePopup, xiguaGuide.guidePopup)) {
            return true;
        }
        return false;
    }

    public XiguaGuide(Boolean bool, String str, String str2, UrlModel urlModel, String str3, Integer num, XiguaGuidePopup xiguaGuidePopup) {
        this(bool, str, str2, urlModel, str3, num, xiguaGuidePopup, ByteString.EMPTY);
    }

    public XiguaGuide(Boolean bool, String str, String str2, UrlModel urlModel, String str3, Integer num, XiguaGuidePopup xiguaGuidePopup, ByteString byteString) {
        super(ADAPTER, byteString);
        this.guide = bool.booleanValue();
        this.minRatio = str;
        this.labelText = str2;
        this.icon = urlModel;
        this.title = str3;
        this.playDoneControl = num.intValue();
        this.guidePopup = xiguaGuidePopup;
    }
}
