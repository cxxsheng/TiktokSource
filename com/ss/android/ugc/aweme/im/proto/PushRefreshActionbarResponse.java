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
import okio.ByteString;

/* loaded from: classes37.dex */
public final class PushRefreshActionbarResponse extends AndroidMessage<PushRefreshActionbarResponse, Builder> {
    public static final ProtoAdapter<PushRefreshActionbarResponse> ADAPTER;
    public static final Parcelable.Creator<PushRefreshActionbarResponse> CREATOR;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID;
    public static final Long DEFAULT_USER_ID;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long user_id;

    public static final class ProtoAdapter_PushRefreshActionbarResponse extends ProtoAdapter<PushRefreshActionbarResponse> {
        public ProtoAdapter_PushRefreshActionbarResponse() {
            super(FieldEncoding.LENGTH_DELIMITED, PushRefreshActionbarResponse.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public PushRefreshActionbarResponse redact(PushRefreshActionbarResponse pushRefreshActionbarResponse) {
            Builder builderNewBuilder = pushRefreshActionbarResponse.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PushRefreshActionbarResponse pushRefreshActionbarResponse) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, pushRefreshActionbarResponse.user_id) + protoAdapter.encodedSizeWithTag(2, pushRefreshActionbarResponse.conversation_short_id) + ProtoAdapter.STRING.encodedSizeWithTag(3, pushRefreshActionbarResponse.conversation_id) + pushRefreshActionbarResponse.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PushRefreshActionbarResponse decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, PushRefreshActionbarResponse pushRefreshActionbarResponse) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, pushRefreshActionbarResponse.user_id);
            protoAdapter.encodeWithTag(protoWriter, 2, pushRefreshActionbarResponse.conversation_short_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, pushRefreshActionbarResponse.conversation_id);
            protoWriter.writeBytes(pushRefreshActionbarResponse.unknownFields());
        }
    }

    static {
        ProtoAdapter_PushRefreshActionbarResponse protoAdapter_PushRefreshActionbarResponse = new ProtoAdapter_PushRefreshActionbarResponse();
        ADAPTER = protoAdapter_PushRefreshActionbarResponse;
        CREATOR = AndroidMessage.newCreator(protoAdapter_PushRefreshActionbarResponse);
        DEFAULT_USER_ID = 0L;
        DEFAULT_CONVERSATION_SHORT_ID = 0L;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.user_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_id = this.conversation_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<PushRefreshActionbarResponse, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public PushRefreshActionbarResponse build() {
            Long l = this.user_id;
            if (l != null && this.conversation_short_id != null) {
                return new PushRefreshActionbarResponse(this.user_id, this.conversation_short_id, this.conversation_id, buildUnknownFields());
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
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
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
        sb.replace(0, 2, "PushRefreshActionbarResponse{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PushRefreshActionbarResponse)) {
            return false;
        }
        PushRefreshActionbarResponse pushRefreshActionbarResponse = (PushRefreshActionbarResponse) obj;
        if (unknownFields().equals(pushRefreshActionbarResponse.unknownFields()) && this.user_id.equals(pushRefreshActionbarResponse.user_id) && this.conversation_short_id.equals(pushRefreshActionbarResponse.conversation_short_id) && Internal.equals(this.conversation_id, pushRefreshActionbarResponse.conversation_id)) {
            return true;
        }
        return false;
    }

    public PushRefreshActionbarResponse(Long l, Long l2, String str) {
        this(l, l2, str, ByteString.EMPTY);
    }

    public PushRefreshActionbarResponse(Long l, Long l2, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.conversation_short_id = l2;
        this.conversation_id = str;
    }
}
