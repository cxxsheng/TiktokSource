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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class CooperationInfoStruct extends Message<CooperationInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("accepted_nums")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long acceptedNums;

    @SerializedName("co_creator_nums")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long coCreatorNums;

    @SerializedName("co_creators")
    @WireField(adapter = "com.ss.ugc.aweme.CoCreatorStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public List<CoCreatorStruct> coCreators;

    @SerializedName("cursor")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long cursor;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String extra;

    @SerializedName("tag")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String tag;
    public static final Parcelable.Creator<CooperationInfoStruct> CREATOR = new C445510HSg(CooperationInfoStruct.class);
    public static final ProtoAdapter<CooperationInfoStruct> ADAPTER = new ProtoAdapter_CooperationInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.tag);
        parcel.writeString(this.extra);
        parcel.writeTypedList(this.coCreators);
        parcel.writeLong(this.coCreatorNums);
        parcel.writeLong(this.acceptedNums);
        parcel.writeLong(this.cursor);
    }

    public static final class ProtoAdapter_CooperationInfoStruct extends ProtoAdapter<CooperationInfoStruct> {
        public ProtoAdapter_CooperationInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CooperationInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CooperationInfoStruct cooperationInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, cooperationInfoStruct.tag) + protoAdapter.encodedSizeWithTag(2, cooperationInfoStruct.extra) + CoCreatorStruct.ADAPTER.asRepeated().encodedSizeWithTag(3, cooperationInfoStruct.coCreators);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, Long.valueOf(cooperationInfoStruct.coCreatorNums)) + protoAdapter2.encodedSizeWithTag(5, Long.valueOf(cooperationInfoStruct.acceptedNums)) + protoAdapter2.encodedSizeWithTag(6, Long.valueOf(cooperationInfoStruct.cursor)) + cooperationInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CooperationInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.tag(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.co_creators.add(CoCreatorStruct.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.co_creator_nums(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.accepted_nums(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.cursor(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, CooperationInfoStruct cooperationInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, cooperationInfoStruct.tag);
            protoAdapter.encodeWithTag(protoWriter, 2, cooperationInfoStruct.extra);
            CoCreatorStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, cooperationInfoStruct.coCreators);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 4, Long.valueOf(cooperationInfoStruct.coCreatorNums));
            protoAdapter2.encodeWithTag(protoWriter, 5, Long.valueOf(cooperationInfoStruct.acceptedNums));
            protoAdapter2.encodeWithTag(protoWriter, 6, Long.valueOf(cooperationInfoStruct.cursor));
            protoWriter.writeBytes(cooperationInfoStruct.unknownFields());
        }
    }

    public CooperationInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CooperationInfoStruct, Builder> {
        public long accepted_nums;
        public long co_creator_nums;
        public List<CoCreatorStruct> co_creators = Internal.newMutableList();
        public long cursor;
        public String extra;
        public String tag;

        @Override // com.squareup.wire.Message.Builder
        public CooperationInfoStruct build() {
            return new CooperationInfoStruct(this.tag, this.extra, this.co_creators, Long.valueOf(this.co_creator_nums), Long.valueOf(this.accepted_nums), Long.valueOf(this.cursor), buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder tag(String str) {
            this.tag = str;
            return this;
        }

        public Builder co_creators(List<CoCreatorStruct> list) {
            Internal.checkElementsNotNull(list);
            this.co_creators = list;
            return this;
        }

        public Builder accepted_nums(Long l) {
            if (l == null) {
                return this;
            }
            this.accepted_nums = l.longValue();
            return this;
        }

        public Builder co_creator_nums(Long l) {
            if (l == null) {
                return this;
            }
            this.co_creator_nums = l.longValue();
            return this;
        }

        public Builder cursor(Long l) {
            if (l == null) {
                return this;
            }
            this.cursor = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tag = this.tag;
        builder.extra = this.extra;
        builder.co_creators = Internal.copyOf("coCreators", this.coCreators);
        builder.co_creator_nums = this.coCreatorNums;
        builder.accepted_nums = this.acceptedNums;
        builder.cursor = this.cursor;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.tag, this.extra, this.coCreators, Long.valueOf(this.coCreatorNums), Long.valueOf(this.acceptedNums), Long.valueOf(this.cursor));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.tag != null) {
            sb.append(", tag=");
            sb.append(this.tag);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        List<CoCreatorStruct> list = this.coCreators;
        if (list != null && !list.isEmpty()) {
            sb.append(", co_creators=");
            sb.append(this.coCreators);
        }
        sb.append(", co_creator_nums=");
        sb.append(this.coCreatorNums);
        sb.append(", accepted_nums=");
        sb.append(this.acceptedNums);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.replace(0, 2, "CooperationInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CooperationInfoStruct(Parcel parcel) {
        super(parcel);
        this.tag = parcel.readString();
        this.extra = parcel.readString();
        this.coCreators = parcel.createTypedArrayList(CoCreatorStruct.CREATOR);
        this.coCreatorNums = parcel.readLong();
        this.acceptedNums = parcel.readLong();
        this.cursor = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CooperationInfoStruct)) {
            return false;
        }
        CooperationInfoStruct cooperationInfoStruct = (CooperationInfoStruct) obj;
        if (unknownFields().equals(cooperationInfoStruct.unknownFields()) && Internal.equals(this.tag, cooperationInfoStruct.tag) && Internal.equals(this.extra, cooperationInfoStruct.extra) && Internal.equals(this.coCreators, cooperationInfoStruct.coCreators) && Internal.equals(Long.valueOf(this.coCreatorNums), Long.valueOf(cooperationInfoStruct.coCreatorNums)) && Internal.equals(Long.valueOf(this.acceptedNums), Long.valueOf(cooperationInfoStruct.acceptedNums)) && Internal.equals(Long.valueOf(this.cursor), Long.valueOf(cooperationInfoStruct.cursor))) {
            return true;
        }
        return false;
    }

    public CooperationInfoStruct(String str, String str2, List<CoCreatorStruct> list, Long l, Long l2, Long l3) {
        this(str, str2, list, l, l2, l3, ByteString.EMPTY);
    }

    public CooperationInfoStruct(String str, String str2, List<CoCreatorStruct> list, Long l, Long l2, Long l3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tag = str;
        this.extra = str2;
        this.coCreators = Internal.immutableCopyOf("coCreators", list);
        this.coCreatorNums = l.longValue();
        this.acceptedNums = l2.longValue();
        this.cursor = l3.longValue();
    }
}
