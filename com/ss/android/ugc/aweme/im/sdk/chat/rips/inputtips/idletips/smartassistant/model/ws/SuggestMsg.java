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
public final class SuggestMsg extends AndroidMessage<SuggestMsg, Builder> {
    public static final ProtoAdapter<SuggestMsg> ADAPTER;
    public static final Parcelable.Creator<SuggestMsg> CREATOR;
    public static final Long DEFAULT_ID;
    public static final Long DEFAULT_KNOWLEDGE_BASE_ID;
    public static final Long DEFAULT_QUESTION_ID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String action_id;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.ComponentInfo#ADAPTER", tag = 8)
    public final ComponentInfo component_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 6)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 4)
    public final Long knowledge_base_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String layer_icon_dark;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String layer_icon_light;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String panel_icon_dark;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String panel_icon_light;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public final String question;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long question_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 7)
    public final String type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 5)
    public final String version;

    public static final class ProtoAdapter_SuggestMsg extends ProtoAdapter<SuggestMsg> {
        public ProtoAdapter_SuggestMsg() {
            super(FieldEncoding.LENGTH_DELIMITED, SuggestMsg.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SuggestMsg redact(SuggestMsg suggestMsg) {
            Builder builderNewBuilder = suggestMsg.newBuilder();
            ComponentInfo componentInfo = builderNewBuilder.component_info;
            if (componentInfo != null) {
                builderNewBuilder.component_info = ComponentInfo.ADAPTER.redact(componentInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SuggestMsg decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.content(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.question(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.question_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.knowledge_base_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.version(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.component_info(ComponentInfo.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.action_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.source(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.layer_icon_dark(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 12:
                            builder.layer_icon_light(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 13:
                            builder.panel_icon_dark(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 14:
                            builder.panel_icon_light(ProtoAdapter.STRING.decode(protoReader));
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
        public int encodedSize(SuggestMsg suggestMsg) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, suggestMsg.content) + protoAdapter.encodedSizeWithTag(2, suggestMsg.question);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, suggestMsg.question_id) + protoAdapter2.encodedSizeWithTag(4, suggestMsg.knowledge_base_id) + protoAdapter.encodedSizeWithTag(5, suggestMsg.version) + protoAdapter2.encodedSizeWithTag(6, suggestMsg.id) + protoAdapter.encodedSizeWithTag(7, suggestMsg.type) + ComponentInfo.ADAPTER.encodedSizeWithTag(8, suggestMsg.component_info) + protoAdapter.encodedSizeWithTag(9, suggestMsg.action_id) + protoAdapter.encodedSizeWithTag(10, suggestMsg.source) + protoAdapter.encodedSizeWithTag(11, suggestMsg.layer_icon_dark) + protoAdapter.encodedSizeWithTag(12, suggestMsg.layer_icon_light) + protoAdapter.encodedSizeWithTag(13, suggestMsg.panel_icon_dark) + protoAdapter.encodedSizeWithTag(14, suggestMsg.panel_icon_light) + suggestMsg.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SuggestMsg suggestMsg) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, suggestMsg.content);
            protoAdapter.encodeWithTag(protoWriter, 2, suggestMsg.question);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 3, suggestMsg.question_id);
            protoAdapter2.encodeWithTag(protoWriter, 4, suggestMsg.knowledge_base_id);
            protoAdapter.encodeWithTag(protoWriter, 5, suggestMsg.version);
            protoAdapter2.encodeWithTag(protoWriter, 6, suggestMsg.id);
            protoAdapter.encodeWithTag(protoWriter, 7, suggestMsg.type);
            ComponentInfo.ADAPTER.encodeWithTag(protoWriter, 8, suggestMsg.component_info);
            protoAdapter.encodeWithTag(protoWriter, 9, suggestMsg.action_id);
            protoAdapter.encodeWithTag(protoWriter, 10, suggestMsg.source);
            protoAdapter.encodeWithTag(protoWriter, 11, suggestMsg.layer_icon_dark);
            protoAdapter.encodeWithTag(protoWriter, 12, suggestMsg.layer_icon_light);
            protoAdapter.encodeWithTag(protoWriter, 13, suggestMsg.panel_icon_dark);
            protoAdapter.encodeWithTag(protoWriter, 14, suggestMsg.panel_icon_light);
            protoWriter.writeBytes(suggestMsg.unknownFields());
        }
    }

    static {
        ProtoAdapter_SuggestMsg protoAdapter_SuggestMsg = new ProtoAdapter_SuggestMsg();
        ADAPTER = protoAdapter_SuggestMsg;
        CREATOR = AndroidMessage.newCreator(protoAdapter_SuggestMsg);
        DEFAULT_QUESTION_ID = 0L;
        DEFAULT_KNOWLEDGE_BASE_ID = 0L;
        DEFAULT_ID = 0L;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.content = this.content;
        builder.question = this.question;
        builder.question_id = this.question_id;
        builder.knowledge_base_id = this.knowledge_base_id;
        builder.version = this.version;
        builder.id = this.id;
        builder.type = this.type;
        builder.component_info = this.component_info;
        builder.action_id = this.action_id;
        builder.source = this.source;
        builder.layer_icon_dark = this.layer_icon_dark;
        builder.layer_icon_light = this.layer_icon_light;
        builder.panel_icon_dark = this.panel_icon_dark;
        builder.panel_icon_light = this.panel_icon_light;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<SuggestMsg, Builder> {
        public String action_id;
        public ComponentInfo component_info;
        public String content;
        public Long id;
        public Long knowledge_base_id;
        public String layer_icon_dark;
        public String layer_icon_light;
        public String panel_icon_dark;
        public String panel_icon_light;
        public String question;
        public Long question_id;
        public String source;
        public String type;
        public String version;

        @Override // com.squareup.wire.Message.Builder
        public SuggestMsg build() {
            String str = this.content;
            if (str != null && this.question != null && this.question_id != null && this.knowledge_base_id != null && this.version != null && this.id != null && this.type != null) {
                return new SuggestMsg(this.content, this.question, this.question_id, this.knowledge_base_id, this.version, this.id, this.type, this.component_info, this.action_id, this.source, this.layer_icon_dark, this.layer_icon_light, this.panel_icon_dark, this.panel_icon_light, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, MiPushMessage.KEY_CONTENT, this.question, "question", this.question_id, "question_id", this.knowledge_base_id, "knowledge_base_id", this.version, "version", this.id, "id", this.type, "type");
        }

        public Builder action_id(String str) {
            this.action_id = str;
            return this;
        }

        public Builder component_info(ComponentInfo componentInfo) {
            this.component_info = componentInfo;
            return this;
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }

        public Builder id(Long l) {
            this.id = l;
            return this;
        }

        public Builder knowledge_base_id(Long l) {
            this.knowledge_base_id = l;
            return this;
        }

        public Builder layer_icon_dark(String str) {
            this.layer_icon_dark = str;
            return this;
        }

        public Builder layer_icon_light(String str) {
            this.layer_icon_light = str;
            return this;
        }

        public Builder panel_icon_dark(String str) {
            this.panel_icon_dark = str;
            return this;
        }

        public Builder panel_icon_light(String str) {
            this.panel_icon_light = str;
            return this;
        }

        public Builder question(String str) {
            this.question = str;
            return this;
        }

        public Builder question_id(Long l) {
            this.question_id = l;
            return this;
        }

        public Builder source(String str) {
            this.source = str;
            return this;
        }

        public Builder type(String str) {
            this.type = str;
            return this;
        }

        public Builder version(String str) {
            this.version = str;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode7 = ((((((((((((((unknownFields().hashCode() * 37) + this.content.hashCode()) * 37) + this.question.hashCode()) * 37) + this.question_id.hashCode()) * 37) + this.knowledge_base_id.hashCode()) * 37) + this.version.hashCode()) * 37) + this.id.hashCode()) * 37) + this.type.hashCode()) * 37;
            ComponentInfo componentInfo = this.component_info;
            int iHashCode8 = 0;
            if (componentInfo != null) {
                iHashCode = componentInfo.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode7 + iHashCode) * 37;
            String str = this.action_id;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str2 = this.source;
            if (str2 != null) {
                iHashCode3 = str2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str3 = this.layer_icon_dark;
            if (str3 != null) {
                iHashCode4 = str3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str4 = this.layer_icon_light;
            if (str4 != null) {
                iHashCode5 = str4.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str5 = this.panel_icon_dark;
            if (str5 != null) {
                iHashCode6 = str5.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            String str6 = this.panel_icon_light;
            if (str6 != null) {
                iHashCode8 = str6.hashCode();
            }
            int i8 = i7 + iHashCode8;
            this.hashCode = i8;
            return i8;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", question=");
        sb.append(this.question);
        sb.append(", question_id=");
        sb.append(this.question_id);
        sb.append(", knowledge_base_id=");
        sb.append(this.knowledge_base_id);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", type=");
        sb.append(this.type);
        if (this.component_info != null) {
            sb.append(", component_info=");
            sb.append(this.component_info);
        }
        if (this.action_id != null) {
            sb.append(", action_id=");
            sb.append(this.action_id);
        }
        if (this.source != null) {
            sb.append(", source=");
            sb.append(this.source);
        }
        if (this.layer_icon_dark != null) {
            sb.append(", layer_icon_dark=");
            sb.append(this.layer_icon_dark);
        }
        if (this.layer_icon_light != null) {
            sb.append(", layer_icon_light=");
            sb.append(this.layer_icon_light);
        }
        if (this.panel_icon_dark != null) {
            sb.append(", panel_icon_dark=");
            sb.append(this.panel_icon_dark);
        }
        if (this.panel_icon_light != null) {
            sb.append(", panel_icon_light=");
            sb.append(this.panel_icon_light);
        }
        sb.replace(0, 2, "SuggestMsg{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SuggestMsg)) {
            return false;
        }
        SuggestMsg suggestMsg = (SuggestMsg) obj;
        if (unknownFields().equals(suggestMsg.unknownFields()) && this.content.equals(suggestMsg.content) && this.question.equals(suggestMsg.question) && this.question_id.equals(suggestMsg.question_id) && this.knowledge_base_id.equals(suggestMsg.knowledge_base_id) && this.version.equals(suggestMsg.version) && this.id.equals(suggestMsg.id) && this.type.equals(suggestMsg.type) && Internal.equals(this.component_info, suggestMsg.component_info) && Internal.equals(this.action_id, suggestMsg.action_id) && Internal.equals(this.source, suggestMsg.source) && Internal.equals(this.layer_icon_dark, suggestMsg.layer_icon_dark) && Internal.equals(this.layer_icon_light, suggestMsg.layer_icon_light) && Internal.equals(this.panel_icon_dark, suggestMsg.panel_icon_dark) && Internal.equals(this.panel_icon_light, suggestMsg.panel_icon_light)) {
            return true;
        }
        return false;
    }

    public SuggestMsg(String str, String str2, Long l, Long l2, String str3, Long l3, String str4, ComponentInfo componentInfo, String str5, String str6, String str7, String str8, String str9, String str10) {
        this(str, str2, l, l2, str3, l3, str4, componentInfo, str5, str6, str7, str8, str9, str10, ByteString.EMPTY);
    }

    public SuggestMsg(String str, String str2, Long l, Long l2, String str3, Long l3, String str4, ComponentInfo componentInfo, String str5, String str6, String str7, String str8, String str9, String str10, ByteString byteString) {
        super(ADAPTER, byteString);
        this.content = str;
        this.question = str2;
        this.question_id = l;
        this.knowledge_base_id = l2;
        this.version = str3;
        this.id = l3;
        this.type = str4;
        this.component_info = componentInfo;
        this.action_id = str5;
        this.source = str6;
        this.layer_icon_dark = str7;
        this.layer_icon_light = str8;
        this.panel_icon_dark = str9;
        this.panel_icon_light = str10;
    }
}
