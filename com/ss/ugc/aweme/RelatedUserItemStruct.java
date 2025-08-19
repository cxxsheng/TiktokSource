package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class RelatedUserItemStruct extends Message<RelatedUserItemStruct, Builder> {
    public static final ProtoAdapter<RelatedUserItemStruct> ADAPTER = new ProtoAdapter_RelatedUserItemStruct();
    public static final long serialVersionUID = 0;

    @SerializedName("aweme_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String awemeId;

    @SerializedName("aweme_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int awemeType;

    @SerializedName("like_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String likeCount;

    @SerializedName("post_cover_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String postCoverUrl;

    public static final class ProtoAdapter_RelatedUserItemStruct extends ProtoAdapter<RelatedUserItemStruct> {
        public ProtoAdapter_RelatedUserItemStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RelatedUserItemStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RelatedUserItemStruct relatedUserItemStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(relatedUserItemStruct.awemeType));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, relatedUserItemStruct.awemeId) + protoAdapter.encodedSizeWithTag(3, relatedUserItemStruct.postCoverUrl) + protoAdapter.encodedSizeWithTag(4, relatedUserItemStruct.likeCount) + relatedUserItemStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RelatedUserItemStruct decode(ProtoReader protoReader) {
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
                                    builder.like_count(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.post_cover_url(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.aweme_id(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.aweme_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RelatedUserItemStruct relatedUserItemStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(relatedUserItemStruct.awemeType));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, relatedUserItemStruct.awemeId);
            protoAdapter.encodeWithTag(protoWriter, 3, relatedUserItemStruct.postCoverUrl);
            protoAdapter.encodeWithTag(protoWriter, 4, relatedUserItemStruct.likeCount);
            protoWriter.writeBytes(relatedUserItemStruct.unknownFields());
        }
    }

    public RelatedUserItemStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RelatedUserItemStruct, Builder> {
        public String aweme_id;
        public int aweme_type;
        public String like_count;
        public String post_cover_url;

        @Override // com.squareup.wire.Message.Builder
        public RelatedUserItemStruct build() {
            return new RelatedUserItemStruct(Integer.valueOf(this.aweme_type), this.aweme_id, this.post_cover_url, this.like_count, buildUnknownFields());
        }

        public Builder aweme_id(String str) {
            this.aweme_id = str;
            return this;
        }

        public Builder like_count(String str) {
            this.like_count = str;
            return this;
        }

        public Builder post_cover_url(String str) {
            this.post_cover_url = str;
            return this;
        }

        public Builder aweme_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.aweme_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.aweme_type = this.awemeType;
        builder.aweme_id = this.awemeId;
        builder.post_cover_url = this.postCoverUrl;
        builder.like_count = this.likeCount;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.awemeType), this.awemeId, this.postCoverUrl, this.likeCount);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", aweme_type=");
        sb.append(this.awemeType);
        if (this.awemeId != null) {
            sb.append(", aweme_id=");
            sb.append(this.awemeId);
        }
        if (this.postCoverUrl != null) {
            sb.append(", post_cover_url=");
            sb.append(this.postCoverUrl);
        }
        if (this.likeCount != null) {
            sb.append(", like_count=");
            sb.append(this.likeCount);
        }
        sb.replace(0, 2, "RelatedUserItemStruct{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RelatedUserItemStruct)) {
            return false;
        }
        RelatedUserItemStruct relatedUserItemStruct = (RelatedUserItemStruct) obj;
        if (unknownFields().equals(relatedUserItemStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.awemeType), Integer.valueOf(relatedUserItemStruct.awemeType)) && Internal.equals(this.awemeId, relatedUserItemStruct.awemeId) && Internal.equals(this.postCoverUrl, relatedUserItemStruct.postCoverUrl) && Internal.equals(this.likeCount, relatedUserItemStruct.likeCount)) {
            return true;
        }
        return false;
    }

    public RelatedUserItemStruct(Integer num, String str, String str2, String str3) {
        this(num, str, str2, str3, ByteString.EMPTY);
    }

    public RelatedUserItemStruct(Integer num, String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.awemeType = num.intValue();
        this.awemeId = str;
        this.postCoverUrl = str2;
        this.likeCount = str3;
    }
}
