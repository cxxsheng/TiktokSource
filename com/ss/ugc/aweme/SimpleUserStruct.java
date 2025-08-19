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

/* loaded from: classes49.dex */
public final class SimpleUserStruct extends Message<SimpleUserStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("avatar_larger")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 8)
    public UrlModel avatarLarger;

    @SerializedName("avatar_thumb")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel avatarThumb;

    @SerializedName("follow_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int followStatus;

    @SerializedName("hit_task_info")
    @WireField(adapter = "com.ss.ugc.aweme.HitTaskInfo#ADAPTER", tag = 9)
    public HitTaskInfo hitTaskInfo;

    @SerializedName("nickname")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String nickname;

    @SerializedName("sec_uid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public String secUid;

    @SerializedName("signature")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String signature;

    @SerializedName("status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int status;

    @SerializedName("uid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String uid;

    @SerializedName("unique_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String uniqueId;

    @SerializedName("user_rate")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public int userRate;
    public static final Parcelable.Creator<SimpleUserStruct> CREATOR = new C445510HSg(SimpleUserStruct.class);
    public static final ProtoAdapter<SimpleUserStruct> ADAPTER = new ProtoAdapter_SimpleUserStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.uid);
        parcel.writeString(this.nickname);
        parcel.writeString(this.signature);
        parcel.writeParcelable(this.avatarThumb, i);
        parcel.writeInt(this.followStatus);
        parcel.writeInt(this.status);
        parcel.writeInt(this.userRate);
        parcel.writeParcelable(this.avatarLarger, i);
        parcel.writeParcelable(this.hitTaskInfo, i);
        parcel.writeString(this.uniqueId);
        parcel.writeString(this.secUid);
    }

    public static final class ProtoAdapter_SimpleUserStruct extends ProtoAdapter<SimpleUserStruct> {
        public ProtoAdapter_SimpleUserStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SimpleUserStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SimpleUserStruct simpleUserStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, simpleUserStruct.uid) + protoAdapter.encodedSizeWithTag(2, simpleUserStruct.nickname) + protoAdapter.encodedSizeWithTag(3, simpleUserStruct.signature);
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, simpleUserStruct.avatarThumb);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(5, Integer.valueOf(simpleUserStruct.followStatus)) + protoAdapter3.encodedSizeWithTag(6, Integer.valueOf(simpleUserStruct.status)) + protoAdapter3.encodedSizeWithTag(7, Integer.valueOf(simpleUserStruct.userRate)) + protoAdapter2.encodedSizeWithTag(8, simpleUserStruct.avatarLarger) + HitTaskInfo.ADAPTER.encodedSizeWithTag(9, simpleUserStruct.hitTaskInfo) + protoAdapter.encodedSizeWithTag(10, simpleUserStruct.uniqueId) + protoAdapter.encodedSizeWithTag(11, simpleUserStruct.secUid) + simpleUserStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SimpleUserStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.uid(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.nickname(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.signature(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.avatar_thumb(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.follow_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.user_rate(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.avatar_larger(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.hit_task_info(HitTaskInfo.ADAPTER.decode(protoReader));
                            break;
                        case 10:
                            builder.unique_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.sec_uid(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SimpleUserStruct simpleUserStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, simpleUserStruct.uid);
            protoAdapter.encodeWithTag(protoWriter, 2, simpleUserStruct.nickname);
            protoAdapter.encodeWithTag(protoWriter, 3, simpleUserStruct.signature);
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            protoAdapter2.encodeWithTag(protoWriter, 4, simpleUserStruct.avatarThumb);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 5, Integer.valueOf(simpleUserStruct.followStatus));
            protoAdapter3.encodeWithTag(protoWriter, 6, Integer.valueOf(simpleUserStruct.status));
            protoAdapter3.encodeWithTag(protoWriter, 7, Integer.valueOf(simpleUserStruct.userRate));
            protoAdapter2.encodeWithTag(protoWriter, 8, simpleUserStruct.avatarLarger);
            HitTaskInfo.ADAPTER.encodeWithTag(protoWriter, 9, simpleUserStruct.hitTaskInfo);
            protoAdapter.encodeWithTag(protoWriter, 10, simpleUserStruct.uniqueId);
            protoAdapter.encodeWithTag(protoWriter, 11, simpleUserStruct.secUid);
            protoWriter.writeBytes(simpleUserStruct.unknownFields());
        }
    }

    public SimpleUserStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SimpleUserStruct, Builder> {
        public UrlModel avatar_larger;
        public UrlModel avatar_thumb;
        public int follow_status;
        public HitTaskInfo hit_task_info;
        public String nickname;
        public String sec_uid;
        public String signature;
        public int status;
        public String uid;
        public String unique_id;
        public int user_rate;

        @Override // com.squareup.wire.Message.Builder
        public SimpleUserStruct build() {
            return new SimpleUserStruct(this.uid, this.nickname, this.signature, this.avatar_thumb, Integer.valueOf(this.follow_status), Integer.valueOf(this.status), Integer.valueOf(this.user_rate), this.avatar_larger, this.hit_task_info, this.unique_id, this.sec_uid, buildUnknownFields());
        }

        public Builder avatar_larger(UrlModel urlModel) {
            this.avatar_larger = urlModel;
            return this;
        }

        public Builder avatar_thumb(UrlModel urlModel) {
            this.avatar_thumb = urlModel;
            return this;
        }

        public Builder hit_task_info(HitTaskInfo hitTaskInfo) {
            this.hit_task_info = hitTaskInfo;
            return this;
        }

        public Builder nickname(String str) {
            this.nickname = str;
            return this;
        }

        public Builder sec_uid(String str) {
            this.sec_uid = str;
            return this;
        }

        public Builder signature(String str) {
            this.signature = str;
            return this;
        }

        public Builder uid(String str) {
            this.uid = str;
            return this;
        }

        public Builder unique_id(String str) {
            this.unique_id = str;
            return this;
        }

        public Builder follow_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.follow_status = num.intValue();
            return this;
        }

        public Builder status(Integer num) {
            if (num == null) {
                return this;
            }
            this.status = num.intValue();
            return this;
        }

        public Builder user_rate(Integer num) {
            if (num == null) {
                return this;
            }
            this.user_rate = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.uid = this.uid;
        builder.nickname = this.nickname;
        builder.signature = this.signature;
        builder.avatar_thumb = this.avatarThumb;
        builder.follow_status = this.followStatus;
        builder.status = this.status;
        builder.user_rate = this.userRate;
        builder.avatar_larger = this.avatarLarger;
        builder.hit_task_info = this.hitTaskInfo;
        builder.unique_id = this.uniqueId;
        builder.sec_uid = this.secUid;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.uid, this.nickname, this.signature, this.avatarThumb, Integer.valueOf(this.followStatus), Integer.valueOf(this.status), Integer.valueOf(this.userRate), this.avatarLarger, this.hitTaskInfo, this.uniqueId, this.secUid);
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
        if (this.nickname != null) {
            sb.append(", nickname=");
            sb.append(this.nickname);
        }
        if (this.signature != null) {
            sb.append(", signature=");
            sb.append(this.signature);
        }
        if (this.avatarThumb != null) {
            sb.append(", avatar_thumb=");
            sb.append(this.avatarThumb);
        }
        sb.append(", follow_status=");
        sb.append(this.followStatus);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", user_rate=");
        sb.append(this.userRate);
        if (this.avatarLarger != null) {
            sb.append(", avatar_larger=");
            sb.append(this.avatarLarger);
        }
        if (this.hitTaskInfo != null) {
            sb.append(", hit_task_info=");
            sb.append(this.hitTaskInfo);
        }
        if (this.uniqueId != null) {
            sb.append(", unique_id=");
            sb.append(this.uniqueId);
        }
        if (this.secUid != null) {
            sb.append(", sec_uid=");
            sb.append(this.secUid);
        }
        sb.replace(0, 2, "SimpleUserStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SimpleUserStruct(Parcel parcel) {
        super(parcel);
        this.uid = parcel.readString();
        this.nickname = parcel.readString();
        this.signature = parcel.readString();
        this.avatarThumb = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.followStatus = parcel.readInt();
        this.status = parcel.readInt();
        this.userRate = parcel.readInt();
        this.avatarLarger = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.hitTaskInfo = (HitTaskInfo) parcel.readParcelable(HitTaskInfo.class.getClassLoader());
        this.uniqueId = parcel.readString();
        this.secUid = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SimpleUserStruct)) {
            return false;
        }
        SimpleUserStruct simpleUserStruct = (SimpleUserStruct) obj;
        if (unknownFields().equals(simpleUserStruct.unknownFields()) && Internal.equals(this.uid, simpleUserStruct.uid) && Internal.equals(this.nickname, simpleUserStruct.nickname) && Internal.equals(this.signature, simpleUserStruct.signature) && Internal.equals(this.avatarThumb, simpleUserStruct.avatarThumb) && Internal.equals(Integer.valueOf(this.followStatus), Integer.valueOf(simpleUserStruct.followStatus)) && Internal.equals(Integer.valueOf(this.status), Integer.valueOf(simpleUserStruct.status)) && Internal.equals(Integer.valueOf(this.userRate), Integer.valueOf(simpleUserStruct.userRate)) && Internal.equals(this.avatarLarger, simpleUserStruct.avatarLarger) && Internal.equals(this.hitTaskInfo, simpleUserStruct.hitTaskInfo) && Internal.equals(this.uniqueId, simpleUserStruct.uniqueId) && Internal.equals(this.secUid, simpleUserStruct.secUid)) {
            return true;
        }
        return false;
    }

    public SimpleUserStruct(String str, String str2, String str3, UrlModel urlModel, Integer num, Integer num2, Integer num3, UrlModel urlModel2, HitTaskInfo hitTaskInfo, String str4, String str5) {
        this(str, str2, str3, urlModel, num, num2, num3, urlModel2, hitTaskInfo, str4, str5, ByteString.EMPTY);
    }

    public SimpleUserStruct(String str, String str2, String str3, UrlModel urlModel, Integer num, Integer num2, Integer num3, UrlModel urlModel2, HitTaskInfo hitTaskInfo, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.uid = str;
        this.nickname = str2;
        this.signature = str3;
        this.avatarThumb = urlModel;
        this.followStatus = num.intValue();
        this.status = num2.intValue();
        this.userRate = num3.intValue();
        this.avatarLarger = urlModel2;
        this.hitTaskInfo = hitTaskInfo;
        this.uniqueId = str4;
        this.secUid = str5;
    }
}
