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
public final class LVideoInfo extends Message<LVideoInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("auth_token")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String authToken;

    @SerializedName("business_token")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String businessToken;

    @SerializedName("play_auth_token")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String playAuthToken;

    @SerializedName("vid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String vid;
    public static final Parcelable.Creator<LVideoInfo> CREATOR = new C445510HSg(LVideoInfo.class);
    public static final ProtoAdapter<LVideoInfo> ADAPTER = new ProtoAdapter_LVideoInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.vid);
        parcel.writeString(this.businessToken);
        parcel.writeString(this.authToken);
        parcel.writeString(this.playAuthToken);
    }

    public static final class ProtoAdapter_LVideoInfo extends ProtoAdapter<LVideoInfo> {
        public ProtoAdapter_LVideoInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, LVideoInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LVideoInfo lVideoInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, lVideoInfo.vid) + protoAdapter.encodedSizeWithTag(2, lVideoInfo.businessToken) + protoAdapter.encodedSizeWithTag(3, lVideoInfo.authToken) + protoAdapter.encodedSizeWithTag(4, lVideoInfo.playAuthToken) + lVideoInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LVideoInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.play_auth_token(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.auth_token(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.business_token(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.vid(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LVideoInfo lVideoInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, lVideoInfo.vid);
            protoAdapter.encodeWithTag(protoWriter, 2, lVideoInfo.businessToken);
            protoAdapter.encodeWithTag(protoWriter, 3, lVideoInfo.authToken);
            protoAdapter.encodeWithTag(protoWriter, 4, lVideoInfo.playAuthToken);
            protoWriter.writeBytes(lVideoInfo.unknownFields());
        }
    }

    public LVideoInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LVideoInfo, Builder> {
        public String auth_token;
        public String business_token;
        public String play_auth_token;
        public String vid;

        @Override // com.squareup.wire.Message.Builder
        public LVideoInfo build() {
            return new LVideoInfo(this.vid, this.business_token, this.auth_token, this.play_auth_token, buildUnknownFields());
        }

        public Builder auth_token(String str) {
            this.auth_token = str;
            return this;
        }

        public Builder business_token(String str) {
            this.business_token = str;
            return this;
        }

        public Builder play_auth_token(String str) {
            this.play_auth_token = str;
            return this;
        }

        public Builder vid(String str) {
            this.vid = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.vid = this.vid;
        builder.business_token = this.businessToken;
        builder.auth_token = this.authToken;
        builder.play_auth_token = this.playAuthToken;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.vid, this.businessToken, this.authToken, this.playAuthToken);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.vid != null) {
            sb.append(", vid=");
            sb.append(this.vid);
        }
        if (this.businessToken != null) {
            sb.append(", business_token=");
            sb.append(this.businessToken);
        }
        if (this.authToken != null) {
            sb.append(", auth_token=");
            sb.append(this.authToken);
        }
        if (this.playAuthToken != null) {
            sb.append(", play_auth_token=");
            sb.append(this.playAuthToken);
        }
        sb.replace(0, 2, "LVideoInfo{");
        sb.append('}');
        return sb.toString();
    }

    public LVideoInfo(Parcel parcel) {
        super(parcel);
        this.vid = parcel.readString();
        this.businessToken = parcel.readString();
        this.authToken = parcel.readString();
        this.playAuthToken = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LVideoInfo)) {
            return false;
        }
        LVideoInfo lVideoInfo = (LVideoInfo) obj;
        if (unknownFields().equals(lVideoInfo.unknownFields()) && Internal.equals(this.vid, lVideoInfo.vid) && Internal.equals(this.businessToken, lVideoInfo.businessToken) && Internal.equals(this.authToken, lVideoInfo.authToken) && Internal.equals(this.playAuthToken, lVideoInfo.playAuthToken)) {
            return true;
        }
        return false;
    }

    public LVideoInfo(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, ByteString.EMPTY);
    }

    public LVideoInfo(String str, String str2, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.vid = str;
        this.businessToken = str2;
        this.authToken = str3;
        this.playAuthToken = str4;
    }
}
