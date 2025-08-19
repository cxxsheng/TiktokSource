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

/* loaded from: classes37.dex */
public final class EcoSystemSurveyInfo extends Message<EcoSystemSurveyInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String extra;

    @SerializedName("insert_tag_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String insertTagList;

    @SerializedName("sati_score")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String satiScore;
    public static final Parcelable.Creator<EcoSystemSurveyInfo> CREATOR = new C445510HSg(EcoSystemSurveyInfo.class);
    public static final ProtoAdapter<EcoSystemSurveyInfo> ADAPTER = new ProtoAdapter_EcoSystemSurveyInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.insertTagList);
        parcel.writeString(this.satiScore);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_EcoSystemSurveyInfo extends ProtoAdapter<EcoSystemSurveyInfo> {
        public ProtoAdapter_EcoSystemSurveyInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, EcoSystemSurveyInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EcoSystemSurveyInfo ecoSystemSurveyInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, ecoSystemSurveyInfo.insertTagList) + protoAdapter.encodedSizeWithTag(2, ecoSystemSurveyInfo.satiScore) + protoAdapter.encodedSizeWithTag(3, ecoSystemSurveyInfo.extra) + ecoSystemSurveyInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EcoSystemSurveyInfo decode(ProtoReader protoReader) {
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
                                builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.sati_score(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.insert_tag_list(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EcoSystemSurveyInfo ecoSystemSurveyInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, ecoSystemSurveyInfo.insertTagList);
            protoAdapter.encodeWithTag(protoWriter, 2, ecoSystemSurveyInfo.satiScore);
            protoAdapter.encodeWithTag(protoWriter, 3, ecoSystemSurveyInfo.extra);
            protoWriter.writeBytes(ecoSystemSurveyInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<EcoSystemSurveyInfo, Builder> {
        public String extra;
        public String insert_tag_list;
        public String sati_score;

        @Override // com.squareup.wire.Message.Builder
        public EcoSystemSurveyInfo build() {
            return new EcoSystemSurveyInfo(this.insert_tag_list, this.sati_score, this.extra, buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder insert_tag_list(String str) {
            this.insert_tag_list = str;
            return this;
        }

        public Builder sati_score(String str) {
            this.sati_score = str;
            return this;
        }
    }

    public EcoSystemSurveyInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.insert_tag_list = this.insertTagList;
        builder.sati_score = this.satiScore;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.insertTagList, this.satiScore, this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.insertTagList != null) {
            sb.append(", insert_tag_list=");
            sb.append(this.insertTagList);
        }
        if (this.satiScore != null) {
            sb.append(", sati_score=");
            sb.append(this.satiScore);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "EcoSystemSurveyInfo{");
        sb.append('}');
        return sb.toString();
    }

    public EcoSystemSurveyInfo(Parcel parcel) {
        super(parcel);
        this.insertTagList = parcel.readString();
        this.satiScore = parcel.readString();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EcoSystemSurveyInfo)) {
            return false;
        }
        EcoSystemSurveyInfo ecoSystemSurveyInfo = (EcoSystemSurveyInfo) obj;
        if (unknownFields().equals(ecoSystemSurveyInfo.unknownFields()) && Internal.equals(this.insertTagList, ecoSystemSurveyInfo.insertTagList) && Internal.equals(this.satiScore, ecoSystemSurveyInfo.satiScore) && Internal.equals(this.extra, ecoSystemSurveyInfo.extra)) {
            return true;
        }
        return false;
    }

    public EcoSystemSurveyInfo(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public EcoSystemSurveyInfo(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.insertTagList = str;
        this.satiScore = str2;
        this.extra = str3;
    }
}
