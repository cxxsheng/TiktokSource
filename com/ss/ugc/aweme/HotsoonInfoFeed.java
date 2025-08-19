package com.ss.ugc.aweme;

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
public final class HotsoonInfoFeed extends Message<HotsoonInfoFeed, Builder> {
    public static final ProtoAdapter<HotsoonInfoFeed> ADAPTER = new ProtoAdapter_HotsoonInfoFeed();
    public static final long serialVersionUID = 0;

    @SerializedName("video_ui")
    @WireField(adapter = "com.ss.ugc.aweme.HotsoonDoubleFlowVideoUi#ADAPTER", tag = 1)
    public HotsoonDoubleFlowVideoUi videoUi;

    public static final class ProtoAdapter_HotsoonInfoFeed extends ProtoAdapter<HotsoonInfoFeed> {
        public ProtoAdapter_HotsoonInfoFeed() {
            super(FieldEncoding.LENGTH_DELIMITED, HotsoonInfoFeed.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HotsoonInfoFeed hotsoonInfoFeed) {
            return HotsoonDoubleFlowVideoUi.ADAPTER.encodedSizeWithTag(1, hotsoonInfoFeed.videoUi) + hotsoonInfoFeed.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HotsoonInfoFeed decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.video_ui(HotsoonDoubleFlowVideoUi.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, HotsoonInfoFeed hotsoonInfoFeed) {
            HotsoonDoubleFlowVideoUi.ADAPTER.encodeWithTag(protoWriter, 1, hotsoonInfoFeed.videoUi);
            protoWriter.writeBytes(hotsoonInfoFeed.unknownFields());
        }
    }

    public HotsoonInfoFeed() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<HotsoonInfoFeed, Builder> {
        public HotsoonDoubleFlowVideoUi video_ui;

        @Override // com.squareup.wire.Message.Builder
        public HotsoonInfoFeed build() {
            return new HotsoonInfoFeed(this.video_ui, buildUnknownFields());
        }

        public Builder video_ui(HotsoonDoubleFlowVideoUi hotsoonDoubleFlowVideoUi) {
            this.video_ui = hotsoonDoubleFlowVideoUi;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.videoUi);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.video_ui = this.videoUi;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.videoUi != null) {
            sb.append(", video_ui=");
            sb.append(this.videoUi);
        }
        sb.replace(0, 2, "HotsoonInfoFeed{");
        sb.append('}');
        return sb.toString();
    }

    public HotsoonInfoFeed(HotsoonDoubleFlowVideoUi hotsoonDoubleFlowVideoUi) {
        this(hotsoonDoubleFlowVideoUi, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HotsoonInfoFeed)) {
            return false;
        }
        HotsoonInfoFeed hotsoonInfoFeed = (HotsoonInfoFeed) obj;
        if (unknownFields().equals(hotsoonInfoFeed.unknownFields()) && Internal.equals(this.videoUi, hotsoonInfoFeed.videoUi)) {
            return true;
        }
        return false;
    }

    public HotsoonInfoFeed(HotsoonDoubleFlowVideoUi hotsoonDoubleFlowVideoUi, ByteString byteString) {
        super(ADAPTER, byteString);
        this.videoUi = hotsoonDoubleFlowVideoUi;
    }
}
