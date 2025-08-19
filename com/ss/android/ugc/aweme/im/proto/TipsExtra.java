package com.ss.android.ugc.aweme.im.proto;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class TipsExtra extends AndroidMessage<TipsExtra, Builder> {
    public static final ProtoAdapter<TipsExtra> ADAPTER;
    public static final Parcelable.Creator<TipsExtra> CREATOR;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String link_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String scene;

    public static final class ProtoAdapter_TipsExtra extends ProtoAdapter<TipsExtra> {
        public ProtoAdapter_TipsExtra() {
            super(FieldEncoding.LENGTH_DELIMITED, TipsExtra.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public TipsExtra redact(TipsExtra tipsExtra) {
            Builder builderNewBuilder = tipsExtra.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(TipsExtra tipsExtra) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, tipsExtra.link_type) + protoAdapter.encodedSizeWithTag(2, tipsExtra.scene) + tipsExtra.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public TipsExtra decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.scene(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.link_type(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, TipsExtra tipsExtra) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, tipsExtra.link_type);
            protoAdapter.encodeWithTag(protoWriter, 2, tipsExtra.scene);
            protoWriter.writeBytes(tipsExtra.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<TipsExtra, Builder> {
        public String link_type;
        public String scene;

        @Override // com.squareup.wire.Message.Builder
        public TipsExtra build() {
            return new TipsExtra(this.link_type, this.scene, buildUnknownFields());
        }

        public Builder link_type(String str) {
            this.link_type = str;
            return this;
        }

        public Builder scene(String str) {
            this.scene = str;
            return this;
        }
    }

    static {
        ProtoAdapter_TipsExtra protoAdapter_TipsExtra = new ProtoAdapter_TipsExtra();
        ADAPTER = protoAdapter_TipsExtra;
        CREATOR = AndroidMessage.newCreator(protoAdapter_TipsExtra);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.link_type = this.link_type;
        builder.scene = this.scene;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            String str = this.link_type;
            int iHashCode3 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            String str2 = this.scene;
            if (str2 != null) {
                iHashCode3 = str2.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.link_type != null) {
            sb.append(", link_type=");
            sb.append(this.link_type);
        }
        if (this.scene != null) {
            sb.append(", scene=");
            sb.append(this.scene);
        }
        sb.replace(0, 2, "TipsExtra{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TipsExtra)) {
            return false;
        }
        TipsExtra tipsExtra = (TipsExtra) obj;
        if (unknownFields().equals(tipsExtra.unknownFields()) && Internal.equals(this.link_type, tipsExtra.link_type) && Internal.equals(this.scene, tipsExtra.scene)) {
            return true;
        }
        return false;
    }

    public TipsExtra(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public TipsExtra(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.link_type = str;
        this.scene = str2;
    }
}
