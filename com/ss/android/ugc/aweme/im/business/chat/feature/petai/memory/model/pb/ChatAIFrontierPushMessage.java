package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb;

import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class ChatAIFrontierPushMessage extends AndroidMessage<ChatAIFrontierPushMessage, Builder> {
    public static final ProtoAdapter<ChatAIFrontierPushMessage> ADAPTER;
    public static final Parcelable.Creator<ChatAIFrontierPushMessage> CREATOR;
    public static final ByteString DEFAULT_MESSAGE;
    public static final Integer DEFAULT_PACKETCOUNT;
    public static final Integer DEFAULT_PACKETINDEX;
    public static final ChatAIFrontierMessageType DEFAULT_TYPE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 5)
    public final String CheckMD5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", label = WireField.Label.REQUIRED, tag = 6)
    public final ByteString Message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 3)
    public final Integer PacketCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 4)
    public final Integer PacketIndex;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.ChatAIFrontierMessageType#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final ChatAIFrontierMessageType Type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public final String UniqueID;

    public static final class ProtoAdapter_ChatAIFrontierPushMessage extends ProtoAdapter<ChatAIFrontierPushMessage> {
        public ProtoAdapter_ChatAIFrontierPushMessage() {
            super(FieldEncoding.LENGTH_DELIMITED, ChatAIFrontierPushMessage.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ChatAIFrontierPushMessage redact(ChatAIFrontierPushMessage chatAIFrontierPushMessage) {
            Builder builderNewBuilder = chatAIFrontierPushMessage.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ChatAIFrontierPushMessage chatAIFrontierPushMessage) {
            int iEncodedSizeWithTag = ChatAIFrontierMessageType.ADAPTER.encodedSizeWithTag(1, chatAIFrontierPushMessage.Type);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, chatAIFrontierPushMessage.UniqueID);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(3, chatAIFrontierPushMessage.PacketCount) + protoAdapter2.encodedSizeWithTag(4, chatAIFrontierPushMessage.PacketIndex) + protoAdapter.encodedSizeWithTag(5, chatAIFrontierPushMessage.CheckMD5) + ProtoAdapter.BYTES.encodedSizeWithTag(6, chatAIFrontierPushMessage.Message) + chatAIFrontierPushMessage.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ChatAIFrontierPushMessage decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            try {
                                builder.Type(ChatAIFrontierMessageType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.mo.pb.ChatAIFrontierPushMessage$ProtoAdapter_ChatAIFrontierPushMessage", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 2:
                            builder.UniqueID(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.PacketCount(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.PacketIndex(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.CheckMD5(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.Message(ProtoAdapter.BYTES.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ChatAIFrontierPushMessage chatAIFrontierPushMessage) {
            ChatAIFrontierMessageType.ADAPTER.encodeWithTag(protoWriter, 1, chatAIFrontierPushMessage.Type);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, chatAIFrontierPushMessage.UniqueID);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 3, chatAIFrontierPushMessage.PacketCount);
            protoAdapter2.encodeWithTag(protoWriter, 4, chatAIFrontierPushMessage.PacketIndex);
            protoAdapter.encodeWithTag(protoWriter, 5, chatAIFrontierPushMessage.CheckMD5);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 6, chatAIFrontierPushMessage.Message);
            protoWriter.writeBytes(chatAIFrontierPushMessage.unknownFields());
        }
    }

    static {
        ProtoAdapter_ChatAIFrontierPushMessage protoAdapter_ChatAIFrontierPushMessage = new ProtoAdapter_ChatAIFrontierPushMessage();
        ADAPTER = protoAdapter_ChatAIFrontierPushMessage;
        CREATOR = AndroidMessage.newCreator(protoAdapter_ChatAIFrontierPushMessage);
        DEFAULT_TYPE = ChatAIFrontierMessageType.PetMemory;
        DEFAULT_PACKETCOUNT = 0;
        DEFAULT_PACKETINDEX = 0;
        DEFAULT_MESSAGE = ByteString.EMPTY;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.Type = this.Type;
        builder.UniqueID = this.UniqueID;
        builder.PacketCount = this.PacketCount;
        builder.PacketIndex = this.PacketIndex;
        builder.CheckMD5 = this.CheckMD5;
        builder.Message = this.Message;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ChatAIFrontierPushMessage, Builder> {
        public String CheckMD5;
        public ByteString Message;
        public Integer PacketCount;
        public Integer PacketIndex;
        public ChatAIFrontierMessageType Type;
        public String UniqueID;

        @Override // com.squareup.wire.Message.Builder
        public ChatAIFrontierPushMessage build() {
            ChatAIFrontierMessageType chatAIFrontierMessageType = this.Type;
            if (chatAIFrontierMessageType != null && this.UniqueID != null && this.PacketCount != null && this.PacketIndex != null && this.CheckMD5 != null && this.Message != null) {
                return new ChatAIFrontierPushMessage(this.Type, this.UniqueID, this.PacketCount, this.PacketIndex, this.CheckMD5, this.Message, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(chatAIFrontierMessageType, "Type", this.UniqueID, "UniqueID", this.PacketCount, "PacketCount", this.PacketIndex, "PacketIndex", this.CheckMD5, "CheckMD5", this.Message, "Message");
        }

        public Builder CheckMD5(String str) {
            this.CheckMD5 = str;
            return this;
        }

        public Builder Message(ByteString byteString) {
            this.Message = byteString;
            return this;
        }

        public Builder PacketCount(Integer num) {
            this.PacketCount = num;
            return this;
        }

        public Builder PacketIndex(Integer num) {
            this.PacketIndex = num;
            return this;
        }

        public Builder Type(ChatAIFrontierMessageType chatAIFrontierMessageType) {
            this.Type = chatAIFrontierMessageType;
            return this;
        }

        public Builder UniqueID(String str) {
            this.UniqueID = str;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((((((unknownFields().hashCode() * 37) + this.Type.hashCode()) * 37) + this.UniqueID.hashCode()) * 37) + this.PacketCount.hashCode()) * 37) + this.PacketIndex.hashCode()) * 37) + this.CheckMD5.hashCode()) * 37) + this.Message.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", Type=");
        sb.append(this.Type);
        sb.append(", UniqueID=");
        sb.append(this.UniqueID);
        sb.append(", PacketCount=");
        sb.append(this.PacketCount);
        sb.append(", PacketIndex=");
        sb.append(this.PacketIndex);
        sb.append(", CheckMD5=");
        sb.append(this.CheckMD5);
        sb.append(", Message=");
        sb.append(this.Message);
        sb.replace(0, 2, "ChatAIFrontierPushMessage{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChatAIFrontierPushMessage)) {
            return false;
        }
        ChatAIFrontierPushMessage chatAIFrontierPushMessage = (ChatAIFrontierPushMessage) obj;
        if (unknownFields().equals(chatAIFrontierPushMessage.unknownFields()) && this.Type.equals(chatAIFrontierPushMessage.Type) && this.UniqueID.equals(chatAIFrontierPushMessage.UniqueID) && this.PacketCount.equals(chatAIFrontierPushMessage.PacketCount) && this.PacketIndex.equals(chatAIFrontierPushMessage.PacketIndex) && this.CheckMD5.equals(chatAIFrontierPushMessage.CheckMD5) && this.Message.equals(chatAIFrontierPushMessage.Message)) {
            return true;
        }
        return false;
    }

    public ChatAIFrontierPushMessage(ChatAIFrontierMessageType chatAIFrontierMessageType, String str, Integer num, Integer num2, String str2, ByteString byteString) {
        this(chatAIFrontierMessageType, str, num, num2, str2, byteString, ByteString.EMPTY);
    }

    public ChatAIFrontierPushMessage(ChatAIFrontierMessageType chatAIFrontierMessageType, String str, Integer num, Integer num2, String str2, ByteString byteString, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.Type = chatAIFrontierMessageType;
        this.UniqueID = str;
        this.PacketCount = num;
        this.PacketIndex = num2;
        this.CheckMD5 = str2;
        this.Message = byteString;
    }
}
