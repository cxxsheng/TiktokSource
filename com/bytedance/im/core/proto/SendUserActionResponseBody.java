package com.bytedance.im.core.proto;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
public final class SendUserActionResponseBody extends Message<SendUserActionResponseBody, Builder> {
    public static final ProtoAdapter<SendUserActionResponseBody> ADAPTER = new ProtoAdapter_SendUserActionResponseBody();
    public static final UserActionType DEFAULT_ACTION_TYPE = UserActionType.ENTER_CONVERSATION;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.UserActionType#ADAPTER", tag = 1)
    public final UserActionType action_type;

    @WireField(adapter = "com.bytedance.im.core.proto.ImActionInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ImActionInfo> actions;

    public static final class ProtoAdapter_SendUserActionResponseBody extends ProtoAdapter<SendUserActionResponseBody> {
        public ProtoAdapter_SendUserActionResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SendUserActionResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SendUserActionResponseBody redact(SendUserActionResponseBody sendUserActionResponseBody) {
            Builder builderNewBuilder = sendUserActionResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.actions, ImActionInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SendUserActionResponseBody sendUserActionResponseBody) {
            return UserActionType.ADAPTER.encodedSizeWithTag(1, sendUserActionResponseBody.action_type) + ImActionInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, sendUserActionResponseBody.actions) + sendUserActionResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SendUserActionResponseBody decode(ProtoReader protoReader) {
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
                            builder.actions.add(ImActionInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        try {
                            builder.action_type(UserActionType.ADAPTER.decode(protoReader));
                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.sen52", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                            builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                        }
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SendUserActionResponseBody sendUserActionResponseBody) {
            UserActionType.ADAPTER.encodeWithTag(protoWriter, 1, sendUserActionResponseBody.action_type);
            ImActionInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, sendUserActionResponseBody.actions);
            protoWriter.writeBytes(sendUserActionResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SendUserActionResponseBody, Builder> {
        public UserActionType action_type;
        public List<ImActionInfo> actions = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public SendUserActionResponseBody build() {
            return new SendUserActionResponseBody(this.action_type, this.actions, buildUnknownFields());
        }

        public Builder action_type(UserActionType userActionType) {
            this.action_type = userActionType;
            return this;
        }

        public Builder actions(List<ImActionInfo> list) {
            Internal.checkElementsNotNull(list);
            this.actions = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.action_type = this.action_type;
        builder.actions = Internal.copyOf("actions", this.actions);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            UserActionType userActionType = this.action_type;
            if (userActionType != null) {
                iHashCode = userActionType.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.actions.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.action_type != null) {
            sb.append(", action_type=");
            sb.append(this.action_type);
        }
        if (!this.actions.isEmpty()) {
            sb.append(", actions=");
            sb.append(this.actions);
        }
        sb.replace(0, 2, "SendUserActionResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendUserActionResponseBody)) {
            return false;
        }
        SendUserActionResponseBody sendUserActionResponseBody = (SendUserActionResponseBody) obj;
        if (unknownFields().equals(sendUserActionResponseBody.unknownFields()) && Internal.equals(this.action_type, sendUserActionResponseBody.action_type) && this.actions.equals(sendUserActionResponseBody.actions)) {
            return true;
        }
        return false;
    }

    public SendUserActionResponseBody(UserActionType userActionType, List<ImActionInfo> list) {
        this(userActionType, list, ByteString.EMPTY);
    }

    public SendUserActionResponseBody(UserActionType userActionType, List<ImActionInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.action_type = userActionType;
        this.actions = Internal.immutableCopyOf("actions", list);
    }
}
