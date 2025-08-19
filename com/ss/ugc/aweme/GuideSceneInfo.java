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
public final class GuideSceneInfo extends Message<GuideSceneInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("diamond_expose_info")
    @WireField(adapter = "com.ss.ugc.aweme.DiamondExposeInfo#ADAPTER", tag = 3)
    public DiamondExposeInfo diamondExposeInfo;

    @SerializedName("diamond_expose_info_str")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String diamondExposeInfoStr;

    @SerializedName("feed_origin_gid_info")
    @WireField(adapter = "com.ss.ugc.aweme.FeedOriginGidInfo#ADAPTER", tag = 2)
    public FeedOriginGidInfo feedOriginGidInfo;

    @SerializedName("feed_origin_gid_info_str")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String feedOriginGidInfoStr;

    @SerializedName("guide_scene_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int guideSceneType;
    public static final Parcelable.Creator<GuideSceneInfo> CREATOR = new C445510HSg(GuideSceneInfo.class);
    public static final ProtoAdapter<GuideSceneInfo> ADAPTER = new ProtoAdapter_GuideSceneInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.guideSceneType);
        parcel.writeParcelable(this.feedOriginGidInfo, i);
        parcel.writeParcelable(this.diamondExposeInfo, i);
        parcel.writeString(this.feedOriginGidInfoStr);
        parcel.writeString(this.diamondExposeInfoStr);
    }

    public static final class ProtoAdapter_GuideSceneInfo extends ProtoAdapter<GuideSceneInfo> {
        public ProtoAdapter_GuideSceneInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, GuideSceneInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GuideSceneInfo guideSceneInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(guideSceneInfo.guideSceneType)) + FeedOriginGidInfo.ADAPTER.encodedSizeWithTag(2, guideSceneInfo.feedOriginGidInfo) + DiamondExposeInfo.ADAPTER.encodedSizeWithTag(3, guideSceneInfo.diamondExposeInfo);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(4, guideSceneInfo.feedOriginGidInfoStr) + protoAdapter.encodedSizeWithTag(5, guideSceneInfo.diamondExposeInfoStr) + guideSceneInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GuideSceneInfo decode(ProtoReader protoReader) {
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
                                        builder.diamond_expose_info_str(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.feed_origin_gid_info_str(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.diamond_expose_info(DiamondExposeInfo.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.feed_origin_gid_info(FeedOriginGidInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.guide_scene_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GuideSceneInfo guideSceneInfo) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(guideSceneInfo.guideSceneType));
            FeedOriginGidInfo.ADAPTER.encodeWithTag(protoWriter, 2, guideSceneInfo.feedOriginGidInfo);
            DiamondExposeInfo.ADAPTER.encodeWithTag(protoWriter, 3, guideSceneInfo.diamondExposeInfo);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 4, guideSceneInfo.feedOriginGidInfoStr);
            protoAdapter.encodeWithTag(protoWriter, 5, guideSceneInfo.diamondExposeInfoStr);
            protoWriter.writeBytes(guideSceneInfo.unknownFields());
        }
    }

    public GuideSceneInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<GuideSceneInfo, Builder> {
        public DiamondExposeInfo diamond_expose_info;
        public String diamond_expose_info_str;
        public FeedOriginGidInfo feed_origin_gid_info;
        public String feed_origin_gid_info_str;
        public int guide_scene_type;

        @Override // com.squareup.wire.Message.Builder
        public GuideSceneInfo build() {
            return new GuideSceneInfo(Integer.valueOf(this.guide_scene_type), this.feed_origin_gid_info, this.diamond_expose_info, this.feed_origin_gid_info_str, this.diamond_expose_info_str, buildUnknownFields());
        }

        public Builder diamond_expose_info(DiamondExposeInfo diamondExposeInfo) {
            this.diamond_expose_info = diamondExposeInfo;
            return this;
        }

        public Builder diamond_expose_info_str(String str) {
            this.diamond_expose_info_str = str;
            return this;
        }

        public Builder feed_origin_gid_info(FeedOriginGidInfo feedOriginGidInfo) {
            this.feed_origin_gid_info = feedOriginGidInfo;
            return this;
        }

        public Builder feed_origin_gid_info_str(String str) {
            this.feed_origin_gid_info_str = str;
            return this;
        }

        public Builder guide_scene_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.guide_scene_type = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.guideSceneType), this.feedOriginGidInfo, this.diamondExposeInfo, this.feedOriginGidInfoStr, this.diamondExposeInfoStr);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.guide_scene_type = this.guideSceneType;
        builder.feed_origin_gid_info = this.feedOriginGidInfo;
        builder.diamond_expose_info = this.diamondExposeInfo;
        builder.feed_origin_gid_info_str = this.feedOriginGidInfoStr;
        builder.diamond_expose_info_str = this.diamondExposeInfoStr;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", guide_scene_type=");
        sb.append(this.guideSceneType);
        if (this.feedOriginGidInfo != null) {
            sb.append(", feed_origin_gid_info=");
            sb.append(this.feedOriginGidInfo);
        }
        if (this.diamondExposeInfo != null) {
            sb.append(", diamond_expose_info=");
            sb.append(this.diamondExposeInfo);
        }
        if (this.feedOriginGidInfoStr != null) {
            sb.append(", feed_origin_gid_info_str=");
            sb.append(this.feedOriginGidInfoStr);
        }
        if (this.diamondExposeInfoStr != null) {
            sb.append(", diamond_expose_info_str=");
            sb.append(this.diamondExposeInfoStr);
        }
        sb.replace(0, 2, "GuideSceneInfo{");
        sb.append('}');
        return sb.toString();
    }

    public GuideSceneInfo(Parcel parcel) {
        super(parcel);
        this.guideSceneType = parcel.readInt();
        this.feedOriginGidInfo = (FeedOriginGidInfo) parcel.readParcelable(FeedOriginGidInfo.class.getClassLoader());
        this.diamondExposeInfo = (DiamondExposeInfo) parcel.readParcelable(DiamondExposeInfo.class.getClassLoader());
        this.feedOriginGidInfoStr = parcel.readString();
        this.diamondExposeInfoStr = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GuideSceneInfo)) {
            return false;
        }
        GuideSceneInfo guideSceneInfo = (GuideSceneInfo) obj;
        if (unknownFields().equals(guideSceneInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.guideSceneType), Integer.valueOf(guideSceneInfo.guideSceneType)) && Internal.equals(this.feedOriginGidInfo, guideSceneInfo.feedOriginGidInfo) && Internal.equals(this.diamondExposeInfo, guideSceneInfo.diamondExposeInfo) && Internal.equals(this.feedOriginGidInfoStr, guideSceneInfo.feedOriginGidInfoStr) && Internal.equals(this.diamondExposeInfoStr, guideSceneInfo.diamondExposeInfoStr)) {
            return true;
        }
        return false;
    }

    public GuideSceneInfo(Integer num, FeedOriginGidInfo feedOriginGidInfo, DiamondExposeInfo diamondExposeInfo, String str, String str2) {
        this(num, feedOriginGidInfo, diamondExposeInfo, str, str2, ByteString.EMPTY);
    }

    public GuideSceneInfo(Integer num, FeedOriginGidInfo feedOriginGidInfo, DiamondExposeInfo diamondExposeInfo, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.guideSceneType = num.intValue();
        this.feedOriginGidInfo = feedOriginGidInfo;
        this.diamondExposeInfo = diamondExposeInfo;
        this.feedOriginGidInfoStr = str;
        this.diamondExposeInfoStr = str2;
    }
}
