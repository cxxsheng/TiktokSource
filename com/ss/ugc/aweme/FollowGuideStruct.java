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
public final class FollowGuideStruct extends Message<FollowGuideStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("guide_tag")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String guideTag;

    @SerializedName("label_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String labelText;

    @SerializedName("trigger_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int triggerType;
    public static final Parcelable.Creator<FollowGuideStruct> CREATOR = new C445510HSg(FollowGuideStruct.class);
    public static final ProtoAdapter<FollowGuideStruct> ADAPTER = new ProtoAdapter_FollowGuideStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.guideTag);
        parcel.writeString(this.labelText);
        parcel.writeInt(this.triggerType);
    }

    public static final class ProtoAdapter_FollowGuideStruct extends ProtoAdapter<FollowGuideStruct> {
        public ProtoAdapter_FollowGuideStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, FollowGuideStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FollowGuideStruct followGuideStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, followGuideStruct.guideTag) + protoAdapter.encodedSizeWithTag(2, followGuideStruct.labelText) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(followGuideStruct.triggerType)) + followGuideStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FollowGuideStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.trigger_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.label_text(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.guide_tag(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FollowGuideStruct followGuideStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, followGuideStruct.guideTag);
            protoAdapter.encodeWithTag(protoWriter, 2, followGuideStruct.labelText);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(followGuideStruct.triggerType));
            protoWriter.writeBytes(followGuideStruct.unknownFields());
        }
    }

    public FollowGuideStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FollowGuideStruct, Builder> {
        public String guide_tag;
        public String label_text;
        public int trigger_type;

        @Override // com.squareup.wire.Message.Builder
        public FollowGuideStruct build() {
            return new FollowGuideStruct(this.guide_tag, this.label_text, Integer.valueOf(this.trigger_type), buildUnknownFields());
        }

        public Builder guide_tag(String str) {
            this.guide_tag = str;
            return this;
        }

        public Builder label_text(String str) {
            this.label_text = str;
            return this;
        }

        public Builder trigger_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.trigger_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.guide_tag = this.guideTag;
        builder.label_text = this.labelText;
        builder.trigger_type = this.triggerType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.guideTag, this.labelText, Integer.valueOf(this.triggerType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.guideTag != null) {
            sb.append(", guide_tag=");
            sb.append(this.guideTag);
        }
        if (this.labelText != null) {
            sb.append(", label_text=");
            sb.append(this.labelText);
        }
        sb.append(", trigger_type=");
        sb.append(this.triggerType);
        sb.replace(0, 2, "FollowGuideStruct{");
        sb.append('}');
        return sb.toString();
    }

    public FollowGuideStruct(Parcel parcel) {
        super(parcel);
        this.guideTag = parcel.readString();
        this.labelText = parcel.readString();
        this.triggerType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FollowGuideStruct)) {
            return false;
        }
        FollowGuideStruct followGuideStruct = (FollowGuideStruct) obj;
        if (unknownFields().equals(followGuideStruct.unknownFields()) && Internal.equals(this.guideTag, followGuideStruct.guideTag) && Internal.equals(this.labelText, followGuideStruct.labelText) && Internal.equals(Integer.valueOf(this.triggerType), Integer.valueOf(followGuideStruct.triggerType))) {
            return true;
        }
        return false;
    }

    public FollowGuideStruct(String str, String str2, Integer num) {
        this(str, str2, num, ByteString.EMPTY);
    }

    public FollowGuideStruct(String str, String str2, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.guideTag = str;
        this.labelText = str2;
        this.triggerType = num.intValue();
    }
}
