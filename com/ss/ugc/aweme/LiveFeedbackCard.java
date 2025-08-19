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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class LiveFeedbackCard extends Message<LiveFeedbackCard, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("condition")
    @WireField(adapter = "com.ss.ugc.aweme.LiveFeedbackCondition#ADAPTER", tag = 5)
    public LiveFeedbackCondition condition;

    @SerializedName("feedback_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long feedbackId;

    @SerializedName("feedback_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int feedbackType;

    @SerializedName("negative_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String negativeText;

    @SerializedName("question")
    @WireField(adapter = "com.ss.ugc.aweme.LiveFeedbackQuestion#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public List<LiveFeedbackQuestion> question;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String title;
    public static final Parcelable.Creator<LiveFeedbackCard> CREATOR = new C445510HSg(LiveFeedbackCard.class);
    public static final ProtoAdapter<LiveFeedbackCard> ADAPTER = new ProtoAdapter_LiveFeedbackCard();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeLong(this.feedbackId);
        parcel.writeInt(this.feedbackType);
        parcel.writeTypedList(this.question);
        parcel.writeParcelable(this.condition, i);
        parcel.writeString(this.negativeText);
    }

    public static final class ProtoAdapter_LiveFeedbackCard extends ProtoAdapter<LiveFeedbackCard> {
        public ProtoAdapter_LiveFeedbackCard() {
            super(FieldEncoding.LENGTH_DELIMITED, LiveFeedbackCard.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LiveFeedbackCard liveFeedbackCard) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, liveFeedbackCard.title) + ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(liveFeedbackCard.feedbackId)) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(liveFeedbackCard.feedbackType)) + LiveFeedbackQuestion.ADAPTER.asRepeated().encodedSizeWithTag(4, liveFeedbackCard.question) + LiveFeedbackCondition.ADAPTER.encodedSizeWithTag(5, liveFeedbackCard.condition) + protoAdapter.encodedSizeWithTag(6, liveFeedbackCard.negativeText) + liveFeedbackCard.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LiveFeedbackCard decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.feedback_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.feedback_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.question.add(LiveFeedbackQuestion.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.condition(LiveFeedbackCondition.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.negative_text(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, LiveFeedbackCard liveFeedbackCard) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, liveFeedbackCard.title);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(liveFeedbackCard.feedbackId));
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(liveFeedbackCard.feedbackType));
            LiveFeedbackQuestion.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, liveFeedbackCard.question);
            LiveFeedbackCondition.ADAPTER.encodeWithTag(protoWriter, 5, liveFeedbackCard.condition);
            protoAdapter.encodeWithTag(protoWriter, 6, liveFeedbackCard.negativeText);
            protoWriter.writeBytes(liveFeedbackCard.unknownFields());
        }
    }

    public LiveFeedbackCard() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LiveFeedbackCard, Builder> {
        public LiveFeedbackCondition condition;
        public long feedback_id;
        public int feedback_type;
        public String negative_text;
        public List<LiveFeedbackQuestion> question = Internal.newMutableList();
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public LiveFeedbackCard build() {
            return new LiveFeedbackCard(this.title, Long.valueOf(this.feedback_id), Integer.valueOf(this.feedback_type), this.question, this.condition, this.negative_text, buildUnknownFields());
        }

        public Builder condition(LiveFeedbackCondition liveFeedbackCondition) {
            this.condition = liveFeedbackCondition;
            return this;
        }

        public Builder negative_text(String str) {
            this.negative_text = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder question(List<LiveFeedbackQuestion> list) {
            Internal.checkElementsNotNull(list);
            this.question = list;
            return this;
        }

        public Builder feedback_id(Long l) {
            if (l == null) {
                return this;
            }
            this.feedback_id = l.longValue();
            return this;
        }

        public Builder feedback_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.feedback_type = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.title, Long.valueOf(this.feedbackId), Integer.valueOf(this.feedbackType), this.question, this.condition, this.negativeText);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.feedback_id = this.feedbackId;
        builder.feedback_type = this.feedbackType;
        builder.question = Internal.copyOf("question", this.question);
        builder.condition = this.condition;
        builder.negative_text = this.negativeText;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        sb.append(", feedback_id=");
        sb.append(this.feedbackId);
        sb.append(", feedback_type=");
        sb.append(this.feedbackType);
        List<LiveFeedbackQuestion> list = this.question;
        if (list != null && !list.isEmpty()) {
            sb.append(", question=");
            sb.append(this.question);
        }
        if (this.condition != null) {
            sb.append(", condition=");
            sb.append(this.condition);
        }
        if (this.negativeText != null) {
            sb.append(", negative_text=");
            sb.append(this.negativeText);
        }
        sb.replace(0, 2, "LiveFeedbackCard{");
        sb.append('}');
        return sb.toString();
    }

    public LiveFeedbackCard(Parcel parcel) {
        super(parcel);
        this.title = parcel.readString();
        this.feedbackId = parcel.readLong();
        this.feedbackType = parcel.readInt();
        this.question = parcel.createTypedArrayList(LiveFeedbackQuestion.CREATOR);
        this.condition = (LiveFeedbackCondition) parcel.readParcelable(LiveFeedbackCondition.class.getClassLoader());
        this.negativeText = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LiveFeedbackCard)) {
            return false;
        }
        LiveFeedbackCard liveFeedbackCard = (LiveFeedbackCard) obj;
        if (unknownFields().equals(liveFeedbackCard.unknownFields()) && Internal.equals(this.title, liveFeedbackCard.title) && Internal.equals(Long.valueOf(this.feedbackId), Long.valueOf(liveFeedbackCard.feedbackId)) && Internal.equals(Integer.valueOf(this.feedbackType), Integer.valueOf(liveFeedbackCard.feedbackType)) && Internal.equals(this.question, liveFeedbackCard.question) && Internal.equals(this.condition, liveFeedbackCard.condition) && Internal.equals(this.negativeText, liveFeedbackCard.negativeText)) {
            return true;
        }
        return false;
    }

    public LiveFeedbackCard(String str, Long l, Integer num, List<LiveFeedbackQuestion> list, LiveFeedbackCondition liveFeedbackCondition, String str2) {
        this(str, l, num, list, liveFeedbackCondition, str2, ByteString.EMPTY);
    }

    public LiveFeedbackCard(String str, Long l, Integer num, List<LiveFeedbackQuestion> list, LiveFeedbackCondition liveFeedbackCondition, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.feedbackId = l.longValue();
        this.feedbackType = num.intValue();
        this.question = Internal.immutableCopyOf("question", list);
        this.condition = liveFeedbackCondition;
        this.negativeText = str2;
    }
}
