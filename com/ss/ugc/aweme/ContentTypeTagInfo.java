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

/* loaded from: classes37.dex */
public final class ContentTypeTagInfo extends Message<ContentTypeTagInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("tag_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long tagId;

    @SerializedName("tag_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String tagName;
    public static final Parcelable.Creator<ContentTypeTagInfo> CREATOR = new C445510HSg(ContentTypeTagInfo.class);
    public static final ProtoAdapter<ContentTypeTagInfo> ADAPTER = new ProtoAdapter_ContentTypeTagInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.tagId);
        parcel.writeString(this.tagName);
    }

    public static final class ProtoAdapter_ContentTypeTagInfo extends ProtoAdapter<ContentTypeTagInfo> {
        public ProtoAdapter_ContentTypeTagInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ContentTypeTagInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ContentTypeTagInfo contentTypeTagInfo) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(contentTypeTagInfo.tagId)) + ProtoAdapter.STRING.encodedSizeWithTag(2, contentTypeTagInfo.tagName) + contentTypeTagInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ContentTypeTagInfo decode(ProtoReader protoReader) {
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
                            builder.tag_name(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.tag_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ContentTypeTagInfo contentTypeTagInfo) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(contentTypeTagInfo.tagId));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, contentTypeTagInfo.tagName);
            protoWriter.writeBytes(contentTypeTagInfo.unknownFields());
        }
    }

    public ContentTypeTagInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ContentTypeTagInfo, Builder> {
        public long tag_id;
        public String tag_name;

        @Override // com.squareup.wire.Message.Builder
        public ContentTypeTagInfo build() {
            return new ContentTypeTagInfo(Long.valueOf(this.tag_id), this.tag_name, buildUnknownFields());
        }

        public Builder tag_name(String str) {
            this.tag_name = str;
            return this;
        }

        public Builder tag_id(Long l) {
            if (l == null) {
                return this;
            }
            this.tag_id = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tag_id = this.tagId;
        builder.tag_name = this.tagName;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.tagId), this.tagName);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", tag_id=");
        sb.append(this.tagId);
        if (this.tagName != null) {
            sb.append(", tag_name=");
            sb.append(this.tagName);
        }
        sb.replace(0, 2, "ContentTypeTagInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ContentTypeTagInfo(Parcel parcel) {
        super(parcel);
        this.tagId = parcel.readLong();
        this.tagName = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContentTypeTagInfo)) {
            return false;
        }
        ContentTypeTagInfo contentTypeTagInfo = (ContentTypeTagInfo) obj;
        if (unknownFields().equals(contentTypeTagInfo.unknownFields()) && Internal.equals(Long.valueOf(this.tagId), Long.valueOf(contentTypeTagInfo.tagId)) && Internal.equals(this.tagName, contentTypeTagInfo.tagName)) {
            return true;
        }
        return false;
    }

    public ContentTypeTagInfo(Long l, String str) {
        this(l, str, ByteString.EMPTY);
    }

    public ContentTypeTagInfo(Long l, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tagId = l.longValue();
        this.tagName = str;
    }
}
