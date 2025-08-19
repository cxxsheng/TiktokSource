package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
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
public final class MusicPromoteCommentAnchorStruct extends Message<MusicPromoteCommentAnchorStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String comment;

    @SerializedName("meta_song_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long metaSongId;

    @SerializedName("music_promote_link_info")
    @WireField(adapter = "com.ss.ugc.aweme.MusicPromoteLinkInfoStruct#ADAPTER", tag = 4)
    public MusicPromoteLinkInfoStruct musicPromoteLinkInfo;

    @SerializedName("tag")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String tag;
    public static final Parcelable.Creator<MusicPromoteCommentAnchorStruct> CREATOR = new C445510HSg(MusicPromoteCommentAnchorStruct.class);
    public static final ProtoAdapter<MusicPromoteCommentAnchorStruct> ADAPTER = new ProtoAdapter_MusicPromoteCommentAnchorStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.tag);
        parcel.writeString(this.comment);
        parcel.writeLong(this.metaSongId);
        parcel.writeParcelable(this.musicPromoteLinkInfo, i);
    }

    public static final class ProtoAdapter_MusicPromoteCommentAnchorStruct extends ProtoAdapter<MusicPromoteCommentAnchorStruct> {
        public ProtoAdapter_MusicPromoteCommentAnchorStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, MusicPromoteCommentAnchorStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MusicPromoteCommentAnchorStruct musicPromoteCommentAnchorStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, musicPromoteCommentAnchorStruct.tag) + protoAdapter.encodedSizeWithTag(2, musicPromoteCommentAnchorStruct.comment) + ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(musicPromoteCommentAnchorStruct.metaSongId)) + MusicPromoteLinkInfoStruct.ADAPTER.encodedSizeWithTag(4, musicPromoteCommentAnchorStruct.musicPromoteLinkInfo) + musicPromoteCommentAnchorStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MusicPromoteCommentAnchorStruct decode(ProtoReader protoReader) {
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
                                    builder.music_promote_link_info(MusicPromoteLinkInfoStruct.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.meta_song_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.comment(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.tag(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MusicPromoteCommentAnchorStruct musicPromoteCommentAnchorStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, musicPromoteCommentAnchorStruct.tag);
            protoAdapter.encodeWithTag(protoWriter, 2, musicPromoteCommentAnchorStruct.comment);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(musicPromoteCommentAnchorStruct.metaSongId));
            MusicPromoteLinkInfoStruct.ADAPTER.encodeWithTag(protoWriter, 4, musicPromoteCommentAnchorStruct.musicPromoteLinkInfo);
            protoWriter.writeBytes(musicPromoteCommentAnchorStruct.unknownFields());
        }
    }

    public MusicPromoteCommentAnchorStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MusicPromoteCommentAnchorStruct, Builder> {
        public String comment;
        public long meta_song_id;
        public MusicPromoteLinkInfoStruct music_promote_link_info;
        public String tag;

        @Override // com.squareup.wire.Message.Builder
        public MusicPromoteCommentAnchorStruct build() {
            return new MusicPromoteCommentAnchorStruct(this.tag, this.comment, Long.valueOf(this.meta_song_id), this.music_promote_link_info, buildUnknownFields());
        }

        public Builder comment(String str) {
            this.comment = str;
            return this;
        }

        public Builder music_promote_link_info(MusicPromoteLinkInfoStruct musicPromoteLinkInfoStruct) {
            this.music_promote_link_info = musicPromoteLinkInfoStruct;
            return this;
        }

        public Builder tag(String str) {
            this.tag = str;
            return this;
        }

        public Builder meta_song_id(Long l) {
            if (l == null) {
                return this;
            }
            this.meta_song_id = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tag = this.tag;
        builder.comment = this.comment;
        builder.meta_song_id = this.metaSongId;
        builder.music_promote_link_info = this.musicPromoteLinkInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.tag, this.comment, Long.valueOf(this.metaSongId), this.musicPromoteLinkInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.tag != null) {
            sb.append(", tag=");
            sb.append(this.tag);
        }
        if (this.comment != null) {
            sb.append(", comment=");
            sb.append(this.comment);
        }
        sb.append(", meta_song_id=");
        sb.append(this.metaSongId);
        if (this.musicPromoteLinkInfo != null) {
            sb.append(", music_promote_link_info=");
            sb.append(this.musicPromoteLinkInfo);
        }
        sb.replace(0, 2, "MusicPromoteCommentAnchorStruct{");
        sb.append('}');
        return sb.toString();
    }

    public MusicPromoteCommentAnchorStruct(Parcel parcel) {
        super(parcel);
        this.tag = parcel.readString();
        this.comment = parcel.readString();
        this.metaSongId = parcel.readLong();
        this.musicPromoteLinkInfo = (MusicPromoteLinkInfoStruct) parcel.readParcelable(MusicPromoteLinkInfoStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MusicPromoteCommentAnchorStruct)) {
            return false;
        }
        MusicPromoteCommentAnchorStruct musicPromoteCommentAnchorStruct = (MusicPromoteCommentAnchorStruct) obj;
        if (unknownFields().equals(musicPromoteCommentAnchorStruct.unknownFields()) && Internal.equals(this.tag, musicPromoteCommentAnchorStruct.tag) && Internal.equals(this.comment, musicPromoteCommentAnchorStruct.comment) && Internal.equals(Long.valueOf(this.metaSongId), Long.valueOf(musicPromoteCommentAnchorStruct.metaSongId)) && Internal.equals(this.musicPromoteLinkInfo, musicPromoteCommentAnchorStruct.musicPromoteLinkInfo)) {
            return true;
        }
        return false;
    }

    public MusicPromoteCommentAnchorStruct(String str, String str2, Long l, MusicPromoteLinkInfoStruct musicPromoteLinkInfoStruct) {
        this(str, str2, l, musicPromoteLinkInfoStruct, ByteString.EMPTY);
    }

    public MusicPromoteCommentAnchorStruct(String str, String str2, Long l, MusicPromoteLinkInfoStruct musicPromoteLinkInfoStruct, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tag = str;
        this.comment = str2;
        this.metaSongId = l.longValue();
        this.musicPromoteLinkInfo = musicPromoteLinkInfoStruct;
    }
}
