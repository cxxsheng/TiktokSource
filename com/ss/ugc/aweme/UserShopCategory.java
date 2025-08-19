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
public final class UserShopCategory extends Message<UserShopCategory, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long count;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long id;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String name;
    public static final Parcelable.Creator<UserShopCategory> CREATOR = new C445510HSg(UserShopCategory.class);
    public static final ProtoAdapter<UserShopCategory> ADAPTER = new ProtoAdapter_UserShopCategory();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.id);
        parcel.writeString(this.name);
        parcel.writeLong(this.count);
    }

    public static final class ProtoAdapter_UserShopCategory extends ProtoAdapter<UserShopCategory> {
        public ProtoAdapter_UserShopCategory() {
            super(FieldEncoding.LENGTH_DELIMITED, UserShopCategory.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UserShopCategory userShopCategory) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, Long.valueOf(userShopCategory.id)) + ProtoAdapter.STRING.encodedSizeWithTag(2, userShopCategory.name) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(userShopCategory.count)) + userShopCategory.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UserShopCategory decode(ProtoReader protoReader) {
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
                                builder.count(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UserShopCategory userShopCategory) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(userShopCategory.id));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, userShopCategory.name);
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(userShopCategory.count));
            protoWriter.writeBytes(userShopCategory.unknownFields());
        }
    }

    public UserShopCategory() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<UserShopCategory, Builder> {
        public long count;
        public long id;
        public String name;

        @Override // com.squareup.wire.Message.Builder
        public UserShopCategory build() {
            return new UserShopCategory(Long.valueOf(this.id), this.name, Long.valueOf(this.count), buildUnknownFields());
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder count(Long l) {
            if (l == null) {
                return this;
            }
            this.count = l.longValue();
            return this;
        }

        public Builder id(Long l) {
            if (l == null) {
                return this;
            }
            this.id = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.name = this.name;
        builder.count = this.count;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.id), this.name, Long.valueOf(this.count));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", id=");
        sb.append(this.id);
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        sb.append(", count=");
        sb.append(this.count);
        sb.replace(0, 2, "UserShopCategory{");
        sb.append('}');
        return sb.toString();
    }

    public UserShopCategory(Parcel parcel) {
        super(parcel);
        this.id = parcel.readLong();
        this.name = parcel.readString();
        this.count = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserShopCategory)) {
            return false;
        }
        UserShopCategory userShopCategory = (UserShopCategory) obj;
        if (unknownFields().equals(userShopCategory.unknownFields()) && Internal.equals(Long.valueOf(this.id), Long.valueOf(userShopCategory.id)) && Internal.equals(this.name, userShopCategory.name) && Internal.equals(Long.valueOf(this.count), Long.valueOf(userShopCategory.count))) {
            return true;
        }
        return false;
    }

    public UserShopCategory(Long l, String str, Long l2) {
        this(l, str, l2, ByteString.EMPTY);
    }

    public UserShopCategory(Long l, String str, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = l.longValue();
        this.name = str;
        this.count = l2.longValue();
    }
}
