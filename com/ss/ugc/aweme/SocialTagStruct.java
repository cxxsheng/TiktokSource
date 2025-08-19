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
public final class SocialTagStruct extends Message<SocialTagStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("image")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel image;

    @SerializedName("mob_label")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String mobLabel;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String title;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int type;
    public static final Parcelable.Creator<SocialTagStruct> CREATOR = new C445510HSg(SocialTagStruct.class);
    public static final ProtoAdapter<SocialTagStruct> ADAPTER = new ProtoAdapter_SocialTagStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeParcelable(this.image, i);
        parcel.writeString(this.schema);
        parcel.writeString(this.mobLabel);
        parcel.writeInt(this.type);
    }

    public static final class ProtoAdapter_SocialTagStruct extends ProtoAdapter<SocialTagStruct> {
        public ProtoAdapter_SocialTagStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SocialTagStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SocialTagStruct socialTagStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, socialTagStruct.title) + UrlModel.ADAPTER.encodedSizeWithTag(2, socialTagStruct.image) + protoAdapter.encodedSizeWithTag(3, socialTagStruct.schema) + protoAdapter.encodedSizeWithTag(4, socialTagStruct.mobLabel) + ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(socialTagStruct.type)) + socialTagStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SocialTagStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.type(ProtoAdapter.INT32.decode(protoReader));
                                    }
                                } else {
                                    builder.mob_label(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.image(UrlModel.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.title(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SocialTagStruct socialTagStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, socialTagStruct.title);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, socialTagStruct.image);
            protoAdapter.encodeWithTag(protoWriter, 3, socialTagStruct.schema);
            protoAdapter.encodeWithTag(protoWriter, 4, socialTagStruct.mobLabel);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(socialTagStruct.type));
            protoWriter.writeBytes(socialTagStruct.unknownFields());
        }
    }

    public SocialTagStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SocialTagStruct, Builder> {
        public UrlModel image;
        public String mob_label;
        public String schema;
        public String title;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public SocialTagStruct build() {
            return new SocialTagStruct(this.title, this.image, this.schema, this.mob_label, Integer.valueOf(this.type), buildUnknownFields());
        }

        public Builder image(UrlModel urlModel) {
            this.image = urlModel;
            return this;
        }

        public Builder mob_label(String str) {
            this.mob_label = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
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
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.title, this.image, this.schema, this.mobLabel, Integer.valueOf(this.type));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.image = this.image;
        builder.schema = this.schema;
        builder.mob_label = this.mobLabel;
        builder.type = this.type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.image != null) {
            sb.append(", image=");
            sb.append(this.image);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.mobLabel != null) {
            sb.append(", mob_label=");
            sb.append(this.mobLabel);
        }
        sb.append(", type=");
        sb.append(this.type);
        sb.replace(0, 2, "SocialTagStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SocialTagStruct(Parcel parcel) {
        super(parcel);
        this.title = parcel.readString();
        this.image = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.schema = parcel.readString();
        this.mobLabel = parcel.readString();
        this.type = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SocialTagStruct)) {
            return false;
        }
        SocialTagStruct socialTagStruct = (SocialTagStruct) obj;
        if (unknownFields().equals(socialTagStruct.unknownFields()) && Internal.equals(this.title, socialTagStruct.title) && Internal.equals(this.image, socialTagStruct.image) && Internal.equals(this.schema, socialTagStruct.schema) && Internal.equals(this.mobLabel, socialTagStruct.mobLabel) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(socialTagStruct.type))) {
            return true;
        }
        return false;
    }

    public SocialTagStruct(String str, UrlModel urlModel, String str2, String str3, Integer num) {
        this(str, urlModel, str2, str3, num, ByteString.EMPTY);
    }

    public SocialTagStruct(String str, UrlModel urlModel, String str2, String str3, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.image = urlModel;
        this.schema = str2;
        this.mobLabel = str3;
        this.type = num.intValue();
    }
}
