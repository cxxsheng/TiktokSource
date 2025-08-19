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
public final class AnchorAction extends Message<AnchorAction, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("detail_page_info")
    @WireField(adapter = "com.ss.ugc.aweme.AnchorDetailPageInfo#ADAPTER", tag = 3)
    public AnchorDetailPageInfo detailPageInfo;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String schema;

    @SerializedName("schema_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int schemaType;
    public static final Parcelable.Creator<AnchorAction> CREATOR = new C445510HSg(AnchorAction.class);
    public static final ProtoAdapter<AnchorAction> ADAPTER = new ProtoAdapter_AnchorAction();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.schema);
        parcel.writeInt(this.schemaType);
        parcel.writeParcelable(this.detailPageInfo, i);
    }

    public static final class ProtoAdapter_AnchorAction extends ProtoAdapter<AnchorAction> {
        public ProtoAdapter_AnchorAction() {
            super(FieldEncoding.LENGTH_DELIMITED, AnchorAction.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AnchorAction anchorAction) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, anchorAction.schema) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(anchorAction.schemaType)) + AnchorDetailPageInfo.ADAPTER.encodedSizeWithTag(3, anchorAction.detailPageInfo) + anchorAction.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AnchorAction decode(ProtoReader protoReader) {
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
                                builder.detail_page_info(AnchorDetailPageInfo.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.schema_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.schema(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AnchorAction anchorAction) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, anchorAction.schema);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(anchorAction.schemaType));
            AnchorDetailPageInfo.ADAPTER.encodeWithTag(protoWriter, 3, anchorAction.detailPageInfo);
            protoWriter.writeBytes(anchorAction.unknownFields());
        }
    }

    public AnchorAction() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AnchorAction, Builder> {
        public AnchorDetailPageInfo detail_page_info;
        public String schema;
        public int schema_type;

        @Override // com.squareup.wire.Message.Builder
        public AnchorAction build() {
            return new AnchorAction(this.schema, Integer.valueOf(this.schema_type), this.detail_page_info, buildUnknownFields());
        }

        public Builder detail_page_info(AnchorDetailPageInfo anchorDetailPageInfo) {
            this.detail_page_info = anchorDetailPageInfo;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder schema_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.schema_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.schema = this.schema;
        builder.schema_type = this.schemaType;
        builder.detail_page_info = this.detailPageInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.schema, Integer.valueOf(this.schemaType), this.detailPageInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.append(", schema_type=");
        sb.append(this.schemaType);
        if (this.detailPageInfo != null) {
            sb.append(", detail_page_info=");
            sb.append(this.detailPageInfo);
        }
        sb.replace(0, 2, "AnchorAction{");
        sb.append('}');
        return sb.toString();
    }

    public AnchorAction(Parcel parcel) {
        super(parcel);
        this.schema = parcel.readString();
        this.schemaType = parcel.readInt();
        this.detailPageInfo = (AnchorDetailPageInfo) parcel.readParcelable(AnchorDetailPageInfo.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnchorAction)) {
            return false;
        }
        AnchorAction anchorAction = (AnchorAction) obj;
        if (unknownFields().equals(anchorAction.unknownFields()) && Internal.equals(this.schema, anchorAction.schema) && Internal.equals(Integer.valueOf(this.schemaType), Integer.valueOf(anchorAction.schemaType)) && Internal.equals(this.detailPageInfo, anchorAction.detailPageInfo)) {
            return true;
        }
        return false;
    }

    public AnchorAction(String str, Integer num, AnchorDetailPageInfo anchorDetailPageInfo) {
        this(str, num, anchorDetailPageInfo, ByteString.EMPTY);
    }

    public AnchorAction(String str, Integer num, AnchorDetailPageInfo anchorDetailPageInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.schema = str;
        this.schemaType = num.intValue();
        this.detailPageInfo = anchorDetailPageInfo;
    }
}
