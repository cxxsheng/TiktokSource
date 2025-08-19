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
import com.xiaomi.mipush.sdk.Constants;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class CollectsInfoStruct extends Message<CollectsInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(Constants.APP_ID)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 2)
    public int appId;

    @SerializedName("collects_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 5)
    public long collectsId;

    @SerializedName("collects_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 4)
    public String collectsName;

    @SerializedName("create_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 6)
    public long createTime;

    @SerializedName("followed_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public long followedCount;

    @SerializedName("item_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 3)
    public int itemType;

    @SerializedName("last_collect_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 7)
    public long lastCollectTime;

    @SerializedName("play_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public long playCount;

    @SerializedName("user_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public long userId;
    public static final Parcelable.Creator<CollectsInfoStruct> CREATOR = new C445510HSg(CollectsInfoStruct.class);
    public static final ProtoAdapter<CollectsInfoStruct> ADAPTER = new ProtoAdapter_CollectsInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.userId);
        parcel.writeInt(this.appId);
        parcel.writeInt(this.itemType);
        parcel.writeString(this.collectsName);
        parcel.writeLong(this.collectsId);
        parcel.writeLong(this.createTime);
        parcel.writeLong(this.lastCollectTime);
        parcel.writeLong(this.followedCount);
        parcel.writeLong(this.playCount);
    }

    public static final class ProtoAdapter_CollectsInfoStruct extends ProtoAdapter<CollectsInfoStruct> {
        public ProtoAdapter_CollectsInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CollectsInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CollectsInfoStruct collectsInfoStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Long.valueOf(collectsInfoStruct.userId));
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Integer.valueOf(collectsInfoStruct.appId)) + protoAdapter2.encodedSizeWithTag(3, Integer.valueOf(collectsInfoStruct.itemType)) + ProtoAdapter.STRING.encodedSizeWithTag(4, collectsInfoStruct.collectsName) + protoAdapter.encodedSizeWithTag(5, Long.valueOf(collectsInfoStruct.collectsId)) + protoAdapter.encodedSizeWithTag(6, Long.valueOf(collectsInfoStruct.createTime)) + protoAdapter.encodedSizeWithTag(7, Long.valueOf(collectsInfoStruct.lastCollectTime)) + protoAdapter.encodedSizeWithTag(8, Long.valueOf(collectsInfoStruct.followedCount)) + protoAdapter.encodedSizeWithTag(9, Long.valueOf(collectsInfoStruct.playCount)) + collectsInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CollectsInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.app_id(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.item_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.collects_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.collects_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.create_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.last_collect_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.followed_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.play_count(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, CollectsInfoStruct collectsInfoStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(collectsInfoStruct.userId));
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, Integer.valueOf(collectsInfoStruct.appId));
            protoAdapter2.encodeWithTag(protoWriter, 3, Integer.valueOf(collectsInfoStruct.itemType));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, collectsInfoStruct.collectsName);
            protoAdapter.encodeWithTag(protoWriter, 5, Long.valueOf(collectsInfoStruct.collectsId));
            protoAdapter.encodeWithTag(protoWriter, 6, Long.valueOf(collectsInfoStruct.createTime));
            protoAdapter.encodeWithTag(protoWriter, 7, Long.valueOf(collectsInfoStruct.lastCollectTime));
            protoAdapter.encodeWithTag(protoWriter, 8, Long.valueOf(collectsInfoStruct.followedCount));
            protoAdapter.encodeWithTag(protoWriter, 9, Long.valueOf(collectsInfoStruct.playCount));
            protoWriter.writeBytes(collectsInfoStruct.unknownFields());
        }
    }

    public CollectsInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CollectsInfoStruct, Builder> {
        public int app_id;
        public long collects_id;
        public String collects_name;
        public long create_time;
        public long followed_count;
        public int item_type;
        public long last_collect_time;
        public long play_count;
        public long user_id;

        @Override // com.squareup.wire.Message.Builder
        public CollectsInfoStruct build() {
            return new CollectsInfoStruct(Long.valueOf(this.user_id), Integer.valueOf(this.app_id), Integer.valueOf(this.item_type), this.collects_name, Long.valueOf(this.collects_id), Long.valueOf(this.create_time), Long.valueOf(this.last_collect_time), Long.valueOf(this.followed_count), Long.valueOf(this.play_count), buildUnknownFields());
        }

        public Builder collects_name(String str) {
            this.collects_name = str;
            return this;
        }

        public Builder app_id(Integer num) {
            if (num == null) {
                return this;
            }
            this.app_id = num.intValue();
            return this;
        }

        public Builder collects_id(Long l) {
            if (l == null) {
                return this;
            }
            this.collects_id = l.longValue();
            return this;
        }

        public Builder create_time(Long l) {
            if (l == null) {
                return this;
            }
            this.create_time = l.longValue();
            return this;
        }

        public Builder followed_count(Long l) {
            if (l == null) {
                return this;
            }
            this.followed_count = l.longValue();
            return this;
        }

        public Builder item_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.item_type = num.intValue();
            return this;
        }

        public Builder last_collect_time(Long l) {
            if (l == null) {
                return this;
            }
            this.last_collect_time = l.longValue();
            return this;
        }

        public Builder play_count(Long l) {
            if (l == null) {
                return this;
            }
            this.play_count = l.longValue();
            return this;
        }

        public Builder user_id(Long l) {
            if (l == null) {
                return this;
            }
            this.user_id = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.userId;
        builder.app_id = this.appId;
        builder.item_type = this.itemType;
        builder.collects_name = this.collectsName;
        builder.collects_id = this.collectsId;
        builder.create_time = this.createTime;
        builder.last_collect_time = this.lastCollectTime;
        builder.followed_count = this.followedCount;
        builder.play_count = this.playCount;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.userId), Integer.valueOf(this.appId), Integer.valueOf(this.itemType), this.collectsName, Long.valueOf(this.collectsId), Long.valueOf(this.createTime), Long.valueOf(this.lastCollectTime), Long.valueOf(this.followedCount), Long.valueOf(this.playCount));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", user_id=");
        sb.append(this.userId);
        sb.append(", app_id=");
        sb.append(this.appId);
        sb.append(", item_type=");
        sb.append(this.itemType);
        if (this.collectsName != null) {
            sb.append(", collects_name=");
            sb.append(this.collectsName);
        }
        sb.append(", collects_id=");
        sb.append(this.collectsId);
        sb.append(", create_time=");
        sb.append(this.createTime);
        sb.append(", last_collect_time=");
        sb.append(this.lastCollectTime);
        sb.append(", followed_count=");
        sb.append(this.followedCount);
        sb.append(", play_count=");
        sb.append(this.playCount);
        sb.replace(0, 2, "CollectsInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CollectsInfoStruct(Parcel parcel) {
        super(parcel);
        this.userId = parcel.readLong();
        this.appId = parcel.readInt();
        this.itemType = parcel.readInt();
        this.collectsName = parcel.readString();
        this.collectsId = parcel.readLong();
        this.createTime = parcel.readLong();
        this.lastCollectTime = parcel.readLong();
        this.followedCount = parcel.readLong();
        this.playCount = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CollectsInfoStruct)) {
            return false;
        }
        CollectsInfoStruct collectsInfoStruct = (CollectsInfoStruct) obj;
        if (unknownFields().equals(collectsInfoStruct.unknownFields()) && Internal.equals(Long.valueOf(this.userId), Long.valueOf(collectsInfoStruct.userId)) && Internal.equals(Integer.valueOf(this.appId), Integer.valueOf(collectsInfoStruct.appId)) && Internal.equals(Integer.valueOf(this.itemType), Integer.valueOf(collectsInfoStruct.itemType)) && Internal.equals(this.collectsName, collectsInfoStruct.collectsName) && Internal.equals(Long.valueOf(this.collectsId), Long.valueOf(collectsInfoStruct.collectsId)) && Internal.equals(Long.valueOf(this.createTime), Long.valueOf(collectsInfoStruct.createTime)) && Internal.equals(Long.valueOf(this.lastCollectTime), Long.valueOf(collectsInfoStruct.lastCollectTime)) && Internal.equals(Long.valueOf(this.followedCount), Long.valueOf(collectsInfoStruct.followedCount)) && Internal.equals(Long.valueOf(this.playCount), Long.valueOf(collectsInfoStruct.playCount))) {
            return true;
        }
        return false;
    }

    public CollectsInfoStruct(Long l, Integer num, Integer num2, String str, Long l2, Long l3, Long l4, Long l5, Long l6) {
        this(l, num, num2, str, l2, l3, l4, l5, l6, ByteString.EMPTY);
    }

    public CollectsInfoStruct(Long l, Integer num, Integer num2, String str, Long l2, Long l3, Long l4, Long l5, Long l6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.userId = l.longValue();
        this.appId = num.intValue();
        this.itemType = num2.intValue();
        this.collectsName = str;
        this.collectsId = l2.longValue();
        this.createTime = l3.longValue();
        this.lastCollectTime = l4.longValue();
        this.followedCount = l5.longValue();
        this.playCount = l6.longValue();
    }
}
