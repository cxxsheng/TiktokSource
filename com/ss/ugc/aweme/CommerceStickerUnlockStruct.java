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
public final class CommerceStickerUnlockStruct extends Message<CommerceStickerUnlockStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String desc;

    @SerializedName("open_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String openUrl;

    @SerializedName("web_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String webUrl;
    public static final Parcelable.Creator<CommerceStickerUnlockStruct> CREATOR = new C445510HSg(CommerceStickerUnlockStruct.class);
    public static final ProtoAdapter<CommerceStickerUnlockStruct> ADAPTER = new ProtoAdapter_CommerceStickerUnlockStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.desc);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.openUrl);
    }

    public static final class ProtoAdapter_CommerceStickerUnlockStruct extends ProtoAdapter<CommerceStickerUnlockStruct> {
        public ProtoAdapter_CommerceStickerUnlockStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CommerceStickerUnlockStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CommerceStickerUnlockStruct commerceStickerUnlockStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, commerceStickerUnlockStruct.desc) + protoAdapter.encodedSizeWithTag(2, commerceStickerUnlockStruct.webUrl) + protoAdapter.encodedSizeWithTag(3, commerceStickerUnlockStruct.openUrl) + commerceStickerUnlockStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CommerceStickerUnlockStruct decode(ProtoReader protoReader) {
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
                                builder.open_url(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.web_url(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.desc(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CommerceStickerUnlockStruct commerceStickerUnlockStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, commerceStickerUnlockStruct.desc);
            protoAdapter.encodeWithTag(protoWriter, 2, commerceStickerUnlockStruct.webUrl);
            protoAdapter.encodeWithTag(protoWriter, 3, commerceStickerUnlockStruct.openUrl);
            protoWriter.writeBytes(commerceStickerUnlockStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CommerceStickerUnlockStruct, Builder> {
        public String desc;
        public String open_url;
        public String web_url;

        @Override // com.squareup.wire.Message.Builder
        public CommerceStickerUnlockStruct build() {
            return new CommerceStickerUnlockStruct(this.desc, this.web_url, this.open_url, buildUnknownFields());
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder open_url(String str) {
            this.open_url = str;
            return this;
        }

        public Builder web_url(String str) {
            this.web_url = str;
            return this;
        }
    }

    public CommerceStickerUnlockStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.desc = this.desc;
        builder.web_url = this.webUrl;
        builder.open_url = this.openUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.desc, this.webUrl, this.openUrl);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.webUrl != null) {
            sb.append(", web_url=");
            sb.append(this.webUrl);
        }
        if (this.openUrl != null) {
            sb.append(", open_url=");
            sb.append(this.openUrl);
        }
        sb.replace(0, 2, "CommerceStickerUnlockStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CommerceStickerUnlockStruct(Parcel parcel) {
        super(parcel);
        this.desc = parcel.readString();
        this.webUrl = parcel.readString();
        this.openUrl = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommerceStickerUnlockStruct)) {
            return false;
        }
        CommerceStickerUnlockStruct commerceStickerUnlockStruct = (CommerceStickerUnlockStruct) obj;
        if (unknownFields().equals(commerceStickerUnlockStruct.unknownFields()) && Internal.equals(this.desc, commerceStickerUnlockStruct.desc) && Internal.equals(this.webUrl, commerceStickerUnlockStruct.webUrl) && Internal.equals(this.openUrl, commerceStickerUnlockStruct.openUrl)) {
            return true;
        }
        return false;
    }

    public CommerceStickerUnlockStruct(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public CommerceStickerUnlockStruct(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.desc = str;
        this.webUrl = str2;
        this.openUrl = str3;
    }
}
