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
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetConversationMemberListRequestBody extends Message<GetConversationMemberListRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long local_member_version;

    @WireField(adapter = "com.bytedance.im.core.proto.SyncScene#ADAPTER", label = WireField.Label.REQUIRED, tag = 4)
    public final SyncScene sync_scene;
    public static final ProtoAdapter<GetConversationMemberListRequestBody> ADAPTER = new ProtoAdapter_GetConversationMemberListRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final SyncScene DEFAULT_SYNC_SCENE = SyncScene.Default;
    public static final Long DEFAULT_LOCAL_MEMBER_VERSION = 0L;
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Long DEFAULT_LIMIT = 500L;

    public static final class ProtoAdapter_GetConversationMemberListRequestBody extends ProtoAdapter<GetConversationMemberListRequestBody> {
        public ProtoAdapter_GetConversationMemberListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationMemberListRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationMemberListRequestBody redact(GetConversationMemberListRequestBody getConversationMemberListRequestBody) {
            Builder builderNewBuilder = getConversationMemberListRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationMemberListRequestBody getConversationMemberListRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, getConversationMemberListRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, getConversationMemberListRequestBody.conversation_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(3, getConversationMemberListRequestBody.conversation_type) + SyncScene.ADAPTER.encodedSizeWithTag(4, getConversationMemberListRequestBody.sync_scene) + protoAdapter.encodedSizeWithTag(5, getConversationMemberListRequestBody.local_member_version) + protoAdapter.encodedSizeWithTag(6, getConversationMemberListRequestBody.cursor) + protoAdapter.encodedSizeWithTag(7, getConversationMemberListRequestBody.limit) + getConversationMemberListRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationMemberListRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            try {
                                builder.sync_scene(SyncScene.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.GetConversationMemberListRequestBody$ProtoAdapter_GetConversationMemberListRequestBody", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 5:
                            builder.local_member_version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.limit(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetConversationMemberListRequestBody getConversationMemberListRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, getConversationMemberListRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, getConversationMemberListRequestBody.conversation_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, getConversationMemberListRequestBody.conversation_type);
            SyncScene.ADAPTER.encodeWithTag(protoWriter, 4, getConversationMemberListRequestBody.sync_scene);
            protoAdapter.encodeWithTag(protoWriter, 5, getConversationMemberListRequestBody.local_member_version);
            protoAdapter.encodeWithTag(protoWriter, 6, getConversationMemberListRequestBody.cursor);
            protoAdapter.encodeWithTag(protoWriter, 7, getConversationMemberListRequestBody.limit);
            protoWriter.writeBytes(getConversationMemberListRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationMemberListRequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Long cursor;
        public Long limit;
        public Long local_member_version;
        public SyncScene sync_scene;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationMemberListRequestBody build() {
            Integer num = this.conversation_type;
            if (num != null && this.sync_scene != null) {
                return new GetConversationMemberListRequestBody(this.conversation_id, this.conversation_short_id, this.conversation_type, this.sync_scene, this.local_member_version, this.cursor, this.limit, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "conversation_type", this.sync_scene, "sync_scene");
        }

        public Builder conversation_id(String str) {
            this.conversation_id = str;
            return this;
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder limit(Long l) {
            this.limit = l;
            return this;
        }

        public Builder local_member_version(Long l) {
            this.local_member_version = l;
            return this;
        }

        public Builder sync_scene(SyncScene syncScene) {
            this.sync_scene = syncScene;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.sync_scene = this.sync_scene;
        builder.local_member_version = this.local_member_version;
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode6 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode7 = (((((i2 + iHashCode2) * 37) + this.conversation_type.hashCode()) * 37) + this.sync_scene.hashCode()) * 37;
            Long l2 = this.local_member_version;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (iHashCode7 + iHashCode3) * 37;
            Long l3 = this.cursor;
            if (l3 != null) {
                iHashCode4 = l3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            Long l4 = this.limit;
            if (l4 != null) {
                iHashCode6 = l4.hashCode();
            }
            int i5 = i4 + iHashCode6;
            this.hashCode = i5;
            return i5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conversation_id != null) {
            sb.append(", conversation_id=");
            sb.append(this.conversation_id);
        }
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        sb.append(", conversation_type=");
        sb.append(this.conversation_type);
        sb.append(", sync_scene=");
        sb.append(this.sync_scene);
        if (this.local_member_version != null) {
            sb.append(", local_member_version=");
            sb.append(this.local_member_version);
        }
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.limit != null) {
            sb.append(", limit=");
            sb.append(this.limit);
        }
        sb.replace(0, 2, "GetConversationMemberListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationMemberListRequestBody)) {
            return false;
        }
        GetConversationMemberListRequestBody getConversationMemberListRequestBody = (GetConversationMemberListRequestBody) obj;
        if (unknownFields().equals(getConversationMemberListRequestBody.unknownFields()) && Internal.equals(this.conversation_id, getConversationMemberListRequestBody.conversation_id) && Internal.equals(this.conversation_short_id, getConversationMemberListRequestBody.conversation_short_id) && this.conversation_type.equals(getConversationMemberListRequestBody.conversation_type) && this.sync_scene.equals(getConversationMemberListRequestBody.sync_scene) && Internal.equals(this.local_member_version, getConversationMemberListRequestBody.local_member_version) && Internal.equals(this.cursor, getConversationMemberListRequestBody.cursor) && Internal.equals(this.limit, getConversationMemberListRequestBody.limit)) {
            return true;
        }
        return false;
    }

    public GetConversationMemberListRequestBody(String str, Long l, Integer num, SyncScene syncScene, Long l2, Long l3, Long l4) {
        this(str, l, num, syncScene, l2, l3, l4, ByteString.EMPTY);
    }

    public GetConversationMemberListRequestBody(String str, Long l, Integer num, SyncScene syncScene, Long l2, Long l3, Long l4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.sync_scene = syncScene;
        this.local_member_version = l2;
        this.cursor = l3;
        this.limit = l4;
    }
}
