package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class Question extends Message<Question, Builder> {
    public static final ProtoAdapter<Question> ADAPTER = new ProtoAdapter_Question();
    public static final long serialVersionUID = 0;

    @SerializedName("options")
    @WireField(adapter = "com.ss.ugc.aweme.Option#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public List<Option> options;

    @SerializedName("question_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public Long questionId;

    @SerializedName("question_key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String questionKey;

    @SerializedName("question_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String questionText;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public Long type;

    public static final class ProtoAdapter_Question extends ProtoAdapter<Question> {
        public ProtoAdapter_Question() {
            super(FieldEncoding.LENGTH_DELIMITED, Question.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(Question question) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, question.questionKey) + protoAdapter.encodedSizeWithTag(2, question.questionText);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, question.type) + Option.ADAPTER.asRepeated().encodedSizeWithTag(4, question.options) + protoAdapter2.encodedSizeWithTag(5, question.questionId) + question.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Question decode(ProtoReader protoReader) {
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
                                        builder.question_id(ProtoAdapter.INT64.decode(protoReader));
                                    }
                                } else {
                                    builder.options.add(Option.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.type(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.question_text(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.question_key(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, Question question) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, question.questionKey);
            protoAdapter.encodeWithTag(protoWriter, 2, question.questionText);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 3, question.type);
            Option.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, question.options);
            protoAdapter2.encodeWithTag(protoWriter, 5, question.questionId);
            protoWriter.writeBytes(question.unknownFields());
        }
    }

    public Question() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<Question, Builder> {
        public List<Option> options = Internal.newMutableList();
        public Long question_id;
        public String question_key;
        public String question_text;
        public Long type;

        @Override // com.squareup.wire.Message.Builder
        public Question build() {
            return new Question(this.question_key, this.question_text, this.type, this.options, this.question_id, buildUnknownFields());
        }

        public Builder question_id(Long l) {
            this.question_id = l;
            return this;
        }

        public Builder question_key(String str) {
            this.question_key = str;
            return this;
        }

        public Builder question_text(String str) {
            this.question_text = str;
            return this;
        }

        public Builder type(Long l) {
            this.type = l;
            return this;
        }

        public Builder options(List<Option> list) {
            Internal.checkElementsNotNull(list);
            this.options = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.question_key = this.questionKey;
        builder.question_text = this.questionText;
        builder.type = this.type;
        builder.options = Internal.copyOf("options", this.options);
        builder.question_id = this.questionId;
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
            String str = this.questionKey;
            int iHashCode5 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            String str2 = this.questionText;
            if (str2 != null) {
                iHashCode2 = str2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.type;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int iHashCode6 = (((i3 + iHashCode3) * 37) + this.options.hashCode()) * 37;
            Long l2 = this.questionId;
            if (l2 != null) {
                iHashCode5 = l2.hashCode();
            }
            int i4 = iHashCode6 + iHashCode5;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.questionKey != null) {
            sb.append(", question_key=");
            sb.append(this.questionKey);
        }
        if (this.questionText != null) {
            sb.append(", question_text=");
            sb.append(this.questionText);
        }
        if (this.type != null) {
            sb.append(", type=");
            sb.append(this.type);
        }
        if (!this.options.isEmpty()) {
            sb.append(", options=");
            sb.append(this.options);
        }
        if (this.questionId != null) {
            sb.append(", question_id=");
            sb.append(this.questionId);
        }
        sb.replace(0, 2, "Question{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Question)) {
            return false;
        }
        Question question = (Question) obj;
        if (unknownFields().equals(question.unknownFields()) && Internal.equals(this.questionKey, question.questionKey) && Internal.equals(this.questionText, question.questionText) && Internal.equals(this.type, question.type) && this.options.equals(question.options) && Internal.equals(this.questionId, question.questionId)) {
            return true;
        }
        return false;
    }

    public Question(String str, String str2, Long l, List<Option> list, Long l2) {
        this(str, str2, l, list, l2, ByteString.EMPTY);
    }

    public Question(String str, String str2, Long l, List<Option> list, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.questionKey = str;
        this.questionText = str2;
        this.type = l;
        this.options = Internal.immutableCopyOf("options", list);
        this.questionId = l2;
    }
}
