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
public final class InteractBarStruct extends Message<InteractBarStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bars")
    @WireField(adapter = "com.ss.ugc.aweme.InteractSubBar#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public List<InteractSubBar> bars;

    @SerializedName("biz_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String bizInfo;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int type;
    public static final Parcelable.Creator<InteractBarStruct> CREATOR = new C445510HSg(InteractBarStruct.class);
    public static final ProtoAdapter<InteractBarStruct> ADAPTER = new ProtoAdapter_InteractBarStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeString(this.bizInfo);
        parcel.writeTypedList(this.bars);
    }

    public static final class ProtoAdapter_InteractBarStruct extends ProtoAdapter<InteractBarStruct> {
        public ProtoAdapter_InteractBarStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, InteractBarStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(InteractBarStruct interactBarStruct) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(interactBarStruct.type)) + ProtoAdapter.STRING.encodedSizeWithTag(2, interactBarStruct.bizInfo) + InteractSubBar.ADAPTER.asRepeated().encodedSizeWithTag(3, interactBarStruct.bars) + interactBarStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public InteractBarStruct decode(ProtoReader protoReader) {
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
                                builder.bars.add(InteractSubBar.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.biz_info(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, InteractBarStruct interactBarStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(interactBarStruct.type));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, interactBarStruct.bizInfo);
            InteractSubBar.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, interactBarStruct.bars);
            protoWriter.writeBytes(interactBarStruct.unknownFields());
        }
    }

    public InteractBarStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<InteractBarStruct, Builder> {
        public List<InteractSubBar> bars = Internal.newMutableList();
        public String biz_info;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public InteractBarStruct build() {
            return new InteractBarStruct(Integer.valueOf(this.type), this.biz_info, this.bars, buildUnknownFields());
        }

        public Builder biz_info(String str) {
            this.biz_info = str;
            return this;
        }

        public Builder bars(List<InteractSubBar> list) {
            Internal.checkElementsNotNull(list);
            this.bars = list;
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.biz_info = this.bizInfo;
        builder.bars = Internal.copyOf("bars", this.bars);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), this.bizInfo, this.bars);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        if (this.bizInfo != null) {
            sb.append(", biz_info=");
            sb.append(this.bizInfo);
        }
        List<InteractSubBar> list = this.bars;
        if (list != null && !list.isEmpty()) {
            sb.append(", bars=");
            sb.append(this.bars);
        }
        sb.replace(0, 2, "InteractBarStruct{");
        sb.append('}');
        return sb.toString();
    }

    public InteractBarStruct(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.bizInfo = parcel.readString();
        this.bars = parcel.createTypedArrayList(InteractSubBar.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InteractBarStruct)) {
            return false;
        }
        InteractBarStruct interactBarStruct = (InteractBarStruct) obj;
        if (unknownFields().equals(interactBarStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(interactBarStruct.type)) && Internal.equals(this.bizInfo, interactBarStruct.bizInfo) && Internal.equals(this.bars, interactBarStruct.bars)) {
            return true;
        }
        return false;
    }

    public InteractBarStruct(Integer num, String str, List<InteractSubBar> list) {
        this(num, str, list, ByteString.EMPTY);
    }

    public InteractBarStruct(Integer num, String str, List<InteractSubBar> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.bizInfo = str;
        this.bars = Internal.immutableCopyOf("bars", list);
    }
}
