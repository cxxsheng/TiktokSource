package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class MemberInfo extends Message<MemberInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public final Boolean is_in_conversation;

    @WireField(adapter = "com.bytedance.im.core.proto.Participant#ADAPTER", tag = 5)
    public final Participant participant;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long ping_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long user_id;
    public static final ProtoAdapter<MemberInfo> ADAPTER = new ProtoAdapter_MemberInfo();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final Boolean DEFAULT_IS_IN_CONVERSATION = Boolean.FALSE;
    public static final Long DEFAULT_CREATE_TIME = 0L;
    public static final Long DEFAULT_PING_TIME = 0L;

    public static final class ProtoAdapter_MemberInfo extends ProtoAdapter<MemberInfo> {
        public ProtoAdapter_MemberInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, MemberInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MemberInfo redact(MemberInfo memberInfo) {
            Builder builderNewBuilder = memberInfo.newBuilder();
            Participant participant = builderNewBuilder.participant;
            if (participant != null) {
                builderNewBuilder.participant = Participant.ADAPTER.redact(participant);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MemberInfo memberInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, memberInfo.user_id) + ProtoAdapter.BOOL.encodedSizeWithTag(2, memberInfo.is_in_conversation) + protoAdapter.encodedSizeWithTag(3, memberInfo.create_time) + protoAdapter.encodedSizeWithTag(4, memberInfo.ping_time) + Participant.ADAPTER.encodedSizeWithTag(5, memberInfo.participant) + memberInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MemberInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.participant(Participant.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.ping_time(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.create_time(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.is_in_conversation(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MemberInfo memberInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, memberInfo.user_id);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, memberInfo.is_in_conversation);
            protoAdapter.encodeWithTag(protoWriter, 3, memberInfo.create_time);
            protoAdapter.encodeWithTag(protoWriter, 4, memberInfo.ping_time);
            Participant.ADAPTER.encodeWithTag(protoWriter, 5, memberInfo.participant);
            protoWriter.writeBytes(memberInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MemberInfo, Builder> {
        public Long create_time;
        public Boolean is_in_conversation;
        public Participant participant;
        public Long ping_time;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public MemberInfo build() {
            Long l = this.user_id;
            if (l != null && this.is_in_conversation != null) {
                return new MemberInfo(this.user_id, this.is_in_conversation, this.create_time, this.ping_time, this.participant, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "user_id", this.is_in_conversation, "is_in_conversation");
        }

        public Builder create_time(Long l) {
            this.create_time = l;
            return this;
        }

        public Builder is_in_conversation(Boolean bool) {
            this.is_in_conversation = bool;
            return this;
        }

        public Builder participant(Participant participant) {
            this.participant = participant;
            return this;
        }

        public Builder ping_time(Long l) {
            this.ping_time = l;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.user_id;
        builder.is_in_conversation = this.is_in_conversation;
        builder.create_time = this.create_time;
        builder.ping_time = this.ping_time;
        builder.participant = this.participant;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = ((((unknownFields().hashCode() * 37) + this.user_id.hashCode()) * 37) + this.is_in_conversation.hashCode()) * 37;
            Long l = this.create_time;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Long l2 = this.ping_time;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Participant participant = this.participant;
            if (participant != null) {
                iHashCode4 = participant.hashCode();
            }
            int i4 = i3 + iHashCode4;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", user_id=");
        sb.append(this.user_id);
        sb.append(", is_in_conversation=");
        sb.append(this.is_in_conversation);
        if (this.create_time != null) {
            sb.append(", create_time=");
            sb.append(this.create_time);
        }
        if (this.ping_time != null) {
            sb.append(", ping_time=");
            sb.append(this.ping_time);
        }
        if (this.participant != null) {
            sb.append(", participant=");
            sb.append(this.participant);
        }
        sb.replace(0, 2, "MemberInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MemberInfo)) {
            return false;
        }
        MemberInfo memberInfo = (MemberInfo) obj;
        if (unknownFields().equals(memberInfo.unknownFields()) && this.user_id.equals(memberInfo.user_id) && this.is_in_conversation.equals(memberInfo.is_in_conversation) && Internal.equals(this.create_time, memberInfo.create_time) && Internal.equals(this.ping_time, memberInfo.ping_time) && Internal.equals(this.participant, memberInfo.participant)) {
            return true;
        }
        return false;
    }

    public MemberInfo(Long l, Boolean bool, Long l2, Long l3, Participant participant) {
        this(l, bool, l2, l3, participant, ByteString.EMPTY);
    }

    public MemberInfo(Long l, Boolean bool, Long l2, Long l3, Participant participant, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.is_in_conversation = bool;
        this.create_time = l2;
        this.ping_time = l3;
        this.participant = participant;
    }
}
