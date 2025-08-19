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
public final class SelectAiBarInfo extends Message<SelectAiBarInfo, Builder> {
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

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String name;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String schema;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String text;
    public static final Parcelable.Creator<SelectAiBarInfo> CREATOR = new C445510HSg(SelectAiBarInfo.class);
    public static final ProtoAdapter<SelectAiBarInfo> ADAPTER = new ProtoAdapter_SelectAiBarInfo();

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
        parcel.writeString(this.name);
    }

    public static final class ProtoAdapter_SelectAiBarInfo extends ProtoAdapter<SelectAiBarInfo> {
        public ProtoAdapter_SelectAiBarInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, SelectAiBarInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SelectAiBarInfo selectAiBarInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, selectAiBarInfo.barId) + protoAdapter.encodedSizeWithTag(2, selectAiBarInfo.text) + protoAdapter.encodedSizeWithTag(3, selectAiBarInfo.schema) + protoAdapter.encodedSizeWithTag(4, selectAiBarInfo.clientExtra) + protoAdapter.encodedSizeWithTag(5, selectAiBarInfo.lynxExtra) + protoAdapter.encodedSizeWithTag(6, selectAiBarInfo.name) + selectAiBarInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SelectAiBarInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.bar_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.client_extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.lynx_extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SelectAiBarInfo selectAiBarInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, selectAiBarInfo.barId);
            protoAdapter.encodeWithTag(protoWriter, 2, selectAiBarInfo.text);
            protoAdapter.encodeWithTag(protoWriter, 3, selectAiBarInfo.schema);
            protoAdapter.encodeWithTag(protoWriter, 4, selectAiBarInfo.clientExtra);
            protoAdapter.encodeWithTag(protoWriter, 5, selectAiBarInfo.lynxExtra);
            protoAdapter.encodeWithTag(protoWriter, 6, selectAiBarInfo.name);
            protoWriter.writeBytes(selectAiBarInfo.unknownFields());
        }
    }

    public SelectAiBarInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SelectAiBarInfo, Builder> {
        public String bar_id;
        public String client_extra;
        public String lynx_extra;
        public String name;
        public String schema;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public SelectAiBarInfo build() {
            return new SelectAiBarInfo(this.bar_id, this.text, this.schema, this.client_extra, this.lynx_extra, this.name, buildUnknownFields());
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

        public Builder name(String str) {
            this.name = str;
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
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.barId, this.text, this.schema, this.clientExtra, this.lynxExtra, this.name);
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
        builder.name = this.name;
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
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        sb.replace(0, 2, "SelectAiBarInfo{");
        sb.append('}');
        return sb.toString();
    }

    public SelectAiBarInfo(Parcel parcel) {
        super(parcel);
        this.barId = parcel.readString();
        this.text = parcel.readString();
        this.schema = parcel.readString();
        this.clientExtra = parcel.readString();
        this.lynxExtra = parcel.readString();
        this.name = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SelectAiBarInfo)) {
            return false;
        }
        SelectAiBarInfo selectAiBarInfo = (SelectAiBarInfo) obj;
        if (unknownFields().equals(selectAiBarInfo.unknownFields()) && Internal.equals(this.barId, selectAiBarInfo.barId) && Internal.equals(this.text, selectAiBarInfo.text) && Internal.equals(this.schema, selectAiBarInfo.schema) && Internal.equals(this.clientExtra, selectAiBarInfo.clientExtra) && Internal.equals(this.lynxExtra, selectAiBarInfo.lynxExtra) && Internal.equals(this.name, selectAiBarInfo.name)) {
            return true;
        }
        return false;
    }

    public SelectAiBarInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this(str, str2, str3, str4, str5, str6, ByteString.EMPTY);
    }

    public SelectAiBarInfo(String str, String str2, String str3, String str4, String str5, String str6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.barId = str;
        this.text = str2;
        this.schema = str3;
        this.clientExtra = str4;
        this.lynxExtra = str5;
        this.name = str6;
    }
}
