package com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.xiaomi.mipush.sdk.MiPushMessage;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class ComponentInfo extends AndroidMessage<ComponentInfo, Builder> {
    public static final ProtoAdapter<ComponentInfo> ADAPTER;
    public static final Parcelable.Creator<ComponentInfo> CREATOR;
    public static final Integer DEFAULT_COMPONENT_MSG_TYPE;
    public static final Long DEFAULT_MSG_TYPE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public final String answer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public final String component_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 7)
    public final Integer component_msg_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 6)
    public final String component_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 4)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long msg_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 5)
    public final String name;

    public static final class ProtoAdapter_ComponentInfo extends ProtoAdapter<ComponentInfo> {
        public ProtoAdapter_ComponentInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ComponentInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ComponentInfo redact(ComponentInfo componentInfo) {
            Builder builderNewBuilder = componentInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ComponentInfo componentInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, componentInfo.component_id) + protoAdapter.encodedSizeWithTag(2, componentInfo.answer) + ProtoAdapter.INT64.encodedSizeWithTag(3, componentInfo.msg_type) + protoAdapter.encodedSizeWithTag(4, componentInfo.content) + protoAdapter.encodedSizeWithTag(5, componentInfo.name) + protoAdapter.encodedSizeWithTag(6, componentInfo.component_type) + ProtoAdapter.INT32.encodedSizeWithTag(7, componentInfo.component_msg_type) + componentInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ComponentInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.component_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.answer(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.msg_type(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.content(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.component_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.component_msg_type(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ComponentInfo componentInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, componentInfo.component_id);
            protoAdapter.encodeWithTag(protoWriter, 2, componentInfo.answer);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, componentInfo.msg_type);
            protoAdapter.encodeWithTag(protoWriter, 4, componentInfo.content);
            protoAdapter.encodeWithTag(protoWriter, 5, componentInfo.name);
            protoAdapter.encodeWithTag(protoWriter, 6, componentInfo.component_type);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, componentInfo.component_msg_type);
            protoWriter.writeBytes(componentInfo.unknownFields());
        }
    }

    static {
        ProtoAdapter_ComponentInfo protoAdapter_ComponentInfo = new ProtoAdapter_ComponentInfo();
        ADAPTER = protoAdapter_ComponentInfo;
        CREATOR = AndroidMessage.newCreator(protoAdapter_ComponentInfo);
        DEFAULT_MSG_TYPE = 0L;
        DEFAULT_COMPONENT_MSG_TYPE = 0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.component_id = this.component_id;
        builder.answer = this.answer;
        builder.msg_type = this.msg_type;
        builder.content = this.content;
        builder.name = this.name;
        builder.component_type = this.component_type;
        builder.component_msg_type = this.component_msg_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((((((((unknownFields().hashCode() * 37) + this.component_id.hashCode()) * 37) + this.answer.hashCode()) * 37) + this.msg_type.hashCode()) * 37) + this.content.hashCode()) * 37) + this.name.hashCode()) * 37) + this.component_type.hashCode()) * 37) + this.component_msg_type.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", component_id=");
        sb.append(this.component_id);
        sb.append(", answer=");
        sb.append(this.answer);
        sb.append(", msg_type=");
        sb.append(this.msg_type);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", component_type=");
        sb.append(this.component_type);
        sb.append(", component_msg_type=");
        sb.append(this.component_msg_type);
        sb.replace(0, 2, "ComponentInfo{");
        sb.append('}');
        return sb.toString();
    }

    public static final class Builder extends Message.Builder<ComponentInfo, Builder> {
        public String answer;
        public String component_id;
        public Integer component_msg_type;
        public String component_type;
        public String content;
        public Long msg_type;
        public String name;

        @Override // com.squareup.wire.Message.Builder
        public ComponentInfo build() {
            String str = this.component_id;
            if (str != null && this.answer != null && this.msg_type != null && this.content != null && this.name != null && this.component_type != null && this.component_msg_type != null) {
                return new ComponentInfo(this.component_id, this.answer, this.msg_type, this.content, this.name, this.component_type, this.component_msg_type, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "component_id", this.answer, "answer", this.msg_type, "msg_type", this.content, MiPushMessage.KEY_CONTENT, this.name, "name", this.component_type, "component_type", this.component_msg_type, "component_msg_type");
        }

        public Builder answer(String str) {
            this.answer = str;
            return this;
        }

        public Builder component_id(String str) {
            this.component_id = str;
            return this;
        }

        public Builder component_msg_type(Integer num) {
            this.component_msg_type = num;
            return this;
        }

        public Builder component_type(String str) {
            this.component_type = str;
            return this;
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }

        public Builder msg_type(Long l) {
            this.msg_type = l;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ComponentInfo)) {
            return false;
        }
        ComponentInfo componentInfo = (ComponentInfo) obj;
        if (unknownFields().equals(componentInfo.unknownFields()) && this.component_id.equals(componentInfo.component_id) && this.answer.equals(componentInfo.answer) && this.msg_type.equals(componentInfo.msg_type) && this.content.equals(componentInfo.content) && this.name.equals(componentInfo.name) && this.component_type.equals(componentInfo.component_type) && this.component_msg_type.equals(componentInfo.component_msg_type)) {
            return true;
        }
        return false;
    }

    public ComponentInfo(String str, String str2, Long l, String str3, String str4, String str5, Integer num) {
        this(str, str2, l, str3, str4, str5, num, ByteString.EMPTY);
    }

    public ComponentInfo(String str, String str2, Long l, String str3, String str4, String str5, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.component_id = str;
        this.answer = str2;
        this.msg_type = l;
        this.content = str3;
        this.name = str4;
        this.component_type = str5;
        this.component_msg_type = num;
    }
}
