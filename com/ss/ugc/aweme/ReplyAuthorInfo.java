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
public final class ReplyAuthorInfo extends Message<ReplyAuthorInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("avatar")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel avatar;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long id;

    @SerializedName("item_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long itemId;
    public static final Parcelable.Creator<ReplyAuthorInfo> CREATOR = new C445510HSg(ReplyAuthorInfo.class);
    public static final ProtoAdapter<ReplyAuthorInfo> ADAPTER = new ProtoAdapter_ReplyAuthorInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.id);
        parcel.writeLong(this.itemId);
        parcel.writeParcelable(this.avatar, i);
    }

    public static final class ProtoAdapter_ReplyAuthorInfo extends ProtoAdapter<ReplyAuthorInfo> {
        public ProtoAdapter_ReplyAuthorInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ReplyAuthorInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ReplyAuthorInfo replyAuthorInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, Long.valueOf(replyAuthorInfo.id)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(replyAuthorInfo.itemId)) + UrlModel.ADAPTER.encodedSizeWithTag(3, replyAuthorInfo.avatar) + replyAuthorInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReplyAuthorInfo decode(ProtoReader protoReader) {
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
                                builder.avatar(UrlModel.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.item_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ReplyAuthorInfo replyAuthorInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(replyAuthorInfo.id));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(replyAuthorInfo.itemId));
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, replyAuthorInfo.avatar);
            protoWriter.writeBytes(replyAuthorInfo.unknownFields());
        }
    }

    public ReplyAuthorInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ReplyAuthorInfo, Builder> {
        public UrlModel avatar;
        public long id;
        public long item_id;

        @Override // com.squareup.wire.Message.Builder
        public ReplyAuthorInfo build() {
            return new ReplyAuthorInfo(Long.valueOf(this.id), Long.valueOf(this.item_id), this.avatar, buildUnknownFields());
        }

        public Builder avatar(UrlModel urlModel) {
            this.avatar = urlModel;
            return this;
        }

        public Builder id(Long l) {
            if (l == null) {
                return this;
            }
            this.id = l.longValue();
            return this;
        }

        public Builder item_id(Long l) {
            if (l == null) {
                return this;
            }
            this.item_id = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.item_id = this.itemId;
        builder.avatar = this.avatar;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.id), Long.valueOf(this.itemId), this.avatar);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", item_id=");
        sb.append(this.itemId);
        if (this.avatar != null) {
            sb.append(", avatar=");
            sb.append(this.avatar);
        }
        sb.replace(0, 2, "ReplyAuthorInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ReplyAuthorInfo(Parcel parcel) {
        super(parcel);
        this.id = parcel.readLong();
        this.itemId = parcel.readLong();
        this.avatar = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReplyAuthorInfo)) {
            return false;
        }
        ReplyAuthorInfo replyAuthorInfo = (ReplyAuthorInfo) obj;
        if (unknownFields().equals(replyAuthorInfo.unknownFields()) && Internal.equals(Long.valueOf(this.id), Long.valueOf(replyAuthorInfo.id)) && Internal.equals(Long.valueOf(this.itemId), Long.valueOf(replyAuthorInfo.itemId)) && Internal.equals(this.avatar, replyAuthorInfo.avatar)) {
            return true;
        }
        return false;
    }

    public ReplyAuthorInfo(Long l, Long l2, UrlModel urlModel) {
        this(l, l2, urlModel, ByteString.EMPTY);
    }

    public ReplyAuthorInfo(Long l, Long l2, UrlModel urlModel, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = l.longValue();
        this.itemId = l2.longValue();
        this.avatar = urlModel;
    }
}
