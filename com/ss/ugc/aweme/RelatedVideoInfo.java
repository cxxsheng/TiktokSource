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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class RelatedVideoInfo extends Message<RelatedVideoInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String extra;

    @SerializedName("related_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long relatedType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String title;
    public static final Parcelable.Creator<RelatedVideoInfo> CREATOR = new C445510HSg(RelatedVideoInfo.class);
    public static final ProtoAdapter<RelatedVideoInfo> ADAPTER = new ProtoAdapter_RelatedVideoInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.relatedType);
        parcel.writeString(this.extra);
        parcel.writeString(this.title);
    }

    public static final class ProtoAdapter_RelatedVideoInfo extends ProtoAdapter<RelatedVideoInfo> {
        public ProtoAdapter_RelatedVideoInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, RelatedVideoInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RelatedVideoInfo relatedVideoInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(relatedVideoInfo.relatedType));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, relatedVideoInfo.extra) + protoAdapter.encodedSizeWithTag(3, relatedVideoInfo.title) + relatedVideoInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RelatedVideoInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.title(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.related_type(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RelatedVideoInfo relatedVideoInfo) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(relatedVideoInfo.relatedType));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, relatedVideoInfo.extra);
            protoAdapter.encodeWithTag(protoWriter, 3, relatedVideoInfo.title);
            protoWriter.writeBytes(relatedVideoInfo.unknownFields());
        }
    }

    public RelatedVideoInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RelatedVideoInfo, Builder> {
        public String extra;
        public long related_type;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public RelatedVideoInfo build() {
            return new RelatedVideoInfo(Long.valueOf(this.related_type), this.extra, this.title, buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder related_type(Long l) {
            if (l == null) {
                return this;
            }
            this.related_type = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.related_type = this.relatedType;
        builder.extra = this.extra;
        builder.title = this.title;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.relatedType), this.extra, this.title);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", related_type=");
        sb.append(this.relatedType);
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        sb.replace(0, 2, "RelatedVideoInfo{");
        sb.append('}');
        return sb.toString();
    }

    public RelatedVideoInfo(Parcel parcel) {
        super(parcel);
        this.relatedType = parcel.readLong();
        this.extra = parcel.readString();
        this.title = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RelatedVideoInfo)) {
            return false;
        }
        RelatedVideoInfo relatedVideoInfo = (RelatedVideoInfo) obj;
        if (unknownFields().equals(relatedVideoInfo.unknownFields()) && Internal.equals(Long.valueOf(this.relatedType), Long.valueOf(relatedVideoInfo.relatedType)) && Internal.equals(this.extra, relatedVideoInfo.extra) && Internal.equals(this.title, relatedVideoInfo.title)) {
            return true;
        }
        return false;
    }

    public RelatedVideoInfo(Long l, String str, String str2) {
        this(l, str, str2, ByteString.EMPTY);
    }

    public RelatedVideoInfo(Long l, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.relatedType = l.longValue();
        this.extra = str;
        this.title = str2;
    }
}
