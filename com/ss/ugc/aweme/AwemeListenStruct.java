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
public final class AwemeListenStruct extends Message<AwemeListenStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String extra;

    @SerializedName("music_cover_listen")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int musicCoverListen;

    @SerializedName("trace_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String traceInfo;

    @SerializedName("video_sleep_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int videoSleepStatus;
    public static final Parcelable.Creator<AwemeListenStruct> CREATOR = new C445510HSg(AwemeListenStruct.class);
    public static final ProtoAdapter<AwemeListenStruct> ADAPTER = new ProtoAdapter_AwemeListenStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.videoSleepStatus);
        parcel.writeInt(this.musicCoverListen);
        parcel.writeString(this.traceInfo);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_AwemeListenStruct extends ProtoAdapter<AwemeListenStruct> {
        public ProtoAdapter_AwemeListenStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AwemeListenStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AwemeListenStruct awemeListenStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(awemeListenStruct.videoSleepStatus)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(awemeListenStruct.musicCoverListen));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, awemeListenStruct.traceInfo) + protoAdapter2.encodedSizeWithTag(4, awemeListenStruct.extra) + awemeListenStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AwemeListenStruct decode(ProtoReader protoReader) {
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
                                    builder.extra(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.trace_info(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.music_cover_listen(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.video_sleep_status(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AwemeListenStruct awemeListenStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(awemeListenStruct.videoSleepStatus));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(awemeListenStruct.musicCoverListen));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, awemeListenStruct.traceInfo);
            protoAdapter2.encodeWithTag(protoWriter, 4, awemeListenStruct.extra);
            protoWriter.writeBytes(awemeListenStruct.unknownFields());
        }
    }

    public AwemeListenStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AwemeListenStruct, Builder> {
        public String extra;
        public int music_cover_listen;
        public String trace_info;
        public int video_sleep_status;

        @Override // com.squareup.wire.Message.Builder
        public AwemeListenStruct build() {
            return new AwemeListenStruct(Integer.valueOf(this.video_sleep_status), Integer.valueOf(this.music_cover_listen), this.trace_info, this.extra, buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder trace_info(String str) {
            this.trace_info = str;
            return this;
        }

        public Builder music_cover_listen(Integer num) {
            if (num == null) {
                return this;
            }
            this.music_cover_listen = num.intValue();
            return this;
        }

        public Builder video_sleep_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.video_sleep_status = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.video_sleep_status = this.videoSleepStatus;
        builder.music_cover_listen = this.musicCoverListen;
        builder.trace_info = this.traceInfo;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.videoSleepStatus), Integer.valueOf(this.musicCoverListen), this.traceInfo, this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", video_sleep_status=");
        sb.append(this.videoSleepStatus);
        sb.append(", music_cover_listen=");
        sb.append(this.musicCoverListen);
        if (this.traceInfo != null) {
            sb.append(", trace_info=");
            sb.append(this.traceInfo);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "AwemeListenStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AwemeListenStruct(Parcel parcel) {
        super(parcel);
        this.videoSleepStatus = parcel.readInt();
        this.musicCoverListen = parcel.readInt();
        this.traceInfo = parcel.readString();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AwemeListenStruct)) {
            return false;
        }
        AwemeListenStruct awemeListenStruct = (AwemeListenStruct) obj;
        if (unknownFields().equals(awemeListenStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.videoSleepStatus), Integer.valueOf(awemeListenStruct.videoSleepStatus)) && Internal.equals(Integer.valueOf(this.musicCoverListen), Integer.valueOf(awemeListenStruct.musicCoverListen)) && Internal.equals(this.traceInfo, awemeListenStruct.traceInfo) && Internal.equals(this.extra, awemeListenStruct.extra)) {
            return true;
        }
        return false;
    }

    public AwemeListenStruct(Integer num, Integer num2, String str, String str2) {
        this(num, num2, str, str2, ByteString.EMPTY);
    }

    public AwemeListenStruct(Integer num, Integer num2, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.videoSleepStatus = num.intValue();
        this.musicCoverListen = num2.intValue();
        this.traceInfo = str;
        this.extra = str2;
    }
}
