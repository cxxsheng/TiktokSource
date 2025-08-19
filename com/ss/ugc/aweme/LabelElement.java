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
public final class LabelElement extends Message<LabelElement, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("data_ref")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String dataRef;

    @SerializedName("event_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String eventId;

    @SerializedName("multi_images")
    @WireField(adapter = "com.ss.ugc.aweme.LabelMultiImagesInfo#ADAPTER", tag = 4)
    public LabelMultiImagesInfo multiImages;

    @SerializedName("multi_texts")
    @WireField(adapter = "com.ss.ugc.aweme.LabelMultiTextsInfo#ADAPTER", tag = 3)
    public LabelMultiTextsInfo multiTexts;

    @SerializedName("text")
    @WireField(adapter = "com.ss.ugc.aweme.LabelTextInfo#ADAPTER", tag = 2)
    public LabelTextInfo text;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int type;
    public static final Parcelable.Creator<LabelElement> CREATOR = new C445510HSg(LabelElement.class);
    public static final ProtoAdapter<LabelElement> ADAPTER = new ProtoAdapter_LabelElement();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.text, i);
        parcel.writeParcelable(this.multiTexts, i);
        parcel.writeParcelable(this.multiImages, i);
        parcel.writeString(this.eventId);
        parcel.writeString(this.dataRef);
    }

    public static final class ProtoAdapter_LabelElement extends ProtoAdapter<LabelElement> {
        public ProtoAdapter_LabelElement() {
            super(FieldEncoding.LENGTH_DELIMITED, LabelElement.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LabelElement labelElement) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(labelElement.type)) + LabelTextInfo.ADAPTER.encodedSizeWithTag(2, labelElement.text) + LabelMultiTextsInfo.ADAPTER.encodedSizeWithTag(3, labelElement.multiTexts) + LabelMultiImagesInfo.ADAPTER.encodedSizeWithTag(4, labelElement.multiImages);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(5, labelElement.eventId) + protoAdapter.encodedSizeWithTag(6, labelElement.dataRef) + labelElement.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LabelElement decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.text(LabelTextInfo.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.multi_texts(LabelMultiTextsInfo.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.multi_images(LabelMultiImagesInfo.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.event_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.data_ref(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, LabelElement labelElement) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(labelElement.type));
            LabelTextInfo.ADAPTER.encodeWithTag(protoWriter, 2, labelElement.text);
            LabelMultiTextsInfo.ADAPTER.encodeWithTag(protoWriter, 3, labelElement.multiTexts);
            LabelMultiImagesInfo.ADAPTER.encodeWithTag(protoWriter, 4, labelElement.multiImages);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 5, labelElement.eventId);
            protoAdapter.encodeWithTag(protoWriter, 6, labelElement.dataRef);
            protoWriter.writeBytes(labelElement.unknownFields());
        }
    }

    public LabelElement() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LabelElement, Builder> {
        public String data_ref;
        public String event_id;
        public LabelMultiImagesInfo multi_images;
        public LabelMultiTextsInfo multi_texts;
        public LabelTextInfo text;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public LabelElement build() {
            return new LabelElement(Integer.valueOf(this.type), this.text, this.multi_texts, this.multi_images, this.event_id, this.data_ref, buildUnknownFields());
        }

        public Builder data_ref(String str) {
            this.data_ref = str;
            return this;
        }

        public Builder event_id(String str) {
            this.event_id = str;
            return this;
        }

        public Builder multi_images(LabelMultiImagesInfo labelMultiImagesInfo) {
            this.multi_images = labelMultiImagesInfo;
            return this;
        }

        public Builder multi_texts(LabelMultiTextsInfo labelMultiTextsInfo) {
            this.multi_texts = labelMultiTextsInfo;
            return this;
        }

        public Builder text(LabelTextInfo labelTextInfo) {
            this.text = labelTextInfo;
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), this.text, this.multiTexts, this.multiImages, this.eventId, this.dataRef);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.text = this.text;
        builder.multi_texts = this.multiTexts;
        builder.multi_images = this.multiImages;
        builder.event_id = this.eventId;
        builder.data_ref = this.dataRef;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.multiTexts != null) {
            sb.append(", multi_texts=");
            sb.append(this.multiTexts);
        }
        if (this.multiImages != null) {
            sb.append(", multi_images=");
            sb.append(this.multiImages);
        }
        if (this.eventId != null) {
            sb.append(", event_id=");
            sb.append(this.eventId);
        }
        if (this.dataRef != null) {
            sb.append(", data_ref=");
            sb.append(this.dataRef);
        }
        sb.replace(0, 2, "LabelElement{");
        sb.append('}');
        return sb.toString();
    }

    public LabelElement(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.text = (LabelTextInfo) parcel.readParcelable(LabelTextInfo.class.getClassLoader());
        this.multiTexts = (LabelMultiTextsInfo) parcel.readParcelable(LabelMultiTextsInfo.class.getClassLoader());
        this.multiImages = (LabelMultiImagesInfo) parcel.readParcelable(LabelMultiImagesInfo.class.getClassLoader());
        this.eventId = parcel.readString();
        this.dataRef = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LabelElement)) {
            return false;
        }
        LabelElement labelElement = (LabelElement) obj;
        if (unknownFields().equals(labelElement.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(labelElement.type)) && Internal.equals(this.text, labelElement.text) && Internal.equals(this.multiTexts, labelElement.multiTexts) && Internal.equals(this.multiImages, labelElement.multiImages) && Internal.equals(this.eventId, labelElement.eventId) && Internal.equals(this.dataRef, labelElement.dataRef)) {
            return true;
        }
        return false;
    }

    public LabelElement(Integer num, LabelTextInfo labelTextInfo, LabelMultiTextsInfo labelMultiTextsInfo, LabelMultiImagesInfo labelMultiImagesInfo, String str, String str2) {
        this(num, labelTextInfo, labelMultiTextsInfo, labelMultiImagesInfo, str, str2, ByteString.EMPTY);
    }

    public LabelElement(Integer num, LabelTextInfo labelTextInfo, LabelMultiTextsInfo labelMultiTextsInfo, LabelMultiImagesInfo labelMultiImagesInfo, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.text = labelTextInfo;
        this.multiTexts = labelMultiTextsInfo;
        this.multiImages = labelMultiImagesInfo;
        this.eventId = str;
        this.dataRef = str2;
    }
}
