package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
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
public final class ArticleInfoStruct extends Message<ArticleInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("article_content")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String articleContent;

    @SerializedName("article_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public String articleExtra;

    @SerializedName("article_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String articleId;

    @SerializedName("article_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String articleTitle;

    @SerializedName("article_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int articleType;

    @SerializedName("container_lynx_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String containerLynxUrl;

    @SerializedName("detail_lynx_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String detailLynxUrl;

    @SerializedName("fe_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String feData;

    @SerializedName("has_more")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean hasMore;

    @SerializedName("is_cartoon")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public int isCartoon;

    @SerializedName("read_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long readTime;
    public static final Parcelable.Creator<ArticleInfoStruct> CREATOR = new C445510HSg(ArticleInfoStruct.class);
    public static final ProtoAdapter<ArticleInfoStruct> ADAPTER = new ProtoAdapter_ArticleInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.articleContent);
        parcel.writeString(this.articleId);
        parcel.writeByte(this.hasMore ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.articleType);
        parcel.writeString(this.containerLynxUrl);
        parcel.writeLong(this.readTime);
        parcel.writeString(this.articleTitle);
        parcel.writeString(this.feData);
        parcel.writeString(this.detailLynxUrl);
        parcel.writeInt(this.isCartoon);
        parcel.writeString(this.articleExtra);
    }

    public static final class ProtoAdapter_ArticleInfoStruct extends ProtoAdapter<ArticleInfoStruct> {
        public ProtoAdapter_ArticleInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ArticleInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ArticleInfoStruct articleInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, articleInfoStruct.articleContent) + protoAdapter.encodedSizeWithTag(2, articleInfoStruct.articleId) + ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(articleInfoStruct.hasMore));
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, Integer.valueOf(articleInfoStruct.articleType)) + protoAdapter.encodedSizeWithTag(5, articleInfoStruct.containerLynxUrl) + ProtoAdapter.INT64.encodedSizeWithTag(6, Long.valueOf(articleInfoStruct.readTime)) + protoAdapter.encodedSizeWithTag(7, articleInfoStruct.articleTitle) + protoAdapter.encodedSizeWithTag(8, articleInfoStruct.feData) + protoAdapter.encodedSizeWithTag(9, articleInfoStruct.detailLynxUrl) + protoAdapter2.encodedSizeWithTag(10, Integer.valueOf(articleInfoStruct.isCartoon)) + protoAdapter.encodedSizeWithTag(12, articleInfoStruct.articleExtra) + articleInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ArticleInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.article_content(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.article_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            builder.article_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.container_lynx_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.read_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.article_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.fe_data(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.detail_lynx_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.is_cartoon(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 11:
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                        case 12:
                            builder.article_extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ArticleInfoStruct articleInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, articleInfoStruct.articleContent);
            protoAdapter.encodeWithTag(protoWriter, 2, articleInfoStruct.articleId);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(articleInfoStruct.hasMore));
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 4, Integer.valueOf(articleInfoStruct.articleType));
            protoAdapter.encodeWithTag(protoWriter, 5, articleInfoStruct.containerLynxUrl);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, Long.valueOf(articleInfoStruct.readTime));
            protoAdapter.encodeWithTag(protoWriter, 7, articleInfoStruct.articleTitle);
            protoAdapter.encodeWithTag(protoWriter, 8, articleInfoStruct.feData);
            protoAdapter.encodeWithTag(protoWriter, 9, articleInfoStruct.detailLynxUrl);
            protoAdapter2.encodeWithTag(protoWriter, 10, Integer.valueOf(articleInfoStruct.isCartoon));
            protoAdapter.encodeWithTag(protoWriter, 12, articleInfoStruct.articleExtra);
            protoWriter.writeBytes(articleInfoStruct.unknownFields());
        }
    }

    public ArticleInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ArticleInfoStruct, Builder> {
        public String article_content;
        public String article_extra;
        public String article_id;
        public String article_title;
        public int article_type;
        public String container_lynx_url;
        public String detail_lynx_url;
        public String fe_data;
        public boolean has_more;
        public int is_cartoon;
        public long read_time;

        @Override // com.squareup.wire.Message.Builder
        public ArticleInfoStruct build() {
            return new ArticleInfoStruct(this.article_content, this.article_id, Boolean.valueOf(this.has_more), Integer.valueOf(this.article_type), this.container_lynx_url, Long.valueOf(this.read_time), this.article_title, this.fe_data, this.detail_lynx_url, Integer.valueOf(this.is_cartoon), this.article_extra, buildUnknownFields());
        }

        public Builder article_content(String str) {
            this.article_content = str;
            return this;
        }

        public Builder article_extra(String str) {
            this.article_extra = str;
            return this;
        }

        public Builder article_id(String str) {
            this.article_id = str;
            return this;
        }

        public Builder article_title(String str) {
            this.article_title = str;
            return this;
        }

        public Builder container_lynx_url(String str) {
            this.container_lynx_url = str;
            return this;
        }

        public Builder detail_lynx_url(String str) {
            this.detail_lynx_url = str;
            return this;
        }

        public Builder fe_data(String str) {
            this.fe_data = str;
            return this;
        }

        public Builder article_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.article_type = num.intValue();
            return this;
        }

        public Builder has_more(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.has_more = bool.booleanValue();
            return this;
        }

        public Builder is_cartoon(Integer num) {
            if (num == null) {
                return this;
            }
            this.is_cartoon = num.intValue();
            return this;
        }

        public Builder read_time(Long l) {
            if (l == null) {
                return this;
            }
            this.read_time = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.article_content = this.articleContent;
        builder.article_id = this.articleId;
        builder.has_more = this.hasMore;
        builder.article_type = this.articleType;
        builder.container_lynx_url = this.containerLynxUrl;
        builder.read_time = this.readTime;
        builder.article_title = this.articleTitle;
        builder.fe_data = this.feData;
        builder.detail_lynx_url = this.detailLynxUrl;
        builder.is_cartoon = this.isCartoon;
        builder.article_extra = this.articleExtra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.articleContent, this.articleId, Boolean.valueOf(this.hasMore), Integer.valueOf(this.articleType), this.containerLynxUrl, Long.valueOf(this.readTime), this.articleTitle, this.feData, this.detailLynxUrl, Integer.valueOf(this.isCartoon), this.articleExtra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.articleContent != null) {
            sb.append(", article_content=");
            sb.append(this.articleContent);
        }
        if (this.articleId != null) {
            sb.append(", article_id=");
            sb.append(this.articleId);
        }
        sb.append(", has_more=");
        sb.append(this.hasMore);
        sb.append(", article_type=");
        sb.append(this.articleType);
        if (this.containerLynxUrl != null) {
            sb.append(", container_lynx_url=");
            sb.append(this.containerLynxUrl);
        }
        sb.append(", read_time=");
        sb.append(this.readTime);
        if (this.articleTitle != null) {
            sb.append(", article_title=");
            sb.append(this.articleTitle);
        }
        if (this.feData != null) {
            sb.append(", fe_data=");
            sb.append(this.feData);
        }
        if (this.detailLynxUrl != null) {
            sb.append(", detail_lynx_url=");
            sb.append(this.detailLynxUrl);
        }
        sb.append(", is_cartoon=");
        sb.append(this.isCartoon);
        if (this.articleExtra != null) {
            sb.append(", article_extra=");
            sb.append(this.articleExtra);
        }
        sb.replace(0, 2, "ArticleInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ArticleInfoStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.articleContent = parcel.readString();
        this.articleId = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasMore = z;
        this.articleType = parcel.readInt();
        this.containerLynxUrl = parcel.readString();
        this.readTime = parcel.readLong();
        this.articleTitle = parcel.readString();
        this.feData = parcel.readString();
        this.detailLynxUrl = parcel.readString();
        this.isCartoon = parcel.readInt();
        this.articleExtra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ArticleInfoStruct)) {
            return false;
        }
        ArticleInfoStruct articleInfoStruct = (ArticleInfoStruct) obj;
        if (unknownFields().equals(articleInfoStruct.unknownFields()) && Internal.equals(this.articleContent, articleInfoStruct.articleContent) && Internal.equals(this.articleId, articleInfoStruct.articleId) && Internal.equals(Boolean.valueOf(this.hasMore), Boolean.valueOf(articleInfoStruct.hasMore)) && Internal.equals(Integer.valueOf(this.articleType), Integer.valueOf(articleInfoStruct.articleType)) && Internal.equals(this.containerLynxUrl, articleInfoStruct.containerLynxUrl) && Internal.equals(Long.valueOf(this.readTime), Long.valueOf(articleInfoStruct.readTime)) && Internal.equals(this.articleTitle, articleInfoStruct.articleTitle) && Internal.equals(this.feData, articleInfoStruct.feData) && Internal.equals(this.detailLynxUrl, articleInfoStruct.detailLynxUrl) && Internal.equals(Integer.valueOf(this.isCartoon), Integer.valueOf(articleInfoStruct.isCartoon)) && Internal.equals(this.articleExtra, articleInfoStruct.articleExtra)) {
            return true;
        }
        return false;
    }

    public ArticleInfoStruct(String str, String str2, Boolean bool, Integer num, String str3, Long l, String str4, String str5, String str6, Integer num2, String str7) {
        this(str, str2, bool, num, str3, l, str4, str5, str6, num2, str7, ByteString.EMPTY);
    }

    public ArticleInfoStruct(String str, String str2, Boolean bool, Integer num, String str3, Long l, String str4, String str5, String str6, Integer num2, String str7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.articleContent = str;
        this.articleId = str2;
        this.hasMore = bool.booleanValue();
        this.articleType = num.intValue();
        this.containerLynxUrl = str3;
        this.readTime = l.longValue();
        this.articleTitle = str4;
        this.feData = str5;
        this.detailLynxUrl = str6;
        this.isCartoon = num2.intValue();
        this.articleExtra = str7;
    }
}
