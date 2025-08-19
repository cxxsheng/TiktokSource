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
public final class UniversalFeedPopSurveyInfo extends Message<UniversalFeedPopSurveyInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String extra;

    @SerializedName("fe_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String feData;

    @SerializedName("pop_up_max_progress")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int popUpMaxProgress;

    @SerializedName("pop_up_min_progress")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int popUpMinProgress;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String schema;

    @SerializedName("setting_key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String settingKey;
    public static final Parcelable.Creator<UniversalFeedPopSurveyInfo> CREATOR = new C445510HSg(UniversalFeedPopSurveyInfo.class);
    public static final ProtoAdapter<UniversalFeedPopSurveyInfo> ADAPTER = new ProtoAdapter_UniversalFeedPopSurveyInfo();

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
        parcel.writeString(this.extra);
        parcel.writeInt(this.popUpMinProgress);
        parcel.writeInt(this.popUpMaxProgress);
    }

    public static final class ProtoAdapter_UniversalFeedPopSurveyInfo extends ProtoAdapter<UniversalFeedPopSurveyInfo> {
        public ProtoAdapter_UniversalFeedPopSurveyInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, UniversalFeedPopSurveyInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UniversalFeedPopSurveyInfo universalFeedPopSurveyInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, universalFeedPopSurveyInfo.settingKey) + protoAdapter.encodedSizeWithTag(2, universalFeedPopSurveyInfo.schema) + protoAdapter.encodedSizeWithTag(3, universalFeedPopSurveyInfo.feData) + protoAdapter.encodedSizeWithTag(4, universalFeedPopSurveyInfo.extra);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(5, Integer.valueOf(universalFeedPopSurveyInfo.popUpMinProgress)) + protoAdapter2.encodedSizeWithTag(6, Integer.valueOf(universalFeedPopSurveyInfo.popUpMaxProgress)) + universalFeedPopSurveyInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UniversalFeedPopSurveyInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.setting_key(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.fe_data(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.pop_up_min_progress(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.pop_up_max_progress(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, UniversalFeedPopSurveyInfo universalFeedPopSurveyInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, universalFeedPopSurveyInfo.settingKey);
            protoAdapter.encodeWithTag(protoWriter, 2, universalFeedPopSurveyInfo.schema);
            protoAdapter.encodeWithTag(protoWriter, 3, universalFeedPopSurveyInfo.feData);
            protoAdapter.encodeWithTag(protoWriter, 4, universalFeedPopSurveyInfo.extra);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 5, Integer.valueOf(universalFeedPopSurveyInfo.popUpMinProgress));
            protoAdapter2.encodeWithTag(protoWriter, 6, Integer.valueOf(universalFeedPopSurveyInfo.popUpMaxProgress));
            protoWriter.writeBytes(universalFeedPopSurveyInfo.unknownFields());
        }
    }

    public UniversalFeedPopSurveyInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<UniversalFeedPopSurveyInfo, Builder> {
        public String extra;
        public String fe_data;
        public int pop_up_max_progress;
        public int pop_up_min_progress;
        public String schema;
        public String setting_key;

        @Override // com.squareup.wire.Message.Builder
        public UniversalFeedPopSurveyInfo build() {
            return new UniversalFeedPopSurveyInfo(this.setting_key, this.schema, this.fe_data, this.extra, Integer.valueOf(this.pop_up_min_progress), Integer.valueOf(this.pop_up_max_progress), buildUnknownFields());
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

        public Builder pop_up_max_progress(Integer num) {
            if (num == null) {
                return this;
            }
            this.pop_up_max_progress = num.intValue();
            return this;
        }

        public Builder pop_up_min_progress(Integer num) {
            if (num == null) {
                return this;
            }
            this.pop_up_min_progress = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.settingKey, this.schema, this.feData, this.extra, Integer.valueOf(this.popUpMinProgress), Integer.valueOf(this.popUpMaxProgress));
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
        builder.extra = this.extra;
        builder.pop_up_min_progress = this.popUpMinProgress;
        builder.pop_up_max_progress = this.popUpMaxProgress;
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
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.append(", pop_up_min_progress=");
        sb.append(this.popUpMinProgress);
        sb.append(", pop_up_max_progress=");
        sb.append(this.popUpMaxProgress);
        sb.replace(0, 2, "UniversalFeedPopSurveyInfo{");
        sb.append('}');
        return sb.toString();
    }

    public UniversalFeedPopSurveyInfo(Parcel parcel) {
        super(parcel);
        this.settingKey = parcel.readString();
        this.schema = parcel.readString();
        this.feData = parcel.readString();
        this.extra = parcel.readString();
        this.popUpMinProgress = parcel.readInt();
        this.popUpMaxProgress = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UniversalFeedPopSurveyInfo)) {
            return false;
        }
        UniversalFeedPopSurveyInfo universalFeedPopSurveyInfo = (UniversalFeedPopSurveyInfo) obj;
        if (unknownFields().equals(universalFeedPopSurveyInfo.unknownFields()) && Internal.equals(this.settingKey, universalFeedPopSurveyInfo.settingKey) && Internal.equals(this.schema, universalFeedPopSurveyInfo.schema) && Internal.equals(this.feData, universalFeedPopSurveyInfo.feData) && Internal.equals(this.extra, universalFeedPopSurveyInfo.extra) && Internal.equals(Integer.valueOf(this.popUpMinProgress), Integer.valueOf(universalFeedPopSurveyInfo.popUpMinProgress)) && Internal.equals(Integer.valueOf(this.popUpMaxProgress), Integer.valueOf(universalFeedPopSurveyInfo.popUpMaxProgress))) {
            return true;
        }
        return false;
    }

    public UniversalFeedPopSurveyInfo(String str, String str2, String str3, String str4, Integer num, Integer num2) {
        this(str, str2, str3, str4, num, num2, ByteString.EMPTY);
    }

    public UniversalFeedPopSurveyInfo(String str, String str2, String str3, String str4, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.settingKey = str;
        this.schema = str2;
        this.feData = str3;
        this.extra = str4;
        this.popUpMinProgress = num.intValue();
        this.popUpMaxProgress = num2.intValue();
    }
}
