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
public final class CommonBtnInfoStruct extends Message<CommonBtnInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("basic_info")
    @WireField(adapter = "com.ss.ugc.aweme.CommonBtnBasicInfoStruct#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public CommonBtnBasicInfoStruct basicInfo;

    @SerializedName("priority")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public long priority;
    public static final Parcelable.Creator<CommonBtnInfoStruct> CREATOR = new C445510HSg(CommonBtnInfoStruct.class);
    public static final ProtoAdapter<CommonBtnInfoStruct> ADAPTER = new ProtoAdapter_CommonBtnInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.basicInfo, i);
        parcel.writeLong(this.priority);
    }

    public static final class ProtoAdapter_CommonBtnInfoStruct extends ProtoAdapter<CommonBtnInfoStruct> {
        public ProtoAdapter_CommonBtnInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CommonBtnInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CommonBtnInfoStruct commonBtnInfoStruct) {
            return CommonBtnBasicInfoStruct.ADAPTER.encodedSizeWithTag(1, commonBtnInfoStruct.basicInfo) + ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(commonBtnInfoStruct.priority)) + commonBtnInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CommonBtnInfoStruct decode(ProtoReader protoReader) {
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
                            builder.priority(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.basic_info(CommonBtnBasicInfoStruct.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CommonBtnInfoStruct commonBtnInfoStruct) {
            CommonBtnBasicInfoStruct.ADAPTER.encodeWithTag(protoWriter, 1, commonBtnInfoStruct.basicInfo);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(commonBtnInfoStruct.priority));
            protoWriter.writeBytes(commonBtnInfoStruct.unknownFields());
        }
    }

    public CommonBtnInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CommonBtnInfoStruct, Builder> {
        public CommonBtnBasicInfoStruct basic_info;
        public long priority;

        @Override // com.squareup.wire.Message.Builder
        public CommonBtnInfoStruct build() {
            return new CommonBtnInfoStruct(this.basic_info, Long.valueOf(this.priority), buildUnknownFields());
        }

        public Builder basic_info(CommonBtnBasicInfoStruct commonBtnBasicInfoStruct) {
            this.basic_info = commonBtnBasicInfoStruct;
            return this;
        }

        public Builder priority(Long l) {
            if (l == null) {
                return this;
            }
            this.priority = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.basic_info = this.basicInfo;
        builder.priority = this.priority;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.basicInfo, Long.valueOf(this.priority));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.basicInfo != null) {
            sb.append(", basic_info=");
            sb.append(this.basicInfo);
        }
        sb.append(", priority=");
        sb.append(this.priority);
        sb.replace(0, 2, "CommonBtnInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CommonBtnInfoStruct(Parcel parcel) {
        super(parcel);
        this.basicInfo = (CommonBtnBasicInfoStruct) parcel.readParcelable(CommonBtnBasicInfoStruct.class.getClassLoader());
        this.priority = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommonBtnInfoStruct)) {
            return false;
        }
        CommonBtnInfoStruct commonBtnInfoStruct = (CommonBtnInfoStruct) obj;
        if (unknownFields().equals(commonBtnInfoStruct.unknownFields()) && Internal.equals(this.basicInfo, commonBtnInfoStruct.basicInfo) && Internal.equals(Long.valueOf(this.priority), Long.valueOf(commonBtnInfoStruct.priority))) {
            return true;
        }
        return false;
    }

    public CommonBtnInfoStruct(CommonBtnBasicInfoStruct commonBtnBasicInfoStruct, Long l) {
        this(commonBtnBasicInfoStruct, l, ByteString.EMPTY);
    }

    public CommonBtnInfoStruct(CommonBtnBasicInfoStruct commonBtnBasicInfoStruct, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.basicInfo = commonBtnBasicInfoStruct;
        this.priority = l.longValue();
    }
}
