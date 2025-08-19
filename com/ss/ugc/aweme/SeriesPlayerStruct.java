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
public final class SeriesPlayerStruct extends Message<SeriesPlayerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("actor_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long actorId;

    @SerializedName("actor_id_str")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String actorIdStr;

    @SerializedName("avatar")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel avatar;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String desc;

    @SerializedName("jump_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String jumpSchema;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String name;

    @SerializedName("open_user_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5000)
    public String openUserId;

    @SerializedName("user_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long userId;
    public static final Parcelable.Creator<SeriesPlayerStruct> CREATOR = new C445510HSg(SeriesPlayerStruct.class);
    public static final ProtoAdapter<SeriesPlayerStruct> ADAPTER = new ProtoAdapter_SeriesPlayerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.name);
        parcel.writeLong(this.userId);
        parcel.writeParcelable(this.avatar, i);
        parcel.writeString(this.desc);
        parcel.writeString(this.jumpSchema);
        parcel.writeLong(this.actorId);
        parcel.writeString(this.actorIdStr);
        parcel.writeString(this.openUserId);
    }

    public static final class ProtoAdapter_SeriesPlayerStruct extends ProtoAdapter<SeriesPlayerStruct> {
        public ProtoAdapter_SeriesPlayerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesPlayerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesPlayerStruct seriesPlayerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, seriesPlayerStruct.name);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Long.valueOf(seriesPlayerStruct.userId)) + UrlModel.ADAPTER.encodedSizeWithTag(3, seriesPlayerStruct.avatar) + protoAdapter.encodedSizeWithTag(4, seriesPlayerStruct.desc) + protoAdapter.encodedSizeWithTag(5, seriesPlayerStruct.jumpSchema) + protoAdapter2.encodedSizeWithTag(6, Long.valueOf(seriesPlayerStruct.actorId)) + protoAdapter.encodedSizeWithTag(7, seriesPlayerStruct.actorIdStr) + protoAdapter.encodedSizeWithTag(5000, seriesPlayerStruct.openUserId) + seriesPlayerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesPlayerStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 5000) {
                        switch (iNextTag) {
                            case 1:
                                builder.name(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 2:
                                builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 3:
                                builder.avatar(UrlModel.ADAPTER.decode(protoReader));
                                break;
                            case 4:
                                builder.desc(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 5:
                                builder.jump_schema(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 6:
                                builder.actor_id(ProtoAdapter.INT64.decode(protoReader));
                                break;
                            case 7:
                                builder.actor_id_str(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            default:
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                break;
                        }
                    } else {
                        builder.open_user_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesPlayerStruct seriesPlayerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, seriesPlayerStruct.name);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, Long.valueOf(seriesPlayerStruct.userId));
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, seriesPlayerStruct.avatar);
            protoAdapter.encodeWithTag(protoWriter, 4, seriesPlayerStruct.desc);
            protoAdapter.encodeWithTag(protoWriter, 5, seriesPlayerStruct.jumpSchema);
            protoAdapter2.encodeWithTag(protoWriter, 6, Long.valueOf(seriesPlayerStruct.actorId));
            protoAdapter.encodeWithTag(protoWriter, 7, seriesPlayerStruct.actorIdStr);
            protoAdapter.encodeWithTag(protoWriter, 5000, seriesPlayerStruct.openUserId);
            protoWriter.writeBytes(seriesPlayerStruct.unknownFields());
        }
    }

    public SeriesPlayerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SeriesPlayerStruct, Builder> {
        public long actor_id;
        public String actor_id_str;
        public UrlModel avatar;
        public String desc;
        public String jump_schema;
        public String name;
        public String open_user_id;
        public long user_id;

        @Override // com.squareup.wire.Message.Builder
        public SeriesPlayerStruct build() {
            return new SeriesPlayerStruct(this.name, Long.valueOf(this.user_id), this.avatar, this.desc, this.jump_schema, Long.valueOf(this.actor_id), this.actor_id_str, this.open_user_id, buildUnknownFields());
        }

        public Builder actor_id_str(String str) {
            this.actor_id_str = str;
            return this;
        }

        public Builder avatar(UrlModel urlModel) {
            this.avatar = urlModel;
            return this;
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder jump_schema(String str) {
            this.jump_schema = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder open_user_id(String str) {
            this.open_user_id = str;
            return this;
        }

        public Builder actor_id(Long l) {
            if (l == null) {
                return this;
            }
            this.actor_id = l.longValue();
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
        builder.name = this.name;
        builder.user_id = this.userId;
        builder.avatar = this.avatar;
        builder.desc = this.desc;
        builder.jump_schema = this.jumpSchema;
        builder.actor_id = this.actorId;
        builder.actor_id_str = this.actorIdStr;
        builder.open_user_id = this.openUserId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.name, Long.valueOf(this.userId), this.avatar, this.desc, this.jumpSchema, Long.valueOf(this.actorId), this.actorIdStr, this.openUserId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        sb.append(", user_id=");
        sb.append(this.userId);
        if (this.avatar != null) {
            sb.append(", avatar=");
            sb.append(this.avatar);
        }
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.jumpSchema != null) {
            sb.append(", jump_schema=");
            sb.append(this.jumpSchema);
        }
        sb.append(", actor_id=");
        sb.append(this.actorId);
        if (this.actorIdStr != null) {
            sb.append(", actor_id_str=");
            sb.append(this.actorIdStr);
        }
        if (this.openUserId != null) {
            sb.append(", open_user_id=");
            sb.append(this.openUserId);
        }
        sb.replace(0, 2, "SeriesPlayerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesPlayerStruct(Parcel parcel) {
        super(parcel);
        this.name = parcel.readString();
        this.userId = parcel.readLong();
        this.avatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.desc = parcel.readString();
        this.jumpSchema = parcel.readString();
        this.actorId = parcel.readLong();
        this.actorIdStr = parcel.readString();
        this.openUserId = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesPlayerStruct)) {
            return false;
        }
        SeriesPlayerStruct seriesPlayerStruct = (SeriesPlayerStruct) obj;
        if (unknownFields().equals(seriesPlayerStruct.unknownFields()) && Internal.equals(this.name, seriesPlayerStruct.name) && Internal.equals(Long.valueOf(this.userId), Long.valueOf(seriesPlayerStruct.userId)) && Internal.equals(this.avatar, seriesPlayerStruct.avatar) && Internal.equals(this.desc, seriesPlayerStruct.desc) && Internal.equals(this.jumpSchema, seriesPlayerStruct.jumpSchema) && Internal.equals(Long.valueOf(this.actorId), Long.valueOf(seriesPlayerStruct.actorId)) && Internal.equals(this.actorIdStr, seriesPlayerStruct.actorIdStr) && Internal.equals(this.openUserId, seriesPlayerStruct.openUserId)) {
            return true;
        }
        return false;
    }

    public SeriesPlayerStruct(String str, Long l, UrlModel urlModel, String str2, String str3, Long l2, String str4, String str5) {
        this(str, l, urlModel, str2, str3, l2, str4, str5, ByteString.EMPTY);
    }

    public SeriesPlayerStruct(String str, Long l, UrlModel urlModel, String str2, String str3, Long l2, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.userId = l.longValue();
        this.avatar = urlModel;
        this.desc = str2;
        this.jumpSchema = str3;
        this.actorId = l2.longValue();
        this.actorIdStr = str4;
        this.openUserId = str5;
    }
}
