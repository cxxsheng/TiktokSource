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
public final class LVideoHighLight extends Message<LVideoHighLight, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("auth_token")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String authToken;

    @SerializedName("end_time_msec")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long endTimeMsec;

    @SerializedName("highlight_episode_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String highlightEpisodeId;

    @SerializedName("highlight_item_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String highlightItemId;

    @SerializedName("highlight_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String highlightTitle;

    @SerializedName("start_time_msec")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long startTimeMsec;
    public static final Parcelable.Creator<LVideoHighLight> CREATOR = new C445510HSg(LVideoHighLight.class);
    public static final ProtoAdapter<LVideoHighLight> ADAPTER = new ProtoAdapter_LVideoHighLight();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.highlightEpisodeId);
        parcel.writeLong(this.startTimeMsec);
        parcel.writeLong(this.endTimeMsec);
        parcel.writeString(this.highlightItemId);
        parcel.writeString(this.authToken);
        parcel.writeString(this.highlightTitle);
    }

    public static final class ProtoAdapter_LVideoHighLight extends ProtoAdapter<LVideoHighLight> {
        public ProtoAdapter_LVideoHighLight() {
            super(FieldEncoding.LENGTH_DELIMITED, LVideoHighLight.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LVideoHighLight lVideoHighLight) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, lVideoHighLight.highlightEpisodeId);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Long.valueOf(lVideoHighLight.startTimeMsec)) + protoAdapter2.encodedSizeWithTag(3, Long.valueOf(lVideoHighLight.endTimeMsec)) + protoAdapter.encodedSizeWithTag(4, lVideoHighLight.highlightItemId) + protoAdapter.encodedSizeWithTag(5, lVideoHighLight.authToken) + protoAdapter.encodedSizeWithTag(6, lVideoHighLight.highlightTitle) + lVideoHighLight.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LVideoHighLight decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.highlight_episode_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.start_time_msec(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.end_time_msec(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.highlight_item_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.auth_token(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.highlight_title(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, LVideoHighLight lVideoHighLight) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, lVideoHighLight.highlightEpisodeId);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, Long.valueOf(lVideoHighLight.startTimeMsec));
            protoAdapter2.encodeWithTag(protoWriter, 3, Long.valueOf(lVideoHighLight.endTimeMsec));
            protoAdapter.encodeWithTag(protoWriter, 4, lVideoHighLight.highlightItemId);
            protoAdapter.encodeWithTag(protoWriter, 5, lVideoHighLight.authToken);
            protoAdapter.encodeWithTag(protoWriter, 6, lVideoHighLight.highlightTitle);
            protoWriter.writeBytes(lVideoHighLight.unknownFields());
        }
    }

    public LVideoHighLight() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LVideoHighLight, Builder> {
        public String auth_token;
        public long end_time_msec;
        public String highlight_episode_id;
        public String highlight_item_id;
        public String highlight_title;
        public long start_time_msec;

        @Override // com.squareup.wire.Message.Builder
        public LVideoHighLight build() {
            return new LVideoHighLight(this.highlight_episode_id, Long.valueOf(this.start_time_msec), Long.valueOf(this.end_time_msec), this.highlight_item_id, this.auth_token, this.highlight_title, buildUnknownFields());
        }

        public Builder auth_token(String str) {
            this.auth_token = str;
            return this;
        }

        public Builder highlight_episode_id(String str) {
            this.highlight_episode_id = str;
            return this;
        }

        public Builder highlight_item_id(String str) {
            this.highlight_item_id = str;
            return this;
        }

        public Builder highlight_title(String str) {
            this.highlight_title = str;
            return this;
        }

        public Builder end_time_msec(Long l) {
            if (l == null) {
                return this;
            }
            this.end_time_msec = l.longValue();
            return this;
        }

        public Builder start_time_msec(Long l) {
            if (l == null) {
                return this;
            }
            this.start_time_msec = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.highlightEpisodeId, Long.valueOf(this.startTimeMsec), Long.valueOf(this.endTimeMsec), this.highlightItemId, this.authToken, this.highlightTitle);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.highlight_episode_id = this.highlightEpisodeId;
        builder.start_time_msec = this.startTimeMsec;
        builder.end_time_msec = this.endTimeMsec;
        builder.highlight_item_id = this.highlightItemId;
        builder.auth_token = this.authToken;
        builder.highlight_title = this.highlightTitle;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.highlightEpisodeId != null) {
            sb.append(", highlight_episode_id=");
            sb.append(this.highlightEpisodeId);
        }
        sb.append(", start_time_msec=");
        sb.append(this.startTimeMsec);
        sb.append(", end_time_msec=");
        sb.append(this.endTimeMsec);
        if (this.highlightItemId != null) {
            sb.append(", highlight_item_id=");
            sb.append(this.highlightItemId);
        }
        if (this.authToken != null) {
            sb.append(", auth_token=");
            sb.append(this.authToken);
        }
        if (this.highlightTitle != null) {
            sb.append(", highlight_title=");
            sb.append(this.highlightTitle);
        }
        sb.replace(0, 2, "LVideoHighLight{");
        sb.append('}');
        return sb.toString();
    }

    public LVideoHighLight(Parcel parcel) {
        super(parcel);
        this.highlightEpisodeId = parcel.readString();
        this.startTimeMsec = parcel.readLong();
        this.endTimeMsec = parcel.readLong();
        this.highlightItemId = parcel.readString();
        this.authToken = parcel.readString();
        this.highlightTitle = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LVideoHighLight)) {
            return false;
        }
        LVideoHighLight lVideoHighLight = (LVideoHighLight) obj;
        if (unknownFields().equals(lVideoHighLight.unknownFields()) && Internal.equals(this.highlightEpisodeId, lVideoHighLight.highlightEpisodeId) && Internal.equals(Long.valueOf(this.startTimeMsec), Long.valueOf(lVideoHighLight.startTimeMsec)) && Internal.equals(Long.valueOf(this.endTimeMsec), Long.valueOf(lVideoHighLight.endTimeMsec)) && Internal.equals(this.highlightItemId, lVideoHighLight.highlightItemId) && Internal.equals(this.authToken, lVideoHighLight.authToken) && Internal.equals(this.highlightTitle, lVideoHighLight.highlightTitle)) {
            return true;
        }
        return false;
    }

    public LVideoHighLight(String str, Long l, Long l2, String str2, String str3, String str4) {
        this(str, l, l2, str2, str3, str4, ByteString.EMPTY);
    }

    public LVideoHighLight(String str, Long l, Long l2, String str2, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.highlightEpisodeId = str;
        this.startTimeMsec = l.longValue();
        this.endTimeMsec = l2.longValue();
        this.highlightItemId = str2;
        this.authToken = str3;
        this.highlightTitle = str4;
    }
}
