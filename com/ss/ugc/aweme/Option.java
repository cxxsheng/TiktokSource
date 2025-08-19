package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class Option extends Message<Option, Builder> {
    public static final ProtoAdapter<Option> ADAPTER = new ProtoAdapter_Option();
    public static final long serialVersionUID = 0;

    @SerializedName("key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String key;

    @SerializedName("negative")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public Boolean negative;

    @SerializedName("sub_question_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public Long subQuestionId;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String text;

    public static final class ProtoAdapter_Option extends ProtoAdapter<Option> {
        public ProtoAdapter_Option() {
            super(FieldEncoding.LENGTH_DELIMITED, Option.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(Option option) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, option.key) + protoAdapter.encodedSizeWithTag(2, option.text) + ProtoAdapter.INT64.encodedSizeWithTag(3, option.subQuestionId) + ProtoAdapter.BOOL.encodedSizeWithTag(4, option.negative) + option.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Option decode(ProtoReader protoReader) {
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
                                    builder.negative(ProtoAdapter.BOOL.decode(protoReader));
                                }
                            } else {
                                builder.sub_question_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, Option option) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, option.key);
            protoAdapter.encodeWithTag(protoWriter, 2, option.text);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, option.subQuestionId);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, option.negative);
            protoWriter.writeBytes(option.unknownFields());
        }
    }

    public Option() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<Option, Builder> {
        public String key;
        public Boolean negative;
        public Long sub_question_id;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public Option build() {
            return new Option(this.key, this.text, this.sub_question_id, this.negative, buildUnknownFields());
        }

        public Builder key(String str) {
            this.key = str;
            return this;
        }

        public Builder negative(Boolean bool) {
            this.negative = bool;
            return this;
        }

        public Builder sub_question_id(Long l) {
            this.sub_question_id = l;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.key = this.key;
        builder.text = this.text;
        builder.sub_question_id = this.subQuestionId;
        builder.negative = this.negative;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = unknownFields().hashCode() * 37;
            String str = this.key;
            int iHashCode5 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            String str2 = this.text;
            if (str2 != null) {
                iHashCode2 = str2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.subQuestionId;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Boolean bool = this.negative;
            if (bool != null) {
                iHashCode5 = bool.hashCode();
            }
            int i5 = i4 + iHashCode5;
            this.hashCode = i5;
            return i5;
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
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.subQuestionId != null) {
            sb.append(", sub_question_id=");
            sb.append(this.subQuestionId);
        }
        if (this.negative != null) {
            sb.append(", negative=");
            sb.append(this.negative);
        }
        sb.replace(0, 2, "Option{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Option)) {
            return false;
        }
        Option option = (Option) obj;
        if (unknownFields().equals(option.unknownFields()) && Internal.equals(this.key, option.key) && Internal.equals(this.text, option.text) && Internal.equals(this.subQuestionId, option.subQuestionId) && Internal.equals(this.negative, option.negative)) {
            return true;
        }
        return false;
    }

    public Option(String str, String str2, Long l, Boolean bool) {
        this(str, str2, l, bool, ByteString.EMPTY);
    }

    public Option(String str, String str2, Long l, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.key = str;
        this.text = str2;
        this.subQuestionId = l;
        this.negative = bool;
    }
}
