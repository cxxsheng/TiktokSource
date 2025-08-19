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
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class XiguaGuidePopup extends Message<XiguaGuidePopup, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("close_control")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int closeControl;

    @SerializedName("jump_confirm_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String jumpConfirmTitle;
    public static final Parcelable.Creator<XiguaGuidePopup> CREATOR = new C445510HSg(XiguaGuidePopup.class);
    public static final ProtoAdapter<XiguaGuidePopup> ADAPTER = new ProtoAdapter_XiguaGuidePopup();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.jumpConfirmTitle);
        parcel.writeInt(this.closeControl);
    }

    public static final class ProtoAdapter_XiguaGuidePopup extends ProtoAdapter<XiguaGuidePopup> {
        public ProtoAdapter_XiguaGuidePopup() {
            super(FieldEncoding.LENGTH_DELIMITED, XiguaGuidePopup.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(XiguaGuidePopup xiguaGuidePopup) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, xiguaGuidePopup.jumpConfirmTitle) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(xiguaGuidePopup.closeControl)) + xiguaGuidePopup.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public XiguaGuidePopup decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.close_control(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.jump_confirm_title(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, XiguaGuidePopup xiguaGuidePopup) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, xiguaGuidePopup.jumpConfirmTitle);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(xiguaGuidePopup.closeControl));
            protoWriter.writeBytes(xiguaGuidePopup.unknownFields());
        }
    }

    public XiguaGuidePopup() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<XiguaGuidePopup, Builder> {
        public int close_control;
        public String jump_confirm_title;

        @Override // com.squareup.wire.Message.Builder
        public XiguaGuidePopup build() {
            return new XiguaGuidePopup(this.jump_confirm_title, Integer.valueOf(this.close_control), buildUnknownFields());
        }

        public Builder jump_confirm_title(String str) {
            this.jump_confirm_title = str;
            return this;
        }

        public Builder close_control(Integer num) {
            if (num == null) {
                return this;
            }
            this.close_control = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.jump_confirm_title = this.jumpConfirmTitle;
        builder.close_control = this.closeControl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.jumpConfirmTitle, Integer.valueOf(this.closeControl));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.jumpConfirmTitle != null) {
            sb.append(", jump_confirm_title=");
            sb.append(this.jumpConfirmTitle);
        }
        sb.append(", close_control=");
        sb.append(this.closeControl);
        sb.replace(0, 2, "XiguaGuidePopup{");
        sb.append('}');
        return sb.toString();
    }

    public XiguaGuidePopup(Parcel parcel) {
        super(parcel);
        this.jumpConfirmTitle = parcel.readString();
        this.closeControl = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof XiguaGuidePopup)) {
            return false;
        }
        XiguaGuidePopup xiguaGuidePopup = (XiguaGuidePopup) obj;
        if (unknownFields().equals(xiguaGuidePopup.unknownFields()) && Internal.equals(this.jumpConfirmTitle, xiguaGuidePopup.jumpConfirmTitle) && Internal.equals(Integer.valueOf(this.closeControl), Integer.valueOf(xiguaGuidePopup.closeControl))) {
            return true;
        }
        return false;
    }

    public XiguaGuidePopup(String str, Integer num) {
        this(str, num, ByteString.EMPTY);
    }

    public XiguaGuidePopup(String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.jumpConfirmTitle = str;
        this.closeControl = num.intValue();
    }
}
