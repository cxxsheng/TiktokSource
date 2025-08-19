package com.ss.ugc.live.sdk.msg.unify.data.idl;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class UMGWFetchResponse extends AndroidMessage<UMGWFetchResponse, Builder> {
    public static final ProtoAdapter<UMGWFetchResponse> ADAPTER;
    public static final Parcelable.Creator<UMGWFetchResponse> CREATOR;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.ss.ugc.live.sdk.msg.UMGWDownlinkPacket#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<UMGWDownlinkPacket> business_data;

    @WireField(adapter = "com.ss.ugc.live.sdk.msg.UMGWConnectionInfo#ADAPTER", tag = 2)
    public final UMGWConnectionInfo connection_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String umgw_global_ext;

    public static final class ProtoAdapter_UMGWFetchResponse extends ProtoAdapter<UMGWFetchResponse> {
        public ProtoAdapter_UMGWFetchResponse() {
            super(FieldEncoding.LENGTH_DELIMITED, UMGWFetchResponse.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UMGWFetchResponse uMGWFetchResponse) {
            return UMGWDownlinkPacket.ADAPTER.asRepeated().encodedSizeWithTag(1, uMGWFetchResponse.business_data) + UMGWConnectionInfo.ADAPTER.encodedSizeWithTag(2, uMGWFetchResponse.connection_info) + ProtoAdapter.STRING.encodedSizeWithTag(3, uMGWFetchResponse.umgw_global_ext) + uMGWFetchResponse.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UMGWFetchResponse redact(UMGWFetchResponse uMGWFetchResponse) {
            Builder builderNewBuilder = uMGWFetchResponse.newBuilder();
            Internal.redactElements(builderNewBuilder.business_data, UMGWDownlinkPacket.ADAPTER);
            UMGWConnectionInfo uMGWConnectionInfo = builderNewBuilder.connection_info;
            if (uMGWConnectionInfo != null) {
                builderNewBuilder.connection_info = UMGWConnectionInfo.ADAPTER.redact(uMGWConnectionInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UMGWFetchResponse decode(ProtoReader protoReader) {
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
                                builder.umgw_global_ext(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.connection_info(UMGWConnectionInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.business_data.add(UMGWDownlinkPacket.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UMGWFetchResponse uMGWFetchResponse) {
            UMGWDownlinkPacket.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, uMGWFetchResponse.business_data);
            UMGWConnectionInfo.ADAPTER.encodeWithTag(protoWriter, 2, uMGWFetchResponse.connection_info);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, uMGWFetchResponse.umgw_global_ext);
            protoWriter.writeBytes(uMGWFetchResponse.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UMGWFetchResponse, Builder> {
        public UMGWConnectionInfo connection_info;
        public String umgw_global_ext = "";
        public List<UMGWDownlinkPacket> business_data = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public UMGWFetchResponse build() {
            return new UMGWFetchResponse(this.business_data, this.connection_info, this.umgw_global_ext, buildUnknownFields());
        }

        public Builder connection_info(UMGWConnectionInfo uMGWConnectionInfo) {
            this.connection_info = uMGWConnectionInfo;
            return this;
        }

        public Builder umgw_global_ext(String str) {
            this.umgw_global_ext = str;
            return this;
        }

        public Builder business_data(List<UMGWDownlinkPacket> list) {
            Internal.checkElementsNotNull(list);
            this.business_data = list;
            return this;
        }
    }

    static {
        ProtoAdapter_UMGWFetchResponse protoAdapter_UMGWFetchResponse = new ProtoAdapter_UMGWFetchResponse();
        ADAPTER = protoAdapter_UMGWFetchResponse;
        CREATOR = AndroidMessage.newCreator(protoAdapter_UMGWFetchResponse);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.business_data = Internal.copyOf("business_data", this.business_data);
        builder.connection_info = this.connection_info;
        builder.umgw_global_ext = this.umgw_global_ext;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.business_data.hashCode()) * 37;
            UMGWConnectionInfo uMGWConnectionInfo = this.connection_info;
            int iHashCode3 = 0;
            if (uMGWConnectionInfo != null) {
                iHashCode = uMGWConnectionInfo.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            String str = this.umgw_global_ext;
            if (str != null) {
                iHashCode3 = str.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<UMGWDownlinkPacket> list = this.business_data;
        if (list != null && !list.isEmpty()) {
            sb.append(", business_data=");
            sb.append(this.business_data);
        }
        if (this.connection_info != null) {
            sb.append(", connection_info=");
            sb.append(this.connection_info);
        }
        if (this.umgw_global_ext != null) {
            sb.append(", umgw_global_ext=");
            sb.append(this.umgw_global_ext);
        }
        sb.replace(0, 2, "UMGWFetchResponse{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UMGWFetchResponse)) {
            return false;
        }
        UMGWFetchResponse uMGWFetchResponse = (UMGWFetchResponse) obj;
        if (unknownFields().equals(uMGWFetchResponse.unknownFields()) && this.business_data.equals(uMGWFetchResponse.business_data) && Internal.equals(this.connection_info, uMGWFetchResponse.connection_info) && Internal.equals(this.umgw_global_ext, uMGWFetchResponse.umgw_global_ext)) {
            return true;
        }
        return false;
    }

    public UMGWFetchResponse(List<UMGWDownlinkPacket> list, UMGWConnectionInfo uMGWConnectionInfo, String str) {
        this(list, uMGWConnectionInfo, str, ByteString.EMPTY);
    }

    public UMGWFetchResponse(List<UMGWDownlinkPacket> list, UMGWConnectionInfo uMGWConnectionInfo, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.business_data = Internal.immutableCopyOf("business_data", list);
        this.connection_info = uMGWConnectionInfo;
        this.umgw_global_ext = str;
    }
}
