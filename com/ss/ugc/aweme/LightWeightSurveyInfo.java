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

/* loaded from: classes49.dex */
public final class LightWeightSurveyInfo extends Message<LightWeightSurveyInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("client_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String clientData;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String extra;

    @SerializedName("fe_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String feData;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String schema;

    @SerializedName("setting_key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String settingKey;
    public static final Parcelable.Creator<LightWeightSurveyInfo> CREATOR = new C445510HSg(LightWeightSurveyInfo.class);
    public static final ProtoAdapter<LightWeightSurveyInfo> ADAPTER = new ProtoAdapter_LightWeightSurveyInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.settingKey);
        parcel.writeString(this.schema);
        parcel.writeString(this.feData);
        parcel.writeString(this.clientData);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_LightWeightSurveyInfo extends ProtoAdapter<LightWeightSurveyInfo> {
        public ProtoAdapter_LightWeightSurveyInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, LightWeightSurveyInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LightWeightSurveyInfo lightWeightSurveyInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, lightWeightSurveyInfo.settingKey) + protoAdapter.encodedSizeWithTag(2, lightWeightSurveyInfo.schema) + protoAdapter.encodedSizeWithTag(3, lightWeightSurveyInfo.feData) + protoAdapter.encodedSizeWithTag(4, lightWeightSurveyInfo.clientData) + protoAdapter.encodedSizeWithTag(5, lightWeightSurveyInfo.extra) + lightWeightSurveyInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LightWeightSurveyInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.extra(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.client_data(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.fe_data(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.setting_key(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LightWeightSurveyInfo lightWeightSurveyInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, lightWeightSurveyInfo.settingKey);
            protoAdapter.encodeWithTag(protoWriter, 2, lightWeightSurveyInfo.schema);
            protoAdapter.encodeWithTag(protoWriter, 3, lightWeightSurveyInfo.feData);
            protoAdapter.encodeWithTag(protoWriter, 4, lightWeightSurveyInfo.clientData);
            protoAdapter.encodeWithTag(protoWriter, 5, lightWeightSurveyInfo.extra);
            protoWriter.writeBytes(lightWeightSurveyInfo.unknownFields());
        }
    }

    public LightWeightSurveyInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LightWeightSurveyInfo, Builder> {
        public String client_data;
        public String extra;
        public String fe_data;
        public String schema;
        public String setting_key;

        @Override // com.squareup.wire.Message.Builder
        public LightWeightSurveyInfo build() {
            return new LightWeightSurveyInfo(this.setting_key, this.schema, this.fe_data, this.client_data, this.extra, buildUnknownFields());
        }

        public Builder client_data(String str) {
            this.client_data = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder fe_data(String str) {
            this.fe_data = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder setting_key(String str) {
            this.setting_key = str;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.settingKey, this.schema, this.feData, this.clientData, this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.setting_key = this.settingKey;
        builder.schema = this.schema;
        builder.fe_data = this.feData;
        builder.client_data = this.clientData;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.settingKey != null) {
            sb.append(", setting_key=");
            sb.append(this.settingKey);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.feData != null) {
            sb.append(", fe_data=");
            sb.append(this.feData);
        }
        if (this.clientData != null) {
            sb.append(", client_data=");
            sb.append(this.clientData);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "LightWeightSurveyInfo{");
        sb.append('}');
        return sb.toString();
    }

    public LightWeightSurveyInfo(Parcel parcel) {
        super(parcel);
        this.settingKey = parcel.readString();
        this.schema = parcel.readString();
        this.feData = parcel.readString();
        this.clientData = parcel.readString();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LightWeightSurveyInfo)) {
            return false;
        }
        LightWeightSurveyInfo lightWeightSurveyInfo = (LightWeightSurveyInfo) obj;
        if (unknownFields().equals(lightWeightSurveyInfo.unknownFields()) && Internal.equals(this.settingKey, lightWeightSurveyInfo.settingKey) && Internal.equals(this.schema, lightWeightSurveyInfo.schema) && Internal.equals(this.feData, lightWeightSurveyInfo.feData) && Internal.equals(this.clientData, lightWeightSurveyInfo.clientData) && Internal.equals(this.extra, lightWeightSurveyInfo.extra)) {
            return true;
        }
        return false;
    }

    public LightWeightSurveyInfo(String str, String str2, String str3, String str4, String str5) {
        this(str, str2, str3, str4, str5, ByteString.EMPTY);
    }

    public LightWeightSurveyInfo(String str, String str2, String str3, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.settingKey = str;
        this.schema = str2;
        this.feData = str3;
        this.clientData = str4;
        this.extra = str5;
    }
}
