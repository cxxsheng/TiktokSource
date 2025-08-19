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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class AnchorPanelActionStruct extends Message<AnchorPanelActionStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("action_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int actionType;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel icon;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String schema;
    public static final Parcelable.Creator<AnchorPanelActionStruct> CREATOR = new C445510HSg(AnchorPanelActionStruct.class);
    public static final ProtoAdapter<AnchorPanelActionStruct> ADAPTER = new ProtoAdapter_AnchorPanelActionStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.schema);
        parcel.writeInt(this.actionType);
    }

    public static final class ProtoAdapter_AnchorPanelActionStruct extends ProtoAdapter<AnchorPanelActionStruct> {
        public ProtoAdapter_AnchorPanelActionStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AnchorPanelActionStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AnchorPanelActionStruct anchorPanelActionStruct) {
            return UrlModel.ADAPTER.encodedSizeWithTag(1, anchorPanelActionStruct.icon) + ProtoAdapter.STRING.encodedSizeWithTag(2, anchorPanelActionStruct.schema) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(anchorPanelActionStruct.actionType)) + anchorPanelActionStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AnchorPanelActionStruct decode(ProtoReader protoReader) {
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
                                builder.action_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.icon(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AnchorPanelActionStruct anchorPanelActionStruct) {
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, anchorPanelActionStruct.icon);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, anchorPanelActionStruct.schema);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(anchorPanelActionStruct.actionType));
            protoWriter.writeBytes(anchorPanelActionStruct.unknownFields());
        }
    }

    public AnchorPanelActionStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AnchorPanelActionStruct, Builder> {
        public int action_type;
        public UrlModel icon;
        public String schema;

        @Override // com.squareup.wire.Message.Builder
        public AnchorPanelActionStruct build() {
            return new AnchorPanelActionStruct(this.icon, this.schema, Integer.valueOf(this.action_type), buildUnknownFields());
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder action_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.action_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.icon = this.icon;
        builder.schema = this.schema;
        builder.action_type = this.actionType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.icon, this.schema, Integer.valueOf(this.actionType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.append(", action_type=");
        sb.append(this.actionType);
        sb.replace(0, 2, "AnchorPanelActionStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AnchorPanelActionStruct(Parcel parcel) {
        super(parcel);
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.schema = parcel.readString();
        this.actionType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnchorPanelActionStruct)) {
            return false;
        }
        AnchorPanelActionStruct anchorPanelActionStruct = (AnchorPanelActionStruct) obj;
        if (unknownFields().equals(anchorPanelActionStruct.unknownFields()) && Internal.equals(this.icon, anchorPanelActionStruct.icon) && Internal.equals(this.schema, anchorPanelActionStruct.schema) && Internal.equals(Integer.valueOf(this.actionType), Integer.valueOf(anchorPanelActionStruct.actionType))) {
            return true;
        }
        return false;
    }

    public AnchorPanelActionStruct(UrlModel urlModel, String str, Integer num) {
        this(urlModel, str, num, ByteString.EMPTY);
    }

    public AnchorPanelActionStruct(UrlModel urlModel, String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon = urlModel;
        this.schema = str;
        this.actionType = num.intValue();
    }
}
