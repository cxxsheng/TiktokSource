package com.bytedance.im.core.proto;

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
public final class SetConversationTagResponseBody extends Message<SetConversationTagResponseBody, Builder> {
    public static final ProtoAdapter<SetConversationTagResponseBody> ADAPTER = new ProtoAdapter_SetConversationTagResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> failed_conv_short_ids;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationSettingInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ConversationSettingInfo> settings;

    public static final class ProtoAdapter_SetConversationTagResponseBody extends ProtoAdapter<SetConversationTagResponseBody> {
        public ProtoAdapter_SetConversationTagResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SetConversationTagResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SetConversationTagResponseBody redact(SetConversationTagResponseBody setConversationTagResponseBody) {
            Builder builderNewBuilder = setConversationTagResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.settings, ConversationSettingInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SetConversationTagResponseBody setConversationTagResponseBody) {
            return ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(1, setConversationTagResponseBody.failed_conv_short_ids) + ConversationSettingInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, setConversationTagResponseBody.settings) + setConversationTagResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SetConversationTagResponseBody decode(ProtoReader protoReader) {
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
                            builder.settings.add(ConversationSettingInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.failed_conv_short_ids.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SetConversationTagResponseBody setConversationTagResponseBody) {
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 1, setConversationTagResponseBody.failed_conv_short_ids);
            ConversationSettingInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, setConversationTagResponseBody.settings);
            protoWriter.writeBytes(setConversationTagResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SetConversationTagResponseBody, Builder> {
        public List<Long> failed_conv_short_ids = Internal.newMutableList();
        public List<ConversationSettingInfo> settings = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public SetConversationTagResponseBody build() {
            return new SetConversationTagResponseBody(this.failed_conv_short_ids, this.settings, buildUnknownFields());
        }

        public Builder failed_conv_short_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.failed_conv_short_ids = list;
            return this;
        }

        public Builder settings(List<ConversationSettingInfo> list) {
            Internal.checkElementsNotNull(list);
            this.settings = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.failed_conv_short_ids.hashCode()) * 37) + this.settings.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.failed_conv_short_ids = Internal.copyOf("failed_conv_short_ids", this.failed_conv_short_ids);
        builder.settings = Internal.copyOf("settings", this.settings);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.failed_conv_short_ids.isEmpty()) {
            sb.append(", failed_conv_short_ids=");
            sb.append(this.failed_conv_short_ids);
        }
        if (!this.settings.isEmpty()) {
            sb.append(", settings=");
            sb.append(this.settings);
        }
        sb.replace(0, 2, "SetConversationTagResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetConversationTagResponseBody)) {
            return false;
        }
        SetConversationTagResponseBody setConversationTagResponseBody = (SetConversationTagResponseBody) obj;
        if (unknownFields().equals(setConversationTagResponseBody.unknownFields()) && this.failed_conv_short_ids.equals(setConversationTagResponseBody.failed_conv_short_ids) && this.settings.equals(setConversationTagResponseBody.settings)) {
            return true;
        }
        return false;
    }

    public SetConversationTagResponseBody(List<Long> list, List<ConversationSettingInfo> list2) {
        this(list, list2, ByteString.EMPTY);
    }

    public SetConversationTagResponseBody(List<Long> list, List<ConversationSettingInfo> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.failed_conv_short_ids = Internal.immutableCopyOf("failed_conv_short_ids", list);
        this.settings = Internal.immutableCopyOf("settings", list2);
    }
}
