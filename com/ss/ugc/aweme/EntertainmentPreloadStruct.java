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

/* loaded from: classes37.dex */
public final class EntertainmentPreloadStruct extends Message<EntertainmentPreloadStruct, Builder> {
    public static final ProtoAdapter<EntertainmentPreloadStruct> ADAPTER = new ProtoAdapter_EntertainmentPreloadStruct();
    public static final long serialVersionUID = 0;

    @SerializedName("buy_panel_preload")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean buyPanelPreload;

    public static final class ProtoAdapter_EntertainmentPreloadStruct extends ProtoAdapter<EntertainmentPreloadStruct> {
        public ProtoAdapter_EntertainmentPreloadStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, EntertainmentPreloadStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntertainmentPreloadStruct entertainmentPreloadStruct) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(entertainmentPreloadStruct.buyPanelPreload)) + entertainmentPreloadStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntertainmentPreloadStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.buy_panel_preload(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EntertainmentPreloadStruct entertainmentPreloadStruct) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(entertainmentPreloadStruct.buyPanelPreload));
            protoWriter.writeBytes(entertainmentPreloadStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<EntertainmentPreloadStruct, Builder> {
        public boolean buy_panel_preload;

        @Override // com.squareup.wire.Message.Builder
        public EntertainmentPreloadStruct build() {
            return new EntertainmentPreloadStruct(Boolean.valueOf(this.buy_panel_preload), buildUnknownFields());
        }

        public Builder buy_panel_preload(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.buy_panel_preload = bool.booleanValue();
            return this;
        }
    }

    public EntertainmentPreloadStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.buyPanelPreload));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.buy_panel_preload = this.buyPanelPreload;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", buy_panel_preload=");
        sb.append(this.buyPanelPreload);
        sb.replace(0, 2, "EntertainmentPreloadStruct{");
        sb.append('}');
        return sb.toString();
    }

    public EntertainmentPreloadStruct(Boolean bool) {
        this(bool, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntertainmentPreloadStruct)) {
            return false;
        }
        EntertainmentPreloadStruct entertainmentPreloadStruct = (EntertainmentPreloadStruct) obj;
        if (unknownFields().equals(entertainmentPreloadStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.buyPanelPreload), Boolean.valueOf(entertainmentPreloadStruct.buyPanelPreload))) {
            return true;
        }
        return false;
    }

    public EntertainmentPreloadStruct(Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.buyPanelPreload = bool.booleanValue();
    }
}
