package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class BigThumb extends Message<BigThumb, Builder> {
    public static final ProtoAdapter<BigThumb> ADAPTER = new ProtoAdapter_BigThumb();
    public static final long serialVersionUID = 0;

    @SerializedName("duration")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 8)
    public double duration;

    @SerializedName("fext")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String fext;

    @SerializedName("img_num")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long imgNum;

    @SerializedName("img_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String imgUrl;

    @SerializedName("img_urls")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public List<String> imgUrls;

    @SerializedName("img_x_len")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long imgXLen;

    @SerializedName("img_x_size")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long imgXSize;

    @SerializedName("img_y_len")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public long imgYLen;

    @SerializedName("img_y_size")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long imgYSize;

    @SerializedName("interval")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 9)
    public double interval;

    @SerializedName("uri")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String uri;

    @SerializedName("uris")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public List<String> uris;

    public static final class ProtoAdapter_BigThumb extends ProtoAdapter<BigThumb> {
        public ProtoAdapter_BigThumb() {
            super(FieldEncoding.LENGTH_DELIMITED, BigThumb.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BigThumb decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.img_num(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.uri(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.img_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.img_x_size(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.img_y_size(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.img_x_len(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.img_y_len(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.duration(ProtoAdapter.DOUBLE.decode(protoReader));
                            break;
                        case 9:
                            builder.interval(ProtoAdapter.DOUBLE.decode(protoReader));
                            break;
                        case 10:
                            builder.fext(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.uris.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 12:
                            builder.img_urls.add(ProtoAdapter.STRING.decode(protoReader));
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
        public int encodedSize(BigThumb bigThumb) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Long.valueOf(bigThumb.imgNum));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, bigThumb.uri) + protoAdapter2.encodedSizeWithTag(3, bigThumb.imgUrl) + protoAdapter.encodedSizeWithTag(4, Long.valueOf(bigThumb.imgXSize)) + protoAdapter.encodedSizeWithTag(5, Long.valueOf(bigThumb.imgYSize)) + protoAdapter.encodedSizeWithTag(6, Long.valueOf(bigThumb.imgXLen)) + protoAdapter.encodedSizeWithTag(7, Long.valueOf(bigThumb.imgYLen));
            ProtoAdapter<Double> protoAdapter3 = ProtoAdapter.DOUBLE;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(8, Double.valueOf(bigThumb.duration)) + protoAdapter3.encodedSizeWithTag(9, Double.valueOf(bigThumb.interval)) + protoAdapter2.encodedSizeWithTag(10, bigThumb.fext) + protoAdapter2.asRepeated().encodedSizeWithTag(11, bigThumb.uris) + protoAdapter2.asRepeated().encodedSizeWithTag(12, bigThumb.imgUrls) + bigThumb.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BigThumb bigThumb) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(bigThumb.imgNum));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, bigThumb.uri);
            protoAdapter2.encodeWithTag(protoWriter, 3, bigThumb.imgUrl);
            protoAdapter.encodeWithTag(protoWriter, 4, Long.valueOf(bigThumb.imgXSize));
            protoAdapter.encodeWithTag(protoWriter, 5, Long.valueOf(bigThumb.imgYSize));
            protoAdapter.encodeWithTag(protoWriter, 6, Long.valueOf(bigThumb.imgXLen));
            protoAdapter.encodeWithTag(protoWriter, 7, Long.valueOf(bigThumb.imgYLen));
            ProtoAdapter<Double> protoAdapter3 = ProtoAdapter.DOUBLE;
            protoAdapter3.encodeWithTag(protoWriter, 8, Double.valueOf(bigThumb.duration));
            protoAdapter3.encodeWithTag(protoWriter, 9, Double.valueOf(bigThumb.interval));
            protoAdapter2.encodeWithTag(protoWriter, 10, bigThumb.fext);
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 11, bigThumb.uris);
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 12, bigThumb.imgUrls);
            protoWriter.writeBytes(bigThumb.unknownFields());
        }
    }

    public BigThumb() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<BigThumb, Builder> {
        public double duration;
        public String fext;
        public long img_num;
        public String img_url;
        public long img_x_len;
        public long img_x_size;
        public long img_y_len;
        public long img_y_size;
        public double interval;
        public String uri;
        public List<String> uris = Internal.newMutableList();
        public List<String> img_urls = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BigThumb build() {
            return new BigThumb(Long.valueOf(this.img_num), this.uri, this.img_url, Long.valueOf(this.img_x_size), Long.valueOf(this.img_y_size), Long.valueOf(this.img_x_len), Long.valueOf(this.img_y_len), Double.valueOf(this.duration), Double.valueOf(this.interval), this.fext, this.uris, this.img_urls, buildUnknownFields());
        }

        public Builder fext(String str) {
            this.fext = str;
            return this;
        }

        public Builder img_url(String str) {
            this.img_url = str;
            return this;
        }

        public Builder uri(String str) {
            this.uri = str;
            return this;
        }

        public Builder img_urls(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.img_urls = list;
            return this;
        }

        public Builder uris(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.uris = list;
            return this;
        }

        public Builder duration(Double d) {
            if (d == null) {
                return this;
            }
            this.duration = d.doubleValue();
            return this;
        }

        public Builder img_num(Long l) {
            if (l == null) {
                return this;
            }
            this.img_num = l.longValue();
            return this;
        }

        public Builder img_x_len(Long l) {
            if (l == null) {
                return this;
            }
            this.img_x_len = l.longValue();
            return this;
        }

        public Builder img_x_size(Long l) {
            if (l == null) {
                return this;
            }
            this.img_x_size = l.longValue();
            return this;
        }

        public Builder img_y_len(Long l) {
            if (l == null) {
                return this;
            }
            this.img_y_len = l.longValue();
            return this;
        }

        public Builder img_y_size(Long l) {
            if (l == null) {
                return this;
            }
            this.img_y_size = l.longValue();
            return this;
        }

        public Builder interval(Double d) {
            if (d == null) {
                return this;
            }
            this.interval = d.doubleValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.imgNum), this.uri, this.imgUrl, Long.valueOf(this.imgXSize), Long.valueOf(this.imgYSize), Long.valueOf(this.imgXLen), Long.valueOf(this.imgYLen), Double.valueOf(this.duration), Double.valueOf(this.interval), this.fext, this.uris, this.imgUrls);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.img_num = this.imgNum;
        builder.uri = this.uri;
        builder.img_url = this.imgUrl;
        builder.img_x_size = this.imgXSize;
        builder.img_y_size = this.imgYSize;
        builder.img_x_len = this.imgXLen;
        builder.img_y_len = this.imgYLen;
        builder.duration = this.duration;
        builder.interval = this.interval;
        builder.fext = this.fext;
        builder.uris = Internal.copyOf("uris", this.uris);
        builder.img_urls = Internal.copyOf("imgUrls", this.imgUrls);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", img_num=");
        sb.append(this.imgNum);
        if (this.uri != null) {
            sb.append(", uri=");
            sb.append(this.uri);
        }
        if (this.imgUrl != null) {
            sb.append(", img_url=");
            sb.append(this.imgUrl);
        }
        sb.append(", img_x_size=");
        sb.append(this.imgXSize);
        sb.append(", img_y_size=");
        sb.append(this.imgYSize);
        sb.append(", img_x_len=");
        sb.append(this.imgXLen);
        sb.append(", img_y_len=");
        sb.append(this.imgYLen);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", interval=");
        sb.append(this.interval);
        if (this.fext != null) {
            sb.append(", fext=");
            sb.append(this.fext);
        }
        List<String> list = this.uris;
        if (list != null && !list.isEmpty()) {
            sb.append(", uris=");
            sb.append(this.uris);
        }
        List<String> list2 = this.imgUrls;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", img_urls=");
            sb.append(this.imgUrls);
        }
        sb.replace(0, 2, "BigThumb{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BigThumb)) {
            return false;
        }
        BigThumb bigThumb = (BigThumb) obj;
        if (unknownFields().equals(bigThumb.unknownFields()) && Internal.equals(Long.valueOf(this.imgNum), Long.valueOf(bigThumb.imgNum)) && Internal.equals(this.uri, bigThumb.uri) && Internal.equals(this.imgUrl, bigThumb.imgUrl) && Internal.equals(Long.valueOf(this.imgXSize), Long.valueOf(bigThumb.imgXSize)) && Internal.equals(Long.valueOf(this.imgYSize), Long.valueOf(bigThumb.imgYSize)) && Internal.equals(Long.valueOf(this.imgXLen), Long.valueOf(bigThumb.imgXLen)) && Internal.equals(Long.valueOf(this.imgYLen), Long.valueOf(bigThumb.imgYLen)) && Internal.equals(Double.valueOf(this.duration), Double.valueOf(bigThumb.duration)) && Internal.equals(Double.valueOf(this.interval), Double.valueOf(bigThumb.interval)) && Internal.equals(this.fext, bigThumb.fext) && Internal.equals(this.uris, bigThumb.uris) && Internal.equals(this.imgUrls, bigThumb.imgUrls)) {
            return true;
        }
        return false;
    }

    public BigThumb(Long l, String str, String str2, Long l2, Long l3, Long l4, Long l5, Double d, Double d2, String str3, List<String> list, List<String> list2) {
        this(l, str, str2, l2, l3, l4, l5, d, d2, str3, list, list2, ByteString.EMPTY);
    }

    public BigThumb(Long l, String str, String str2, Long l2, Long l3, Long l4, Long l5, Double d, Double d2, String str3, List<String> list, List<String> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.imgNum = l.longValue();
        this.uri = str;
        this.imgUrl = str2;
        this.imgXSize = l2.longValue();
        this.imgYSize = l3.longValue();
        this.imgXLen = l4.longValue();
        this.imgYLen = l5.longValue();
        this.duration = d.doubleValue();
        this.interval = d2.doubleValue();
        this.fext = str3;
        this.uris = Internal.immutableCopyOf("uris", list);
        this.imgUrls = Internal.immutableCopyOf("imgUrls", list2);
    }
}
