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
public final class UserTagInteractionStickerStruct extends Message<UserTagInteractionStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("user_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String userId;

    @SerializedName("user_sec_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String userSecId;
    public static final Parcelable.Creator<UserTagInteractionStickerStruct> CREATOR = new C445510HSg(UserTagInteractionStickerStruct.class);
    public static final ProtoAdapter<UserTagInteractionStickerStruct> ADAPTER = new ProtoAdapter_UserTagInteractionStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.userId);
        parcel.writeString(this.userSecId);
    }

    public static final class ProtoAdapter_UserTagInteractionStickerStruct extends ProtoAdapter<UserTagInteractionStickerStruct> {
        public ProtoAdapter_UserTagInteractionStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, UserTagInteractionStickerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UserTagInteractionStickerStruct userTagInteractionStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, userTagInteractionStickerStruct.userId) + protoAdapter.encodedSizeWithTag(2, userTagInteractionStickerStruct.userSecId) + userTagInteractionStickerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UserTagInteractionStickerStruct decode(ProtoReader protoReader) {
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
                            builder.user_sec_id(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.user_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UserTagInteractionStickerStruct userTagInteractionStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, userTagInteractionStickerStruct.userId);
            protoAdapter.encodeWithTag(protoWriter, 2, userTagInteractionStickerStruct.userSecId);
            protoWriter.writeBytes(userTagInteractionStickerStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UserTagInteractionStickerStruct, Builder> {
        public String user_id;
        public String user_sec_id;

        @Override // com.squareup.wire.Message.Builder
        public UserTagInteractionStickerStruct build() {
            return new UserTagInteractionStickerStruct(this.user_id, this.user_sec_id, buildUnknownFields());
        }

        public Builder user_id(String str) {
            this.user_id = str;
            return this;
        }

        public Builder user_sec_id(String str) {
            this.user_sec_id = str;
            return this;
        }
    }

    public UserTagInteractionStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.userId;
        builder.user_sec_id = this.userSecId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.userId, this.userSecId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.userId != null) {
            sb.append(", user_id=");
            sb.append(this.userId);
        }
        if (this.userSecId != null) {
            sb.append(", user_sec_id=");
            sb.append(this.userSecId);
        }
        sb.replace(0, 2, "UserTagInteractionStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public UserTagInteractionStickerStruct(Parcel parcel) {
        super(parcel);
        this.userId = parcel.readString();
        this.userSecId = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserTagInteractionStickerStruct)) {
            return false;
        }
        UserTagInteractionStickerStruct userTagInteractionStickerStruct = (UserTagInteractionStickerStruct) obj;
        if (unknownFields().equals(userTagInteractionStickerStruct.unknownFields()) && Internal.equals(this.userId, userTagInteractionStickerStruct.userId) && Internal.equals(this.userSecId, userTagInteractionStickerStruct.userSecId)) {
            return true;
        }
        return false;
    }

    public UserTagInteractionStickerStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public UserTagInteractionStickerStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.userId = str;
        this.userSecId = str2;
    }
}
