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
public final class PreviewConfig extends Message<PreviewConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("auto_switch")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public boolean autoSwitch;

    @SerializedName("disable_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int disableReason;

    @SerializedName("end_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long endTime;

    @SerializedName("is_preview")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean isPreview;

    @SerializedName("set_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int setType;

    @SerializedName("start_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long startTime;
    public static final Parcelable.Creator<PreviewConfig> CREATOR = new C445510HSg(PreviewConfig.class);
    public static final ProtoAdapter<PreviewConfig> ADAPTER = new ProtoAdapter_PreviewConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.isPreview ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeInt(this.setType);
        parcel.writeInt(this.disableReason);
        parcel.writeByte(this.autoSwitch ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_PreviewConfig extends ProtoAdapter<PreviewConfig> {
        public ProtoAdapter_PreviewConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, PreviewConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PreviewConfig previewConfig) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(previewConfig.isPreview));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Long.valueOf(previewConfig.startTime)) + protoAdapter2.encodedSizeWithTag(3, Long.valueOf(previewConfig.endTime));
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(4, Integer.valueOf(previewConfig.setType)) + protoAdapter3.encodedSizeWithTag(5, Integer.valueOf(previewConfig.disableReason)) + protoAdapter.encodedSizeWithTag(9, Boolean.valueOf(previewConfig.autoSwitch)) + previewConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PreviewConfig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        if (iNextTag != 9) {
                                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                        } else {
                                            builder.auto_switch(ProtoAdapter.BOOL.decode(protoReader));
                                        }
                                    } else {
                                        builder.disable_reason(ProtoAdapter.INT32.decode(protoReader));
                                    }
                                } else {
                                    builder.set_type(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.end_time(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.start_time(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.is_preview(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PreviewConfig previewConfig) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(previewConfig.isPreview));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, Long.valueOf(previewConfig.startTime));
            protoAdapter2.encodeWithTag(protoWriter, 3, Long.valueOf(previewConfig.endTime));
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 4, Integer.valueOf(previewConfig.setType));
            protoAdapter3.encodeWithTag(protoWriter, 5, Integer.valueOf(previewConfig.disableReason));
            protoAdapter.encodeWithTag(protoWriter, 9, Boolean.valueOf(previewConfig.autoSwitch));
            protoWriter.writeBytes(previewConfig.unknownFields());
        }
    }

    public PreviewConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PreviewConfig, Builder> {
        public boolean auto_switch;
        public int disable_reason;
        public long end_time;
        public boolean is_preview;
        public int set_type;
        public long start_time;

        @Override // com.squareup.wire.Message.Builder
        public PreviewConfig build() {
            return new PreviewConfig(Boolean.valueOf(this.is_preview), Long.valueOf(this.start_time), Long.valueOf(this.end_time), Integer.valueOf(this.set_type), Integer.valueOf(this.disable_reason), Boolean.valueOf(this.auto_switch), buildUnknownFields());
        }

        public Builder auto_switch(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.auto_switch = bool.booleanValue();
            return this;
        }

        public Builder disable_reason(Integer num) {
            if (num == null) {
                return this;
            }
            this.disable_reason = num.intValue();
            return this;
        }

        public Builder end_time(Long l) {
            if (l == null) {
                return this;
            }
            this.end_time = l.longValue();
            return this;
        }

        public Builder is_preview(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_preview = bool.booleanValue();
            return this;
        }

        public Builder set_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.set_type = num.intValue();
            return this;
        }

        public Builder start_time(Long l) {
            if (l == null) {
                return this;
            }
            this.start_time = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.is_preview = this.isPreview;
        builder.start_time = this.startTime;
        builder.end_time = this.endTime;
        builder.set_type = this.setType;
        builder.disable_reason = this.disableReason;
        builder.auto_switch = this.autoSwitch;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.isPreview), Long.valueOf(this.startTime), Long.valueOf(this.endTime), Integer.valueOf(this.setType), Integer.valueOf(this.disableReason), Boolean.valueOf(this.autoSwitch));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", is_preview=");
        sb.append(this.isPreview);
        sb.append(", start_time=");
        sb.append(this.startTime);
        sb.append(", end_time=");
        sb.append(this.endTime);
        sb.append(", set_type=");
        sb.append(this.setType);
        sb.append(", disable_reason=");
        sb.append(this.disableReason);
        sb.append(", auto_switch=");
        sb.append(this.autoSwitch);
        sb.replace(0, 2, "PreviewConfig{");
        sb.append('}');
        return sb.toString();
    }

    public PreviewConfig(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isPreview = z;
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.setType = parcel.readInt();
        this.disableReason = parcel.readInt();
        this.autoSwitch = parcel.readByte() != 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PreviewConfig)) {
            return false;
        }
        PreviewConfig previewConfig = (PreviewConfig) obj;
        if (unknownFields().equals(previewConfig.unknownFields()) && Internal.equals(Boolean.valueOf(this.isPreview), Boolean.valueOf(previewConfig.isPreview)) && Internal.equals(Long.valueOf(this.startTime), Long.valueOf(previewConfig.startTime)) && Internal.equals(Long.valueOf(this.endTime), Long.valueOf(previewConfig.endTime)) && Internal.equals(Integer.valueOf(this.setType), Integer.valueOf(previewConfig.setType)) && Internal.equals(Integer.valueOf(this.disableReason), Integer.valueOf(previewConfig.disableReason)) && Internal.equals(Boolean.valueOf(this.autoSwitch), Boolean.valueOf(previewConfig.autoSwitch))) {
            return true;
        }
        return false;
    }

    public PreviewConfig(Boolean bool, Long l, Long l2, Integer num, Integer num2, Boolean bool2) {
        this(bool, l, l2, num, num2, bool2, ByteString.EMPTY);
    }

    public PreviewConfig(Boolean bool, Long l, Long l2, Integer num, Integer num2, Boolean bool2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.isPreview = bool.booleanValue();
        this.startTime = l.longValue();
        this.endTime = l2.longValue();
        this.setType = num.intValue();
        this.disableReason = num2.intValue();
        this.autoSwitch = bool2.booleanValue();
    }
}
