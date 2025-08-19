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
public final class MsgResponseBody extends AndroidMessage<MsgResponseBody, Builder> {
    public static final ProtoAdapter<MsgResponseBody> ADAPTER;
    public static final Parcelable.Creator<MsgResponseBody> CREATOR;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.proto.PushInsertNoticeResponse#ADAPTER", tag = 2)
    public final PushInsertNoticeResponse push_insert_notice_response;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.proto.PushRefreshActionbarResponse#ADAPTER", tag = 1)
    public final PushRefreshActionbarResponse push_refresh_actionbar_response;

    public static final class ProtoAdapter_MsgResponseBody extends ProtoAdapter<MsgResponseBody> {
        public ProtoAdapter_MsgResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MsgResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MsgResponseBody msgResponseBody) {
            return PushRefreshActionbarResponse.ADAPTER.encodedSizeWithTag(1, msgResponseBody.push_refresh_actionbar_response) + PushInsertNoticeResponse.ADAPTER.encodedSizeWithTag(2, msgResponseBody.push_insert_notice_response) + msgResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MsgResponseBody redact(MsgResponseBody msgResponseBody) {
            Builder builderNewBuilder = msgResponseBody.newBuilder();
            PushRefreshActionbarResponse pushRefreshActionbarResponse = builderNewBuilder.push_refresh_actionbar_response;
            if (pushRefreshActionbarResponse != null) {
                builderNewBuilder.push_refresh_actionbar_response = PushRefreshActionbarResponse.ADAPTER.redact(pushRefreshActionbarResponse);
            }
            PushInsertNoticeResponse pushInsertNoticeResponse = builderNewBuilder.push_insert_notice_response;
            if (pushInsertNoticeResponse != null) {
                builderNewBuilder.push_insert_notice_response = PushInsertNoticeResponse.ADAPTER.redact(pushInsertNoticeResponse);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MsgResponseBody decode(ProtoReader protoReader) {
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
                            builder.push_insert_notice_response(PushInsertNoticeResponse.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.push_refresh_actionbar_response(PushRefreshActionbarResponse.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MsgResponseBody msgResponseBody) {
            PushRefreshActionbarResponse.ADAPTER.encodeWithTag(protoWriter, 1, msgResponseBody.push_refresh_actionbar_response);
            PushInsertNoticeResponse.ADAPTER.encodeWithTag(protoWriter, 2, msgResponseBody.push_insert_notice_response);
            protoWriter.writeBytes(msgResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MsgResponseBody, Builder> {
        public PushInsertNoticeResponse push_insert_notice_response;
        public PushRefreshActionbarResponse push_refresh_actionbar_response;

        @Override // com.squareup.wire.Message.Builder
        public MsgResponseBody build() {
            return new MsgResponseBody(this.push_refresh_actionbar_response, this.push_insert_notice_response, buildUnknownFields());
        }

        public Builder push_insert_notice_response(PushInsertNoticeResponse pushInsertNoticeResponse) {
            this.push_insert_notice_response = pushInsertNoticeResponse;
            return this;
        }

        public Builder push_refresh_actionbar_response(PushRefreshActionbarResponse pushRefreshActionbarResponse) {
            this.push_refresh_actionbar_response = pushRefreshActionbarResponse;
            return this;
        }
    }

    static {
        ProtoAdapter_MsgResponseBody protoAdapter_MsgResponseBody = new ProtoAdapter_MsgResponseBody();
        ADAPTER = protoAdapter_MsgResponseBody;
        CREATOR = AndroidMessage.newCreator(protoAdapter_MsgResponseBody);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.push_refresh_actionbar_response = this.push_refresh_actionbar_response;
        builder.push_insert_notice_response = this.push_insert_notice_response;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            PushRefreshActionbarResponse pushRefreshActionbarResponse = this.push_refresh_actionbar_response;
            int iHashCode3 = 0;
            if (pushRefreshActionbarResponse != null) {
                iHashCode = pushRefreshActionbarResponse.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            PushInsertNoticeResponse pushInsertNoticeResponse = this.push_insert_notice_response;
            if (pushInsertNoticeResponse != null) {
                iHashCode3 = pushInsertNoticeResponse.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.push_refresh_actionbar_response != null) {
            sb.append(", push_refresh_actionbar_response=");
            sb.append(this.push_refresh_actionbar_response);
        }
        if (this.push_insert_notice_response != null) {
            sb.append(", push_insert_notice_response=");
            sb.append(this.push_insert_notice_response);
        }
        sb.replace(0, 2, "MsgResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MsgResponseBody)) {
            return false;
        }
        MsgResponseBody msgResponseBody = (MsgResponseBody) obj;
        if (unknownFields().equals(msgResponseBody.unknownFields()) && Internal.equals(this.push_refresh_actionbar_response, msgResponseBody.push_refresh_actionbar_response) && Internal.equals(this.push_insert_notice_response, msgResponseBody.push_insert_notice_response)) {
            return true;
        }
        return false;
    }

    public MsgResponseBody(PushRefreshActionbarResponse pushRefreshActionbarResponse, PushInsertNoticeResponse pushInsertNoticeResponse) {
        this(pushRefreshActionbarResponse, pushInsertNoticeResponse, ByteString.EMPTY);
    }

    public MsgResponseBody(PushRefreshActionbarResponse pushRefreshActionbarResponse, PushInsertNoticeResponse pushInsertNoticeResponse, ByteString byteString) {
        super(ADAPTER, byteString);
        this.push_refresh_actionbar_response = pushRefreshActionbarResponse;
        this.push_insert_notice_response = pushInsertNoticeResponse;
    }
}
