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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class MusicAnchorStruct extends Message<MusicAnchorStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String id;

    @SerializedName("schema_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String schemaUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String title;
    public static final Parcelable.Creator<MusicAnchorStruct> CREATOR = new C445510HSg(MusicAnchorStruct.class);
    public static final ProtoAdapter<MusicAnchorStruct> ADAPTER = new ProtoAdapter_MusicAnchorStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.schemaUrl);
        parcel.writeString(this.title);
        parcel.writeString(this.id);
    }

    public static final class ProtoAdapter_MusicAnchorStruct extends ProtoAdapter<MusicAnchorStruct> {
        public ProtoAdapter_MusicAnchorStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, MusicAnchorStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MusicAnchorStruct musicAnchorStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, musicAnchorStruct.schemaUrl) + protoAdapter.encodedSizeWithTag(2, musicAnchorStruct.title) + protoAdapter.encodedSizeWithTag(3, musicAnchorStruct.id) + musicAnchorStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MusicAnchorStruct decode(ProtoReader protoReader) {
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
                                builder.id(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.schema_url(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MusicAnchorStruct musicAnchorStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, musicAnchorStruct.schemaUrl);
            protoAdapter.encodeWithTag(protoWriter, 2, musicAnchorStruct.title);
            protoAdapter.encodeWithTag(protoWriter, 3, musicAnchorStruct.id);
            protoWriter.writeBytes(musicAnchorStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MusicAnchorStruct, Builder> {
        public String id;
        public String schema_url;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public MusicAnchorStruct build() {
            return new MusicAnchorStruct(this.schema_url, this.title, this.id, buildUnknownFields());
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder schema_url(String str) {
            this.schema_url = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }
    }

    public MusicAnchorStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.schema_url = this.schemaUrl;
        builder.title = this.title;
        builder.id = this.id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.schemaUrl, this.title, this.id);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.schemaUrl != null) {
            sb.append(", schema_url=");
            sb.append(this.schemaUrl);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        sb.replace(0, 2, "MusicAnchorStruct{");
        sb.append('}');
        return sb.toString();
    }

    public MusicAnchorStruct(Parcel parcel) {
        super(parcel);
        this.schemaUrl = parcel.readString();
        this.title = parcel.readString();
        this.id = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MusicAnchorStruct)) {
            return false;
        }
        MusicAnchorStruct musicAnchorStruct = (MusicAnchorStruct) obj;
        if (unknownFields().equals(musicAnchorStruct.unknownFields()) && Internal.equals(this.schemaUrl, musicAnchorStruct.schemaUrl) && Internal.equals(this.title, musicAnchorStruct.title) && Internal.equals(this.id, musicAnchorStruct.id)) {
            return true;
        }
        return false;
    }

    public MusicAnchorStruct(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public MusicAnchorStruct(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.schemaUrl = str;
        this.title = str2;
        this.id = str3;
    }
}
