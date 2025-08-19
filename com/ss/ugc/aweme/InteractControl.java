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
public final class InteractControl extends Message<InteractControl, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("can_collect")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean canCollect;

    @SerializedName("can_comment")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean canComment;

    @SerializedName("can_danmaku")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public boolean canDanmaku;

    @SerializedName("can_digg")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public boolean canDigg;

    @SerializedName("can_download")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public boolean canDownload;

    @SerializedName("can_screen")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public boolean canScreen;

    @SerializedName("can_share")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean canShare;

    @SerializedName("no_collect_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String noCollectReason;

    @SerializedName("no_comment_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String noCommentReason;

    @SerializedName("no_danmaku_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public String noDanmakuReason;

    @SerializedName("no_digg_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public String noDiggReason;

    @SerializedName("no_download_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String noDownloadReason;

    @SerializedName("no_screen_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public String noScreenReason;

    @SerializedName("no_share_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String noShareReason;
    public static final Parcelable.Creator<InteractControl> CREATOR = new C445510HSg(InteractControl.class);
    public static final ProtoAdapter<InteractControl> ADAPTER = new ProtoAdapter_InteractControl();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.canShare ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.canCollect ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.canComment ? (byte) 1 : (byte) 0);
        parcel.writeString(this.noShareReason);
        parcel.writeString(this.noCollectReason);
        parcel.writeString(this.noCommentReason);
        parcel.writeByte(this.canDownload ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.canDanmaku ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.canScreen ? (byte) 1 : (byte) 0);
        parcel.writeString(this.noDownloadReason);
        parcel.writeString(this.noDanmakuReason);
        parcel.writeString(this.noScreenReason);
        parcel.writeByte(this.canDigg ? (byte) 1 : (byte) 0);
        parcel.writeString(this.noDiggReason);
    }

    public static final class ProtoAdapter_InteractControl extends ProtoAdapter<InteractControl> {
        public ProtoAdapter_InteractControl() {
            super(FieldEncoding.LENGTH_DELIMITED, InteractControl.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public InteractControl decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.can_share(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 2:
                            builder.can_collect(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 3:
                            builder.can_comment(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            builder.no_share_reason(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.no_collect_reason(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.no_comment_reason(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.can_download(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 8:
                            builder.can_danmaku(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 9:
                            builder.can_screen(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 10:
                            builder.no_download_reason(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.no_danmaku_reason(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 12:
                            builder.no_screen_reason(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 13:
                            builder.can_digg(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 14:
                            builder.no_digg_reason(ProtoAdapter.STRING.decode(protoReader));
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
        public int encodedSize(InteractControl interactControl) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(interactControl.canShare)) + protoAdapter.encodedSizeWithTag(2, Boolean.valueOf(interactControl.canCollect)) + protoAdapter.encodedSizeWithTag(3, Boolean.valueOf(interactControl.canComment));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, interactControl.noShareReason) + protoAdapter2.encodedSizeWithTag(5, interactControl.noCollectReason) + protoAdapter2.encodedSizeWithTag(6, interactControl.noCommentReason) + protoAdapter.encodedSizeWithTag(7, Boolean.valueOf(interactControl.canDownload)) + protoAdapter.encodedSizeWithTag(8, Boolean.valueOf(interactControl.canDanmaku)) + protoAdapter.encodedSizeWithTag(9, Boolean.valueOf(interactControl.canScreen)) + protoAdapter2.encodedSizeWithTag(10, interactControl.noDownloadReason) + protoAdapter2.encodedSizeWithTag(11, interactControl.noDanmakuReason) + protoAdapter2.encodedSizeWithTag(12, interactControl.noScreenReason) + protoAdapter.encodedSizeWithTag(13, Boolean.valueOf(interactControl.canDigg)) + protoAdapter2.encodedSizeWithTag(14, interactControl.noDiggReason) + interactControl.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, InteractControl interactControl) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(interactControl.canShare));
            protoAdapter.encodeWithTag(protoWriter, 2, Boolean.valueOf(interactControl.canCollect));
            protoAdapter.encodeWithTag(protoWriter, 3, Boolean.valueOf(interactControl.canComment));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 4, interactControl.noShareReason);
            protoAdapter2.encodeWithTag(protoWriter, 5, interactControl.noCollectReason);
            protoAdapter2.encodeWithTag(protoWriter, 6, interactControl.noCommentReason);
            protoAdapter.encodeWithTag(protoWriter, 7, Boolean.valueOf(interactControl.canDownload));
            protoAdapter.encodeWithTag(protoWriter, 8, Boolean.valueOf(interactControl.canDanmaku));
            protoAdapter.encodeWithTag(protoWriter, 9, Boolean.valueOf(interactControl.canScreen));
            protoAdapter2.encodeWithTag(protoWriter, 10, interactControl.noDownloadReason);
            protoAdapter2.encodeWithTag(protoWriter, 11, interactControl.noDanmakuReason);
            protoAdapter2.encodeWithTag(protoWriter, 12, interactControl.noScreenReason);
            protoAdapter.encodeWithTag(protoWriter, 13, Boolean.valueOf(interactControl.canDigg));
            protoAdapter2.encodeWithTag(protoWriter, 14, interactControl.noDiggReason);
            protoWriter.writeBytes(interactControl.unknownFields());
        }
    }

    public InteractControl() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<InteractControl, Builder> {
        public boolean can_collect;
        public boolean can_comment;
        public boolean can_danmaku;
        public boolean can_digg;
        public boolean can_download;
        public boolean can_screen;
        public boolean can_share;
        public String no_collect_reason;
        public String no_comment_reason;
        public String no_danmaku_reason;
        public String no_digg_reason;
        public String no_download_reason;
        public String no_screen_reason;
        public String no_share_reason;

        @Override // com.squareup.wire.Message.Builder
        public InteractControl build() {
            return new InteractControl(Boolean.valueOf(this.can_share), Boolean.valueOf(this.can_collect), Boolean.valueOf(this.can_comment), this.no_share_reason, this.no_collect_reason, this.no_comment_reason, Boolean.valueOf(this.can_download), Boolean.valueOf(this.can_danmaku), Boolean.valueOf(this.can_screen), this.no_download_reason, this.no_danmaku_reason, this.no_screen_reason, Boolean.valueOf(this.can_digg), this.no_digg_reason, buildUnknownFields());
        }

        public Builder no_collect_reason(String str) {
            this.no_collect_reason = str;
            return this;
        }

        public Builder no_comment_reason(String str) {
            this.no_comment_reason = str;
            return this;
        }

        public Builder no_danmaku_reason(String str) {
            this.no_danmaku_reason = str;
            return this;
        }

        public Builder no_digg_reason(String str) {
            this.no_digg_reason = str;
            return this;
        }

        public Builder no_download_reason(String str) {
            this.no_download_reason = str;
            return this;
        }

        public Builder no_screen_reason(String str) {
            this.no_screen_reason = str;
            return this;
        }

        public Builder no_share_reason(String str) {
            this.no_share_reason = str;
            return this;
        }

        public Builder can_collect(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.can_collect = bool.booleanValue();
            return this;
        }

        public Builder can_comment(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.can_comment = bool.booleanValue();
            return this;
        }

        public Builder can_danmaku(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.can_danmaku = bool.booleanValue();
            return this;
        }

        public Builder can_digg(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.can_digg = bool.booleanValue();
            return this;
        }

        public Builder can_download(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.can_download = bool.booleanValue();
            return this;
        }

        public Builder can_screen(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.can_screen = bool.booleanValue();
            return this;
        }

        public Builder can_share(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.can_share = bool.booleanValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.canShare), Boolean.valueOf(this.canCollect), Boolean.valueOf(this.canComment), this.noShareReason, this.noCollectReason, this.noCommentReason, Boolean.valueOf(this.canDownload), Boolean.valueOf(this.canDanmaku), Boolean.valueOf(this.canScreen), this.noDownloadReason, this.noDanmakuReason, this.noScreenReason, Boolean.valueOf(this.canDigg), this.noDiggReason);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.can_share = this.canShare;
        builder.can_collect = this.canCollect;
        builder.can_comment = this.canComment;
        builder.no_share_reason = this.noShareReason;
        builder.no_collect_reason = this.noCollectReason;
        builder.no_comment_reason = this.noCommentReason;
        builder.can_download = this.canDownload;
        builder.can_danmaku = this.canDanmaku;
        builder.can_screen = this.canScreen;
        builder.no_download_reason = this.noDownloadReason;
        builder.no_danmaku_reason = this.noDanmakuReason;
        builder.no_screen_reason = this.noScreenReason;
        builder.can_digg = this.canDigg;
        builder.no_digg_reason = this.noDiggReason;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", can_share=");
        sb.append(this.canShare);
        sb.append(", can_collect=");
        sb.append(this.canCollect);
        sb.append(", can_comment=");
        sb.append(this.canComment);
        if (this.noShareReason != null) {
            sb.append(", no_share_reason=");
            sb.append(this.noShareReason);
        }
        if (this.noCollectReason != null) {
            sb.append(", no_collect_reason=");
            sb.append(this.noCollectReason);
        }
        if (this.noCommentReason != null) {
            sb.append(", no_comment_reason=");
            sb.append(this.noCommentReason);
        }
        sb.append(", can_download=");
        sb.append(this.canDownload);
        sb.append(", can_danmaku=");
        sb.append(this.canDanmaku);
        sb.append(", can_screen=");
        sb.append(this.canScreen);
        if (this.noDownloadReason != null) {
            sb.append(", no_download_reason=");
            sb.append(this.noDownloadReason);
        }
        if (this.noDanmakuReason != null) {
            sb.append(", no_danmaku_reason=");
            sb.append(this.noDanmakuReason);
        }
        if (this.noScreenReason != null) {
            sb.append(", no_screen_reason=");
            sb.append(this.noScreenReason);
        }
        sb.append(", can_digg=");
        sb.append(this.canDigg);
        if (this.noDiggReason != null) {
            sb.append(", no_digg_reason=");
            sb.append(this.noDiggReason);
        }
        sb.replace(0, 2, "InteractControl{");
        sb.append('}');
        return sb.toString();
    }

    public InteractControl(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.canShare = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.canCollect = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.canComment = z3;
        this.noShareReason = parcel.readString();
        this.noCollectReason = parcel.readString();
        this.noCommentReason = parcel.readString();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.canDownload = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.canDanmaku = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.canScreen = z6;
        this.noDownloadReason = parcel.readString();
        this.noDanmakuReason = parcel.readString();
        this.noScreenReason = parcel.readString();
        this.canDigg = parcel.readByte() != 0;
        this.noDiggReason = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InteractControl)) {
            return false;
        }
        InteractControl interactControl = (InteractControl) obj;
        if (unknownFields().equals(interactControl.unknownFields()) && Internal.equals(Boolean.valueOf(this.canShare), Boolean.valueOf(interactControl.canShare)) && Internal.equals(Boolean.valueOf(this.canCollect), Boolean.valueOf(interactControl.canCollect)) && Internal.equals(Boolean.valueOf(this.canComment), Boolean.valueOf(interactControl.canComment)) && Internal.equals(this.noShareReason, interactControl.noShareReason) && Internal.equals(this.noCollectReason, interactControl.noCollectReason) && Internal.equals(this.noCommentReason, interactControl.noCommentReason) && Internal.equals(Boolean.valueOf(this.canDownload), Boolean.valueOf(interactControl.canDownload)) && Internal.equals(Boolean.valueOf(this.canDanmaku), Boolean.valueOf(interactControl.canDanmaku)) && Internal.equals(Boolean.valueOf(this.canScreen), Boolean.valueOf(interactControl.canScreen)) && Internal.equals(this.noDownloadReason, interactControl.noDownloadReason) && Internal.equals(this.noDanmakuReason, interactControl.noDanmakuReason) && Internal.equals(this.noScreenReason, interactControl.noScreenReason) && Internal.equals(Boolean.valueOf(this.canDigg), Boolean.valueOf(interactControl.canDigg)) && Internal.equals(this.noDiggReason, interactControl.noDiggReason)) {
            return true;
        }
        return false;
    }

    public InteractControl(Boolean bool, Boolean bool2, Boolean bool3, String str, String str2, String str3, Boolean bool4, Boolean bool5, Boolean bool6, String str4, String str5, String str6, Boolean bool7, String str7) {
        this(bool, bool2, bool3, str, str2, str3, bool4, bool5, bool6, str4, str5, str6, bool7, str7, ByteString.EMPTY);
    }

    public InteractControl(Boolean bool, Boolean bool2, Boolean bool3, String str, String str2, String str3, Boolean bool4, Boolean bool5, Boolean bool6, String str4, String str5, String str6, Boolean bool7, String str7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.canShare = bool.booleanValue();
        this.canCollect = bool2.booleanValue();
        this.canComment = bool3.booleanValue();
        this.noShareReason = str;
        this.noCollectReason = str2;
        this.noCommentReason = str3;
        this.canDownload = bool4.booleanValue();
        this.canDanmaku = bool5.booleanValue();
        this.canScreen = bool6.booleanValue();
        this.noDownloadReason = str4;
        this.noDanmakuReason = str5;
        this.noScreenReason = str6;
        this.canDigg = bool7.booleanValue();
        this.noDiggReason = str7;
    }
}
