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
public final class TipsTemplate extends AndroidMessage<TipsTemplate, Builder> {
    public static final ProtoAdapter<TipsTemplate> ADAPTER;
    public static final Parcelable.Creator<TipsTemplate> CREATOR;
    public static final Integer DEFAULT_ACTION;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer action;

    @WireField(adapter = "com.ss.android.ugc.aweme.im.proto.TipsExtra#ADAPTER", tag = 5)
    public final TipsExtra extra;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String link;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    public static final class ProtoAdapter_TipsTemplate extends ProtoAdapter<TipsTemplate> {
        public ProtoAdapter_TipsTemplate() {
            super(FieldEncoding.LENGTH_DELIMITED, TipsTemplate.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public TipsTemplate redact(TipsTemplate tipsTemplate) {
            Builder builderNewBuilder = tipsTemplate.newBuilder();
            TipsExtra tipsExtra = builderNewBuilder.extra;
            if (tipsExtra != null) {
                builderNewBuilder.extra = TipsExtra.ADAPTER.redact(tipsExtra);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(TipsTemplate tipsTemplate) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, tipsTemplate.key) + ProtoAdapter.INT32.encodedSizeWithTag(2, tipsTemplate.action) + protoAdapter.encodedSizeWithTag(3, tipsTemplate.name) + protoAdapter.encodedSizeWithTag(4, tipsTemplate.link) + TipsExtra.ADAPTER.encodedSizeWithTag(5, tipsTemplate.extra) + tipsTemplate.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public TipsTemplate decode(ProtoReader protoReader) {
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
                                        builder.extra(TipsExtra.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.link(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.name(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.action(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.key(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, TipsTemplate tipsTemplate) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, tipsTemplate.key);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, tipsTemplate.action);
            protoAdapter.encodeWithTag(protoWriter, 3, tipsTemplate.name);
            protoAdapter.encodeWithTag(protoWriter, 4, tipsTemplate.link);
            TipsExtra.ADAPTER.encodeWithTag(protoWriter, 5, tipsTemplate.extra);
            protoWriter.writeBytes(tipsTemplate.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<TipsTemplate, Builder> {
        public Integer action;
        public TipsExtra extra;
        public String key;
        public String link;
        public String name;

        @Override // com.squareup.wire.Message.Builder
        public TipsTemplate build() {
            return new TipsTemplate(this.key, this.action, this.name, this.link, this.extra, buildUnknownFields());
        }

        public Builder action(Integer num) {
            this.action = num;
            return this;
        }

        public Builder extra(TipsExtra tipsExtra) {
            this.extra = tipsExtra;
            return this;
        }

        public Builder key(String str) {
            this.key = str;
            return this;
        }

        public Builder link(String str) {
            this.link = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }
    }

    static {
        ProtoAdapter_TipsTemplate protoAdapter_TipsTemplate = new ProtoAdapter_TipsTemplate();
        ADAPTER = protoAdapter_TipsTemplate;
        CREATOR = AndroidMessage.newCreator(protoAdapter_TipsTemplate);
        DEFAULT_ACTION = 0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.key = this.key;
        builder.action = this.action;
        builder.name = this.name;
        builder.link = this.link;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = unknownFields().hashCode() * 37;
            String str = this.key;
            int iHashCode6 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Integer num = this.action;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str2 = this.name;
            if (str2 != null) {
                iHashCode3 = str2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str3 = this.link;
            if (str3 != null) {
                iHashCode4 = str3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            TipsExtra tipsExtra = this.extra;
            if (tipsExtra != null) {
                iHashCode6 = tipsExtra.hashCode();
            }
            int i6 = i5 + iHashCode6;
            this.hashCode = i6;
            return i6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.key != null) {
            sb.append(", key=");
            sb.append(this.key);
        }
        if (this.action != null) {
            sb.append(", action=");
            sb.append(this.action);
        }
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.link != null) {
            sb.append(", link=");
            sb.append(this.link);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "TipsTemplate{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TipsTemplate)) {
            return false;
        }
        TipsTemplate tipsTemplate = (TipsTemplate) obj;
        if (unknownFields().equals(tipsTemplate.unknownFields()) && Internal.equals(this.key, tipsTemplate.key) && Internal.equals(this.action, tipsTemplate.action) && Internal.equals(this.name, tipsTemplate.name) && Internal.equals(this.link, tipsTemplate.link) && Internal.equals(this.extra, tipsTemplate.extra)) {
            return true;
        }
        return false;
    }

    public TipsTemplate(String str, Integer num, String str2, String str3, TipsExtra tipsExtra) {
        this(str, num, str2, str3, tipsExtra, ByteString.EMPTY);
    }

    public TipsTemplate(String str, Integer num, String str2, String str3, TipsExtra tipsExtra, ByteString byteString) {
        super(ADAPTER, byteString);
        this.key = str;
        this.action = num;
        this.name = str2;
        this.link = str3;
        this.extra = tipsExtra;
    }
}
