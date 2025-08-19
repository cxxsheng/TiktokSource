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
public final class LifeEvaluationImageInfo extends Message<LifeEvaluationImageInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("evaluation_level")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 1)
    public UrlModel evaluationLevel;

    @SerializedName("evaluation_prefix")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String evaluationPrefix;

    @SerializedName("order_desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String orderDesc;
    public static final Parcelable.Creator<LifeEvaluationImageInfo> CREATOR = new C445510HSg(LifeEvaluationImageInfo.class);
    public static final ProtoAdapter<LifeEvaluationImageInfo> ADAPTER = new ProtoAdapter_LifeEvaluationImageInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.evaluationLevel, i);
        parcel.writeString(this.evaluationPrefix);
        parcel.writeString(this.orderDesc);
    }

    public static final class ProtoAdapter_LifeEvaluationImageInfo extends ProtoAdapter<LifeEvaluationImageInfo> {
        public ProtoAdapter_LifeEvaluationImageInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, LifeEvaluationImageInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LifeEvaluationImageInfo lifeEvaluationImageInfo) {
            int iEncodedSizeWithTag = UrlModel.ADAPTER.encodedSizeWithTag(1, lifeEvaluationImageInfo.evaluationLevel);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, lifeEvaluationImageInfo.evaluationPrefix) + protoAdapter.encodedSizeWithTag(3, lifeEvaluationImageInfo.orderDesc) + lifeEvaluationImageInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LifeEvaluationImageInfo decode(ProtoReader protoReader) {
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
                                builder.order_desc(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.evaluation_prefix(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.evaluation_level(UrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LifeEvaluationImageInfo lifeEvaluationImageInfo) {
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 1, lifeEvaluationImageInfo.evaluationLevel);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, lifeEvaluationImageInfo.evaluationPrefix);
            protoAdapter.encodeWithTag(protoWriter, 3, lifeEvaluationImageInfo.orderDesc);
            protoWriter.writeBytes(lifeEvaluationImageInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<LifeEvaluationImageInfo, Builder> {
        public UrlModel evaluation_level;
        public String evaluation_prefix;
        public String order_desc;

        @Override // com.squareup.wire.Message.Builder
        public LifeEvaluationImageInfo build() {
            return new LifeEvaluationImageInfo(this.evaluation_level, this.evaluation_prefix, this.order_desc, buildUnknownFields());
        }

        public Builder evaluation_level(UrlModel urlModel) {
            this.evaluation_level = urlModel;
            return this;
        }

        public Builder evaluation_prefix(String str) {
            this.evaluation_prefix = str;
            return this;
        }

        public Builder order_desc(String str) {
            this.order_desc = str;
            return this;
        }
    }

    public LifeEvaluationImageInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.evaluation_level = this.evaluationLevel;
        builder.evaluation_prefix = this.evaluationPrefix;
        builder.order_desc = this.orderDesc;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.evaluationLevel, this.evaluationPrefix, this.orderDesc);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.evaluationLevel != null) {
            sb.append(", evaluation_level=");
            sb.append(this.evaluationLevel);
        }
        if (this.evaluationPrefix != null) {
            sb.append(", evaluation_prefix=");
            sb.append(this.evaluationPrefix);
        }
        if (this.orderDesc != null) {
            sb.append(", order_desc=");
            sb.append(this.orderDesc);
        }
        sb.replace(0, 2, "LifeEvaluationImageInfo{");
        sb.append('}');
        return sb.toString();
    }

    public LifeEvaluationImageInfo(Parcel parcel) {
        super(parcel);
        this.evaluationLevel = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.evaluationPrefix = parcel.readString();
        this.orderDesc = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LifeEvaluationImageInfo)) {
            return false;
        }
        LifeEvaluationImageInfo lifeEvaluationImageInfo = (LifeEvaluationImageInfo) obj;
        if (unknownFields().equals(lifeEvaluationImageInfo.unknownFields()) && Internal.equals(this.evaluationLevel, lifeEvaluationImageInfo.evaluationLevel) && Internal.equals(this.evaluationPrefix, lifeEvaluationImageInfo.evaluationPrefix) && Internal.equals(this.orderDesc, lifeEvaluationImageInfo.orderDesc)) {
            return true;
        }
        return false;
    }

    public LifeEvaluationImageInfo(UrlModel urlModel, String str, String str2) {
        this(urlModel, str, str2, ByteString.EMPTY);
    }

    public LifeEvaluationImageInfo(UrlModel urlModel, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.evaluationLevel = urlModel;
        this.evaluationPrefix = str;
        this.orderDesc = str2;
    }
}
