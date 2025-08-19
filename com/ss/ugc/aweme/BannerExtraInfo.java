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
public final class BannerExtraInfo extends Message<BannerExtraInfo, Builder> {
    public static final ProtoAdapter<BannerExtraInfo> ADAPTER = new ProtoAdapter_BannerExtraInfo();
    public static final long serialVersionUID = 0;

    @SerializedName("enable_select")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public boolean enableSelect;

    @SerializedName("exclusive")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean exclusive;

    @SerializedName("selected")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean selected;

    @SerializedName("source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String source;

    @SerializedName("weight")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long weight;

    public static final class ProtoAdapter_BannerExtraInfo extends ProtoAdapter<BannerExtraInfo> {
        public ProtoAdapter_BannerExtraInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, BannerExtraInfo.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BannerExtraInfo decode(ProtoReader protoReader) {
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
                                        builder.source(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.enable_select(ProtoAdapter.BOOL.decode(protoReader));
                                }
                            } else {
                                builder.selected(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.weight(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.exclusive(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BannerExtraInfo bannerExtraInfo) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            return protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(bannerExtraInfo.exclusive)) + ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(bannerExtraInfo.weight)) + protoAdapter.encodedSizeWithTag(3, Boolean.valueOf(bannerExtraInfo.selected)) + protoAdapter.encodedSizeWithTag(4, Boolean.valueOf(bannerExtraInfo.enableSelect)) + ProtoAdapter.STRING.encodedSizeWithTag(5, bannerExtraInfo.source) + bannerExtraInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BannerExtraInfo bannerExtraInfo) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(bannerExtraInfo.exclusive));
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(bannerExtraInfo.weight));
            protoAdapter.encodeWithTag(protoWriter, 3, Boolean.valueOf(bannerExtraInfo.selected));
            protoAdapter.encodeWithTag(protoWriter, 4, Boolean.valueOf(bannerExtraInfo.enableSelect));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, bannerExtraInfo.source);
            protoWriter.writeBytes(bannerExtraInfo.unknownFields());
        }
    }

    public BannerExtraInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<BannerExtraInfo, Builder> {
        public boolean enable_select;
        public boolean exclusive;
        public boolean selected;
        public String source;
        public long weight;

        @Override // com.squareup.wire.Message.Builder
        public BannerExtraInfo build() {
            return new BannerExtraInfo(Boolean.valueOf(this.exclusive), Long.valueOf(this.weight), Boolean.valueOf(this.selected), Boolean.valueOf(this.enable_select), this.source, buildUnknownFields());
        }

        public Builder source(String str) {
            this.source = str;
            return this;
        }

        public Builder enable_select(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.enable_select = bool.booleanValue();
            return this;
        }

        public Builder exclusive(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.exclusive = bool.booleanValue();
            return this;
        }

        public Builder selected(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.selected = bool.booleanValue();
            return this;
        }

        public Builder weight(Long l) {
            if (l == null) {
                return this;
            }
            this.weight = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.exclusive), Long.valueOf(this.weight), Boolean.valueOf(this.selected), Boolean.valueOf(this.enableSelect), this.source);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.exclusive = this.exclusive;
        builder.weight = this.weight;
        builder.selected = this.selected;
        builder.enable_select = this.enableSelect;
        builder.source = this.source;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", exclusive=");
        sb.append(this.exclusive);
        sb.append(", weight=");
        sb.append(this.weight);
        sb.append(", selected=");
        sb.append(this.selected);
        sb.append(", enable_select=");
        sb.append(this.enableSelect);
        if (this.source != null) {
            sb.append(", source=");
            sb.append(this.source);
        }
        sb.replace(0, 2, "BannerExtraInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BannerExtraInfo)) {
            return false;
        }
        BannerExtraInfo bannerExtraInfo = (BannerExtraInfo) obj;
        if (unknownFields().equals(bannerExtraInfo.unknownFields()) && Internal.equals(Boolean.valueOf(this.exclusive), Boolean.valueOf(bannerExtraInfo.exclusive)) && Internal.equals(Long.valueOf(this.weight), Long.valueOf(bannerExtraInfo.weight)) && Internal.equals(Boolean.valueOf(this.selected), Boolean.valueOf(bannerExtraInfo.selected)) && Internal.equals(Boolean.valueOf(this.enableSelect), Boolean.valueOf(bannerExtraInfo.enableSelect)) && Internal.equals(this.source, bannerExtraInfo.source)) {
            return true;
        }
        return false;
    }

    public BannerExtraInfo(Boolean bool, Long l, Boolean bool2, Boolean bool3, String str) {
        this(bool, l, bool2, bool3, str, ByteString.EMPTY);
    }

    public BannerExtraInfo(Boolean bool, Long l, Boolean bool2, Boolean bool3, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.exclusive = bool.booleanValue();
        this.weight = l.longValue();
        this.selected = bool2.booleanValue();
        this.enableSelect = bool3.booleanValue();
        this.source = str;
    }
}
