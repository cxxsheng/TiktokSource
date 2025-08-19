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
public final class GlobalMessageSearchRequestBody extends Message<GlobalMessageSearchRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer frag_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String scroll_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public final String search_query;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long start_time;
    public static final ProtoAdapter<GlobalMessageSearchRequestBody> ADAPTER = new ProtoAdapter_GlobalMessageSearchRequestBody();
    public static final Long DEFAULT_START_TIME = 0L;
    public static final Long DEFAULT_END_TIME = 0L;
    public static final Integer DEFAULT_FRAG_SIZE = 0;

    public static final class ProtoAdapter_GlobalMessageSearchRequestBody extends ProtoAdapter<GlobalMessageSearchRequestBody> {
        public ProtoAdapter_GlobalMessageSearchRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GlobalMessageSearchRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GlobalMessageSearchRequestBody redact(GlobalMessageSearchRequestBody globalMessageSearchRequestBody) {
            Builder builderNewBuilder = globalMessageSearchRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GlobalMessageSearchRequestBody globalMessageSearchRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, globalMessageSearchRequestBody.search_query);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, globalMessageSearchRequestBody.start_time) + protoAdapter2.encodedSizeWithTag(3, globalMessageSearchRequestBody.end_time) + ProtoAdapter.INT32.encodedSizeWithTag(4, globalMessageSearchRequestBody.frag_size) + protoAdapter.encodedSizeWithTag(5, globalMessageSearchRequestBody.scroll_id) + globalMessageSearchRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GlobalMessageSearchRequestBody decode(ProtoReader protoReader) {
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
                                        builder.scroll_id(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.frag_size(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.end_time(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.start_time(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.search_query(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GlobalMessageSearchRequestBody globalMessageSearchRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, globalMessageSearchRequestBody.search_query);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, globalMessageSearchRequestBody.start_time);
            protoAdapter2.encodeWithTag(protoWriter, 3, globalMessageSearchRequestBody.end_time);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, globalMessageSearchRequestBody.frag_size);
            protoAdapter.encodeWithTag(protoWriter, 5, globalMessageSearchRequestBody.scroll_id);
            protoWriter.writeBytes(globalMessageSearchRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GlobalMessageSearchRequestBody, Builder> {
        public Long end_time;
        public Integer frag_size;
        public String scroll_id;
        public String search_query;
        public Long start_time;

        @Override // com.squareup.wire.Message.Builder
        public GlobalMessageSearchRequestBody build() {
            String str = this.search_query;
            if (str != null) {
                return new GlobalMessageSearchRequestBody(this.search_query, this.start_time, this.end_time, this.frag_size, this.scroll_id, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "search_query");
        }

        public Builder end_time(Long l) {
            this.end_time = l;
            return this;
        }

        public Builder frag_size(Integer num) {
            this.frag_size = num;
            return this;
        }

        public Builder scroll_id(String str) {
            this.scroll_id = str;
            return this;
        }

        public Builder search_query(String str) {
            this.search_query = str;
            return this;
        }

        public Builder start_time(Long l) {
            this.start_time = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.search_query = this.search_query;
        builder.start_time = this.start_time;
        builder.end_time = this.end_time;
        builder.frag_size = this.frag_size;
        builder.scroll_id = this.scroll_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = ((unknownFields().hashCode() * 37) + this.search_query.hashCode()) * 37;
            Long l = this.start_time;
            int iHashCode5 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Long l2 = this.end_time;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.frag_size;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str = this.scroll_id;
            if (str != null) {
                iHashCode5 = str.hashCode();
            }
            int i5 = i4 + iHashCode5;
            this.hashCode = i5;
            return i5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", search_query=");
        sb.append(this.search_query);
        if (this.start_time != null) {
            sb.append(", start_time=");
            sb.append(this.start_time);
        }
        if (this.end_time != null) {
            sb.append(", end_time=");
            sb.append(this.end_time);
        }
        if (this.frag_size != null) {
            sb.append(", frag_size=");
            sb.append(this.frag_size);
        }
        if (this.scroll_id != null) {
            sb.append(", scroll_id=");
            sb.append(this.scroll_id);
        }
        sb.replace(0, 2, "GlobalMessageSearchRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GlobalMessageSearchRequestBody)) {
            return false;
        }
        GlobalMessageSearchRequestBody globalMessageSearchRequestBody = (GlobalMessageSearchRequestBody) obj;
        if (unknownFields().equals(globalMessageSearchRequestBody.unknownFields()) && this.search_query.equals(globalMessageSearchRequestBody.search_query) && Internal.equals(this.start_time, globalMessageSearchRequestBody.start_time) && Internal.equals(this.end_time, globalMessageSearchRequestBody.end_time) && Internal.equals(this.frag_size, globalMessageSearchRequestBody.frag_size) && Internal.equals(this.scroll_id, globalMessageSearchRequestBody.scroll_id)) {
            return true;
        }
        return false;
    }

    public GlobalMessageSearchRequestBody(String str, Long l, Long l2, Integer num, String str2) {
        this(str, l, l2, num, str2, ByteString.EMPTY);
    }

    public GlobalMessageSearchRequestBody(String str, Long l, Long l2, Integer num, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.search_query = str;
        this.start_time = l;
        this.end_time = l2;
        this.frag_size = num;
        this.scroll_id = str2;
    }
}
