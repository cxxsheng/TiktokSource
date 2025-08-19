package com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws;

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

/* loaded from: classes49.dex */
public final class RecommendQuickReply extends AndroidMessage<RecommendQuickReply, Builder> {
    public static final ProtoAdapter<RecommendQuickReply> ADAPTER;
    public static final Parcelable.Creator<RecommendQuickReply> CREATOR;
    public static final Long DEFAULT_ID;
    public static final Long DEFAULT_INDEX;
    public static final Long DEFAULT_SOURCE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String layer_icon_dark;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String layer_icon_light;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String panel_icon_dark;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String panel_icon_light;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long source;

    public static final class ProtoAdapter_RecommendQuickReply extends ProtoAdapter<RecommendQuickReply> {
        public ProtoAdapter_RecommendQuickReply() {
            super(FieldEncoding.LENGTH_DELIMITED, RecommendQuickReply.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public RecommendQuickReply redact(RecommendQuickReply recommendQuickReply) {
            Builder builderNewBuilder = recommendQuickReply.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RecommendQuickReply recommendQuickReply) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, recommendQuickReply.id) + protoAdapter.encodedSizeWithTag(2, recommendQuickReply.source) + protoAdapter.encodedSizeWithTag(3, recommendQuickReply.index);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, recommendQuickReply.content) + protoAdapter2.encodedSizeWithTag(5, recommendQuickReply.layer_icon_dark) + protoAdapter2.encodedSizeWithTag(6, recommendQuickReply.layer_icon_light) + protoAdapter2.encodedSizeWithTag(7, recommendQuickReply.panel_icon_dark) + protoAdapter2.encodedSizeWithTag(8, recommendQuickReply.panel_icon_light) + recommendQuickReply.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RecommendQuickReply decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.source(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.content(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.layer_icon_dark(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.layer_icon_light(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.panel_icon_dark(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.panel_icon_light(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, RecommendQuickReply recommendQuickReply) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, recommendQuickReply.id);
            protoAdapter.encodeWithTag(protoWriter, 2, recommendQuickReply.source);
            protoAdapter.encodeWithTag(protoWriter, 3, recommendQuickReply.index);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 4, recommendQuickReply.content);
            protoAdapter2.encodeWithTag(protoWriter, 5, recommendQuickReply.layer_icon_dark);
            protoAdapter2.encodeWithTag(protoWriter, 6, recommendQuickReply.layer_icon_light);
            protoAdapter2.encodeWithTag(protoWriter, 7, recommendQuickReply.panel_icon_dark);
            protoAdapter2.encodeWithTag(protoWriter, 8, recommendQuickReply.panel_icon_light);
            protoWriter.writeBytes(recommendQuickReply.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<RecommendQuickReply, Builder> {
        public String content;
        public Long id;
        public Long index;
        public String layer_icon_dark;
        public String layer_icon_light;
        public String panel_icon_dark;
        public String panel_icon_light;
        public Long source;

        @Override // com.squareup.wire.Message.Builder
        public RecommendQuickReply build() {
            return new RecommendQuickReply(this.id, this.source, this.index, this.content, this.layer_icon_dark, this.layer_icon_light, this.panel_icon_dark, this.panel_icon_light, buildUnknownFields());
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }

        public Builder id(Long l) {
            this.id = l;
            return this;
        }

        public Builder index(Long l) {
            this.index = l;
            return this;
        }

        public Builder layer_icon_dark(String str) {
            this.layer_icon_dark = str;
            return this;
        }

        public Builder layer_icon_light(String str) {
            this.layer_icon_light = str;
            return this;
        }

        public Builder panel_icon_dark(String str) {
            this.panel_icon_dark = str;
            return this;
        }

        public Builder panel_icon_light(String str) {
            this.panel_icon_light = str;
            return this;
        }

        public Builder source(Long l) {
            this.source = l;
            return this;
        }
    }

    static {
        ProtoAdapter_RecommendQuickReply protoAdapter_RecommendQuickReply = new ProtoAdapter_RecommendQuickReply();
        ADAPTER = protoAdapter_RecommendQuickReply;
        CREATOR = AndroidMessage.newCreator(protoAdapter_RecommendQuickReply);
        DEFAULT_ID = 0L;
        DEFAULT_SOURCE = 0L;
        DEFAULT_INDEX = 0L;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.source = this.source;
        builder.index = this.index;
        builder.content = this.content;
        builder.layer_icon_dark = this.layer_icon_dark;
        builder.layer_icon_light = this.layer_icon_light;
        builder.panel_icon_dark = this.panel_icon_dark;
        builder.panel_icon_light = this.panel_icon_light;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode8 = unknownFields().hashCode() * 37;
            Long l = this.id;
            int iHashCode9 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode8 + iHashCode) * 37;
            Long l2 = this.source;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l3 = this.index;
            if (l3 != null) {
                iHashCode3 = l3.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str = this.content;
            if (str != null) {
                iHashCode4 = str.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str2 = this.layer_icon_dark;
            if (str2 != null) {
                iHashCode5 = str2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str3 = this.layer_icon_light;
            if (str3 != null) {
                iHashCode6 = str3.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            String str4 = this.panel_icon_dark;
            if (str4 != null) {
                iHashCode7 = str4.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            String str5 = this.panel_icon_light;
            if (str5 != null) {
                iHashCode9 = str5.hashCode();
            }
            int i9 = i8 + iHashCode9;
            this.hashCode = i9;
            return i9;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.source != null) {
            sb.append(", source=");
            sb.append(this.source);
        }
        if (this.index != null) {
            sb.append(", index=");
            sb.append(this.index);
        }
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        if (this.layer_icon_dark != null) {
            sb.append(", layer_icon_dark=");
            sb.append(this.layer_icon_dark);
        }
        if (this.layer_icon_light != null) {
            sb.append(", layer_icon_light=");
            sb.append(this.layer_icon_light);
        }
        if (this.panel_icon_dark != null) {
            sb.append(", panel_icon_dark=");
            sb.append(this.panel_icon_dark);
        }
        if (this.panel_icon_light != null) {
            sb.append(", panel_icon_light=");
            sb.append(this.panel_icon_light);
        }
        sb.replace(0, 2, "RecommendQuickReply{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RecommendQuickReply)) {
            return false;
        }
        RecommendQuickReply recommendQuickReply = (RecommendQuickReply) obj;
        if (unknownFields().equals(recommendQuickReply.unknownFields()) && Internal.equals(this.id, recommendQuickReply.id) && Internal.equals(this.source, recommendQuickReply.source) && Internal.equals(this.index, recommendQuickReply.index) && Internal.equals(this.content, recommendQuickReply.content) && Internal.equals(this.layer_icon_dark, recommendQuickReply.layer_icon_dark) && Internal.equals(this.layer_icon_light, recommendQuickReply.layer_icon_light) && Internal.equals(this.panel_icon_dark, recommendQuickReply.panel_icon_dark) && Internal.equals(this.panel_icon_light, recommendQuickReply.panel_icon_light)) {
            return true;
        }
        return false;
    }

    public RecommendQuickReply(Long l, Long l2, Long l3, String str, String str2, String str3, String str4, String str5) {
        this(l, l2, l3, str, str2, str3, str4, str5, ByteString.EMPTY);
    }

    public RecommendQuickReply(Long l, Long l2, Long l3, String str, String str2, String str3, String str4, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = l;
        this.source = l2;
        this.index = l3;
        this.content = str;
        this.layer_icon_dark = str2;
        this.layer_icon_light = str3;
        this.panel_icon_dark = str4;
        this.panel_icon_light = str5;
    }
}
