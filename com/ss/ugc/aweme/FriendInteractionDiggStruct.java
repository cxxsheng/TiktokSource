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
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class FriendInteractionDiggStruct extends Message<FriendInteractionDiggStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("avatar")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 5)
    public UrlModel avatar;

    @SerializedName("nickname")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String nickname;

    @SerializedName("remark_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String remarkName;

    @SerializedName("sec_uid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String secUid;

    @SerializedName("user_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String userId;
    public static final Parcelable.Creator<FriendInteractionDiggStruct> CREATOR = new C445510HSg(FriendInteractionDiggStruct.class);
    public static final ProtoAdapter<FriendInteractionDiggStruct> ADAPTER = new ProtoAdapter_FriendInteractionDiggStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.userId);
        parcel.writeString(this.nickname);
        parcel.writeString(this.remarkName);
        parcel.writeString(this.secUid);
        parcel.writeParcelable(this.avatar, i);
    }

    public static final class ProtoAdapter_FriendInteractionDiggStruct extends ProtoAdapter<FriendInteractionDiggStruct> {
        public ProtoAdapter_FriendInteractionDiggStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, FriendInteractionDiggStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FriendInteractionDiggStruct friendInteractionDiggStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, friendInteractionDiggStruct.userId) + protoAdapter.encodedSizeWithTag(2, friendInteractionDiggStruct.nickname) + protoAdapter.encodedSizeWithTag(3, friendInteractionDiggStruct.remarkName) + protoAdapter.encodedSizeWithTag(4, friendInteractionDiggStruct.secUid) + UrlModel.ADAPTER.encodedSizeWithTag(5, friendInteractionDiggStruct.avatar) + friendInteractionDiggStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FriendInteractionDiggStruct decode(ProtoReader protoReader) {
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
                                        builder.avatar(UrlModel.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.sec_uid(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.remark_name(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.nickname(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FriendInteractionDiggStruct friendInteractionDiggStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, friendInteractionDiggStruct.userId);
            protoAdapter.encodeWithTag(protoWriter, 2, friendInteractionDiggStruct.nickname);
            protoAdapter.encodeWithTag(protoWriter, 3, friendInteractionDiggStruct.remarkName);
            protoAdapter.encodeWithTag(protoWriter, 4, friendInteractionDiggStruct.secUid);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 5, friendInteractionDiggStruct.avatar);
            protoWriter.writeBytes(friendInteractionDiggStruct.unknownFields());
        }
    }

    public FriendInteractionDiggStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FriendInteractionDiggStruct, Builder> {
        public UrlModel avatar;
        public String nickname;
        public String remark_name;
        public String sec_uid;
        public String user_id;

        @Override // com.squareup.wire.Message.Builder
        public FriendInteractionDiggStruct build() {
            return new FriendInteractionDiggStruct(this.user_id, this.nickname, this.remark_name, this.sec_uid, this.avatar, buildUnknownFields());
        }

        public Builder avatar(UrlModel urlModel) {
            this.avatar = urlModel;
            return this;
        }

        public Builder nickname(String str) {
            this.nickname = str;
            return this;
        }

        public Builder remark_name(String str) {
            this.remark_name = str;
            return this;
        }

        public Builder sec_uid(String str) {
            this.sec_uid = str;
            return this;
        }

        public Builder user_id(String str) {
            this.user_id = str;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.userId, this.nickname, this.remarkName, this.secUid, this.avatar);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.userId;
        builder.nickname = this.nickname;
        builder.remark_name = this.remarkName;
        builder.sec_uid = this.secUid;
        builder.avatar = this.avatar;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.userId != null) {
            sb.append(", user_id=");
            sb.append(this.userId);
        }
        if (this.nickname != null) {
            sb.append(", nickname=");
            sb.append(this.nickname);
        }
        if (this.remarkName != null) {
            sb.append(", remark_name=");
            sb.append(this.remarkName);
        }
        if (this.secUid != null) {
            sb.append(", sec_uid=");
            sb.append(this.secUid);
        }
        if (this.avatar != null) {
            sb.append(", avatar=");
            sb.append(this.avatar);
        }
        sb.replace(0, 2, "FriendInteractionDiggStruct{");
        sb.append('}');
        return sb.toString();
    }

    public FriendInteractionDiggStruct(Parcel parcel) {
        super(parcel);
        this.userId = parcel.readString();
        this.nickname = parcel.readString();
        this.remarkName = parcel.readString();
        this.secUid = parcel.readString();
        this.avatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FriendInteractionDiggStruct)) {
            return false;
        }
        FriendInteractionDiggStruct friendInteractionDiggStruct = (FriendInteractionDiggStruct) obj;
        if (unknownFields().equals(friendInteractionDiggStruct.unknownFields()) && Internal.equals(this.userId, friendInteractionDiggStruct.userId) && Internal.equals(this.nickname, friendInteractionDiggStruct.nickname) && Internal.equals(this.remarkName, friendInteractionDiggStruct.remarkName) && Internal.equals(this.secUid, friendInteractionDiggStruct.secUid) && Internal.equals(this.avatar, friendInteractionDiggStruct.avatar)) {
            return true;
        }
        return false;
    }

    public FriendInteractionDiggStruct(String str, String str2, String str3, String str4, UrlModel urlModel) {
        this(str, str2, str3, str4, urlModel, ByteString.EMPTY);
    }

    public FriendInteractionDiggStruct(String str, String str2, String str3, String str4, UrlModel urlModel, ByteString byteString) {
        super(ADAPTER, byteString);
        this.userId = str;
        this.nickname = str2;
        this.remarkName = str3;
        this.secUid = str4;
        this.avatar = urlModel;
    }
}
