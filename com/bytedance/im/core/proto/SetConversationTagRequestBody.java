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
public final class SetConversationTagRequestBody extends Message<SetConversationTagRequestBody, Builder> {
    public static final ProtoAdapter<SetConversationTagRequestBody> ADAPTER = new ProtoAdapter_SetConversationTagRequestBody();
    public static final Boolean DEFAULT_IS_UNSET = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> conv_short_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 3)
    public final Boolean is_unset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> tag_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> user_custom_tag_ids;

    public static final class ProtoAdapter_SetConversationTagRequestBody extends ProtoAdapter<SetConversationTagRequestBody> {
        public ProtoAdapter_SetConversationTagRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SetConversationTagRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SetConversationTagRequestBody redact(SetConversationTagRequestBody setConversationTagRequestBody) {
            Builder builderNewBuilder = setConversationTagRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SetConversationTagRequestBody setConversationTagRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, setConversationTagRequestBody.tag_ids) + protoAdapter.asRepeated().encodedSizeWithTag(2, setConversationTagRequestBody.conv_short_ids) + ProtoAdapter.BOOL.encodedSizeWithTag(3, setConversationTagRequestBody.is_unset) + protoAdapter.asRepeated().encodedSizeWithTag(4, setConversationTagRequestBody.user_custom_tag_ids) + setConversationTagRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SetConversationTagRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.user_custom_tag_ids.add(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.is_unset(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.conv_short_ids.add(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.tag_ids.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SetConversationTagRequestBody setConversationTagRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, setConversationTagRequestBody.tag_ids);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, setConversationTagRequestBody.conv_short_ids);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, setConversationTagRequestBody.is_unset);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, setConversationTagRequestBody.user_custom_tag_ids);
            protoWriter.writeBytes(setConversationTagRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SetConversationTagRequestBody, Builder> {
        public Boolean is_unset;
        public List<Long> tag_ids = Internal.newMutableList();
        public List<Long> conv_short_ids = Internal.newMutableList();
        public List<Long> user_custom_tag_ids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public SetConversationTagRequestBody build() {
            Boolean bool = this.is_unset;
            if (bool != null) {
                return new SetConversationTagRequestBody(this.tag_ids, this.conv_short_ids, this.is_unset, this.user_custom_tag_ids, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(bool, "is_unset");
        }

        public Builder is_unset(Boolean bool) {
            this.is_unset = bool;
            return this;
        }

        public Builder conv_short_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.conv_short_ids = list;
            return this;
        }

        public Builder tag_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.tag_ids = list;
            return this;
        }

        public Builder user_custom_tag_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.user_custom_tag_ids = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((unknownFields().hashCode() * 37) + this.tag_ids.hashCode()) * 37) + this.conv_short_ids.hashCode()) * 37) + this.is_unset.hashCode()) * 37) + this.user_custom_tag_ids.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tag_ids = Internal.copyOf("tag_ids", this.tag_ids);
        builder.conv_short_ids = Internal.copyOf("conv_short_ids", this.conv_short_ids);
        builder.is_unset = this.is_unset;
        builder.user_custom_tag_ids = Internal.copyOf("user_custom_tag_ids", this.user_custom_tag_ids);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.tag_ids.isEmpty()) {
            sb.append(", tag_ids=");
            sb.append(this.tag_ids);
        }
        if (!this.conv_short_ids.isEmpty()) {
            sb.append(", conv_short_ids=");
            sb.append(this.conv_short_ids);
        }
        sb.append(", is_unset=");
        sb.append(this.is_unset);
        if (!this.user_custom_tag_ids.isEmpty()) {
            sb.append(", user_custom_tag_ids=");
            sb.append(this.user_custom_tag_ids);
        }
        sb.replace(0, 2, "SetConversationTagRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SetConversationTagRequestBody)) {
            return false;
        }
        SetConversationTagRequestBody setConversationTagRequestBody = (SetConversationTagRequestBody) obj;
        if (unknownFields().equals(setConversationTagRequestBody.unknownFields()) && this.tag_ids.equals(setConversationTagRequestBody.tag_ids) && this.conv_short_ids.equals(setConversationTagRequestBody.conv_short_ids) && this.is_unset.equals(setConversationTagRequestBody.is_unset) && this.user_custom_tag_ids.equals(setConversationTagRequestBody.user_custom_tag_ids)) {
            return true;
        }
        return false;
    }

    public SetConversationTagRequestBody(List<Long> list, List<Long> list2, Boolean bool, List<Long> list3) {
        this(list, list2, bool, list3, ByteString.EMPTY);
    }

    public SetConversationTagRequestBody(List<Long> list, List<Long> list2, Boolean bool, List<Long> list3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tag_ids = Internal.immutableCopyOf("tag_ids", list);
        this.conv_short_ids = Internal.immutableCopyOf("conv_short_ids", list2);
        this.is_unset = bool;
        this.user_custom_tag_ids = Internal.immutableCopyOf("user_custom_tag_ids", list3);
    }
}
