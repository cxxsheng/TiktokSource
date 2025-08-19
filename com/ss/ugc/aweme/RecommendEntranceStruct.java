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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class RecommendEntranceStruct extends Message<RecommendEntranceStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("icon")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String icon;

    @SerializedName("recommend_entrance_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int recommendEntranceType;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String title;
    public static final Parcelable.Creator<RecommendEntranceStruct> CREATOR = new C445510HSg(RecommendEntranceStruct.class);
    public static final ProtoAdapter<RecommendEntranceStruct> ADAPTER = new ProtoAdapter_RecommendEntranceStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.icon);
        parcel.writeString(this.title);
        parcel.writeString(this.schema);
        parcel.writeInt(this.recommendEntranceType);
    }

    public static final class ProtoAdapter_RecommendEntranceStruct extends ProtoAdapter<RecommendEntranceStruct> {
        public ProtoAdapter_RecommendEntranceStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RecommendEntranceStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RecommendEntranceStruct recommendEntranceStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, recommendEntranceStruct.icon) + protoAdapter.encodedSizeWithTag(2, recommendEntranceStruct.title) + protoAdapter.encodedSizeWithTag(3, recommendEntranceStruct.schema) + ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(recommendEntranceStruct.recommendEntranceType)) + recommendEntranceStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RecommendEntranceStruct decode(ProtoReader protoReader) {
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
                                    builder.recommend_entrance_type(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.icon(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RecommendEntranceStruct recommendEntranceStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, recommendEntranceStruct.icon);
            protoAdapter.encodeWithTag(protoWriter, 2, recommendEntranceStruct.title);
            protoAdapter.encodeWithTag(protoWriter, 3, recommendEntranceStruct.schema);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(recommendEntranceStruct.recommendEntranceType));
            protoWriter.writeBytes(recommendEntranceStruct.unknownFields());
        }
    }

    public RecommendEntranceStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RecommendEntranceStruct, Builder> {
        public String icon;
        public int recommend_entrance_type;
        public String schema;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public RecommendEntranceStruct build() {
            return new RecommendEntranceStruct(this.icon, this.title, this.schema, Integer.valueOf(this.recommend_entrance_type), buildUnknownFields());
        }

        public Builder icon(String str) {
            this.icon = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder recommend_entrance_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.recommend_entrance_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.icon = this.icon;
        builder.title = this.title;
        builder.schema = this.schema;
        builder.recommend_entrance_type = this.recommendEntranceType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.icon, this.title, this.schema, Integer.valueOf(this.recommendEntranceType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.append(", recommend_entrance_type=");
        sb.append(this.recommendEntranceType);
        sb.replace(0, 2, "RecommendEntranceStruct{");
        sb.append('}');
        return sb.toString();
    }

    public RecommendEntranceStruct(Parcel parcel) {
        super(parcel);
        this.icon = parcel.readString();
        this.title = parcel.readString();
        this.schema = parcel.readString();
        this.recommendEntranceType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RecommendEntranceStruct)) {
            return false;
        }
        RecommendEntranceStruct recommendEntranceStruct = (RecommendEntranceStruct) obj;
        if (unknownFields().equals(recommendEntranceStruct.unknownFields()) && Internal.equals(this.icon, recommendEntranceStruct.icon) && Internal.equals(this.title, recommendEntranceStruct.title) && Internal.equals(this.schema, recommendEntranceStruct.schema) && Internal.equals(Integer.valueOf(this.recommendEntranceType), Integer.valueOf(recommendEntranceStruct.recommendEntranceType))) {
            return true;
        }
        return false;
    }

    public RecommendEntranceStruct(String str, String str2, String str3, Integer num) {
        this(str, str2, str3, num, ByteString.EMPTY);
    }

    public RecommendEntranceStruct(String str, String str2, String str3, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon = str;
        this.title = str2;
        this.schema = str3;
        this.recommendEntranceType = num.intValue();
    }
}
