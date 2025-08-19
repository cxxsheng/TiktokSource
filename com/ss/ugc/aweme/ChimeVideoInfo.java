package com.ss.ugc.aweme;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class ChimeVideoInfo extends Message<ChimeVideoInfo, Builder> {
    public static final ProtoAdapter<ChimeVideoInfo> ADAPTER = new ProtoAdapter_ChimeVideoInfo();
    public static final long serialVersionUID = 0;

    @SerializedName("chime_play_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int chimePlayTime;

    @SerializedName("result_code")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int resultCode;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    @WireField(adapter = "com.ss.android.ugc.aweme.feed.model.Aweme#ADAPTER", tag = 2)
    public Aweme video;

    public static final class ProtoAdapter_ChimeVideoInfo extends ProtoAdapter<ChimeVideoInfo> {
        public ProtoAdapter_ChimeVideoInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ChimeVideoInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ChimeVideoInfo chimeVideoInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(chimeVideoInfo.chimePlayTime)) + Aweme.ADAPTER.encodedSizeWithTag(2, chimeVideoInfo.video) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(chimeVideoInfo.resultCode)) + chimeVideoInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ChimeVideoInfo decode(ProtoReader protoReader) {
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
                                builder.result_code(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.video(Aweme.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.chime_play_time(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ChimeVideoInfo chimeVideoInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(chimeVideoInfo.chimePlayTime));
            Aweme.ADAPTER.encodeWithTag(protoWriter, 2, chimeVideoInfo.video);
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(chimeVideoInfo.resultCode));
            protoWriter.writeBytes(chimeVideoInfo.unknownFields());
        }
    }

    public ChimeVideoInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ChimeVideoInfo, Builder> {
        public int chime_play_time;
        public int result_code;
        public Aweme video;

        @Override // com.squareup.wire.Message.Builder
        public ChimeVideoInfo build() {
            return new ChimeVideoInfo(Integer.valueOf(this.chime_play_time), this.video, Integer.valueOf(this.result_code), buildUnknownFields());
        }

        public Builder video(Aweme aweme) {
            this.video = aweme;
            return this;
        }

        public Builder chime_play_time(Integer num) {
            if (num == null) {
                return this;
            }
            this.chime_play_time = num.intValue();
            return this;
        }

        public Builder result_code(Integer num) {
            if (num == null) {
                return this;
            }
            this.result_code = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.chime_play_time = this.chimePlayTime;
        builder.video = this.video;
        builder.result_code = this.resultCode;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.chimePlayTime), this.video, Integer.valueOf(this.resultCode));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", chime_play_time=");
        sb.append(this.chimePlayTime);
        if (this.video != null) {
            sb.append(", video=");
            sb.append(this.video);
        }
        sb.append(", result_code=");
        sb.append(this.resultCode);
        sb.replace(0, 2, "ChimeVideoInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChimeVideoInfo)) {
            return false;
        }
        ChimeVideoInfo chimeVideoInfo = (ChimeVideoInfo) obj;
        if (unknownFields().equals(chimeVideoInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.chimePlayTime), Integer.valueOf(chimeVideoInfo.chimePlayTime)) && Internal.equals(this.video, chimeVideoInfo.video) && Internal.equals(Integer.valueOf(this.resultCode), Integer.valueOf(chimeVideoInfo.resultCode))) {
            return true;
        }
        return false;
    }

    public ChimeVideoInfo(Integer num, Aweme aweme, Integer num2) {
        this(num, aweme, num2, ByteString.EMPTY);
    }

    public ChimeVideoInfo(Integer num, Aweme aweme, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.chimePlayTime = num.intValue();
        this.video = aweme;
        this.resultCode = num2.intValue();
    }
}
