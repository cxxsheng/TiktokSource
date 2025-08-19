package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb;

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
public final class ChatAIPetSyncMemoryResponse extends AndroidMessage<ChatAIPetSyncMemoryResponse, Builder> {
    public static final ProtoAdapter<ChatAIPetSyncMemoryResponse> ADAPTER;
    public static final Parcelable.Creator<ChatAIPetSyncMemoryResponse> CREATOR;
    public static final Integer DEFAULT_STATUS_CODE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public final Integer status_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String status_msg;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.SyncTargetDevice#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<SyncTargetDevice> success_devices;

    public static final class ProtoAdapter_ChatAIPetSyncMemoryResponse extends ProtoAdapter<ChatAIPetSyncMemoryResponse> {
        public ProtoAdapter_ChatAIPetSyncMemoryResponse() {
            super(FieldEncoding.LENGTH_DELIMITED, ChatAIPetSyncMemoryResponse.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ChatAIPetSyncMemoryResponse redact(ChatAIPetSyncMemoryResponse chatAIPetSyncMemoryResponse) {
            Builder builderNewBuilder = chatAIPetSyncMemoryResponse.newBuilder();
            Internal.redactElements(builderNewBuilder.success_devices, SyncTargetDevice.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ChatAIPetSyncMemoryResponse chatAIPetSyncMemoryResponse) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, chatAIPetSyncMemoryResponse.status_code) + ProtoAdapter.STRING.encodedSizeWithTag(2, chatAIPetSyncMemoryResponse.status_msg) + SyncTargetDevice.ADAPTER.asRepeated().encodedSizeWithTag(3, chatAIPetSyncMemoryResponse.success_devices) + chatAIPetSyncMemoryResponse.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ChatAIPetSyncMemoryResponse decode(ProtoReader protoReader) {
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
                                builder.success_devices.add(SyncTargetDevice.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.status_msg(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ChatAIPetSyncMemoryResponse chatAIPetSyncMemoryResponse) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, chatAIPetSyncMemoryResponse.status_code);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, chatAIPetSyncMemoryResponse.status_msg);
            SyncTargetDevice.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, chatAIPetSyncMemoryResponse.success_devices);
            protoWriter.writeBytes(chatAIPetSyncMemoryResponse.unknownFields());
        }
    }

    static {
        ProtoAdapter_ChatAIPetSyncMemoryResponse protoAdapter_ChatAIPetSyncMemoryResponse = new ProtoAdapter_ChatAIPetSyncMemoryResponse();
        ADAPTER = protoAdapter_ChatAIPetSyncMemoryResponse;
        CREATOR = AndroidMessage.newCreator(protoAdapter_ChatAIPetSyncMemoryResponse);
        DEFAULT_STATUS_CODE = 0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.status_code = this.status_code;
        builder.status_msg = this.status_msg;
        builder.success_devices = Internal.copyOf("success_devices", this.success_devices);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ChatAIPetSyncMemoryResponse, Builder> {
        public Integer status_code;
        public String status_msg;
        public List<SyncTargetDevice> success_devices = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ChatAIPetSyncMemoryResponse build() {
            Integer num = this.status_code;
            if (num != null) {
                return new ChatAIPetSyncMemoryResponse(this.status_code, this.status_msg, this.success_devices, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "status_code");
        }

        public Builder status_code(Integer num) {
            this.status_code = num;
            return this;
        }

        public Builder status_msg(String str) {
            this.status_msg = str;
            return this;
        }

        public Builder success_devices(List<SyncTargetDevice> list) {
            Internal.checkElementsNotNull(list);
            this.success_devices = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.status_code.hashCode()) * 37;
            String str = this.status_msg;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.success_devices.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", status_code=");
        sb.append(this.status_code);
        if (this.status_msg != null) {
            sb.append(", status_msg=");
            sb.append(this.status_msg);
        }
        if (!this.success_devices.isEmpty()) {
            sb.append(", success_devices=");
            sb.append(this.success_devices);
        }
        sb.replace(0, 2, "ChatAIPetSyncMemoryResponse{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChatAIPetSyncMemoryResponse)) {
            return false;
        }
        ChatAIPetSyncMemoryResponse chatAIPetSyncMemoryResponse = (ChatAIPetSyncMemoryResponse) obj;
        if (unknownFields().equals(chatAIPetSyncMemoryResponse.unknownFields()) && this.status_code.equals(chatAIPetSyncMemoryResponse.status_code) && Internal.equals(this.status_msg, chatAIPetSyncMemoryResponse.status_msg) && this.success_devices.equals(chatAIPetSyncMemoryResponse.success_devices)) {
            return true;
        }
        return false;
    }

    public ChatAIPetSyncMemoryResponse(Integer num, String str, List<SyncTargetDevice> list) {
        this(num, str, list, ByteString.EMPTY);
    }

    public ChatAIPetSyncMemoryResponse(Integer num, String str, List<SyncTargetDevice> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.status_code = num;
        this.status_msg = str;
        this.success_devices = Internal.immutableCopyOf("success_devices", list);
    }
}
