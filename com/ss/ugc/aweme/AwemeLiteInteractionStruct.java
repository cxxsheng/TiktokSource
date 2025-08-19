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

/* loaded from: classes49.dex */
public final class AwemeLiteInteractionStruct extends Message<AwemeLiteInteractionStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("digg_num")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long diggNum;

    @SerializedName("entrance_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int entranceType;

    @SerializedName("gift_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public int giftType;

    @SerializedName("item_token")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String itemToken;

    @SerializedName("once_digg_amount")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public long onceDiggAmount;

    @SerializedName("tab_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int tabType;

    @SerializedName("user_digg_amount")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public long userDiggAmount;

    @SerializedName("user_digg_num")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long userDiggNum;

    @SerializedName("user_digged")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public boolean userDigged;
    public static final Parcelable.Creator<AwemeLiteInteractionStruct> CREATOR = new C445510HSg(AwemeLiteInteractionStruct.class);
    public static final ProtoAdapter<AwemeLiteInteractionStruct> ADAPTER = new ProtoAdapter_AwemeLiteInteractionStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.entranceType);
        parcel.writeInt(this.tabType);
        parcel.writeLong(this.diggNum);
        parcel.writeByte(this.userDigged ? (byte) 1 : (byte) 0);
        parcel.writeString(this.itemToken);
        parcel.writeLong(this.userDiggNum);
        parcel.writeLong(this.userDiggAmount);
        parcel.writeLong(this.onceDiggAmount);
        parcel.writeInt(this.giftType);
    }

    public static final class ProtoAdapter_AwemeLiteInteractionStruct extends ProtoAdapter<AwemeLiteInteractionStruct> {
        public ProtoAdapter_AwemeLiteInteractionStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AwemeLiteInteractionStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AwemeLiteInteractionStruct awemeLiteInteractionStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(awemeLiteInteractionStruct.entranceType)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(awemeLiteInteractionStruct.tabType));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, Long.valueOf(awemeLiteInteractionStruct.diggNum)) + ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(awemeLiteInteractionStruct.userDigged)) + ProtoAdapter.STRING.encodedSizeWithTag(5, awemeLiteInteractionStruct.itemToken) + protoAdapter2.encodedSizeWithTag(6, Long.valueOf(awemeLiteInteractionStruct.userDiggNum)) + protoAdapter2.encodedSizeWithTag(7, Long.valueOf(awemeLiteInteractionStruct.userDiggAmount)) + protoAdapter2.encodedSizeWithTag(8, Long.valueOf(awemeLiteInteractionStruct.onceDiggAmount)) + protoAdapter.encodedSizeWithTag(9, Integer.valueOf(awemeLiteInteractionStruct.giftType)) + awemeLiteInteractionStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AwemeLiteInteractionStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.entrance_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.tab_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.digg_num(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.user_digged(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.item_token(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.user_digg_num(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.user_digg_amount(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.once_digg_amount(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.gift_type(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, AwemeLiteInteractionStruct awemeLiteInteractionStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(awemeLiteInteractionStruct.entranceType));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(awemeLiteInteractionStruct.tabType));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 3, Long.valueOf(awemeLiteInteractionStruct.diggNum));
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(awemeLiteInteractionStruct.userDigged));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, awemeLiteInteractionStruct.itemToken);
            protoAdapter2.encodeWithTag(protoWriter, 6, Long.valueOf(awemeLiteInteractionStruct.userDiggNum));
            protoAdapter2.encodeWithTag(protoWriter, 7, Long.valueOf(awemeLiteInteractionStruct.userDiggAmount));
            protoAdapter2.encodeWithTag(protoWriter, 8, Long.valueOf(awemeLiteInteractionStruct.onceDiggAmount));
            protoAdapter.encodeWithTag(protoWriter, 9, Integer.valueOf(awemeLiteInteractionStruct.giftType));
            protoWriter.writeBytes(awemeLiteInteractionStruct.unknownFields());
        }
    }

    public AwemeLiteInteractionStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AwemeLiteInteractionStruct, Builder> {
        public long digg_num;
        public int entrance_type;
        public int gift_type;
        public String item_token;
        public long once_digg_amount;
        public int tab_type;
        public long user_digg_amount;
        public long user_digg_num;
        public boolean user_digged;

        @Override // com.squareup.wire.Message.Builder
        public AwemeLiteInteractionStruct build() {
            return new AwemeLiteInteractionStruct(Integer.valueOf(this.entrance_type), Integer.valueOf(this.tab_type), Long.valueOf(this.digg_num), Boolean.valueOf(this.user_digged), this.item_token, Long.valueOf(this.user_digg_num), Long.valueOf(this.user_digg_amount), Long.valueOf(this.once_digg_amount), Integer.valueOf(this.gift_type), buildUnknownFields());
        }

        public Builder item_token(String str) {
            this.item_token = str;
            return this;
        }

        public Builder digg_num(Long l) {
            if (l == null) {
                return this;
            }
            this.digg_num = l.longValue();
            return this;
        }

        public Builder entrance_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.entrance_type = num.intValue();
            return this;
        }

        public Builder gift_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.gift_type = num.intValue();
            return this;
        }

        public Builder once_digg_amount(Long l) {
            if (l == null) {
                return this;
            }
            this.once_digg_amount = l.longValue();
            return this;
        }

        public Builder tab_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.tab_type = num.intValue();
            return this;
        }

        public Builder user_digg_amount(Long l) {
            if (l == null) {
                return this;
            }
            this.user_digg_amount = l.longValue();
            return this;
        }

        public Builder user_digg_num(Long l) {
            if (l == null) {
                return this;
            }
            this.user_digg_num = l.longValue();
            return this;
        }

        public Builder user_digged(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.user_digged = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.entrance_type = this.entranceType;
        builder.tab_type = this.tabType;
        builder.digg_num = this.diggNum;
        builder.user_digged = this.userDigged;
        builder.item_token = this.itemToken;
        builder.user_digg_num = this.userDiggNum;
        builder.user_digg_amount = this.userDiggAmount;
        builder.once_digg_amount = this.onceDiggAmount;
        builder.gift_type = this.giftType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.entranceType), Integer.valueOf(this.tabType), Long.valueOf(this.diggNum), Boolean.valueOf(this.userDigged), this.itemToken, Long.valueOf(this.userDiggNum), Long.valueOf(this.userDiggAmount), Long.valueOf(this.onceDiggAmount), Integer.valueOf(this.giftType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", entrance_type=");
        sb.append(this.entranceType);
        sb.append(", tab_type=");
        sb.append(this.tabType);
        sb.append(", digg_num=");
        sb.append(this.diggNum);
        sb.append(", user_digged=");
        sb.append(this.userDigged);
        if (this.itemToken != null) {
            sb.append(", item_token=");
            sb.append(this.itemToken);
        }
        sb.append(", user_digg_num=");
        sb.append(this.userDiggNum);
        sb.append(", user_digg_amount=");
        sb.append(this.userDiggAmount);
        sb.append(", once_digg_amount=");
        sb.append(this.onceDiggAmount);
        sb.append(", gift_type=");
        sb.append(this.giftType);
        sb.replace(0, 2, "AwemeLiteInteractionStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AwemeLiteInteractionStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.entranceType = parcel.readInt();
        this.tabType = parcel.readInt();
        this.diggNum = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.userDigged = z;
        this.itemToken = parcel.readString();
        this.userDiggNum = parcel.readLong();
        this.userDiggAmount = parcel.readLong();
        this.onceDiggAmount = parcel.readLong();
        this.giftType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AwemeLiteInteractionStruct)) {
            return false;
        }
        AwemeLiteInteractionStruct awemeLiteInteractionStruct = (AwemeLiteInteractionStruct) obj;
        if (unknownFields().equals(awemeLiteInteractionStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.entranceType), Integer.valueOf(awemeLiteInteractionStruct.entranceType)) && Internal.equals(Integer.valueOf(this.tabType), Integer.valueOf(awemeLiteInteractionStruct.tabType)) && Internal.equals(Long.valueOf(this.diggNum), Long.valueOf(awemeLiteInteractionStruct.diggNum)) && Internal.equals(Boolean.valueOf(this.userDigged), Boolean.valueOf(awemeLiteInteractionStruct.userDigged)) && Internal.equals(this.itemToken, awemeLiteInteractionStruct.itemToken) && Internal.equals(Long.valueOf(this.userDiggNum), Long.valueOf(awemeLiteInteractionStruct.userDiggNum)) && Internal.equals(Long.valueOf(this.userDiggAmount), Long.valueOf(awemeLiteInteractionStruct.userDiggAmount)) && Internal.equals(Long.valueOf(this.onceDiggAmount), Long.valueOf(awemeLiteInteractionStruct.onceDiggAmount)) && Internal.equals(Integer.valueOf(this.giftType), Integer.valueOf(awemeLiteInteractionStruct.giftType))) {
            return true;
        }
        return false;
    }

    public AwemeLiteInteractionStruct(Integer num, Integer num2, Long l, Boolean bool, String str, Long l2, Long l3, Long l4, Integer num3) {
        this(num, num2, l, bool, str, l2, l3, l4, num3, ByteString.EMPTY);
    }

    public AwemeLiteInteractionStruct(Integer num, Integer num2, Long l, Boolean bool, String str, Long l2, Long l3, Long l4, Integer num3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.entranceType = num.intValue();
        this.tabType = num2.intValue();
        this.diggNum = l.longValue();
        this.userDigged = bool.booleanValue();
        this.itemToken = str;
        this.userDiggNum = l2.longValue();
        this.userDiggAmount = l3.longValue();
        this.onceDiggAmount = l4.longValue();
        this.giftType = num3.intValue();
    }
}
