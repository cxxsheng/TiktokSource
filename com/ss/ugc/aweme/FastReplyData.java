package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class FastReplyData extends Message<FastReplyData, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("business_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int businessType;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    @WireField(adapter = "com.ss.ugc.aweme.FastReplyComment#ADAPTER", tag = 3)
    public FastReplyComment comment;

    @SerializedName("user")
    @WireField(adapter = "com.ss.android.ugc.aweme.feed.model.RelationLabelUser#ADAPTER", tag = 2)
    public RelationLabelUser user;
    public static final Parcelable.Creator<FastReplyData> CREATOR = new C445510HSg(FastReplyData.class);
    public static final ProtoAdapter<FastReplyData> ADAPTER = new ProtoAdapter_FastReplyData();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.businessType);
        parcel.writeParcelable(this.user, i);
        parcel.writeParcelable(this.comment, i);
    }

    public static final class ProtoAdapter_FastReplyData extends ProtoAdapter<FastReplyData> {
        public ProtoAdapter_FastReplyData() {
            super(FieldEncoding.LENGTH_DELIMITED, FastReplyData.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FastReplyData fastReplyData) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(fastReplyData.businessType)) + RelationLabelUser.ADAPTER.encodedSizeWithTag(2, fastReplyData.user) + FastReplyComment.ADAPTER.encodedSizeWithTag(3, fastReplyData.comment) + fastReplyData.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FastReplyData decode(ProtoReader protoReader) {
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
                                builder.comment(FastReplyComment.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.user(RelationLabelUser.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.business_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FastReplyData fastReplyData) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(fastReplyData.businessType));
            RelationLabelUser.ADAPTER.encodeWithTag(protoWriter, 2, fastReplyData.user);
            FastReplyComment.ADAPTER.encodeWithTag(protoWriter, 3, fastReplyData.comment);
            protoWriter.writeBytes(fastReplyData.unknownFields());
        }
    }

    public FastReplyData() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FastReplyData, Builder> {
        public int business_type;
        public FastReplyComment comment;
        public RelationLabelUser user;

        @Override // com.squareup.wire.Message.Builder
        public FastReplyData build() {
            return new FastReplyData(Integer.valueOf(this.business_type), this.user, this.comment, buildUnknownFields());
        }

        public Builder comment(FastReplyComment fastReplyComment) {
            this.comment = fastReplyComment;
            return this;
        }

        public Builder user(RelationLabelUser relationLabelUser) {
            this.user = relationLabelUser;
            return this;
        }

        public Builder business_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.business_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.business_type = this.businessType;
        builder.user = this.user;
        builder.comment = this.comment;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.businessType), this.user, this.comment);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", business_type=");
        sb.append(this.businessType);
        if (this.user != null) {
            sb.append(", user=");
            sb.append(this.user);
        }
        if (this.comment != null) {
            sb.append(", comment=");
            sb.append(this.comment);
        }
        sb.replace(0, 2, "FastReplyData{");
        sb.append('}');
        return sb.toString();
    }

    public FastReplyData(Parcel parcel) {
        super(parcel);
        this.businessType = parcel.readInt();
        this.user = (RelationLabelUser) parcel.readParcelable(RelationLabelUser.class.getClassLoader());
        this.comment = (FastReplyComment) parcel.readParcelable(FastReplyComment.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FastReplyData)) {
            return false;
        }
        FastReplyData fastReplyData = (FastReplyData) obj;
        if (unknownFields().equals(fastReplyData.unknownFields()) && Internal.equals(Integer.valueOf(this.businessType), Integer.valueOf(fastReplyData.businessType)) && Internal.equals(this.user, fastReplyData.user) && Internal.equals(this.comment, fastReplyData.comment)) {
            return true;
        }
        return false;
    }

    public FastReplyData(Integer num, RelationLabelUser relationLabelUser, FastReplyComment fastReplyComment) {
        this(num, relationLabelUser, fastReplyComment, ByteString.EMPTY);
    }

    public FastReplyData(Integer num, RelationLabelUser relationLabelUser, FastReplyComment fastReplyComment, ByteString byteString) {
        super(ADAPTER, byteString);
        this.businessType = num.intValue();
        this.user = relationLabelUser;
        this.comment = fastReplyComment;
    }
}
