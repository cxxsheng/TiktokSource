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

/* loaded from: classes49.dex */
public final class RelatedVideoHotspotInfo extends Message<RelatedVideoHotspotInfo, Builder> {
    public static final ProtoAdapter<RelatedVideoHotspotInfo> ADAPTER = new ProtoAdapter_RelatedVideoHotspotInfo();
    public static final long serialVersionUID = 0;

    @SerializedName("cursor")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String cursor;

    @SerializedName("dark_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String darkUrl;

    @SerializedName("light_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String lightUrl;

    @SerializedName("time_line")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String timeLine;

    @SerializedName("time_line_load_more_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String timeLineLoadMoreSchema;

    public static final class ProtoAdapter_RelatedVideoHotspotInfo extends ProtoAdapter<RelatedVideoHotspotInfo> {
        public ProtoAdapter_RelatedVideoHotspotInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, RelatedVideoHotspotInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RelatedVideoHotspotInfo relatedVideoHotspotInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, relatedVideoHotspotInfo.cursor) + protoAdapter.encodedSizeWithTag(2, relatedVideoHotspotInfo.timeLine) + protoAdapter.encodedSizeWithTag(3, relatedVideoHotspotInfo.lightUrl) + protoAdapter.encodedSizeWithTag(4, relatedVideoHotspotInfo.darkUrl) + protoAdapter.encodedSizeWithTag(5, relatedVideoHotspotInfo.timeLineLoadMoreSchema) + relatedVideoHotspotInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RelatedVideoHotspotInfo decode(ProtoReader protoReader) {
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
                                        builder.time_line_load_more_schema(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.dark_url(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.light_url(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.time_line(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.cursor(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RelatedVideoHotspotInfo relatedVideoHotspotInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, relatedVideoHotspotInfo.cursor);
            protoAdapter.encodeWithTag(protoWriter, 2, relatedVideoHotspotInfo.timeLine);
            protoAdapter.encodeWithTag(protoWriter, 3, relatedVideoHotspotInfo.lightUrl);
            protoAdapter.encodeWithTag(protoWriter, 4, relatedVideoHotspotInfo.darkUrl);
            protoAdapter.encodeWithTag(protoWriter, 5, relatedVideoHotspotInfo.timeLineLoadMoreSchema);
            protoWriter.writeBytes(relatedVideoHotspotInfo.unknownFields());
        }
    }

    public RelatedVideoHotspotInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RelatedVideoHotspotInfo, Builder> {
        public String cursor;
        public String dark_url;
        public String light_url;
        public String time_line;
        public String time_line_load_more_schema;

        @Override // com.squareup.wire.Message.Builder
        public RelatedVideoHotspotInfo build() {
            return new RelatedVideoHotspotInfo(this.cursor, this.time_line, this.light_url, this.dark_url, this.time_line_load_more_schema, buildUnknownFields());
        }

        public Builder cursor(String str) {
            this.cursor = str;
            return this;
        }

        public Builder dark_url(String str) {
            this.dark_url = str;
            return this;
        }

        public Builder light_url(String str) {
            this.light_url = str;
            return this;
        }

        public Builder time_line(String str) {
            this.time_line = str;
            return this;
        }

        public Builder time_line_load_more_schema(String str) {
            this.time_line_load_more_schema = str;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.cursor, this.timeLine, this.lightUrl, this.darkUrl, this.timeLineLoadMoreSchema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cursor = this.cursor;
        builder.time_line = this.timeLine;
        builder.light_url = this.lightUrl;
        builder.dark_url = this.darkUrl;
        builder.time_line_load_more_schema = this.timeLineLoadMoreSchema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.timeLine != null) {
            sb.append(", time_line=");
            sb.append(this.timeLine);
        }
        if (this.lightUrl != null) {
            sb.append(", light_url=");
            sb.append(this.lightUrl);
        }
        if (this.darkUrl != null) {
            sb.append(", dark_url=");
            sb.append(this.darkUrl);
        }
        if (this.timeLineLoadMoreSchema != null) {
            sb.append(", time_line_load_more_schema=");
            sb.append(this.timeLineLoadMoreSchema);
        }
        sb.replace(0, 2, "RelatedVideoHotspotInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RelatedVideoHotspotInfo)) {
            return false;
        }
        RelatedVideoHotspotInfo relatedVideoHotspotInfo = (RelatedVideoHotspotInfo) obj;
        if (unknownFields().equals(relatedVideoHotspotInfo.unknownFields()) && Internal.equals(this.cursor, relatedVideoHotspotInfo.cursor) && Internal.equals(this.timeLine, relatedVideoHotspotInfo.timeLine) && Internal.equals(this.lightUrl, relatedVideoHotspotInfo.lightUrl) && Internal.equals(this.darkUrl, relatedVideoHotspotInfo.darkUrl) && Internal.equals(this.timeLineLoadMoreSchema, relatedVideoHotspotInfo.timeLineLoadMoreSchema)) {
            return true;
        }
        return false;
    }

    public RelatedVideoHotspotInfo(String str, String str2, String str3, String str4, String str5) {
        this(str, str2, str3, str4, str5, ByteString.EMPTY);
    }

    public RelatedVideoHotspotInfo(String str, String str2, String str3, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cursor = str;
        this.timeLine = str2;
        this.lightUrl = str3;
        this.darkUrl = str4;
        this.timeLineLoadMoreSchema = str5;
    }
}
