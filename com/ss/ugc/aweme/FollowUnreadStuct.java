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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class FollowUnreadStuct extends Message<FollowUnreadStuct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("insert_uids")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String insertUids;

    @SerializedName("nickname")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String nickname;

    @SerializedName("unread_number")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String unreadNumber;

    @SerializedName("url_list")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public List<UrlModel> urlList;
    public static final Parcelable.Creator<FollowUnreadStuct> CREATOR = new C445510HSg(FollowUnreadStuct.class);
    public static final ProtoAdapter<FollowUnreadStuct> ADAPTER = new ProtoAdapter_FollowUnreadStuct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.unreadNumber);
        parcel.writeString(this.insertUids);
        parcel.writeString(this.nickname);
        parcel.writeTypedList(this.urlList);
    }

    public static final class ProtoAdapter_FollowUnreadStuct extends ProtoAdapter<FollowUnreadStuct> {
        public ProtoAdapter_FollowUnreadStuct() {
            super(FieldEncoding.LENGTH_DELIMITED, FollowUnreadStuct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FollowUnreadStuct followUnreadStuct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, followUnreadStuct.unreadNumber) + protoAdapter.encodedSizeWithTag(2, followUnreadStuct.insertUids) + protoAdapter.encodedSizeWithTag(3, followUnreadStuct.nickname) + UrlModel.ADAPTER.asRepeated().encodedSizeWithTag(4, followUnreadStuct.urlList) + followUnreadStuct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FollowUnreadStuct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.url_list.add(UrlModel.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.nickname(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.insert_uids(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.unread_number(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FollowUnreadStuct followUnreadStuct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, followUnreadStuct.unreadNumber);
            protoAdapter.encodeWithTag(protoWriter, 2, followUnreadStuct.insertUids);
            protoAdapter.encodeWithTag(protoWriter, 3, followUnreadStuct.nickname);
            UrlModel.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, followUnreadStuct.urlList);
            protoWriter.writeBytes(followUnreadStuct.unknownFields());
        }
    }

    public FollowUnreadStuct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FollowUnreadStuct, Builder> {
        public String insert_uids;
        public String nickname;
        public String unread_number;
        public List<UrlModel> url_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public FollowUnreadStuct build() {
            return new FollowUnreadStuct(this.unread_number, this.insert_uids, this.nickname, this.url_list, buildUnknownFields());
        }

        public Builder insert_uids(String str) {
            this.insert_uids = str;
            return this;
        }

        public Builder nickname(String str) {
            this.nickname = str;
            return this;
        }

        public Builder unread_number(String str) {
            this.unread_number = str;
            return this;
        }

        public Builder url_list(List<UrlModel> list) {
            Internal.checkElementsNotNull(list);
            this.url_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.unreadNumber, this.insertUids, this.nickname, this.urlList);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.unread_number = this.unreadNumber;
        builder.insert_uids = this.insertUids;
        builder.nickname = this.nickname;
        builder.url_list = Internal.copyOf("urlList", this.urlList);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.unreadNumber != null) {
            sb.append(", unread_number=");
            sb.append(this.unreadNumber);
        }
        if (this.insertUids != null) {
            sb.append(", insert_uids=");
            sb.append(this.insertUids);
        }
        if (this.nickname != null) {
            sb.append(", nickname=");
            sb.append(this.nickname);
        }
        List<UrlModel> list = this.urlList;
        if (list != null && !list.isEmpty()) {
            sb.append(", url_list=");
            sb.append(this.urlList);
        }
        sb.replace(0, 2, "FollowUnreadStuct{");
        sb.append('}');
        return sb.toString();
    }

    public FollowUnreadStuct(Parcel parcel) {
        super(parcel);
        this.unreadNumber = parcel.readString();
        this.insertUids = parcel.readString();
        this.nickname = parcel.readString();
        this.urlList = parcel.createTypedArrayList(UrlModel.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FollowUnreadStuct)) {
            return false;
        }
        FollowUnreadStuct followUnreadStuct = (FollowUnreadStuct) obj;
        if (unknownFields().equals(followUnreadStuct.unknownFields()) && Internal.equals(this.unreadNumber, followUnreadStuct.unreadNumber) && Internal.equals(this.insertUids, followUnreadStuct.insertUids) && Internal.equals(this.nickname, followUnreadStuct.nickname) && Internal.equals(this.urlList, followUnreadStuct.urlList)) {
            return true;
        }
        return false;
    }

    public FollowUnreadStuct(String str, String str2, String str3, List<UrlModel> list) {
        this(str, str2, str3, list, ByteString.EMPTY);
    }

    public FollowUnreadStuct(String str, String str2, String str3, List<UrlModel> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.unreadNumber = str;
        this.insertUids = str2;
        this.nickname = str3;
        this.urlList = Internal.immutableCopyOf("urlList", list);
    }
}
