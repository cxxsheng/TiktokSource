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
public final class FeedCardGaiYaInfo extends Message<FeedCardGaiYaInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("gaiya_project_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long gaiyaProjectId;

    @SerializedName("gaiya_start_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long gaiyaStartTime;

    @SerializedName("gaiya_token")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String gaiyaToken;
    public static final Parcelable.Creator<FeedCardGaiYaInfo> CREATOR = new C445510HSg(FeedCardGaiYaInfo.class);
    public static final ProtoAdapter<FeedCardGaiYaInfo> ADAPTER = new ProtoAdapter_FeedCardGaiYaInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.gaiyaToken);
        parcel.writeLong(this.gaiyaStartTime);
        parcel.writeLong(this.gaiyaProjectId);
    }

    public static final class ProtoAdapter_FeedCardGaiYaInfo extends ProtoAdapter<FeedCardGaiYaInfo> {
        public ProtoAdapter_FeedCardGaiYaInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardGaiYaInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardGaiYaInfo feedCardGaiYaInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, feedCardGaiYaInfo.gaiyaToken);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Long.valueOf(feedCardGaiYaInfo.gaiyaStartTime)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(feedCardGaiYaInfo.gaiyaProjectId)) + feedCardGaiYaInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardGaiYaInfo decode(ProtoReader protoReader) {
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
                                builder.gaiya_project_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.gaiya_start_time(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.gaiya_token(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedCardGaiYaInfo feedCardGaiYaInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, feedCardGaiYaInfo.gaiyaToken);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(feedCardGaiYaInfo.gaiyaStartTime));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(feedCardGaiYaInfo.gaiyaProjectId));
            protoWriter.writeBytes(feedCardGaiYaInfo.unknownFields());
        }
    }

    public FeedCardGaiYaInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardGaiYaInfo, Builder> {
        public long gaiya_project_id;
        public long gaiya_start_time;
        public String gaiya_token;

        @Override // com.squareup.wire.Message.Builder
        public FeedCardGaiYaInfo build() {
            return new FeedCardGaiYaInfo(this.gaiya_token, Long.valueOf(this.gaiya_start_time), Long.valueOf(this.gaiya_project_id), buildUnknownFields());
        }

        public Builder gaiya_token(String str) {
            this.gaiya_token = str;
            return this;
        }

        public Builder gaiya_project_id(Long l) {
            if (l == null) {
                return this;
            }
            this.gaiya_project_id = l.longValue();
            return this;
        }

        public Builder gaiya_start_time(Long l) {
            if (l == null) {
                return this;
            }
            this.gaiya_start_time = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.gaiya_token = this.gaiyaToken;
        builder.gaiya_start_time = this.gaiyaStartTime;
        builder.gaiya_project_id = this.gaiyaProjectId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.gaiyaToken, Long.valueOf(this.gaiyaStartTime), Long.valueOf(this.gaiyaProjectId));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.gaiyaToken != null) {
            sb.append(", gaiya_token=");
            sb.append(this.gaiyaToken);
        }
        sb.append(", gaiya_start_time=");
        sb.append(this.gaiyaStartTime);
        sb.append(", gaiya_project_id=");
        sb.append(this.gaiyaProjectId);
        sb.replace(0, 2, "FeedCardGaiYaInfo{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardGaiYaInfo(Parcel parcel) {
        super(parcel);
        this.gaiyaToken = parcel.readString();
        this.gaiyaStartTime = parcel.readLong();
        this.gaiyaProjectId = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardGaiYaInfo)) {
            return false;
        }
        FeedCardGaiYaInfo feedCardGaiYaInfo = (FeedCardGaiYaInfo) obj;
        if (unknownFields().equals(feedCardGaiYaInfo.unknownFields()) && Internal.equals(this.gaiyaToken, feedCardGaiYaInfo.gaiyaToken) && Internal.equals(Long.valueOf(this.gaiyaStartTime), Long.valueOf(feedCardGaiYaInfo.gaiyaStartTime)) && Internal.equals(Long.valueOf(this.gaiyaProjectId), Long.valueOf(feedCardGaiYaInfo.gaiyaProjectId))) {
            return true;
        }
        return false;
    }

    public FeedCardGaiYaInfo(String str, Long l, Long l2) {
        this(str, l, l2, ByteString.EMPTY);
    }

    public FeedCardGaiYaInfo(String str, Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.gaiyaToken = str;
        this.gaiyaStartTime = l.longValue();
        this.gaiyaProjectId = l2.longValue();
    }
}
