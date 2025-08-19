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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class LiveFeedbackQuestion extends Message<LiveFeedbackQuestion, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("options")
    @WireField(adapter = "com.ss.ugc.aweme.LiveFeedbackOption#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public List<LiveFeedbackOption> options;

    @SerializedName("question_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long questionId;

    @SerializedName("question_key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String questionKey;

    @SerializedName("question_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String questionText;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long type;
    public static final Parcelable.Creator<LiveFeedbackQuestion> CREATOR = new C445510HSg(LiveFeedbackQuestion.class);
    public static final ProtoAdapter<LiveFeedbackQuestion> ADAPTER = new ProtoAdapter_LiveFeedbackQuestion();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.questionKey);
        parcel.writeString(this.questionText);
        parcel.writeLong(this.type);
        parcel.writeTypedList(this.options);
        parcel.writeLong(this.questionId);
    }

    public static final class ProtoAdapter_LiveFeedbackQuestion extends ProtoAdapter<LiveFeedbackQuestion> {
        public ProtoAdapter_LiveFeedbackQuestion() {
            super(FieldEncoding.LENGTH_DELIMITED, LiveFeedbackQuestion.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LiveFeedbackQuestion decode(ProtoReader protoReader) {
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
                                    builder.options.add(LiveFeedbackOption.ADAPTER.decode(protoReader));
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
        public int encodedSize(LiveFeedbackQuestion liveFeedbackQuestion) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, liveFeedbackQuestion.questionKey) + protoAdapter.encodedSizeWithTag(2, liveFeedbackQuestion.questionText);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, Long.valueOf(liveFeedbackQuestion.type)) + LiveFeedbackOption.ADAPTER.asRepeated().encodedSizeWithTag(4, liveFeedbackQuestion.options) + protoAdapter2.encodedSizeWithTag(5, Long.valueOf(liveFeedbackQuestion.questionId)) + liveFeedbackQuestion.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LiveFeedbackQuestion liveFeedbackQuestion) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, liveFeedbackQuestion.questionKey);
            protoAdapter.encodeWithTag(protoWriter, 2, liveFeedbackQuestion.questionText);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 3, Long.valueOf(liveFeedbackQuestion.type));
            LiveFeedbackOption.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, liveFeedbackQuestion.options);
            protoAdapter2.encodeWithTag(protoWriter, 5, Long.valueOf(liveFeedbackQuestion.questionId));
            protoWriter.writeBytes(liveFeedbackQuestion.unknownFields());
        }
    }

    public LiveFeedbackQuestion() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LiveFeedbackQuestion, Builder> {
        public List<LiveFeedbackOption> options = Internal.newMutableList();
        public long question_id;
        public String question_key;
        public String question_text;
        public long type;

        @Override // com.squareup.wire.Message.Builder
        public LiveFeedbackQuestion build() {
            return new LiveFeedbackQuestion(this.question_key, this.question_text, Long.valueOf(this.type), this.options, Long.valueOf(this.question_id), buildUnknownFields());
        }

        public Builder question_key(String str) {
            this.question_key = str;
            return this;
        }

        public Builder question_text(String str) {
            this.question_text = str;
            return this;
        }

        public Builder options(List<LiveFeedbackOption> list) {
            Internal.checkElementsNotNull(list);
            this.options = list;
            return this;
        }

        public Builder question_id(Long l) {
            if (l == null) {
                return this;
            }
            this.question_id = l.longValue();
            return this;
        }

        public Builder type(Long l) {
            if (l == null) {
                return this;
            }
            this.type = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.questionKey, this.questionText, Long.valueOf(this.type), this.options, Long.valueOf(this.questionId));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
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
        sb.append(", type=");
        sb.append(this.type);
        List<LiveFeedbackOption> list = this.options;
        if (list != null && !list.isEmpty()) {
            sb.append(", options=");
            sb.append(this.options);
        }
        sb.append(", question_id=");
        sb.append(this.questionId);
        sb.replace(0, 2, "LiveFeedbackQuestion{");
        sb.append('}');
        return sb.toString();
    }

    public LiveFeedbackQuestion(Parcel parcel) {
        super(parcel);
        this.questionKey = parcel.readString();
        this.questionText = parcel.readString();
        this.type = parcel.readLong();
        this.options = parcel.createTypedArrayList(LiveFeedbackOption.CREATOR);
        this.questionId = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LiveFeedbackQuestion)) {
            return false;
        }
        LiveFeedbackQuestion liveFeedbackQuestion = (LiveFeedbackQuestion) obj;
        if (unknownFields().equals(liveFeedbackQuestion.unknownFields()) && Internal.equals(this.questionKey, liveFeedbackQuestion.questionKey) && Internal.equals(this.questionText, liveFeedbackQuestion.questionText) && Internal.equals(Long.valueOf(this.type), Long.valueOf(liveFeedbackQuestion.type)) && Internal.equals(this.options, liveFeedbackQuestion.options) && Internal.equals(Long.valueOf(this.questionId), Long.valueOf(liveFeedbackQuestion.questionId))) {
            return true;
        }
        return false;
    }

    public LiveFeedbackQuestion(String str, String str2, Long l, List<LiveFeedbackOption> list, Long l2) {
        this(str, str2, l, list, l2, ByteString.EMPTY);
    }

    public LiveFeedbackQuestion(String str, String str2, Long l, List<LiveFeedbackOption> list, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.questionKey = str;
        this.questionText = str2;
        this.type = l.longValue();
        this.options = Internal.immutableCopyOf("options", list);
        this.questionId = l2.longValue();
    }
}
