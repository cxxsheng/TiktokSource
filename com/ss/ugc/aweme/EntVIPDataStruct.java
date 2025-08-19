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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class EntVIPDataStruct extends Message<EntVIPDataStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("charge_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int chargeCount;

    @SerializedName("ent_vip_configs")
    @WireField(adapter = "com.ss.ugc.aweme.EntVIPConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<EntVIPConfig> entVipConfigs;
    public static final Parcelable.Creator<EntVIPDataStruct> CREATOR = new C445510HSg(EntVIPDataStruct.class);
    public static final ProtoAdapter<EntVIPDataStruct> ADAPTER = new ProtoAdapter_EntVIPDataStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.entVipConfigs);
        parcel.writeInt(this.chargeCount);
    }

    public static final class ProtoAdapter_EntVIPDataStruct extends ProtoAdapter<EntVIPDataStruct> {
        public ProtoAdapter_EntVIPDataStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, EntVIPDataStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntVIPDataStruct entVIPDataStruct) {
            return EntVIPConfig.ADAPTER.asRepeated().encodedSizeWithTag(1, entVIPDataStruct.entVipConfigs) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(entVIPDataStruct.chargeCount)) + entVIPDataStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntVIPDataStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.charge_count(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.ent_vip_configs.add(EntVIPConfig.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EntVIPDataStruct entVIPDataStruct) {
            EntVIPConfig.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, entVIPDataStruct.entVipConfigs);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(entVIPDataStruct.chargeCount));
            protoWriter.writeBytes(entVIPDataStruct.unknownFields());
        }
    }

    public EntVIPDataStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EntVIPDataStruct, Builder> {
        public int charge_count;
        public List<EntVIPConfig> ent_vip_configs = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public EntVIPDataStruct build() {
            return new EntVIPDataStruct(this.ent_vip_configs, Integer.valueOf(this.charge_count), buildUnknownFields());
        }

        public Builder ent_vip_configs(List<EntVIPConfig> list) {
            Internal.checkElementsNotNull(list);
            this.ent_vip_configs = list;
            return this;
        }

        public Builder charge_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.charge_count = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.ent_vip_configs = Internal.copyOf("entVipConfigs", this.entVipConfigs);
        builder.charge_count = this.chargeCount;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.entVipConfigs, Integer.valueOf(this.chargeCount));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<EntVIPConfig> list = this.entVipConfigs;
        if (list != null && !list.isEmpty()) {
            sb.append(", ent_vip_configs=");
            sb.append(this.entVipConfigs);
        }
        sb.append(", charge_count=");
        sb.append(this.chargeCount);
        sb.replace(0, 2, "EntVIPDataStruct{");
        sb.append('}');
        return sb.toString();
    }

    public EntVIPDataStruct(Parcel parcel) {
        super(parcel);
        this.entVipConfigs = parcel.createTypedArrayList(EntVIPConfig.CREATOR);
        this.chargeCount = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntVIPDataStruct)) {
            return false;
        }
        EntVIPDataStruct entVIPDataStruct = (EntVIPDataStruct) obj;
        if (unknownFields().equals(entVIPDataStruct.unknownFields()) && Internal.equals(this.entVipConfigs, entVIPDataStruct.entVipConfigs) && Internal.equals(Integer.valueOf(this.chargeCount), Integer.valueOf(entVIPDataStruct.chargeCount))) {
            return true;
        }
        return false;
    }

    public EntVIPDataStruct(List<EntVIPConfig> list, Integer num) {
        this(list, num, ByteString.EMPTY);
    }

    public EntVIPDataStruct(List<EntVIPConfig> list, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.entVipConfigs = Internal.immutableCopyOf("entVipConfigs", list);
        this.chargeCount = num.intValue();
    }
}
