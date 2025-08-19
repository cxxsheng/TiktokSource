package com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ManipulateAssistantMsgResponse extends AndroidMessage<ManipulateAssistantMsgResponse, Builder> {
    public static final ProtoAdapter<ManipulateAssistantMsgResponse> ADAPTER;
    public static final Parcelable.Creator<ManipulateAssistantMsgResponse> CREATOR;
    public static final Integer DEFAULT_STATUS_CODE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public final Integer status_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String status_message;

    public static final class ProtoAdapter_ManipulateAssistantMsgResponse extends ProtoAdapter<ManipulateAssistantMsgResponse> {
        public ProtoAdapter_ManipulateAssistantMsgResponse() {
            super(FieldEncoding.LENGTH_DELIMITED, ManipulateAssistantMsgResponse.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ManipulateAssistantMsgResponse redact(ManipulateAssistantMsgResponse manipulateAssistantMsgResponse) {
            Builder builderNewBuilder = manipulateAssistantMsgResponse.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ManipulateAssistantMsgResponse manipulateAssistantMsgResponse) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, manipulateAssistantMsgResponse.status_code) + ProtoAdapter.STRING.encodedSizeWithTag(2, manipulateAssistantMsgResponse.status_message) + manipulateAssistantMsgResponse.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ManipulateAssistantMsgResponse decode(ProtoReader protoReader) {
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
                            builder.status_message(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.status_code(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ManipulateAssistantMsgResponse manipulateAssistantMsgResponse) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, manipulateAssistantMsgResponse.status_code);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, manipulateAssistantMsgResponse.status_message);
            protoWriter.writeBytes(manipulateAssistantMsgResponse.unknownFields());
        }
    }

    static {
        ProtoAdapter_ManipulateAssistantMsgResponse protoAdapter_ManipulateAssistantMsgResponse = new ProtoAdapter_ManipulateAssistantMsgResponse();
        ADAPTER = protoAdapter_ManipulateAssistantMsgResponse;
        CREATOR = AndroidMessage.newCreator(protoAdapter_ManipulateAssistantMsgResponse);
        DEFAULT_STATUS_CODE = 0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.status_code = this.status_code;
        builder.status_message = this.status_message;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ManipulateAssistantMsgResponse, Builder> {
        public Integer status_code;
        public String status_message;

        @Override // com.squareup.wire.Message.Builder
        public ManipulateAssistantMsgResponse build() {
            Integer num = this.status_code;
            if (num != null) {
                return new ManipulateAssistantMsgResponse(this.status_code, this.status_message, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "status_code");
        }

        public Builder status_code(Integer num) {
            this.status_code = num;
            return this;
        }

        public Builder status_message(String str) {
            this.status_message = str;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.status_code.hashCode()) * 37;
            String str = this.status_message;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", status_code=");
        sb.append(this.status_code);
        if (this.status_message != null) {
            sb.append(", status_message=");
            sb.append(this.status_message);
        }
        sb.replace(0, 2, "ManipulateAssistantMsgResponse{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ManipulateAssistantMsgResponse)) {
            return false;
        }
        ManipulateAssistantMsgResponse manipulateAssistantMsgResponse = (ManipulateAssistantMsgResponse) obj;
        if (unknownFields().equals(manipulateAssistantMsgResponse.unknownFields()) && this.status_code.equals(manipulateAssistantMsgResponse.status_code) && Internal.equals(this.status_message, manipulateAssistantMsgResponse.status_message)) {
            return true;
        }
        return false;
    }

    public ManipulateAssistantMsgResponse(Integer num, String str) {
        this(num, str, ByteString.EMPTY);
    }

    public ManipulateAssistantMsgResponse(Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_code = num;
        this.status_message = str;
    }
}
