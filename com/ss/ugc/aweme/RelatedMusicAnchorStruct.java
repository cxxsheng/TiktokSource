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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class RelatedMusicAnchorStruct extends Message<RelatedMusicAnchorStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String extra;

    @SerializedName("image_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel imageUrl;

    @SerializedName("priority")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long priority;

    @SerializedName("schema_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String schemaUrl;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String type;
    public static final Parcelable.Creator<RelatedMusicAnchorStruct> CREATOR = new C445510HSg(RelatedMusicAnchorStruct.class);
    public static final ProtoAdapter<RelatedMusicAnchorStruct> ADAPTER = new ProtoAdapter_RelatedMusicAnchorStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.type);
        parcel.writeString(this.schemaUrl);
        parcel.writeParcelable(this.imageUrl, i);
        parcel.writeLong(this.priority);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_RelatedMusicAnchorStruct extends ProtoAdapter<RelatedMusicAnchorStruct> {
        public ProtoAdapter_RelatedMusicAnchorStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RelatedMusicAnchorStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RelatedMusicAnchorStruct relatedMusicAnchorStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, relatedMusicAnchorStruct.type) + protoAdapter.encodedSizeWithTag(2, relatedMusicAnchorStruct.schemaUrl) + UrlModel.ADAPTER.encodedSizeWithTag(3, relatedMusicAnchorStruct.imageUrl) + ProtoAdapter.INT64.encodedSizeWithTag(4, Long.valueOf(relatedMusicAnchorStruct.priority)) + protoAdapter.encodedSizeWithTag(5, relatedMusicAnchorStruct.extra) + relatedMusicAnchorStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RelatedMusicAnchorStruct decode(ProtoReader protoReader) {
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
                                        builder.extra(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.priority(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.image_url(UrlModel.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.schema_url(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.type(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RelatedMusicAnchorStruct relatedMusicAnchorStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, relatedMusicAnchorStruct.type);
            protoAdapter.encodeWithTag(protoWriter, 2, relatedMusicAnchorStruct.schemaUrl);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, relatedMusicAnchorStruct.imageUrl);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, Long.valueOf(relatedMusicAnchorStruct.priority));
            protoAdapter.encodeWithTag(protoWriter, 5, relatedMusicAnchorStruct.extra);
            protoWriter.writeBytes(relatedMusicAnchorStruct.unknownFields());
        }
    }

    public RelatedMusicAnchorStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RelatedMusicAnchorStruct, Builder> {
        public String extra;
        public UrlModel image_url;
        public long priority;
        public String schema_url;
        public String type;

        @Override // com.squareup.wire.Message.Builder
        public RelatedMusicAnchorStruct build() {
            return new RelatedMusicAnchorStruct(this.type, this.schema_url, this.image_url, Long.valueOf(this.priority), this.extra, buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder image_url(UrlModel urlModel) {
            this.image_url = urlModel;
            return this;
        }

        public Builder schema_url(String str) {
            this.schema_url = str;
            return this;
        }

        public Builder type(String str) {
            this.type = str;
            return this;
        }

        public Builder priority(Long l) {
            if (l == null) {
                return this;
            }
            this.priority = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.type, this.schemaUrl, this.imageUrl, Long.valueOf(this.priority), this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.schema_url = this.schemaUrl;
        builder.image_url = this.imageUrl;
        builder.priority = this.priority;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.type != null) {
            sb.append(", type=");
            sb.append(this.type);
        }
        if (this.schemaUrl != null) {
            sb.append(", schema_url=");
            sb.append(this.schemaUrl);
        }
        if (this.imageUrl != null) {
            sb.append(", image_url=");
            sb.append(this.imageUrl);
        }
        sb.append(", priority=");
        sb.append(this.priority);
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "RelatedMusicAnchorStruct{");
        sb.append('}');
        return sb.toString();
    }

    public RelatedMusicAnchorStruct(Parcel parcel) {
        super(parcel);
        this.type = parcel.readString();
        this.schemaUrl = parcel.readString();
        this.imageUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.priority = parcel.readLong();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RelatedMusicAnchorStruct)) {
            return false;
        }
        RelatedMusicAnchorStruct relatedMusicAnchorStruct = (RelatedMusicAnchorStruct) obj;
        if (unknownFields().equals(relatedMusicAnchorStruct.unknownFields()) && Internal.equals(this.type, relatedMusicAnchorStruct.type) && Internal.equals(this.schemaUrl, relatedMusicAnchorStruct.schemaUrl) && Internal.equals(this.imageUrl, relatedMusicAnchorStruct.imageUrl) && Internal.equals(Long.valueOf(this.priority), Long.valueOf(relatedMusicAnchorStruct.priority)) && Internal.equals(this.extra, relatedMusicAnchorStruct.extra)) {
            return true;
        }
        return false;
    }

    public RelatedMusicAnchorStruct(String str, String str2, UrlModel urlModel, Long l, String str3) {
        this(str, str2, urlModel, l, str3, ByteString.EMPTY);
    }

    public RelatedMusicAnchorStruct(String str, String str2, UrlModel urlModel, Long l, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.schemaUrl = str2;
        this.imageUrl = urlModel;
        this.priority = l.longValue();
        this.extra = str3;
    }
}
