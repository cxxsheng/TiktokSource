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

/* loaded from: classes49.dex */
public final class SelectUGBarInfo extends Message<SelectUGBarInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bar_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String barId;

    @SerializedName("client_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String clientExtra;

    @SerializedName("lynx_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String lynxExtra;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String schema;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String text;
    public static final Parcelable.Creator<SelectUGBarInfo> CREATOR = new C445510HSg(SelectUGBarInfo.class);
    public static final ProtoAdapter<SelectUGBarInfo> ADAPTER = new ProtoAdapter_SelectUGBarInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.barId);
        parcel.writeString(this.text);
        parcel.writeString(this.schema);
        parcel.writeString(this.clientExtra);
        parcel.writeString(this.lynxExtra);
    }

    public static final class ProtoAdapter_SelectUGBarInfo extends ProtoAdapter<SelectUGBarInfo> {
        public ProtoAdapter_SelectUGBarInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, SelectUGBarInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SelectUGBarInfo selectUGBarInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, selectUGBarInfo.barId) + protoAdapter.encodedSizeWithTag(2, selectUGBarInfo.text) + protoAdapter.encodedSizeWithTag(3, selectUGBarInfo.schema) + protoAdapter.encodedSizeWithTag(4, selectUGBarInfo.clientExtra) + protoAdapter.encodedSizeWithTag(5, selectUGBarInfo.lynxExtra) + selectUGBarInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SelectUGBarInfo decode(ProtoReader protoReader) {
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
                                        builder.lynx_extra(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.client_extra(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.bar_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SelectUGBarInfo selectUGBarInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, selectUGBarInfo.barId);
            protoAdapter.encodeWithTag(protoWriter, 2, selectUGBarInfo.text);
            protoAdapter.encodeWithTag(protoWriter, 3, selectUGBarInfo.schema);
            protoAdapter.encodeWithTag(protoWriter, 4, selectUGBarInfo.clientExtra);
            protoAdapter.encodeWithTag(protoWriter, 5, selectUGBarInfo.lynxExtra);
            protoWriter.writeBytes(selectUGBarInfo.unknownFields());
        }
    }

    public SelectUGBarInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SelectUGBarInfo, Builder> {
        public String bar_id;
        public String client_extra;
        public String lynx_extra;
        public String schema;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public SelectUGBarInfo build() {
            return new SelectUGBarInfo(this.bar_id, this.text, this.schema, this.client_extra, this.lynx_extra, buildUnknownFields());
        }

        public Builder bar_id(String str) {
            this.bar_id = str;
            return this;
        }

        public Builder client_extra(String str) {
            this.client_extra = str;
            return this;
        }

        public Builder lynx_extra(String str) {
            this.lynx_extra = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.barId, this.text, this.schema, this.clientExtra, this.lynxExtra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.bar_id = this.barId;
        builder.text = this.text;
        builder.schema = this.schema;
        builder.client_extra = this.clientExtra;
        builder.lynx_extra = this.lynxExtra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.barId != null) {
            sb.append(", bar_id=");
            sb.append(this.barId);
        }
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.clientExtra != null) {
            sb.append(", client_extra=");
            sb.append(this.clientExtra);
        }
        if (this.lynxExtra != null) {
            sb.append(", lynx_extra=");
            sb.append(this.lynxExtra);
        }
        sb.replace(0, 2, "SelectUGBarInfo{");
        sb.append('}');
        return sb.toString();
    }

    public SelectUGBarInfo(Parcel parcel) {
        super(parcel);
        this.barId = parcel.readString();
        this.text = parcel.readString();
        this.schema = parcel.readString();
        this.clientExtra = parcel.readString();
        this.lynxExtra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SelectUGBarInfo)) {
            return false;
        }
        SelectUGBarInfo selectUGBarInfo = (SelectUGBarInfo) obj;
        if (unknownFields().equals(selectUGBarInfo.unknownFields()) && Internal.equals(this.barId, selectUGBarInfo.barId) && Internal.equals(this.text, selectUGBarInfo.text) && Internal.equals(this.schema, selectUGBarInfo.schema) && Internal.equals(this.clientExtra, selectUGBarInfo.clientExtra) && Internal.equals(this.lynxExtra, selectUGBarInfo.lynxExtra)) {
            return true;
        }
        return false;
    }

    public SelectUGBarInfo(String str, String str2, String str3, String str4, String str5) {
        this(str, str2, str3, str4, str5, ByteString.EMPTY);
    }

    public SelectUGBarInfo(String str, String str2, String str3, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.barId = str;
        this.text = str2;
        this.schema = str3;
        this.clientExtra = str4;
        this.lynxExtra = str5;
    }
}
