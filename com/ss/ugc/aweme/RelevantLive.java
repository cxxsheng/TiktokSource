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
public final class RelevantLive extends Message<RelevantLive, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String extra;

    @SerializedName("linkmic_ktv_song_author_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long linkmicKtvSongAuthorId;

    @SerializedName("linkmic_ktv_song_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long linkmicKtvSongId;

    @SerializedName("linkmic_ktv_song_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String linkmicKtvSongName;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String title;

    @SerializedName("video_relevant_category")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long videoRelevantCategory;
    public static final Parcelable.Creator<RelevantLive> CREATOR = new C445510HSg(RelevantLive.class);
    public static final ProtoAdapter<RelevantLive> ADAPTER = new ProtoAdapter_RelevantLive();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.videoRelevantCategory);
        parcel.writeString(this.title);
        parcel.writeLong(this.linkmicKtvSongAuthorId);
        parcel.writeLong(this.linkmicKtvSongId);
        parcel.writeString(this.linkmicKtvSongName);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_RelevantLive extends ProtoAdapter<RelevantLive> {
        public ProtoAdapter_RelevantLive() {
            super(FieldEncoding.LENGTH_DELIMITED, RelevantLive.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RelevantLive relevantLive) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Long.valueOf(relevantLive.videoRelevantCategory));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, relevantLive.title) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(relevantLive.linkmicKtvSongAuthorId)) + protoAdapter.encodedSizeWithTag(4, Long.valueOf(relevantLive.linkmicKtvSongId)) + protoAdapter2.encodedSizeWithTag(5, relevantLive.linkmicKtvSongName) + protoAdapter2.encodedSizeWithTag(6, relevantLive.extra) + relevantLive.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RelevantLive decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.video_relevant_category(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.linkmic_ktv_song_author_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.linkmic_ktv_song_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.linkmic_ktv_song_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, RelevantLive relevantLive) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(relevantLive.videoRelevantCategory));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, relevantLive.title);
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(relevantLive.linkmicKtvSongAuthorId));
            protoAdapter.encodeWithTag(protoWriter, 4, Long.valueOf(relevantLive.linkmicKtvSongId));
            protoAdapter2.encodeWithTag(protoWriter, 5, relevantLive.linkmicKtvSongName);
            protoAdapter2.encodeWithTag(protoWriter, 6, relevantLive.extra);
            protoWriter.writeBytes(relevantLive.unknownFields());
        }
    }

    public RelevantLive() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RelevantLive, Builder> {
        public String extra;
        public long linkmic_ktv_song_author_id;
        public long linkmic_ktv_song_id;
        public String linkmic_ktv_song_name;
        public String title;
        public long video_relevant_category;

        @Override // com.squareup.wire.Message.Builder
        public RelevantLive build() {
            return new RelevantLive(Long.valueOf(this.video_relevant_category), this.title, Long.valueOf(this.linkmic_ktv_song_author_id), Long.valueOf(this.linkmic_ktv_song_id), this.linkmic_ktv_song_name, this.extra, buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder linkmic_ktv_song_name(String str) {
            this.linkmic_ktv_song_name = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder linkmic_ktv_song_author_id(Long l) {
            if (l == null) {
                return this;
            }
            this.linkmic_ktv_song_author_id = l.longValue();
            return this;
        }

        public Builder linkmic_ktv_song_id(Long l) {
            if (l == null) {
                return this;
            }
            this.linkmic_ktv_song_id = l.longValue();
            return this;
        }

        public Builder video_relevant_category(Long l) {
            if (l == null) {
                return this;
            }
            this.video_relevant_category = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.video_relevant_category = this.videoRelevantCategory;
        builder.title = this.title;
        builder.linkmic_ktv_song_author_id = this.linkmicKtvSongAuthorId;
        builder.linkmic_ktv_song_id = this.linkmicKtvSongId;
        builder.linkmic_ktv_song_name = this.linkmicKtvSongName;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.videoRelevantCategory), this.title, Long.valueOf(this.linkmicKtvSongAuthorId), Long.valueOf(this.linkmicKtvSongId), this.linkmicKtvSongName, this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", video_relevant_category=");
        sb.append(this.videoRelevantCategory);
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        sb.append(", linkmic_ktv_song_author_id=");
        sb.append(this.linkmicKtvSongAuthorId);
        sb.append(", linkmic_ktv_song_id=");
        sb.append(this.linkmicKtvSongId);
        if (this.linkmicKtvSongName != null) {
            sb.append(", linkmic_ktv_song_name=");
            sb.append(this.linkmicKtvSongName);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "RelevantLive{");
        sb.append('}');
        return sb.toString();
    }

    public RelevantLive(Parcel parcel) {
        super(parcel);
        this.videoRelevantCategory = parcel.readLong();
        this.title = parcel.readString();
        this.linkmicKtvSongAuthorId = parcel.readLong();
        this.linkmicKtvSongId = parcel.readLong();
        this.linkmicKtvSongName = parcel.readString();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RelevantLive)) {
            return false;
        }
        RelevantLive relevantLive = (RelevantLive) obj;
        if (unknownFields().equals(relevantLive.unknownFields()) && Internal.equals(Long.valueOf(this.videoRelevantCategory), Long.valueOf(relevantLive.videoRelevantCategory)) && Internal.equals(this.title, relevantLive.title) && Internal.equals(Long.valueOf(this.linkmicKtvSongAuthorId), Long.valueOf(relevantLive.linkmicKtvSongAuthorId)) && Internal.equals(Long.valueOf(this.linkmicKtvSongId), Long.valueOf(relevantLive.linkmicKtvSongId)) && Internal.equals(this.linkmicKtvSongName, relevantLive.linkmicKtvSongName) && Internal.equals(this.extra, relevantLive.extra)) {
            return true;
        }
        return false;
    }

    public RelevantLive(Long l, String str, Long l2, Long l3, String str2, String str3) {
        this(l, str, l2, l3, str2, str3, ByteString.EMPTY);
    }

    public RelevantLive(Long l, String str, Long l2, Long l3, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.videoRelevantCategory = l.longValue();
        this.title = str;
        this.linkmicKtvSongAuthorId = l2.longValue();
        this.linkmicKtvSongId = l3.longValue();
        this.linkmicKtvSongName = str2;
        this.extra = str3;
    }
}
