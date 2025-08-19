package com.ss.ugc.aweme;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class aweme_v2_music_search_response extends Message<aweme_v2_music_search_response, Builder> {
    public static final ProtoAdapter<aweme_v2_music_search_response> ADAPTER = new ProtoAdapter_aweme_v2_music_search_response();
    public static final long serialVersionUID = 0;

    public static final class ProtoAdapter_aweme_v2_music_search_response extends ProtoAdapter<aweme_v2_music_search_response> {
        public ProtoAdapter_aweme_v2_music_search_response() {
            super(FieldEncoding.LENGTH_DELIMITED, aweme_v2_music_search_response.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(aweme_v2_music_search_response aweme_v2_music_search_responseVar) {
            return aweme_v2_music_search_responseVar.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public aweme_v2_music_search_response decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, aweme_v2_music_search_response aweme_v2_music_search_responseVar) {
            protoWriter.writeBytes(aweme_v2_music_search_responseVar.unknownFields());
        }
    }

    public aweme_v2_music_search_response() {
        this(ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<aweme_v2_music_search_response, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public aweme_v2_music_search_response build() {
            return new aweme_v2_music_search_response(buildUnknownFields());
        }
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.replace(0, 2, "aweme_v2_music_search_response{");
        sb.append('}');
        return sb.toString();
    }

    public aweme_v2_music_search_response(ByteString byteString) {
        super(ADAPTER, byteString);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aweme_v2_music_search_response)) {
            return false;
        }
        return unknownFields().equals(((Message) obj).unknownFields());
    }
}
