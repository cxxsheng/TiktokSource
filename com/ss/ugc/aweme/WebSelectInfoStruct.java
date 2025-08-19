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
public final class WebSelectInfoStruct extends Message<WebSelectInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("encoded_item_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String encodedItemId;

    @SerializedName("source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String source;
    public static final Parcelable.Creator<WebSelectInfoStruct> CREATOR = new C445510HSg(WebSelectInfoStruct.class);
    public static final ProtoAdapter<WebSelectInfoStruct> ADAPTER = new ProtoAdapter_WebSelectInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.encodedItemId);
        parcel.writeString(this.source);
    }

    public static final class ProtoAdapter_WebSelectInfoStruct extends ProtoAdapter<WebSelectInfoStruct> {
        public ProtoAdapter_WebSelectInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, WebSelectInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(WebSelectInfoStruct webSelectInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, webSelectInfoStruct.encodedItemId) + protoAdapter.encodedSizeWithTag(2, webSelectInfoStruct.source) + webSelectInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public WebSelectInfoStruct decode(ProtoReader protoReader) {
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
                            builder.source(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.encoded_item_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, WebSelectInfoStruct webSelectInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, webSelectInfoStruct.encodedItemId);
            protoAdapter.encodeWithTag(protoWriter, 2, webSelectInfoStruct.source);
            protoWriter.writeBytes(webSelectInfoStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<WebSelectInfoStruct, Builder> {
        public String encoded_item_id;
        public String source;

        @Override // com.squareup.wire.Message.Builder
        public WebSelectInfoStruct build() {
            return new WebSelectInfoStruct(this.encoded_item_id, this.source, buildUnknownFields());
        }

        public Builder encoded_item_id(String str) {
            this.encoded_item_id = str;
            return this;
        }

        public Builder source(String str) {
            this.source = str;
            return this;
        }
    }

    public WebSelectInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.encoded_item_id = this.encodedItemId;
        builder.source = this.source;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.encodedItemId, this.source);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.encodedItemId != null) {
            sb.append(", encoded_item_id=");
            sb.append(this.encodedItemId);
        }
        if (this.source != null) {
            sb.append(", source=");
            sb.append(this.source);
        }
        sb.replace(0, 2, "WebSelectInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public WebSelectInfoStruct(Parcel parcel) {
        super(parcel);
        this.encodedItemId = parcel.readString();
        this.source = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WebSelectInfoStruct)) {
            return false;
        }
        WebSelectInfoStruct webSelectInfoStruct = (WebSelectInfoStruct) obj;
        if (unknownFields().equals(webSelectInfoStruct.unknownFields()) && Internal.equals(this.encodedItemId, webSelectInfoStruct.encodedItemId) && Internal.equals(this.source, webSelectInfoStruct.source)) {
            return true;
        }
        return false;
    }

    public WebSelectInfoStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public WebSelectInfoStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.encodedItemId = str;
        this.source = str2;
    }
}
