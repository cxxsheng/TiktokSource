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
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class FriendRecommendLabelUserStruct extends Message<FriendRecommendLabelUserStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("recommend_app_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int recommendAppId;

    @SerializedName("recommend_postscript")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String recommendPostscript;

    @SerializedName("recommend_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long recommendTime;

    @SerializedName("user")
    @WireField(adapter = "com.ss.android.ugc.aweme.feed.model.RelationLabelUser#ADAPTER", tag = 1)
    public RelationLabelUser user;
    public static final Parcelable.Creator<FriendRecommendLabelUserStruct> CREATOR = new C445510HSg(FriendRecommendLabelUserStruct.class);
    public static final ProtoAdapter<FriendRecommendLabelUserStruct> ADAPTER = new ProtoAdapter_FriendRecommendLabelUserStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.user, i);
        parcel.writeString(this.recommendPostscript);
        parcel.writeLong(this.recommendTime);
        parcel.writeInt(this.recommendAppId);
    }

    public static final class ProtoAdapter_FriendRecommendLabelUserStruct extends ProtoAdapter<FriendRecommendLabelUserStruct> {
        public ProtoAdapter_FriendRecommendLabelUserStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, FriendRecommendLabelUserStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FriendRecommendLabelUserStruct friendRecommendLabelUserStruct) {
            return RelationLabelUser.ADAPTER.encodedSizeWithTag(1, friendRecommendLabelUserStruct.user) + ProtoAdapter.STRING.encodedSizeWithTag(2, friendRecommendLabelUserStruct.recommendPostscript) + ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(friendRecommendLabelUserStruct.recommendTime)) + ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(friendRecommendLabelUserStruct.recommendAppId)) + friendRecommendLabelUserStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FriendRecommendLabelUserStruct decode(ProtoReader protoReader) {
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
                                    builder.recommend_app_id(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.recommend_time(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.recommend_postscript(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.user(RelationLabelUser.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FriendRecommendLabelUserStruct friendRecommendLabelUserStruct) {
            RelationLabelUser.ADAPTER.encodeWithTag(protoWriter, 1, friendRecommendLabelUserStruct.user);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, friendRecommendLabelUserStruct.recommendPostscript);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(friendRecommendLabelUserStruct.recommendTime));
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(friendRecommendLabelUserStruct.recommendAppId));
            protoWriter.writeBytes(friendRecommendLabelUserStruct.unknownFields());
        }
    }

    public FriendRecommendLabelUserStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FriendRecommendLabelUserStruct, Builder> {
        public int recommend_app_id;
        public String recommend_postscript;
        public long recommend_time;
        public RelationLabelUser user;

        @Override // com.squareup.wire.Message.Builder
        public FriendRecommendLabelUserStruct build() {
            return new FriendRecommendLabelUserStruct(this.user, this.recommend_postscript, Long.valueOf(this.recommend_time), Integer.valueOf(this.recommend_app_id), buildUnknownFields());
        }

        public Builder recommend_postscript(String str) {
            this.recommend_postscript = str;
            return this;
        }

        public Builder user(RelationLabelUser relationLabelUser) {
            this.user = relationLabelUser;
            return this;
        }

        public Builder recommend_app_id(Integer num) {
            if (num == null) {
                return this;
            }
            this.recommend_app_id = num.intValue();
            return this;
        }

        public Builder recommend_time(Long l) {
            if (l == null) {
                return this;
            }
            this.recommend_time = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user = this.user;
        builder.recommend_postscript = this.recommendPostscript;
        builder.recommend_time = this.recommendTime;
        builder.recommend_app_id = this.recommendAppId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.user, this.recommendPostscript, Long.valueOf(this.recommendTime), Integer.valueOf(this.recommendAppId));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.user != null) {
            sb.append(", user=");
            sb.append(this.user);
        }
        if (this.recommendPostscript != null) {
            sb.append(", recommend_postscript=");
            sb.append(this.recommendPostscript);
        }
        sb.append(", recommend_time=");
        sb.append(this.recommendTime);
        sb.append(", recommend_app_id=");
        sb.append(this.recommendAppId);
        sb.replace(0, 2, "FriendRecommendLabelUserStruct{");
        sb.append('}');
        return sb.toString();
    }

    public FriendRecommendLabelUserStruct(Parcel parcel) {
        super(parcel);
        this.user = (RelationLabelUser) parcel.readParcelable(RelationLabelUser.class.getClassLoader());
        this.recommendPostscript = parcel.readString();
        this.recommendTime = parcel.readLong();
        this.recommendAppId = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FriendRecommendLabelUserStruct)) {
            return false;
        }
        FriendRecommendLabelUserStruct friendRecommendLabelUserStruct = (FriendRecommendLabelUserStruct) obj;
        if (unknownFields().equals(friendRecommendLabelUserStruct.unknownFields()) && Internal.equals(this.user, friendRecommendLabelUserStruct.user) && Internal.equals(this.recommendPostscript, friendRecommendLabelUserStruct.recommendPostscript) && Internal.equals(Long.valueOf(this.recommendTime), Long.valueOf(friendRecommendLabelUserStruct.recommendTime)) && Internal.equals(Integer.valueOf(this.recommendAppId), Integer.valueOf(friendRecommendLabelUserStruct.recommendAppId))) {
            return true;
        }
        return false;
    }

    public FriendRecommendLabelUserStruct(RelationLabelUser relationLabelUser, String str, Long l, Integer num) {
        this(relationLabelUser, str, l, num, ByteString.EMPTY);
    }

    public FriendRecommendLabelUserStruct(RelationLabelUser relationLabelUser, String str, Long l, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user = relationLabelUser;
        this.recommendPostscript = str;
        this.recommendTime = l.longValue();
        this.recommendAppId = num.intValue();
    }
}
