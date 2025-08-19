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
public final class StarAtlasLiveInfoForBarStruct extends Message<StarAtlasLiveInfoForBarStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("live_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String liveData;

    @SerializedName("live_desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String liveDesc;

    @SerializedName("sec_uid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 4)
    public String secUid;

    @SerializedName("user_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public String userId;
    public static final Parcelable.Creator<StarAtlasLiveInfoForBarStruct> CREATOR = new C445510HSg(StarAtlasLiveInfoForBarStruct.class);
    public static final ProtoAdapter<StarAtlasLiveInfoForBarStruct> ADAPTER = new ProtoAdapter_StarAtlasLiveInfoForBarStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.liveDesc);
        parcel.writeString(this.liveData);
        parcel.writeString(this.userId);
        parcel.writeString(this.secUid);
    }

    public static final class ProtoAdapter_StarAtlasLiveInfoForBarStruct extends ProtoAdapter<StarAtlasLiveInfoForBarStruct> {
        public ProtoAdapter_StarAtlasLiveInfoForBarStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, StarAtlasLiveInfoForBarStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(StarAtlasLiveInfoForBarStruct starAtlasLiveInfoForBarStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, starAtlasLiveInfoForBarStruct.liveDesc) + protoAdapter.encodedSizeWithTag(2, starAtlasLiveInfoForBarStruct.liveData) + protoAdapter.encodedSizeWithTag(3, starAtlasLiveInfoForBarStruct.userId) + protoAdapter.encodedSizeWithTag(4, starAtlasLiveInfoForBarStruct.secUid) + starAtlasLiveInfoForBarStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public StarAtlasLiveInfoForBarStruct decode(ProtoReader protoReader) {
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
                                    builder.sec_uid(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.user_id(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.live_data(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.live_desc(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, StarAtlasLiveInfoForBarStruct starAtlasLiveInfoForBarStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, starAtlasLiveInfoForBarStruct.liveDesc);
            protoAdapter.encodeWithTag(protoWriter, 2, starAtlasLiveInfoForBarStruct.liveData);
            protoAdapter.encodeWithTag(protoWriter, 3, starAtlasLiveInfoForBarStruct.userId);
            protoAdapter.encodeWithTag(protoWriter, 4, starAtlasLiveInfoForBarStruct.secUid);
            protoWriter.writeBytes(starAtlasLiveInfoForBarStruct.unknownFields());
        }
    }

    public StarAtlasLiveInfoForBarStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<StarAtlasLiveInfoForBarStruct, Builder> {
        public String live_data;
        public String live_desc;
        public String sec_uid;
        public String user_id;

        @Override // com.squareup.wire.Message.Builder
        public StarAtlasLiveInfoForBarStruct build() {
            return new StarAtlasLiveInfoForBarStruct(this.live_desc, this.live_data, this.user_id, this.sec_uid, buildUnknownFields());
        }

        public Builder live_data(String str) {
            this.live_data = str;
            return this;
        }

        public Builder live_desc(String str) {
            this.live_desc = str;
            return this;
        }

        public Builder sec_uid(String str) {
            this.sec_uid = str;
            return this;
        }

        public Builder user_id(String str) {
            this.user_id = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.live_desc = this.liveDesc;
        builder.live_data = this.liveData;
        builder.user_id = this.userId;
        builder.sec_uid = this.secUid;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.liveDesc, this.liveData, this.userId, this.secUid);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.liveDesc != null) {
            sb.append(", live_desc=");
            sb.append(this.liveDesc);
        }
        if (this.liveData != null) {
            sb.append(", live_data=");
            sb.append(this.liveData);
        }
        if (this.userId != null) {
            sb.append(", user_id=");
            sb.append(this.userId);
        }
        if (this.secUid != null) {
            sb.append(", sec_uid=");
            sb.append(this.secUid);
        }
        sb.replace(0, 2, "StarAtlasLiveInfoForBarStruct{");
        sb.append('}');
        return sb.toString();
    }

    public StarAtlasLiveInfoForBarStruct(Parcel parcel) {
        super(parcel);
        this.liveDesc = parcel.readString();
        this.liveData = parcel.readString();
        this.userId = parcel.readString();
        this.secUid = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StarAtlasLiveInfoForBarStruct)) {
            return false;
        }
        StarAtlasLiveInfoForBarStruct starAtlasLiveInfoForBarStruct = (StarAtlasLiveInfoForBarStruct) obj;
        if (unknownFields().equals(starAtlasLiveInfoForBarStruct.unknownFields()) && Internal.equals(this.liveDesc, starAtlasLiveInfoForBarStruct.liveDesc) && Internal.equals(this.liveData, starAtlasLiveInfoForBarStruct.liveData) && Internal.equals(this.userId, starAtlasLiveInfoForBarStruct.userId) && Internal.equals(this.secUid, starAtlasLiveInfoForBarStruct.secUid)) {
            return true;
        }
        return false;
    }

    public StarAtlasLiveInfoForBarStruct(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, ByteString.EMPTY);
    }

    public StarAtlasLiveInfoForBarStruct(String str, String str2, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.liveDesc = str;
        this.liveData = str2;
        this.userId = str3;
        this.secUid = str4;
    }
}
