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
public final class ImageChallengeStruct extends Message<ImageChallengeStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("config_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String configId;

    @SerializedName("inner_publish_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String innerPublishText;

    @SerializedName("inner_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String innerText;

    @SerializedName("input_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String inputText;

    @SerializedName("insert_button_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String insertButtonText;

    @SerializedName("insert_index")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int insertIndex;

    @SerializedName("insert_sub_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String insertSubText;

    @SerializedName("insert_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String insertText;
    public static final Parcelable.Creator<ImageChallengeStruct> CREATOR = new C445510HSg(ImageChallengeStruct.class);
    public static final ProtoAdapter<ImageChallengeStruct> ADAPTER = new ProtoAdapter_ImageChallengeStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.configId);
        parcel.writeString(this.inputText);
        parcel.writeString(this.insertText);
        parcel.writeString(this.insertSubText);
        parcel.writeInt(this.insertIndex);
        parcel.writeString(this.insertButtonText);
        parcel.writeString(this.innerText);
        parcel.writeString(this.innerPublishText);
    }

    public static final class ProtoAdapter_ImageChallengeStruct extends ProtoAdapter<ImageChallengeStruct> {
        public ProtoAdapter_ImageChallengeStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ImageChallengeStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImageChallengeStruct imageChallengeStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, imageChallengeStruct.configId) + protoAdapter.encodedSizeWithTag(2, imageChallengeStruct.inputText) + protoAdapter.encodedSizeWithTag(3, imageChallengeStruct.insertText) + protoAdapter.encodedSizeWithTag(4, imageChallengeStruct.insertSubText) + ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(imageChallengeStruct.insertIndex)) + protoAdapter.encodedSizeWithTag(6, imageChallengeStruct.insertButtonText) + protoAdapter.encodedSizeWithTag(7, imageChallengeStruct.innerText) + protoAdapter.encodedSizeWithTag(8, imageChallengeStruct.innerPublishText) + imageChallengeStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImageChallengeStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.config_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.input_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.insert_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.insert_sub_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.insert_index(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.insert_button_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.inner_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.inner_publish_text(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ImageChallengeStruct imageChallengeStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, imageChallengeStruct.configId);
            protoAdapter.encodeWithTag(protoWriter, 2, imageChallengeStruct.inputText);
            protoAdapter.encodeWithTag(protoWriter, 3, imageChallengeStruct.insertText);
            protoAdapter.encodeWithTag(protoWriter, 4, imageChallengeStruct.insertSubText);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(imageChallengeStruct.insertIndex));
            protoAdapter.encodeWithTag(protoWriter, 6, imageChallengeStruct.insertButtonText);
            protoAdapter.encodeWithTag(protoWriter, 7, imageChallengeStruct.innerText);
            protoAdapter.encodeWithTag(protoWriter, 8, imageChallengeStruct.innerPublishText);
            protoWriter.writeBytes(imageChallengeStruct.unknownFields());
        }
    }

    public ImageChallengeStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ImageChallengeStruct, Builder> {
        public String config_id;
        public String inner_publish_text;
        public String inner_text;
        public String input_text;
        public String insert_button_text;
        public int insert_index;
        public String insert_sub_text;
        public String insert_text;

        @Override // com.squareup.wire.Message.Builder
        public ImageChallengeStruct build() {
            return new ImageChallengeStruct(this.config_id, this.input_text, this.insert_text, this.insert_sub_text, Integer.valueOf(this.insert_index), this.insert_button_text, this.inner_text, this.inner_publish_text, buildUnknownFields());
        }

        public Builder config_id(String str) {
            this.config_id = str;
            return this;
        }

        public Builder inner_publish_text(String str) {
            this.inner_publish_text = str;
            return this;
        }

        public Builder inner_text(String str) {
            this.inner_text = str;
            return this;
        }

        public Builder input_text(String str) {
            this.input_text = str;
            return this;
        }

        public Builder insert_button_text(String str) {
            this.insert_button_text = str;
            return this;
        }

        public Builder insert_sub_text(String str) {
            this.insert_sub_text = str;
            return this;
        }

        public Builder insert_text(String str) {
            this.insert_text = str;
            return this;
        }

        public Builder insert_index(Integer num) {
            if (num == null) {
                return this;
            }
            this.insert_index = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.config_id = this.configId;
        builder.input_text = this.inputText;
        builder.insert_text = this.insertText;
        builder.insert_sub_text = this.insertSubText;
        builder.insert_index = this.insertIndex;
        builder.insert_button_text = this.insertButtonText;
        builder.inner_text = this.innerText;
        builder.inner_publish_text = this.innerPublishText;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.configId, this.inputText, this.insertText, this.insertSubText, Integer.valueOf(this.insertIndex), this.insertButtonText, this.innerText, this.innerPublishText);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.configId != null) {
            sb.append(", config_id=");
            sb.append(this.configId);
        }
        if (this.inputText != null) {
            sb.append(", input_text=");
            sb.append(this.inputText);
        }
        if (this.insertText != null) {
            sb.append(", insert_text=");
            sb.append(this.insertText);
        }
        if (this.insertSubText != null) {
            sb.append(", insert_sub_text=");
            sb.append(this.insertSubText);
        }
        sb.append(", insert_index=");
        sb.append(this.insertIndex);
        if (this.insertButtonText != null) {
            sb.append(", insert_button_text=");
            sb.append(this.insertButtonText);
        }
        if (this.innerText != null) {
            sb.append(", inner_text=");
            sb.append(this.innerText);
        }
        if (this.innerPublishText != null) {
            sb.append(", inner_publish_text=");
            sb.append(this.innerPublishText);
        }
        sb.replace(0, 2, "ImageChallengeStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ImageChallengeStruct(Parcel parcel) {
        super(parcel);
        this.configId = parcel.readString();
        this.inputText = parcel.readString();
        this.insertText = parcel.readString();
        this.insertSubText = parcel.readString();
        this.insertIndex = parcel.readInt();
        this.insertButtonText = parcel.readString();
        this.innerText = parcel.readString();
        this.innerPublishText = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageChallengeStruct)) {
            return false;
        }
        ImageChallengeStruct imageChallengeStruct = (ImageChallengeStruct) obj;
        if (unknownFields().equals(imageChallengeStruct.unknownFields()) && Internal.equals(this.configId, imageChallengeStruct.configId) && Internal.equals(this.inputText, imageChallengeStruct.inputText) && Internal.equals(this.insertText, imageChallengeStruct.insertText) && Internal.equals(this.insertSubText, imageChallengeStruct.insertSubText) && Internal.equals(Integer.valueOf(this.insertIndex), Integer.valueOf(imageChallengeStruct.insertIndex)) && Internal.equals(this.insertButtonText, imageChallengeStruct.insertButtonText) && Internal.equals(this.innerText, imageChallengeStruct.innerText) && Internal.equals(this.innerPublishText, imageChallengeStruct.innerPublishText)) {
            return true;
        }
        return false;
    }

    public ImageChallengeStruct(String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7) {
        this(str, str2, str3, str4, num, str5, str6, str7, ByteString.EMPTY);
    }

    public ImageChallengeStruct(String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.configId = str;
        this.inputText = str2;
        this.insertText = str3;
        this.insertSubText = str4;
        this.insertIndex = num.intValue();
        this.insertButtonText = str5;
        this.innerText = str6;
        this.innerPublishText = str7;
    }
}
