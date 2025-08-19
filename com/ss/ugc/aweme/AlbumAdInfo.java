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
public final class AlbumAdInfo extends Message<AlbumAdInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("ad_after")
    @WireField(adapter = "com.ss.ugc.aweme.AlbumAdScene#ADAPTER", tag = 3)
    public AlbumAdScene adAfter;

    @SerializedName("ad_before")
    @WireField(adapter = "com.ss.ugc.aweme.AlbumAdScene#ADAPTER", tag = 1)
    public AlbumAdScene adBefore;

    @SerializedName("ad_mid")
    @WireField(adapter = "com.ss.ugc.aweme.AlbumAdScene#ADAPTER", tag = 2)
    public AlbumAdScene adMid;

    @SerializedName("ad_under_video")
    @WireField(adapter = "com.ss.ugc.aweme.AlbumAdScene#ADAPTER", tag = 4)
    public AlbumAdScene adUnderVideo;
    public static final Parcelable.Creator<AlbumAdInfo> CREATOR = new C445510HSg(AlbumAdInfo.class);
    public static final ProtoAdapter<AlbumAdInfo> ADAPTER = new ProtoAdapter_AlbumAdInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.adBefore, i);
        parcel.writeParcelable(this.adMid, i);
        parcel.writeParcelable(this.adAfter, i);
        parcel.writeParcelable(this.adUnderVideo, i);
    }

    public static final class ProtoAdapter_AlbumAdInfo extends ProtoAdapter<AlbumAdInfo> {
        public ProtoAdapter_AlbumAdInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, AlbumAdInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AlbumAdInfo albumAdInfo) {
            ProtoAdapter<AlbumAdScene> protoAdapter = AlbumAdScene.ADAPTER;
            return protoAdapter.encodedSizeWithTag(1, albumAdInfo.adBefore) + protoAdapter.encodedSizeWithTag(2, albumAdInfo.adMid) + protoAdapter.encodedSizeWithTag(3, albumAdInfo.adAfter) + protoAdapter.encodedSizeWithTag(4, albumAdInfo.adUnderVideo) + albumAdInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AlbumAdInfo decode(ProtoReader protoReader) {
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
                                    builder.ad_under_video(AlbumAdScene.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.ad_after(AlbumAdScene.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.ad_mid(AlbumAdScene.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.ad_before(AlbumAdScene.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AlbumAdInfo albumAdInfo) {
            ProtoAdapter<AlbumAdScene> protoAdapter = AlbumAdScene.ADAPTER;
            protoAdapter.encodeWithTag(protoWriter, 1, albumAdInfo.adBefore);
            protoAdapter.encodeWithTag(protoWriter, 2, albumAdInfo.adMid);
            protoAdapter.encodeWithTag(protoWriter, 3, albumAdInfo.adAfter);
            protoAdapter.encodeWithTag(protoWriter, 4, albumAdInfo.adUnderVideo);
            protoWriter.writeBytes(albumAdInfo.unknownFields());
        }
    }

    public AlbumAdInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AlbumAdInfo, Builder> {
        public AlbumAdScene ad_after;
        public AlbumAdScene ad_before;
        public AlbumAdScene ad_mid;
        public AlbumAdScene ad_under_video;

        @Override // com.squareup.wire.Message.Builder
        public AlbumAdInfo build() {
            return new AlbumAdInfo(this.ad_before, this.ad_mid, this.ad_after, this.ad_under_video, buildUnknownFields());
        }

        public Builder ad_after(AlbumAdScene albumAdScene) {
            this.ad_after = albumAdScene;
            return this;
        }

        public Builder ad_before(AlbumAdScene albumAdScene) {
            this.ad_before = albumAdScene;
            return this;
        }

        public Builder ad_mid(AlbumAdScene albumAdScene) {
            this.ad_mid = albumAdScene;
            return this;
        }

        public Builder ad_under_video(AlbumAdScene albumAdScene) {
            this.ad_under_video = albumAdScene;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.ad_before = this.adBefore;
        builder.ad_mid = this.adMid;
        builder.ad_after = this.adAfter;
        builder.ad_under_video = this.adUnderVideo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.adBefore, this.adMid, this.adAfter, this.adUnderVideo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.adBefore != null) {
            sb.append(", ad_before=");
            sb.append(this.adBefore);
        }
        if (this.adMid != null) {
            sb.append(", ad_mid=");
            sb.append(this.adMid);
        }
        if (this.adAfter != null) {
            sb.append(", ad_after=");
            sb.append(this.adAfter);
        }
        if (this.adUnderVideo != null) {
            sb.append(", ad_under_video=");
            sb.append(this.adUnderVideo);
        }
        sb.replace(0, 2, "AlbumAdInfo{");
        sb.append('}');
        return sb.toString();
    }

    public AlbumAdInfo(Parcel parcel) {
        super(parcel);
        this.adBefore = (AlbumAdScene) parcel.readParcelable(AlbumAdScene.class.getClassLoader());
        this.adMid = (AlbumAdScene) parcel.readParcelable(AlbumAdScene.class.getClassLoader());
        this.adAfter = (AlbumAdScene) parcel.readParcelable(AlbumAdScene.class.getClassLoader());
        this.adUnderVideo = (AlbumAdScene) parcel.readParcelable(AlbumAdScene.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AlbumAdInfo)) {
            return false;
        }
        AlbumAdInfo albumAdInfo = (AlbumAdInfo) obj;
        if (unknownFields().equals(albumAdInfo.unknownFields()) && Internal.equals(this.adBefore, albumAdInfo.adBefore) && Internal.equals(this.adMid, albumAdInfo.adMid) && Internal.equals(this.adAfter, albumAdInfo.adAfter) && Internal.equals(this.adUnderVideo, albumAdInfo.adUnderVideo)) {
            return true;
        }
        return false;
    }

    public AlbumAdInfo(AlbumAdScene albumAdScene, AlbumAdScene albumAdScene2, AlbumAdScene albumAdScene3, AlbumAdScene albumAdScene4) {
        this(albumAdScene, albumAdScene2, albumAdScene3, albumAdScene4, ByteString.EMPTY);
    }

    public AlbumAdInfo(AlbumAdScene albumAdScene, AlbumAdScene albumAdScene2, AlbumAdScene albumAdScene3, AlbumAdScene albumAdScene4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.adBefore = albumAdScene;
        this.adMid = albumAdScene2;
        this.adAfter = albumAdScene3;
        this.adUnderVideo = albumAdScene4;
    }
}
