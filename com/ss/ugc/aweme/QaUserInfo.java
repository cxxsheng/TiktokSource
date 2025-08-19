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
public final class QaUserInfo extends Message<QaUserInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("author_avatar")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel authorAvatar;

    @SerializedName("author_nickname")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String authorNickname;

    @SerializedName("uid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String uid;
    public static final Parcelable.Creator<QaUserInfo> CREATOR = new C445510HSg(QaUserInfo.class);
    public static final ProtoAdapter<QaUserInfo> ADAPTER = new ProtoAdapter_QaUserInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.uid);
        parcel.writeParcelable(this.authorAvatar, i);
        parcel.writeString(this.authorNickname);
    }

    public static final class ProtoAdapter_QaUserInfo extends ProtoAdapter<QaUserInfo> {
        public ProtoAdapter_QaUserInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, QaUserInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(QaUserInfo qaUserInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, qaUserInfo.uid) + UrlModel.ADAPTER.encodedSizeWithTag(2, qaUserInfo.authorAvatar) + protoAdapter.encodedSizeWithTag(3, qaUserInfo.authorNickname) + qaUserInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public QaUserInfo decode(ProtoReader protoReader) {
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
                                builder.author_nickname(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.author_avatar(UrlModel.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.uid(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, QaUserInfo qaUserInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, qaUserInfo.uid);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, qaUserInfo.authorAvatar);
            protoAdapter.encodeWithTag(protoWriter, 3, qaUserInfo.authorNickname);
            protoWriter.writeBytes(qaUserInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<QaUserInfo, Builder> {
        public UrlModel author_avatar;
        public String author_nickname;
        public String uid;

        @Override // com.squareup.wire.Message.Builder
        public QaUserInfo build() {
            return new QaUserInfo(this.uid, this.author_avatar, this.author_nickname, buildUnknownFields());
        }

        public Builder author_avatar(UrlModel urlModel) {
            this.author_avatar = urlModel;
            return this;
        }

        public Builder author_nickname(String str) {
            this.author_nickname = str;
            return this;
        }

        public Builder uid(String str) {
            this.uid = str;
            return this;
        }
    }

    public QaUserInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.uid = this.uid;
        builder.author_avatar = this.authorAvatar;
        builder.author_nickname = this.authorNickname;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.uid, this.authorAvatar, this.authorNickname);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.uid != null) {
            sb.append(", uid=");
            sb.append(this.uid);
        }
        if (this.authorAvatar != null) {
            sb.append(", author_avatar=");
            sb.append(this.authorAvatar);
        }
        if (this.authorNickname != null) {
            sb.append(", author_nickname=");
            sb.append(this.authorNickname);
        }
        sb.replace(0, 2, "QaUserInfo{");
        sb.append('}');
        return sb.toString();
    }

    public QaUserInfo(Parcel parcel) {
        super(parcel);
        this.uid = parcel.readString();
        this.authorAvatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.authorNickname = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof QaUserInfo)) {
            return false;
        }
        QaUserInfo qaUserInfo = (QaUserInfo) obj;
        if (unknownFields().equals(qaUserInfo.unknownFields()) && Internal.equals(this.uid, qaUserInfo.uid) && Internal.equals(this.authorAvatar, qaUserInfo.authorAvatar) && Internal.equals(this.authorNickname, qaUserInfo.authorNickname)) {
            return true;
        }
        return false;
    }

    public QaUserInfo(String str, UrlModel urlModel, String str2) {
        this(str, urlModel, str2, ByteString.EMPTY);
    }

    public QaUserInfo(String str, UrlModel urlModel, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.uid = str;
        this.authorAvatar = urlModel;
        this.authorNickname = str2;
    }
}
