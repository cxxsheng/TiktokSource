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
public final class ComponentUrlStruct extends Message<ComponentUrlStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("data_size")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long dataSize;

    @SerializedName("file_cs")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String fileCs;

    @SerializedName("file_hash")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String fileHash;

    @SerializedName("height")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int height;

    @SerializedName("player_access_key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String playerAccessKey;

    @SerializedName("uri")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String uri;

    @SerializedName("url_key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String urlKey;

    @SerializedName("url_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public List<String> urlList;

    @SerializedName("width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int width;
    public static final Parcelable.Creator<ComponentUrlStruct> CREATOR = new C445510HSg(ComponentUrlStruct.class);
    public static final ProtoAdapter<ComponentUrlStruct> ADAPTER = new ProtoAdapter_ComponentUrlStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.uri);
        parcel.writeStringList(this.urlList);
        parcel.writeLong(this.dataSize);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.urlKey);
        parcel.writeString(this.fileHash);
        parcel.writeString(this.fileCs);
        parcel.writeString(this.playerAccessKey);
    }

    public static final class ProtoAdapter_ComponentUrlStruct extends ProtoAdapter<ComponentUrlStruct> {
        public ProtoAdapter_ComponentUrlStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ComponentUrlStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ComponentUrlStruct componentUrlStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, componentUrlStruct.uri) + protoAdapter.asRepeated().encodedSizeWithTag(2, componentUrlStruct.urlList) + ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(componentUrlStruct.dataSize));
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, Integer.valueOf(componentUrlStruct.width)) + protoAdapter2.encodedSizeWithTag(5, Integer.valueOf(componentUrlStruct.height)) + protoAdapter.encodedSizeWithTag(6, componentUrlStruct.urlKey) + protoAdapter.encodedSizeWithTag(7, componentUrlStruct.fileHash) + protoAdapter.encodedSizeWithTag(8, componentUrlStruct.fileCs) + protoAdapter.encodedSizeWithTag(9, componentUrlStruct.playerAccessKey) + componentUrlStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ComponentUrlStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.uri(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.url_list.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.data_size(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.width(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.height(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.url_key(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.file_hash(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.file_cs(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.player_access_key(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ComponentUrlStruct componentUrlStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, componentUrlStruct.uri);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, componentUrlStruct.urlList);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(componentUrlStruct.dataSize));
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 4, Integer.valueOf(componentUrlStruct.width));
            protoAdapter2.encodeWithTag(protoWriter, 5, Integer.valueOf(componentUrlStruct.height));
            protoAdapter.encodeWithTag(protoWriter, 6, componentUrlStruct.urlKey);
            protoAdapter.encodeWithTag(protoWriter, 7, componentUrlStruct.fileHash);
            protoAdapter.encodeWithTag(protoWriter, 8, componentUrlStruct.fileCs);
            protoAdapter.encodeWithTag(protoWriter, 9, componentUrlStruct.playerAccessKey);
            protoWriter.writeBytes(componentUrlStruct.unknownFields());
        }
    }

    public ComponentUrlStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ComponentUrlStruct, Builder> {
        public long data_size;
        public String file_cs;
        public String file_hash;
        public int height;
        public String player_access_key;
        public String uri;
        public String url_key;
        public List<String> url_list = Internal.newMutableList();
        public int width;

        @Override // com.squareup.wire.Message.Builder
        public ComponentUrlStruct build() {
            return new ComponentUrlStruct(this.uri, this.url_list, Long.valueOf(this.data_size), Integer.valueOf(this.width), Integer.valueOf(this.height), this.url_key, this.file_hash, this.file_cs, this.player_access_key, buildUnknownFields());
        }

        public Builder file_cs(String str) {
            this.file_cs = str;
            return this;
        }

        public Builder file_hash(String str) {
            this.file_hash = str;
            return this;
        }

        public Builder player_access_key(String str) {
            this.player_access_key = str;
            return this;
        }

        public Builder uri(String str) {
            this.uri = str;
            return this;
        }

        public Builder url_key(String str) {
            this.url_key = str;
            return this;
        }

        public Builder url_list(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.url_list = list;
            return this;
        }

        public Builder data_size(Long l) {
            if (l == null) {
                return this;
            }
            this.data_size = l.longValue();
            return this;
        }

        public Builder height(Integer num) {
            if (num == null) {
                return this;
            }
            this.height = num.intValue();
            return this;
        }

        public Builder width(Integer num) {
            if (num == null) {
                return this;
            }
            this.width = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.uri = this.uri;
        builder.url_list = Internal.copyOf("urlList", this.urlList);
        builder.data_size = this.dataSize;
        builder.width = this.width;
        builder.height = this.height;
        builder.url_key = this.urlKey;
        builder.file_hash = this.fileHash;
        builder.file_cs = this.fileCs;
        builder.player_access_key = this.playerAccessKey;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.uri, this.urlList, Long.valueOf(this.dataSize), Integer.valueOf(this.width), Integer.valueOf(this.height), this.urlKey, this.fileHash, this.fileCs, this.playerAccessKey);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.uri != null) {
            sb.append(", uri=");
            sb.append(this.uri);
        }
        List<String> list = this.urlList;
        if (list != null && !list.isEmpty()) {
            sb.append(", url_list=");
            sb.append(this.urlList);
        }
        sb.append(", data_size=");
        sb.append(this.dataSize);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        if (this.urlKey != null) {
            sb.append(", url_key=");
            sb.append(this.urlKey);
        }
        if (this.fileHash != null) {
            sb.append(", file_hash=");
            sb.append(this.fileHash);
        }
        if (this.fileCs != null) {
            sb.append(", file_cs=");
            sb.append(this.fileCs);
        }
        if (this.playerAccessKey != null) {
            sb.append(", player_access_key=");
            sb.append(this.playerAccessKey);
        }
        sb.replace(0, 2, "ComponentUrlStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ComponentUrlStruct(Parcel parcel) {
        super(parcel);
        this.uri = parcel.readString();
        this.urlList = parcel.createStringArrayList();
        this.dataSize = parcel.readLong();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.urlKey = parcel.readString();
        this.fileHash = parcel.readString();
        this.fileCs = parcel.readString();
        this.playerAccessKey = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ComponentUrlStruct)) {
            return false;
        }
        ComponentUrlStruct componentUrlStruct = (ComponentUrlStruct) obj;
        if (unknownFields().equals(componentUrlStruct.unknownFields()) && Internal.equals(this.uri, componentUrlStruct.uri) && Internal.equals(this.urlList, componentUrlStruct.urlList) && Internal.equals(Long.valueOf(this.dataSize), Long.valueOf(componentUrlStruct.dataSize)) && Internal.equals(Integer.valueOf(this.width), Integer.valueOf(componentUrlStruct.width)) && Internal.equals(Integer.valueOf(this.height), Integer.valueOf(componentUrlStruct.height)) && Internal.equals(this.urlKey, componentUrlStruct.urlKey) && Internal.equals(this.fileHash, componentUrlStruct.fileHash) && Internal.equals(this.fileCs, componentUrlStruct.fileCs) && Internal.equals(this.playerAccessKey, componentUrlStruct.playerAccessKey)) {
            return true;
        }
        return false;
    }

    public ComponentUrlStruct(String str, List<String> list, Long l, Integer num, Integer num2, String str2, String str3, String str4, String str5) {
        this(str, list, l, num, num2, str2, str3, str4, str5, ByteString.EMPTY);
    }

    public ComponentUrlStruct(String str, List<String> list, Long l, Integer num, Integer num2, String str2, String str3, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.uri = str;
        this.urlList = Internal.immutableCopyOf("urlList", list);
        this.dataSize = l.longValue();
        this.width = num.intValue();
        this.height = num2.intValue();
        this.urlKey = str2;
        this.fileHash = str3;
        this.fileCs = str4;
        this.playerAccessKey = str5;
    }
}
