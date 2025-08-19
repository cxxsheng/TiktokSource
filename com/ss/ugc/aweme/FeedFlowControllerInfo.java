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
public final class FeedFlowControllerInfo extends Message<FeedFlowControllerInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("flow_button_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String flowButtonExtra;

    @SerializedName("flow_button_icon_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String flowButtonIconUrl;

    @SerializedName("show_flow")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean showFlow;
    public static final Parcelable.Creator<FeedFlowControllerInfo> CREATOR = new C445510HSg(FeedFlowControllerInfo.class);
    public static final ProtoAdapter<FeedFlowControllerInfo> ADAPTER = new ProtoAdapter_FeedFlowControllerInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.showFlow ? (byte) 1 : (byte) 0);
        parcel.writeString(this.flowButtonIconUrl);
        parcel.writeString(this.flowButtonExtra);
    }

    public static final class ProtoAdapter_FeedFlowControllerInfo extends ProtoAdapter<FeedFlowControllerInfo> {
        public ProtoAdapter_FeedFlowControllerInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedFlowControllerInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedFlowControllerInfo feedFlowControllerInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(feedFlowControllerInfo.showFlow));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, feedFlowControllerInfo.flowButtonIconUrl) + protoAdapter.encodedSizeWithTag(3, feedFlowControllerInfo.flowButtonExtra) + feedFlowControllerInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedFlowControllerInfo decode(ProtoReader protoReader) {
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
                                builder.flow_button_extra(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.flow_button_icon_url(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.show_flow(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedFlowControllerInfo feedFlowControllerInfo) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(feedFlowControllerInfo.showFlow));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, feedFlowControllerInfo.flowButtonIconUrl);
            protoAdapter.encodeWithTag(protoWriter, 3, feedFlowControllerInfo.flowButtonExtra);
            protoWriter.writeBytes(feedFlowControllerInfo.unknownFields());
        }
    }

    public FeedFlowControllerInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedFlowControllerInfo, Builder> {
        public String flow_button_extra;
        public String flow_button_icon_url;
        public boolean show_flow;

        @Override // com.squareup.wire.Message.Builder
        public FeedFlowControllerInfo build() {
            return new FeedFlowControllerInfo(Boolean.valueOf(this.show_flow), this.flow_button_icon_url, this.flow_button_extra, buildUnknownFields());
        }

        public Builder flow_button_extra(String str) {
            this.flow_button_extra = str;
            return this;
        }

        public Builder flow_button_icon_url(String str) {
            this.flow_button_icon_url = str;
            return this;
        }

        public Builder show_flow(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_flow = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.show_flow = this.showFlow;
        builder.flow_button_icon_url = this.flowButtonIconUrl;
        builder.flow_button_extra = this.flowButtonExtra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.showFlow), this.flowButtonIconUrl, this.flowButtonExtra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", show_flow=");
        sb.append(this.showFlow);
        if (this.flowButtonIconUrl != null) {
            sb.append(", flow_button_icon_url=");
            sb.append(this.flowButtonIconUrl);
        }
        if (this.flowButtonExtra != null) {
            sb.append(", flow_button_extra=");
            sb.append(this.flowButtonExtra);
        }
        sb.replace(0, 2, "FeedFlowControllerInfo{");
        sb.append('}');
        return sb.toString();
    }

    public FeedFlowControllerInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showFlow = z;
        this.flowButtonIconUrl = parcel.readString();
        this.flowButtonExtra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedFlowControllerInfo)) {
            return false;
        }
        FeedFlowControllerInfo feedFlowControllerInfo = (FeedFlowControllerInfo) obj;
        if (unknownFields().equals(feedFlowControllerInfo.unknownFields()) && Internal.equals(Boolean.valueOf(this.showFlow), Boolean.valueOf(feedFlowControllerInfo.showFlow)) && Internal.equals(this.flowButtonIconUrl, feedFlowControllerInfo.flowButtonIconUrl) && Internal.equals(this.flowButtonExtra, feedFlowControllerInfo.flowButtonExtra)) {
            return true;
        }
        return false;
    }

    public FeedFlowControllerInfo(Boolean bool, String str, String str2) {
        this(bool, str, str2, ByteString.EMPTY);
    }

    public FeedFlowControllerInfo(Boolean bool, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.showFlow = bool.booleanValue();
        this.flowButtonIconUrl = str;
        this.flowButtonExtra = str2;
    }
}
