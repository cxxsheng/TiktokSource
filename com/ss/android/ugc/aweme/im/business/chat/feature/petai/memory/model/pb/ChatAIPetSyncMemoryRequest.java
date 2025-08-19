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

/* loaded from: classes49.dex */
public final class ChatAIPetSyncMemoryRequest extends AndroidMessage<ChatAIPetSyncMemoryRequest, Builder> {
    public static final ProtoAdapter<ChatAIPetSyncMemoryRequest> ADAPTER;
    public static final Parcelable.Creator<ChatAIPetSyncMemoryRequest> CREATOR;
    public static final Integer DEFAULT_CONVTYPE;
    public static final ByteString DEFAULT_DATA;
    public static final Long DEFAULT_SEQNUM;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public final String Cmd;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 5)
    public final String ConvShortID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 4)
    public final Integer ConvType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", label = WireField.Label.REQUIRED, tag = 8)
    public final ByteString Data;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long SeqNum;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public final String SyncGroupID;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.SyncTargetDevice#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<SyncTargetDevice> TargetDevices;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String Ticket;

    public static final class ProtoAdapter_ChatAIPetSyncMemoryRequest extends ProtoAdapter<ChatAIPetSyncMemoryRequest> {
        public ProtoAdapter_ChatAIPetSyncMemoryRequest() {
            super(FieldEncoding.LENGTH_DELIMITED, ChatAIPetSyncMemoryRequest.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ChatAIPetSyncMemoryRequest redact(ChatAIPetSyncMemoryRequest chatAIPetSyncMemoryRequest) {
            Builder builderNewBuilder = chatAIPetSyncMemoryRequest.newBuilder();
            Internal.redactElements(builderNewBuilder.TargetDevices, SyncTargetDevice.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ChatAIPetSyncMemoryRequest chatAIPetSyncMemoryRequest) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, chatAIPetSyncMemoryRequest.SyncGroupID) + ProtoAdapter.INT64.encodedSizeWithTag(2, chatAIPetSyncMemoryRequest.SeqNum) + protoAdapter.encodedSizeWithTag(3, chatAIPetSyncMemoryRequest.Cmd) + ProtoAdapter.INT32.encodedSizeWithTag(4, chatAIPetSyncMemoryRequest.ConvType) + protoAdapter.encodedSizeWithTag(5, chatAIPetSyncMemoryRequest.ConvShortID) + SyncTargetDevice.ADAPTER.asRepeated().encodedSizeWithTag(6, chatAIPetSyncMemoryRequest.TargetDevices) + protoAdapter.encodedSizeWithTag(7, chatAIPetSyncMemoryRequest.Ticket) + ProtoAdapter.BYTES.encodedSizeWithTag(8, chatAIPetSyncMemoryRequest.Data) + chatAIPetSyncMemoryRequest.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ChatAIPetSyncMemoryRequest decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.SyncGroupID(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.SeqNum(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.Cmd(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.ConvType(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.ConvShortID(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.TargetDevices.add(SyncTargetDevice.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.Ticket(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.Data(ProtoAdapter.BYTES.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ChatAIPetSyncMemoryRequest chatAIPetSyncMemoryRequest) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, chatAIPetSyncMemoryRequest.SyncGroupID);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, chatAIPetSyncMemoryRequest.SeqNum);
            protoAdapter.encodeWithTag(protoWriter, 3, chatAIPetSyncMemoryRequest.Cmd);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, chatAIPetSyncMemoryRequest.ConvType);
            protoAdapter.encodeWithTag(protoWriter, 5, chatAIPetSyncMemoryRequest.ConvShortID);
            SyncTargetDevice.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, chatAIPetSyncMemoryRequest.TargetDevices);
            protoAdapter.encodeWithTag(protoWriter, 7, chatAIPetSyncMemoryRequest.Ticket);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 8, chatAIPetSyncMemoryRequest.Data);
            protoWriter.writeBytes(chatAIPetSyncMemoryRequest.unknownFields());
        }
    }

    static {
        ProtoAdapter_ChatAIPetSyncMemoryRequest protoAdapter_ChatAIPetSyncMemoryRequest = new ProtoAdapter_ChatAIPetSyncMemoryRequest();
        ADAPTER = protoAdapter_ChatAIPetSyncMemoryRequest;
        CREATOR = AndroidMessage.newCreator(protoAdapter_ChatAIPetSyncMemoryRequest);
        DEFAULT_SEQNUM = 0L;
        DEFAULT_CONVTYPE = 0;
        DEFAULT_DATA = ByteString.EMPTY;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.SyncGroupID = this.SyncGroupID;
        builder.SeqNum = this.SeqNum;
        builder.Cmd = this.Cmd;
        builder.ConvType = this.ConvType;
        builder.ConvShortID = this.ConvShortID;
        builder.TargetDevices = Internal.copyOf("TargetDevices", this.TargetDevices);
        builder.Ticket = this.Ticket;
        builder.Data = this.Data;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ChatAIPetSyncMemoryRequest, Builder> {
        public String Cmd;
        public String ConvShortID;
        public Integer ConvType;
        public ByteString Data;
        public Long SeqNum;
        public String SyncGroupID;
        public List<SyncTargetDevice> TargetDevices = Internal.newMutableList();
        public String Ticket;

        @Override // com.squareup.wire.Message.Builder
        public ChatAIPetSyncMemoryRequest build() {
            String str = this.SyncGroupID;
            if (str != null && this.SeqNum != null && this.Cmd != null && this.ConvType != null && this.ConvShortID != null && this.Data != null) {
                return new ChatAIPetSyncMemoryRequest(this.SyncGroupID, this.SeqNum, this.Cmd, this.ConvType, this.ConvShortID, this.TargetDevices, this.Ticket, this.Data, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "SyncGroupID", this.SeqNum, "SeqNum", this.Cmd, "Cmd", this.ConvType, "ConvType", this.ConvShortID, "ConvShortID", this.Data, "Data");
        }

        public Builder Cmd(String str) {
            this.Cmd = str;
            return this;
        }

        public Builder ConvShortID(String str) {
            this.ConvShortID = str;
            return this;
        }

        public Builder ConvType(Integer num) {
            this.ConvType = num;
            return this;
        }

        public Builder Data(ByteString byteString) {
            this.Data = byteString;
            return this;
        }

        public Builder SeqNum(Long l) {
            this.SeqNum = l;
            return this;
        }

        public Builder SyncGroupID(String str) {
            this.SyncGroupID = str;
            return this;
        }

        public Builder Ticket(String str) {
            this.Ticket = str;
            return this;
        }

        public Builder TargetDevices(List<SyncTargetDevice> list) {
            Internal.checkElementsNotNull(list);
            this.TargetDevices = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((((((((((unknownFields().hashCode() * 37) + this.SyncGroupID.hashCode()) * 37) + this.SeqNum.hashCode()) * 37) + this.Cmd.hashCode()) * 37) + this.ConvType.hashCode()) * 37) + this.ConvShortID.hashCode()) * 37) + this.TargetDevices.hashCode()) * 37;
            String str = this.Ticket;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.Data.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", SyncGroupID=");
        sb.append(this.SyncGroupID);
        sb.append(", SeqNum=");
        sb.append(this.SeqNum);
        sb.append(", Cmd=");
        sb.append(this.Cmd);
        sb.append(", ConvType=");
        sb.append(this.ConvType);
        sb.append(", ConvShortID=");
        sb.append(this.ConvShortID);
        if (!this.TargetDevices.isEmpty()) {
            sb.append(", TargetDevices=");
            sb.append(this.TargetDevices);
        }
        if (this.Ticket != null) {
            sb.append(", Ticket=");
            sb.append(this.Ticket);
        }
        sb.append(", Data=");
        sb.append(this.Data);
        sb.replace(0, 2, "ChatAIPetSyncMemoryRequest{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChatAIPetSyncMemoryRequest)) {
            return false;
        }
        ChatAIPetSyncMemoryRequest chatAIPetSyncMemoryRequest = (ChatAIPetSyncMemoryRequest) obj;
        if (unknownFields().equals(chatAIPetSyncMemoryRequest.unknownFields()) && this.SyncGroupID.equals(chatAIPetSyncMemoryRequest.SyncGroupID) && this.SeqNum.equals(chatAIPetSyncMemoryRequest.SeqNum) && this.Cmd.equals(chatAIPetSyncMemoryRequest.Cmd) && this.ConvType.equals(chatAIPetSyncMemoryRequest.ConvType) && this.ConvShortID.equals(chatAIPetSyncMemoryRequest.ConvShortID) && this.TargetDevices.equals(chatAIPetSyncMemoryRequest.TargetDevices) && Internal.equals(this.Ticket, chatAIPetSyncMemoryRequest.Ticket) && this.Data.equals(chatAIPetSyncMemoryRequest.Data)) {
            return true;
        }
        return false;
    }

    public ChatAIPetSyncMemoryRequest(String str, Long l, String str2, Integer num, String str3, List<SyncTargetDevice> list, String str4, ByteString byteString) {
        this(str, l, str2, num, str3, list, str4, byteString, ByteString.EMPTY);
    }

    public ChatAIPetSyncMemoryRequest(String str, Long l, String str2, Integer num, String str3, List<SyncTargetDevice> list, String str4, ByteString byteString, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.SyncGroupID = str;
        this.SeqNum = l;
        this.Cmd = str2;
        this.ConvType = num;
        this.ConvShortID = str3;
        this.TargetDevices = Internal.immutableCopyOf("TargetDevices", list);
        this.Ticket = str4;
        this.Data = byteString;
    }
}
