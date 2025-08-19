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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class LabelMultiTextsInfo extends Message<LabelMultiTextsInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("style")
    @WireField(adapter = "com.ss.ugc.aweme.LabelMultiTextsStyle#ADAPTER", tag = 2)
    public LabelMultiTextsStyle style;

    @SerializedName("texts")
    @WireField(adapter = "com.ss.ugc.aweme.LabelTextInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<LabelTextInfo> texts;
    public static final Parcelable.Creator<LabelMultiTextsInfo> CREATOR = new C445510HSg(LabelMultiTextsInfo.class);
    public static final ProtoAdapter<LabelMultiTextsInfo> ADAPTER = new ProtoAdapter_LabelMultiTextsInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.texts);
        parcel.writeParcelable(this.style, i);
    }

    public static final class ProtoAdapter_LabelMultiTextsInfo extends ProtoAdapter<LabelMultiTextsInfo> {
        public ProtoAdapter_LabelMultiTextsInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, LabelMultiTextsInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LabelMultiTextsInfo labelMultiTextsInfo) {
            return LabelTextInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, labelMultiTextsInfo.texts) + LabelMultiTextsStyle.ADAPTER.encodedSizeWithTag(2, labelMultiTextsInfo.style) + labelMultiTextsInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LabelMultiTextsInfo decode(ProtoReader protoReader) {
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
                            builder.style(LabelMultiTextsStyle.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.texts.add(LabelTextInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LabelMultiTextsInfo labelMultiTextsInfo) {
            LabelTextInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, labelMultiTextsInfo.texts);
            LabelMultiTextsStyle.ADAPTER.encodeWithTag(protoWriter, 2, labelMultiTextsInfo.style);
            protoWriter.writeBytes(labelMultiTextsInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<LabelMultiTextsInfo, Builder> {
        public LabelMultiTextsStyle style;
        public List<LabelTextInfo> texts = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public LabelMultiTextsInfo build() {
            return new LabelMultiTextsInfo(this.texts, this.style, buildUnknownFields());
        }

        public Builder style(LabelMultiTextsStyle labelMultiTextsStyle) {
            this.style = labelMultiTextsStyle;
            return this;
        }

        public Builder texts(List<LabelTextInfo> list) {
            Internal.checkElementsNotNull(list);
            this.texts = list;
            return this;
        }
    }

    public LabelMultiTextsInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.texts = Internal.copyOf("texts", this.texts);
        builder.style = this.style;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.texts, this.style);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<LabelTextInfo> list = this.texts;
        if (list != null && !list.isEmpty()) {
            sb.append(", texts=");
            sb.append(this.texts);
        }
        if (this.style != null) {
            sb.append(", style=");
            sb.append(this.style);
        }
        sb.replace(0, 2, "LabelMultiTextsInfo{");
        sb.append('}');
        return sb.toString();
    }

    public LabelMultiTextsInfo(Parcel parcel) {
        super(parcel);
        this.texts = parcel.createTypedArrayList(LabelTextInfo.CREATOR);
        this.style = (LabelMultiTextsStyle) parcel.readParcelable(LabelMultiTextsStyle.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LabelMultiTextsInfo)) {
            return false;
        }
        LabelMultiTextsInfo labelMultiTextsInfo = (LabelMultiTextsInfo) obj;
        if (unknownFields().equals(labelMultiTextsInfo.unknownFields()) && Internal.equals(this.texts, labelMultiTextsInfo.texts) && Internal.equals(this.style, labelMultiTextsInfo.style)) {
            return true;
        }
        return false;
    }

    public LabelMultiTextsInfo(List<LabelTextInfo> list, LabelMultiTextsStyle labelMultiTextsStyle) {
        this(list, labelMultiTextsStyle, ByteString.EMPTY);
    }

    public LabelMultiTextsInfo(List<LabelTextInfo> list, LabelMultiTextsStyle labelMultiTextsStyle, ByteString byteString) {
        super(ADAPTER, byteString);
        this.texts = Internal.immutableCopyOf("texts", list);
        this.style = labelMultiTextsStyle;
    }
}
