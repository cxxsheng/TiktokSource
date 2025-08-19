package com.ss.android.ugc.aweme.im.proto;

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
public final class PushInsertNoticeResponse extends AndroidMessage<PushInsertNoticeResponse, Builder> {
    public static final ProtoAdapter<PushInsertNoticeResponse> ADAPTER;
    public static final Parcelable.Creator<PushInsertNoticeResponse> CREATOR;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID;
    public static final Long DEFAULT_USER_ID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.proto.InsertNoticeContent#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<InsertNoticeContent> insert_notices;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long user_id;

    public static final class ProtoAdapter_PushInsertNoticeResponse extends ProtoAdapter<PushInsertNoticeResponse> {
        public ProtoAdapter_PushInsertNoticeResponse() {
            super(FieldEncoding.LENGTH_DELIMITED, PushInsertNoticeResponse.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public PushInsertNoticeResponse redact(PushInsertNoticeResponse pushInsertNoticeResponse) {
            Builder builderNewBuilder = pushInsertNoticeResponse.newBuilder();
            Internal.redactElements(builderNewBuilder.insert_notices, InsertNoticeContent.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PushInsertNoticeResponse pushInsertNoticeResponse) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, pushInsertNoticeResponse.user_id) + protoAdapter.encodedSizeWithTag(2, pushInsertNoticeResponse.conversation_short_id) + ProtoAdapter.STRING.encodedSizeWithTag(3, pushInsertNoticeResponse.conversation_id) + InsertNoticeContent.ADAPTER.asRepeated().encodedSizeWithTag(4, pushInsertNoticeResponse.insert_notices) + pushInsertNoticeResponse.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PushInsertNoticeResponse decode(ProtoReader protoReader) {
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
                                    builder.insert_notices.add(InsertNoticeContent.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, PushInsertNoticeResponse pushInsertNoticeResponse) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, pushInsertNoticeResponse.user_id);
            protoAdapter.encodeWithTag(protoWriter, 2, pushInsertNoticeResponse.conversation_short_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, pushInsertNoticeResponse.conversation_id);
            InsertNoticeContent.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, pushInsertNoticeResponse.insert_notices);
            protoWriter.writeBytes(pushInsertNoticeResponse.unknownFields());
        }
    }

    static {
        ProtoAdapter_PushInsertNoticeResponse protoAdapter_PushInsertNoticeResponse = new ProtoAdapter_PushInsertNoticeResponse();
        ADAPTER = protoAdapter_PushInsertNoticeResponse;
        CREATOR = AndroidMessage.newCreator(protoAdapter_PushInsertNoticeResponse);
        DEFAULT_USER_ID = 0L;
        DEFAULT_CONVERSATION_SHORT_ID = 0L;
    }

    public static final class Builder extends Message.Builder<PushInsertNoticeResponse, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public List<InsertNoticeContent> insert_notices = Internal.newMutableList();
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public PushInsertNoticeResponse build() {
            Long l = this.user_id;
            if (l != null && this.conversation_short_id != null) {
                return new PushInsertNoticeResponse(this.user_id, this.conversation_short_id, this.conversation_id, this.insert_notices, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "user_id", this.conversation_short_id, "conversation_short_id");
        }

        public Builder conversation_id(String str) {
            this.conversation_id = str;
            return this;
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
            return this;
        }

        public Builder insert_notices(List<InsertNoticeContent> list) {
            Internal.checkElementsNotNull(list);
            this.insert_notices = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((unknownFields().hashCode() * 37) + this.user_id.hashCode()) * 37) + this.conversation_short_id.hashCode()) * 37;
            String str = this.conversation_id;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.insert_notices.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.user_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_id = this.conversation_id;
        builder.insert_notices = Internal.copyOf("insert_notices", this.insert_notices);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", user_id=");
        sb.append(this.user_id);
        sb.append(", conversation_short_id=");
        sb.append(this.conversation_short_id);
        if (this.conversation_id != null) {
            sb.append(", conversation_id=");
            sb.append(this.conversation_id);
        }
        if (!this.insert_notices.isEmpty()) {
            sb.append(", insert_notices=");
            sb.append(this.insert_notices);
        }
        sb.replace(0, 2, "PushInsertNoticeResponse{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PushInsertNoticeResponse)) {
            return false;
        }
        PushInsertNoticeResponse pushInsertNoticeResponse = (PushInsertNoticeResponse) obj;
        if (unknownFields().equals(pushInsertNoticeResponse.unknownFields()) && this.user_id.equals(pushInsertNoticeResponse.user_id) && this.conversation_short_id.equals(pushInsertNoticeResponse.conversation_short_id) && Internal.equals(this.conversation_id, pushInsertNoticeResponse.conversation_id) && this.insert_notices.equals(pushInsertNoticeResponse.insert_notices)) {
            return true;
        }
        return false;
    }

    public PushInsertNoticeResponse(Long l, Long l2, String str, List<InsertNoticeContent> list) {
        this(l, l2, str, list, ByteString.EMPTY);
    }

    public PushInsertNoticeResponse(Long l, Long l2, String str, List<InsertNoticeContent> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.conversation_short_id = l2;
        this.conversation_id = str;
        this.insert_notices = Internal.immutableCopyOf("insert_notices", list);
    }
}
