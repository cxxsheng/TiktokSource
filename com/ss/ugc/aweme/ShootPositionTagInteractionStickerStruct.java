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
public final class ShootPositionTagInteractionStickerStruct extends Message<ShootPositionTagInteractionStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String schema;

    @SerializedName("shoot_position_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String shootPositionId;
    public static final Parcelable.Creator<ShootPositionTagInteractionStickerStruct> CREATOR = new C445510HSg(ShootPositionTagInteractionStickerStruct.class);
    public static final ProtoAdapter<ShootPositionTagInteractionStickerStruct> ADAPTER = new ProtoAdapter_ShootPositionTagInteractionStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.shootPositionId);
        parcel.writeString(this.schema);
    }

    public static final class ProtoAdapter_ShootPositionTagInteractionStickerStruct extends ProtoAdapter<ShootPositionTagInteractionStickerStruct> {
        public ProtoAdapter_ShootPositionTagInteractionStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ShootPositionTagInteractionStickerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ShootPositionTagInteractionStickerStruct shootPositionTagInteractionStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, shootPositionTagInteractionStickerStruct.shootPositionId) + protoAdapter.encodedSizeWithTag(2, shootPositionTagInteractionStickerStruct.schema) + shootPositionTagInteractionStickerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ShootPositionTagInteractionStickerStruct decode(ProtoReader protoReader) {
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
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.shoot_position_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ShootPositionTagInteractionStickerStruct shootPositionTagInteractionStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, shootPositionTagInteractionStickerStruct.shootPositionId);
            protoAdapter.encodeWithTag(protoWriter, 2, shootPositionTagInteractionStickerStruct.schema);
            protoWriter.writeBytes(shootPositionTagInteractionStickerStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ShootPositionTagInteractionStickerStruct, Builder> {
        public String schema;
        public String shoot_position_id;

        @Override // com.squareup.wire.Message.Builder
        public ShootPositionTagInteractionStickerStruct build() {
            return new ShootPositionTagInteractionStickerStruct(this.shoot_position_id, this.schema, buildUnknownFields());
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder shoot_position_id(String str) {
            this.shoot_position_id = str;
            return this;
        }
    }

    public ShootPositionTagInteractionStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.shoot_position_id = this.shootPositionId;
        builder.schema = this.schema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.shootPositionId, this.schema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.shootPositionId != null) {
            sb.append(", shoot_position_id=");
            sb.append(this.shootPositionId);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.replace(0, 2, "ShootPositionTagInteractionStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ShootPositionTagInteractionStickerStruct(Parcel parcel) {
        super(parcel);
        this.shootPositionId = parcel.readString();
        this.schema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ShootPositionTagInteractionStickerStruct)) {
            return false;
        }
        ShootPositionTagInteractionStickerStruct shootPositionTagInteractionStickerStruct = (ShootPositionTagInteractionStickerStruct) obj;
        if (unknownFields().equals(shootPositionTagInteractionStickerStruct.unknownFields()) && Internal.equals(this.shootPositionId, shootPositionTagInteractionStickerStruct.shootPositionId) && Internal.equals(this.schema, shootPositionTagInteractionStickerStruct.schema)) {
            return true;
        }
        return false;
    }

    public ShootPositionTagInteractionStickerStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public ShootPositionTagInteractionStickerStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.shootPositionId = str;
        this.schema = str2;
    }
}
