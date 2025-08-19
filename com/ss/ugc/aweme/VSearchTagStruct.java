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
public final class VSearchTagStruct extends Message<VSearchTagStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("default_vtag_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String defaultVtagData;

    @SerializedName("default_vtag_enable")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public boolean defaultVtagEnable;

    @SerializedName("vtag_delay_ts")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int vtagDelayTs;

    @SerializedName("vtag_enable")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean vtagEnable;
    public static final Parcelable.Creator<VSearchTagStruct> CREATOR = new C445510HSg(VSearchTagStruct.class);
    public static final ProtoAdapter<VSearchTagStruct> ADAPTER = new ProtoAdapter_VSearchTagStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.vtagEnable ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.vtagDelayTs);
        parcel.writeString(this.defaultVtagData);
        parcel.writeByte(this.defaultVtagEnable ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_VSearchTagStruct extends ProtoAdapter<VSearchTagStruct> {
        public ProtoAdapter_VSearchTagStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, VSearchTagStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(VSearchTagStruct vSearchTagStruct) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            return protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(vSearchTagStruct.vtagEnable)) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(vSearchTagStruct.vtagDelayTs)) + ProtoAdapter.STRING.encodedSizeWithTag(4, vSearchTagStruct.defaultVtagData) + protoAdapter.encodedSizeWithTag(5, Boolean.valueOf(vSearchTagStruct.defaultVtagEnable)) + vSearchTagStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public VSearchTagStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 4) {
                                if (iNextTag != 5) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.default_vtag_enable(ProtoAdapter.BOOL.decode(protoReader));
                                }
                            } else {
                                builder.default_vtag_data(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.vtag_delay_ts(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.vtag_enable(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, VSearchTagStruct vSearchTagStruct) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(vSearchTagStruct.vtagEnable));
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(vSearchTagStruct.vtagDelayTs));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, vSearchTagStruct.defaultVtagData);
            protoAdapter.encodeWithTag(protoWriter, 5, Boolean.valueOf(vSearchTagStruct.defaultVtagEnable));
            protoWriter.writeBytes(vSearchTagStruct.unknownFields());
        }
    }

    public VSearchTagStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<VSearchTagStruct, Builder> {
        public String default_vtag_data;
        public boolean default_vtag_enable;
        public int vtag_delay_ts;
        public boolean vtag_enable;

        @Override // com.squareup.wire.Message.Builder
        public VSearchTagStruct build() {
            return new VSearchTagStruct(Boolean.valueOf(this.vtag_enable), Integer.valueOf(this.vtag_delay_ts), this.default_vtag_data, Boolean.valueOf(this.default_vtag_enable), buildUnknownFields());
        }

        public Builder default_vtag_data(String str) {
            this.default_vtag_data = str;
            return this;
        }

        public Builder default_vtag_enable(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.default_vtag_enable = bool.booleanValue();
            return this;
        }

        public Builder vtag_delay_ts(Integer num) {
            if (num == null) {
                return this;
            }
            this.vtag_delay_ts = num.intValue();
            return this;
        }

        public Builder vtag_enable(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.vtag_enable = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.vtag_enable = this.vtagEnable;
        builder.vtag_delay_ts = this.vtagDelayTs;
        builder.default_vtag_data = this.defaultVtagData;
        builder.default_vtag_enable = this.defaultVtagEnable;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.vtagEnable), Integer.valueOf(this.vtagDelayTs), this.defaultVtagData, Boolean.valueOf(this.defaultVtagEnable));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", vtag_enable=");
        sb.append(this.vtagEnable);
        sb.append(", vtag_delay_ts=");
        sb.append(this.vtagDelayTs);
        if (this.defaultVtagData != null) {
            sb.append(", default_vtag_data=");
            sb.append(this.defaultVtagData);
        }
        sb.append(", default_vtag_enable=");
        sb.append(this.defaultVtagEnable);
        sb.replace(0, 2, "VSearchTagStruct{");
        sb.append('}');
        return sb.toString();
    }

    public VSearchTagStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.vtagEnable = z;
        this.vtagDelayTs = parcel.readInt();
        this.defaultVtagData = parcel.readString();
        this.defaultVtagEnable = parcel.readByte() != 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VSearchTagStruct)) {
            return false;
        }
        VSearchTagStruct vSearchTagStruct = (VSearchTagStruct) obj;
        if (unknownFields().equals(vSearchTagStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.vtagEnable), Boolean.valueOf(vSearchTagStruct.vtagEnable)) && Internal.equals(Integer.valueOf(this.vtagDelayTs), Integer.valueOf(vSearchTagStruct.vtagDelayTs)) && Internal.equals(this.defaultVtagData, vSearchTagStruct.defaultVtagData) && Internal.equals(Boolean.valueOf(this.defaultVtagEnable), Boolean.valueOf(vSearchTagStruct.defaultVtagEnable))) {
            return true;
        }
        return false;
    }

    public VSearchTagStruct(Boolean bool, Integer num, String str, Boolean bool2) {
        this(bool, num, str, bool2, ByteString.EMPTY);
    }

    public VSearchTagStruct(Boolean bool, Integer num, String str, Boolean bool2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.vtagEnable = bool.booleanValue();
        this.vtagDelayTs = num.intValue();
        this.defaultVtagData = str;
        this.defaultVtagEnable = bool2.booleanValue();
    }
}
