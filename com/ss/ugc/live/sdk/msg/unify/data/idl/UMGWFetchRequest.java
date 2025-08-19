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

/* loaded from: classes37.dex */
public final class UMGWFetchRequest extends AndroidMessage<UMGWFetchRequest, Builder> {
    public static final ProtoAdapter<UMGWFetchRequest> ADAPTER;
    public static final Parcelable.Creator<UMGWFetchRequest> CREATOR;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.ss.ugc.live.sdk.msg.UMGWEventData#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<UMGWEventData> event_data;

    public static final class ProtoAdapter_UMGWFetchRequest extends ProtoAdapter<UMGWFetchRequest> {
        public ProtoAdapter_UMGWFetchRequest() {
            super(FieldEncoding.LENGTH_DELIMITED, UMGWFetchRequest.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UMGWFetchRequest uMGWFetchRequest) {
            return UMGWEventData.ADAPTER.asRepeated().encodedSizeWithTag(1, uMGWFetchRequest.event_data) + uMGWFetchRequest.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UMGWFetchRequest redact(UMGWFetchRequest uMGWFetchRequest) {
            Builder builderNewBuilder = uMGWFetchRequest.newBuilder();
            Internal.redactElements(builderNewBuilder.event_data, UMGWEventData.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UMGWFetchRequest decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.event_data.add(UMGWEventData.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UMGWFetchRequest uMGWFetchRequest) {
            UMGWEventData.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, uMGWFetchRequest.event_data);
            protoWriter.writeBytes(uMGWFetchRequest.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UMGWFetchRequest, Builder> {
        public List<UMGWEventData> event_data = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public UMGWFetchRequest build() {
            return new UMGWFetchRequest(this.event_data, buildUnknownFields());
        }

        public Builder event_data(List<UMGWEventData> list) {
            Internal.checkElementsNotNull(list);
            this.event_data = list;
            return this;
        }
    }

    static {
        ProtoAdapter_UMGWFetchRequest protoAdapter_UMGWFetchRequest = new ProtoAdapter_UMGWFetchRequest();
        ADAPTER = protoAdapter_UMGWFetchRequest;
        CREATOR = AndroidMessage.newCreator(protoAdapter_UMGWFetchRequest);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.event_data.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.event_data = Internal.copyOf("event_data", this.event_data);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<UMGWEventData> list = this.event_data;
        if (list != null && !list.isEmpty()) {
            sb.append(", event_data=");
            sb.append(this.event_data);
        }
        sb.replace(0, 2, "UMGWFetchRequest{");
        sb.append('}');
        return sb.toString();
    }

    public UMGWFetchRequest(List<UMGWEventData> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UMGWFetchRequest)) {
            return false;
        }
        UMGWFetchRequest uMGWFetchRequest = (UMGWFetchRequest) obj;
        if (unknownFields().equals(uMGWFetchRequest.unknownFields()) && this.event_data.equals(uMGWFetchRequest.event_data)) {
            return true;
        }
        return false;
    }

    public UMGWFetchRequest(List<UMGWEventData> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.event_data = Internal.immutableCopyOf("event_data", list);
    }
}
