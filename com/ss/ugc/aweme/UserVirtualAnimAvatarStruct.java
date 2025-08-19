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
public final class UserVirtualAnimAvatarStruct extends Message<UserVirtualAnimAvatarStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("large_virtual_avatar")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel largeVirtualAvatar;

    @SerializedName("small_virtual_avatar")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel smallVirtualAvatar;
    public static final Parcelable.Creator<UserVirtualAnimAvatarStruct> CREATOR = new C445510HSg(UserVirtualAnimAvatarStruct.class);
    public static final ProtoAdapter<UserVirtualAnimAvatarStruct> ADAPTER = new ProtoAdapter_UserVirtualAnimAvatarStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.largeVirtualAvatar, i);
        parcel.writeParcelable(this.smallVirtualAvatar, i);
    }

    public static final class ProtoAdapter_UserVirtualAnimAvatarStruct extends ProtoAdapter<UserVirtualAnimAvatarStruct> {
        public ProtoAdapter_UserVirtualAnimAvatarStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, UserVirtualAnimAvatarStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct) {
            ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
            return protoAdapter.encodedSizeWithTag(1, userVirtualAnimAvatarStruct.largeVirtualAvatar) + protoAdapter.encodedSizeWithTag(2, userVirtualAnimAvatarStruct.smallVirtualAvatar) + userVirtualAnimAvatarStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UserVirtualAnimAvatarStruct decode(ProtoReader protoReader) {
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
                            builder.small_virtual_avatar(UrlModel.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.large_virtual_avatar(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct) {
            ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
            protoAdapter.encodeWithTag(protoWriter, 1, userVirtualAnimAvatarStruct.largeVirtualAvatar);
            protoAdapter.encodeWithTag(protoWriter, 2, userVirtualAnimAvatarStruct.smallVirtualAvatar);
            protoWriter.writeBytes(userVirtualAnimAvatarStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UserVirtualAnimAvatarStruct, Builder> {
        public UrlModel large_virtual_avatar;
        public UrlModel small_virtual_avatar;

        @Override // com.squareup.wire.Message.Builder
        public UserVirtualAnimAvatarStruct build() {
            return new UserVirtualAnimAvatarStruct(this.large_virtual_avatar, this.small_virtual_avatar, buildUnknownFields());
        }

        public Builder large_virtual_avatar(UrlModel urlModel) {
            this.large_virtual_avatar = urlModel;
            return this;
        }

        public Builder small_virtual_avatar(UrlModel urlModel) {
            this.small_virtual_avatar = urlModel;
            return this;
        }
    }

    public UserVirtualAnimAvatarStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.large_virtual_avatar = this.largeVirtualAvatar;
        builder.small_virtual_avatar = this.smallVirtualAvatar;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.largeVirtualAvatar, this.smallVirtualAvatar);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.largeVirtualAvatar != null) {
            sb.append(", large_virtual_avatar=");
            sb.append(this.largeVirtualAvatar);
        }
        if (this.smallVirtualAvatar != null) {
            sb.append(", small_virtual_avatar=");
            sb.append(this.smallVirtualAvatar);
        }
        sb.replace(0, 2, "UserVirtualAnimAvatarStruct{");
        sb.append('}');
        return sb.toString();
    }

    public UserVirtualAnimAvatarStruct(Parcel parcel) {
        super(parcel);
        this.largeVirtualAvatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.smallVirtualAvatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserVirtualAnimAvatarStruct)) {
            return false;
        }
        UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct = (UserVirtualAnimAvatarStruct) obj;
        if (unknownFields().equals(userVirtualAnimAvatarStruct.unknownFields()) && Internal.equals(this.largeVirtualAvatar, userVirtualAnimAvatarStruct.largeVirtualAvatar) && Internal.equals(this.smallVirtualAvatar, userVirtualAnimAvatarStruct.smallVirtualAvatar)) {
            return true;
        }
        return false;
    }

    public UserVirtualAnimAvatarStruct(UrlModel urlModel, UrlModel urlModel2) {
        this(urlModel, urlModel2, ByteString.EMPTY);
    }

    public UserVirtualAnimAvatarStruct(UrlModel urlModel, UrlModel urlModel2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.largeVirtualAvatar = urlModel;
        this.smallVirtualAvatar = urlModel2;
    }
}
