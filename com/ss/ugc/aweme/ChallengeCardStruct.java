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
import com.xiaomi.mipush.sdk.MiPushMessage;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ChallengeCardStruct extends Message<ChallengeCardStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("challenge_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public Long challengeId;

    @SerializedName("cover")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", label = WireField.Label.REQUIRED, tag = 2)
    public UrlModel cover;

    @SerializedName(MiPushMessage.KEY_DESC)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String description;

    @SerializedName("location_index")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public Long locationIndex;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String schema;

    @SerializedName("sticker_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String stickerId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String title;
    public static final Parcelable.Creator<ChallengeCardStruct> CREATOR = new C445510HSg(ChallengeCardStruct.class);
    public static final ProtoAdapter<ChallengeCardStruct> ADAPTER = new ProtoAdapter_ChallengeCardStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeParcelable(this.cover, i);
        parcel.writeString(this.description);
        parcel.writeString(this.schema);
        if (this.locationIndex == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.locationIndex.longValue());
        }
        if (this.challengeId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.challengeId.longValue());
        }
        parcel.writeString(this.stickerId);
    }

    public static final class ProtoAdapter_ChallengeCardStruct extends ProtoAdapter<ChallengeCardStruct> {
        public ProtoAdapter_ChallengeCardStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ChallengeCardStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ChallengeCardStruct challengeCardStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, challengeCardStruct.title) + UrlModel.ADAPTER.encodedSizeWithTag(2, challengeCardStruct.cover) + protoAdapter.encodedSizeWithTag(3, challengeCardStruct.description) + protoAdapter.encodedSizeWithTag(4, challengeCardStruct.schema);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(5, challengeCardStruct.locationIndex) + protoAdapter2.encodedSizeWithTag(6, challengeCardStruct.challengeId) + protoAdapter.encodedSizeWithTag(7, challengeCardStruct.stickerId) + challengeCardStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ChallengeCardStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.cover(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.description(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.location_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.challenge_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.sticker_id(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ChallengeCardStruct challengeCardStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, challengeCardStruct.title);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, challengeCardStruct.cover);
            protoAdapter.encodeWithTag(protoWriter, 3, challengeCardStruct.description);
            protoAdapter.encodeWithTag(protoWriter, 4, challengeCardStruct.schema);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 5, challengeCardStruct.locationIndex);
            protoAdapter2.encodeWithTag(protoWriter, 6, challengeCardStruct.challengeId);
            protoAdapter.encodeWithTag(protoWriter, 7, challengeCardStruct.stickerId);
            protoWriter.writeBytes(challengeCardStruct.unknownFields());
        }
    }

    public ChallengeCardStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ChallengeCardStruct, Builder> {
        public Long challenge_id;
        public UrlModel cover;
        public String description;
        public Long location_index;
        public String schema;
        public String sticker_id;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public ChallengeCardStruct build() {
            UrlModel urlModel = this.cover;
            if (urlModel != null) {
                return new ChallengeCardStruct(this.title, this.cover, this.description, this.schema, this.location_index, this.challenge_id, this.sticker_id, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(urlModel, "cover");
        }

        public Builder challenge_id(Long l) {
            this.challenge_id = l;
            return this;
        }

        public Builder cover(UrlModel urlModel) {
            this.cover = urlModel;
            return this;
        }

        public Builder description(String str) {
            this.description = str;
            return this;
        }

        public Builder location_index(Long l) {
            this.location_index = l;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder sticker_id(String str) {
            this.sticker_id = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.cover = this.cover;
        builder.description = this.description;
        builder.schema = this.schema;
        builder.location_index = this.locationIndex;
        builder.challenge_id = this.challengeId;
        builder.sticker_id = this.stickerId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode6 = unknownFields().hashCode() * 37;
            String str = this.title;
            int iHashCode7 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode8 = (((iHashCode6 + iHashCode) * 37) + this.cover.hashCode()) * 37;
            String str2 = this.description;
            if (str2 != null) {
                iHashCode2 = str2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i2 = (iHashCode8 + iHashCode2) * 37;
            String str3 = this.schema;
            if (str3 != null) {
                iHashCode3 = str3.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (i2 + iHashCode3) * 37;
            Long l = this.locationIndex;
            if (l != null) {
                iHashCode4 = l.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            Long l2 = this.challengeId;
            if (l2 != null) {
                iHashCode5 = l2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i5 = (i4 + iHashCode5) * 37;
            String str4 = this.stickerId;
            if (str4 != null) {
                iHashCode7 = str4.hashCode();
            }
            int i6 = i5 + iHashCode7;
            this.hashCode = i6;
            return i6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        sb.append(", cover=");
        sb.append(this.cover);
        if (this.description != null) {
            sb.append(", description=");
            sb.append(this.description);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.locationIndex != null) {
            sb.append(", location_index=");
            sb.append(this.locationIndex);
        }
        if (this.challengeId != null) {
            sb.append(", challenge_id=");
            sb.append(this.challengeId);
        }
        if (this.stickerId != null) {
            sb.append(", sticker_id=");
            sb.append(this.stickerId);
        }
        sb.replace(0, 2, "ChallengeCardStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ChallengeCardStruct(Parcel parcel) {
        super(parcel);
        this.title = parcel.readString();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.description = parcel.readString();
        this.schema = parcel.readString();
        if (parcel.readByte() == 0) {
            this.locationIndex = null;
        } else {
            this.locationIndex = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.challengeId = null;
        } else {
            this.challengeId = Long.valueOf(parcel.readLong());
        }
        this.stickerId = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChallengeCardStruct)) {
            return false;
        }
        ChallengeCardStruct challengeCardStruct = (ChallengeCardStruct) obj;
        if (unknownFields().equals(challengeCardStruct.unknownFields()) && Internal.equals(this.title, challengeCardStruct.title) && this.cover.equals(challengeCardStruct.cover) && Internal.equals(this.description, challengeCardStruct.description) && Internal.equals(this.schema, challengeCardStruct.schema) && Internal.equals(this.locationIndex, challengeCardStruct.locationIndex) && Internal.equals(this.challengeId, challengeCardStruct.challengeId) && Internal.equals(this.stickerId, challengeCardStruct.stickerId)) {
            return true;
        }
        return false;
    }

    public ChallengeCardStruct(String str, UrlModel urlModel, String str2, String str3, Long l, Long l2, String str4) {
        this(str, urlModel, str2, str3, l, l2, str4, ByteString.EMPTY);
    }

    public ChallengeCardStruct(String str, UrlModel urlModel, String str2, String str3, Long l, Long l2, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.cover = urlModel;
        this.description = str2;
        this.schema = str3;
        this.locationIndex = l;
        this.challengeId = l2;
        this.stickerId = str4;
    }
}
