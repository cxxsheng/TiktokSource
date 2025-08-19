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

/* loaded from: classes49.dex */
public final class MusicCardShareInfo extends Message<MusicCardShareInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("common_desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String commonDesc;

    @SerializedName("open_anchor_share_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String openAnchorShareId;

    @SerializedName("share_cover")
    @WireField(adapter = "com.ss.ugc.aweme.MusicCardUrlModel#ADAPTER", tag = 1)
    public MusicCardUrlModel shareCover;

    @SerializedName("share_link")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String shareLink;

    @SerializedName("short_share_link")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String shortShareLink;
    public static final Parcelable.Creator<MusicCardShareInfo> CREATOR = new C445510HSg(MusicCardShareInfo.class);
    public static final ProtoAdapter<MusicCardShareInfo> ADAPTER = new ProtoAdapter_MusicCardShareInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.shareCover, i);
        parcel.writeString(this.shortShareLink);
        parcel.writeString(this.commonDesc);
        parcel.writeString(this.openAnchorShareId);
        parcel.writeString(this.shareLink);
    }

    public static final class ProtoAdapter_MusicCardShareInfo extends ProtoAdapter<MusicCardShareInfo> {
        public ProtoAdapter_MusicCardShareInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, MusicCardShareInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MusicCardShareInfo musicCardShareInfo) {
            int iEncodedSizeWithTag = MusicCardUrlModel.ADAPTER.encodedSizeWithTag(1, musicCardShareInfo.shareCover);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, musicCardShareInfo.shortShareLink) + protoAdapter.encodedSizeWithTag(3, musicCardShareInfo.commonDesc) + protoAdapter.encodedSizeWithTag(4, musicCardShareInfo.openAnchorShareId) + protoAdapter.encodedSizeWithTag(5, musicCardShareInfo.shareLink) + musicCardShareInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MusicCardShareInfo decode(ProtoReader protoReader) {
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
                                        builder.share_link(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.open_anchor_share_id(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.common_desc(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.short_share_link(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.share_cover(MusicCardUrlModel.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MusicCardShareInfo musicCardShareInfo) {
            MusicCardUrlModel.ADAPTER.encodeWithTag(protoWriter, 1, musicCardShareInfo.shareCover);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, musicCardShareInfo.shortShareLink);
            protoAdapter.encodeWithTag(protoWriter, 3, musicCardShareInfo.commonDesc);
            protoAdapter.encodeWithTag(protoWriter, 4, musicCardShareInfo.openAnchorShareId);
            protoAdapter.encodeWithTag(protoWriter, 5, musicCardShareInfo.shareLink);
            protoWriter.writeBytes(musicCardShareInfo.unknownFields());
        }
    }

    public MusicCardShareInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MusicCardShareInfo, Builder> {
        public String common_desc;
        public String open_anchor_share_id;
        public MusicCardUrlModel share_cover;
        public String share_link;
        public String short_share_link;

        @Override // com.squareup.wire.Message.Builder
        public MusicCardShareInfo build() {
            return new MusicCardShareInfo(this.share_cover, this.short_share_link, this.common_desc, this.open_anchor_share_id, this.share_link, buildUnknownFields());
        }

        public Builder common_desc(String str) {
            this.common_desc = str;
            return this;
        }

        public Builder open_anchor_share_id(String str) {
            this.open_anchor_share_id = str;
            return this;
        }

        public Builder share_cover(MusicCardUrlModel musicCardUrlModel) {
            this.share_cover = musicCardUrlModel;
            return this;
        }

        public Builder share_link(String str) {
            this.share_link = str;
            return this;
        }

        public Builder short_share_link(String str) {
            this.short_share_link = str;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.shareCover, this.shortShareLink, this.commonDesc, this.openAnchorShareId, this.shareLink);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.share_cover = this.shareCover;
        builder.short_share_link = this.shortShareLink;
        builder.common_desc = this.commonDesc;
        builder.open_anchor_share_id = this.openAnchorShareId;
        builder.share_link = this.shareLink;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.shareCover != null) {
            sb.append(", share_cover=");
            sb.append(this.shareCover);
        }
        if (this.shortShareLink != null) {
            sb.append(", short_share_link=");
            sb.append(this.shortShareLink);
        }
        if (this.commonDesc != null) {
            sb.append(", common_desc=");
            sb.append(this.commonDesc);
        }
        if (this.openAnchorShareId != null) {
            sb.append(", open_anchor_share_id=");
            sb.append(this.openAnchorShareId);
        }
        if (this.shareLink != null) {
            sb.append(", share_link=");
            sb.append(this.shareLink);
        }
        sb.replace(0, 2, "MusicCardShareInfo{");
        sb.append('}');
        return sb.toString();
    }

    public MusicCardShareInfo(Parcel parcel) {
        super(parcel);
        this.shareCover = (MusicCardUrlModel) parcel.readParcelable(MusicCardUrlModel.class.getClassLoader());
        this.shortShareLink = parcel.readString();
        this.commonDesc = parcel.readString();
        this.openAnchorShareId = parcel.readString();
        this.shareLink = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MusicCardShareInfo)) {
            return false;
        }
        MusicCardShareInfo musicCardShareInfo = (MusicCardShareInfo) obj;
        if (unknownFields().equals(musicCardShareInfo.unknownFields()) && Internal.equals(this.shareCover, musicCardShareInfo.shareCover) && Internal.equals(this.shortShareLink, musicCardShareInfo.shortShareLink) && Internal.equals(this.commonDesc, musicCardShareInfo.commonDesc) && Internal.equals(this.openAnchorShareId, musicCardShareInfo.openAnchorShareId) && Internal.equals(this.shareLink, musicCardShareInfo.shareLink)) {
            return true;
        }
        return false;
    }

    public MusicCardShareInfo(MusicCardUrlModel musicCardUrlModel, String str, String str2, String str3, String str4) {
        this(musicCardUrlModel, str, str2, str3, str4, ByteString.EMPTY);
    }

    public MusicCardShareInfo(MusicCardUrlModel musicCardUrlModel, String str, String str2, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.shareCover = musicCardUrlModel;
        this.shortShareLink = str;
        this.commonDesc = str2;
        this.openAnchorShareId = str3;
        this.shareLink = str4;
    }
}
