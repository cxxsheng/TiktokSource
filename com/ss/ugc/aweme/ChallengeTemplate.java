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
public final class ChallengeTemplate extends Message<ChallengeTemplate, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("template_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String templateId;

    @SerializedName("template_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long templateType;
    public static final Parcelable.Creator<ChallengeTemplate> CREATOR = new C445510HSg(ChallengeTemplate.class);
    public static final ProtoAdapter<ChallengeTemplate> ADAPTER = new ProtoAdapter_ChallengeTemplate();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.templateId);
        parcel.writeLong(this.templateType);
    }

    public static final class ProtoAdapter_ChallengeTemplate extends ProtoAdapter<ChallengeTemplate> {
        public ProtoAdapter_ChallengeTemplate() {
            super(FieldEncoding.LENGTH_DELIMITED, ChallengeTemplate.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ChallengeTemplate challengeTemplate) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, challengeTemplate.templateId) + ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(challengeTemplate.templateType)) + challengeTemplate.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ChallengeTemplate decode(ProtoReader protoReader) {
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
                            builder.template_type(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.template_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ChallengeTemplate challengeTemplate) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, challengeTemplate.templateId);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(challengeTemplate.templateType));
            protoWriter.writeBytes(challengeTemplate.unknownFields());
        }
    }

    public ChallengeTemplate() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ChallengeTemplate, Builder> {
        public String template_id;
        public long template_type;

        @Override // com.squareup.wire.Message.Builder
        public ChallengeTemplate build() {
            return new ChallengeTemplate(this.template_id, Long.valueOf(this.template_type), buildUnknownFields());
        }

        public Builder template_id(String str) {
            this.template_id = str;
            return this;
        }

        public Builder template_type(Long l) {
            if (l == null) {
                return this;
            }
            this.template_type = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.template_id = this.templateId;
        builder.template_type = this.templateType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.templateId, Long.valueOf(this.templateType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.templateId != null) {
            sb.append(", template_id=");
            sb.append(this.templateId);
        }
        sb.append(", template_type=");
        sb.append(this.templateType);
        sb.replace(0, 2, "ChallengeTemplate{");
        sb.append('}');
        return sb.toString();
    }

    public ChallengeTemplate(Parcel parcel) {
        super(parcel);
        this.templateId = parcel.readString();
        this.templateType = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChallengeTemplate)) {
            return false;
        }
        ChallengeTemplate challengeTemplate = (ChallengeTemplate) obj;
        if (unknownFields().equals(challengeTemplate.unknownFields()) && Internal.equals(this.templateId, challengeTemplate.templateId) && Internal.equals(Long.valueOf(this.templateType), Long.valueOf(challengeTemplate.templateType))) {
            return true;
        }
        return false;
    }

    public ChallengeTemplate(String str, Long l) {
        this(str, l, ByteString.EMPTY);
    }

    public ChallengeTemplate(String str, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.templateId = str;
        this.templateType = l.longValue();
    }
}
