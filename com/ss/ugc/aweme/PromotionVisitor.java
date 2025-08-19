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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class PromotionVisitor extends Message<PromotionVisitor, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("avatar")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<UrlModel> avatar;

    @SerializedName("count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long count;
    public static final Parcelable.Creator<PromotionVisitor> CREATOR = new C445510HSg(PromotionVisitor.class);
    public static final ProtoAdapter<PromotionVisitor> ADAPTER = new ProtoAdapter_PromotionVisitor();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.avatar);
        parcel.writeLong(this.count);
    }

    public static final class ProtoAdapter_PromotionVisitor extends ProtoAdapter<PromotionVisitor> {
        public ProtoAdapter_PromotionVisitor() {
            super(FieldEncoding.LENGTH_DELIMITED, PromotionVisitor.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PromotionVisitor promotionVisitor) {
            return UrlModel.ADAPTER.asRepeated().encodedSizeWithTag(1, promotionVisitor.avatar) + ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(promotionVisitor.count)) + promotionVisitor.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PromotionVisitor decode(ProtoReader protoReader) {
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
                            builder.count(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.avatar.add(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PromotionVisitor promotionVisitor) {
            UrlModel.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, promotionVisitor.avatar);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(promotionVisitor.count));
            protoWriter.writeBytes(promotionVisitor.unknownFields());
        }
    }

    public PromotionVisitor() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PromotionVisitor, Builder> {
        public List<UrlModel> avatar = Internal.newMutableList();
        public long count;

        @Override // com.squareup.wire.Message.Builder
        public PromotionVisitor build() {
            return new PromotionVisitor(this.avatar, Long.valueOf(this.count), buildUnknownFields());
        }

        public Builder avatar(List<UrlModel> list) {
            Internal.checkElementsNotNull(list);
            this.avatar = list;
            return this;
        }

        public Builder count(Long l) {
            if (l == null) {
                return this;
            }
            this.count = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.avatar = Internal.copyOf("avatar", this.avatar);
        builder.count = this.count;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.avatar, Long.valueOf(this.count));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<UrlModel> list = this.avatar;
        if (list != null && !list.isEmpty()) {
            sb.append(", avatar=");
            sb.append(this.avatar);
        }
        sb.append(", count=");
        sb.append(this.count);
        sb.replace(0, 2, "PromotionVisitor{");
        sb.append('}');
        return sb.toString();
    }

    public PromotionVisitor(Parcel parcel) {
        super(parcel);
        this.avatar = parcel.createTypedArrayList(UrlModel.CREATOR);
        this.count = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PromotionVisitor)) {
            return false;
        }
        PromotionVisitor promotionVisitor = (PromotionVisitor) obj;
        if (unknownFields().equals(promotionVisitor.unknownFields()) && Internal.equals(this.avatar, promotionVisitor.avatar) && Internal.equals(Long.valueOf(this.count), Long.valueOf(promotionVisitor.count))) {
            return true;
        }
        return false;
    }

    public PromotionVisitor(List<UrlModel> list, Long l) {
        this(list, l, ByteString.EMPTY);
    }

    public PromotionVisitor(List<UrlModel> list, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.avatar = Internal.immutableCopyOf("avatar", list);
        this.count = l.longValue();
    }
}
