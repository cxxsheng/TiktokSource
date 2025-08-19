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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class RelatedSearchBarStruct extends Message<RelatedSearchBarStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("guide_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String guideText;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel icon;

    @SerializedName("jump_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int jumpType;

    @SerializedName("query_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String queryId;

    @SerializedName("query_word")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String queryWord;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String schema;
    public static final Parcelable.Creator<RelatedSearchBarStruct> CREATOR = new C445510HSg(RelatedSearchBarStruct.class);
    public static final ProtoAdapter<RelatedSearchBarStruct> ADAPTER = new ProtoAdapter_RelatedSearchBarStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.guideText);
        parcel.writeString(this.queryWord);
        parcel.writeInt(this.jumpType);
        parcel.writeString(this.schema);
        parcel.writeString(this.queryId);
    }

    public static final class ProtoAdapter_RelatedSearchBarStruct extends ProtoAdapter<RelatedSearchBarStruct> {
        public ProtoAdapter_RelatedSearchBarStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RelatedSearchBarStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RelatedSearchBarStruct relatedSearchBarStruct) {
            int iEncodedSizeWithTag = UrlModel.ADAPTER.encodedSizeWithTag(1, relatedSearchBarStruct.icon);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, relatedSearchBarStruct.guideText) + protoAdapter.encodedSizeWithTag(3, relatedSearchBarStruct.queryWord) + ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(relatedSearchBarStruct.jumpType)) + protoAdapter.encodedSizeWithTag(5, relatedSearchBarStruct.schema) + protoAdapter.encodedSizeWithTag(6, relatedSearchBarStruct.queryId) + relatedSearchBarStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RelatedSearchBarStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.guide_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.query_word(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.jump_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.query_id(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, RelatedSearchBarStruct relatedSearchBarStruct) {
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, relatedSearchBarStruct.icon);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, relatedSearchBarStruct.guideText);
            protoAdapter.encodeWithTag(protoWriter, 3, relatedSearchBarStruct.queryWord);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(relatedSearchBarStruct.jumpType));
            protoAdapter.encodeWithTag(protoWriter, 5, relatedSearchBarStruct.schema);
            protoAdapter.encodeWithTag(protoWriter, 6, relatedSearchBarStruct.queryId);
            protoWriter.writeBytes(relatedSearchBarStruct.unknownFields());
        }
    }

    public RelatedSearchBarStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RelatedSearchBarStruct, Builder> {
        public String guide_text;
        public UrlModel icon;
        public int jump_type;
        public String query_id;
        public String query_word;
        public String schema;

        @Override // com.squareup.wire.Message.Builder
        public RelatedSearchBarStruct build() {
            return new RelatedSearchBarStruct(this.icon, this.guide_text, this.query_word, Integer.valueOf(this.jump_type), this.schema, this.query_id, buildUnknownFields());
        }

        public Builder guide_text(String str) {
            this.guide_text = str;
            return this;
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder query_id(String str) {
            this.query_id = str;
            return this;
        }

        public Builder query_word(String str) {
            this.query_word = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder jump_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.jump_type = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.icon, this.guideText, this.queryWord, Integer.valueOf(this.jumpType), this.schema, this.queryId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.icon = this.icon;
        builder.guide_text = this.guideText;
        builder.query_word = this.queryWord;
        builder.jump_type = this.jumpType;
        builder.schema = this.schema;
        builder.query_id = this.queryId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.guideText != null) {
            sb.append(", guide_text=");
            sb.append(this.guideText);
        }
        if (this.queryWord != null) {
            sb.append(", query_word=");
            sb.append(this.queryWord);
        }
        sb.append(", jump_type=");
        sb.append(this.jumpType);
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.queryId != null) {
            sb.append(", query_id=");
            sb.append(this.queryId);
        }
        sb.replace(0, 2, "RelatedSearchBarStruct{");
        sb.append('}');
        return sb.toString();
    }

    public RelatedSearchBarStruct(Parcel parcel) {
        super(parcel);
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.guideText = parcel.readString();
        this.queryWord = parcel.readString();
        this.jumpType = parcel.readInt();
        this.schema = parcel.readString();
        this.queryId = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RelatedSearchBarStruct)) {
            return false;
        }
        RelatedSearchBarStruct relatedSearchBarStruct = (RelatedSearchBarStruct) obj;
        if (unknownFields().equals(relatedSearchBarStruct.unknownFields()) && Internal.equals(this.icon, relatedSearchBarStruct.icon) && Internal.equals(this.guideText, relatedSearchBarStruct.guideText) && Internal.equals(this.queryWord, relatedSearchBarStruct.queryWord) && Internal.equals(Integer.valueOf(this.jumpType), Integer.valueOf(relatedSearchBarStruct.jumpType)) && Internal.equals(this.schema, relatedSearchBarStruct.schema) && Internal.equals(this.queryId, relatedSearchBarStruct.queryId)) {
            return true;
        }
        return false;
    }

    public RelatedSearchBarStruct(UrlModel urlModel, String str, String str2, Integer num, String str3, String str4) {
        this(urlModel, str, str2, num, str3, str4, ByteString.EMPTY);
    }

    public RelatedSearchBarStruct(UrlModel urlModel, String str, String str2, Integer num, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon = urlModel;
        this.guideText = str;
        this.queryWord = str2;
        this.jumpType = num.intValue();
        this.schema = str3;
        this.queryId = str4;
    }
}
