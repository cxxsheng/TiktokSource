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
public final class CommonBtnStruct extends Message<CommonBtnStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("button_list")
    @WireField(adapter = "com.ss.ugc.aweme.CommonBtnInfoStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<CommonBtnInfoStruct> buttonList;
    public static final Parcelable.Creator<CommonBtnStruct> CREATOR = new C445510HSg(CommonBtnStruct.class);
    public static final ProtoAdapter<CommonBtnStruct> ADAPTER = new ProtoAdapter_CommonBtnStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.buttonList);
    }

    public static final class ProtoAdapter_CommonBtnStruct extends ProtoAdapter<CommonBtnStruct> {
        public ProtoAdapter_CommonBtnStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CommonBtnStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CommonBtnStruct commonBtnStruct) {
            return CommonBtnInfoStruct.ADAPTER.asRepeated().encodedSizeWithTag(1, commonBtnStruct.buttonList) + commonBtnStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CommonBtnStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.button_list.add(CommonBtnInfoStruct.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CommonBtnStruct commonBtnStruct) {
            CommonBtnInfoStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, commonBtnStruct.buttonList);
            protoWriter.writeBytes(commonBtnStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CommonBtnStruct, Builder> {
        public List<CommonBtnInfoStruct> button_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public CommonBtnStruct build() {
            return new CommonBtnStruct(this.button_list, buildUnknownFields());
        }

        public Builder button_list(List<CommonBtnInfoStruct> list) {
            Internal.checkElementsNotNull(list);
            this.button_list = list;
            return this;
        }
    }

    public CommonBtnStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.buttonList);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.button_list = Internal.copyOf("buttonList", this.buttonList);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<CommonBtnInfoStruct> list = this.buttonList;
        if (list != null && !list.isEmpty()) {
            sb.append(", button_list=");
            sb.append(this.buttonList);
        }
        sb.replace(0, 2, "CommonBtnStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CommonBtnStruct(List<CommonBtnInfoStruct> list) {
        this(list, ByteString.EMPTY);
    }

    public CommonBtnStruct(Parcel parcel) {
        super(parcel);
        this.buttonList = parcel.createTypedArrayList(CommonBtnInfoStruct.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommonBtnStruct)) {
            return false;
        }
        CommonBtnStruct commonBtnStruct = (CommonBtnStruct) obj;
        if (unknownFields().equals(commonBtnStruct.unknownFields()) && Internal.equals(this.buttonList, commonBtnStruct.buttonList)) {
            return true;
        }
        return false;
    }

    public CommonBtnStruct(List<CommonBtnInfoStruct> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.buttonList = Internal.immutableCopyOf("buttonList", list);
    }
}
