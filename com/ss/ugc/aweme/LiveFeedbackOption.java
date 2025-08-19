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
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class LiveFeedbackOption extends Message<LiveFeedbackOption, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String key;

    @SerializedName("negative")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public boolean negative;

    @SerializedName("sub_question_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long subQuestionId;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String text;

    @SerializedName("toast_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String toastText;
    public static final Parcelable.Creator<LiveFeedbackOption> CREATOR = new C445510HSg(LiveFeedbackOption.class);
    public static final ProtoAdapter<LiveFeedbackOption> ADAPTER = new ProtoAdapter_LiveFeedbackOption();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.key);
        parcel.writeString(this.text);
        parcel.writeLong(this.subQuestionId);
        parcel.writeByte(this.negative ? (byte) 1 : (byte) 0);
        parcel.writeString(this.toastText);
    }

    public static final class ProtoAdapter_LiveFeedbackOption extends ProtoAdapter<LiveFeedbackOption> {
        public ProtoAdapter_LiveFeedbackOption() {
            super(FieldEncoding.LENGTH_DELIMITED, LiveFeedbackOption.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LiveFeedbackOption liveFeedbackOption) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, liveFeedbackOption.key) + protoAdapter.encodedSizeWithTag(2, liveFeedbackOption.text) + ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(liveFeedbackOption.subQuestionId)) + ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(liveFeedbackOption.negative)) + protoAdapter.encodedSizeWithTag(5, liveFeedbackOption.toastText) + liveFeedbackOption.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LiveFeedbackOption decode(ProtoReader protoReader) {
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
                                        builder.toast_text(ProtoAdapter.STRING.decode(protoReader));
                                    }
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
        public void encode(ProtoWriter protoWriter, LiveFeedbackOption liveFeedbackOption) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, liveFeedbackOption.key);
            protoAdapter.encodeWithTag(protoWriter, 2, liveFeedbackOption.text);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(liveFeedbackOption.subQuestionId));
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(liveFeedbackOption.negative));
            protoAdapter.encodeWithTag(protoWriter, 5, liveFeedbackOption.toastText);
            protoWriter.writeBytes(liveFeedbackOption.unknownFields());
        }
    }

    public LiveFeedbackOption() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LiveFeedbackOption, Builder> {
        public String key;
        public boolean negative;
        public long sub_question_id;
        public String text;
        public String toast_text;

        @Override // com.squareup.wire.Message.Builder
        public LiveFeedbackOption build() {
            return new LiveFeedbackOption(this.key, this.text, Long.valueOf(this.sub_question_id), Boolean.valueOf(this.negative), this.toast_text, buildUnknownFields());
        }

        public Builder key(String str) {
            this.key = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder toast_text(String str) {
            this.toast_text = str;
            return this;
        }

        public Builder negative(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.negative = bool.booleanValue();
            return this;
        }

        public Builder sub_question_id(Long l) {
            if (l == null) {
                return this;
            }
            this.sub_question_id = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.key, this.text, Long.valueOf(this.subQuestionId), Boolean.valueOf(this.negative), this.toastText);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.key = this.key;
        builder.text = this.text;
        builder.sub_question_id = this.subQuestionId;
        builder.negative = this.negative;
        builder.toast_text = this.toastText;
        builder.addUnknownFields(unknownFields());
        return builder;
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
        sb.append(", sub_question_id=");
        sb.append(this.subQuestionId);
        sb.append(", negative=");
        sb.append(this.negative);
        if (this.toastText != null) {
            sb.append(", toast_text=");
            sb.append(this.toastText);
        }
        sb.replace(0, 2, "LiveFeedbackOption{");
        sb.append('}');
        return sb.toString();
    }

    public LiveFeedbackOption(Parcel parcel) {
        boolean z;
        super(parcel);
        this.key = parcel.readString();
        this.text = parcel.readString();
        this.subQuestionId = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.negative = z;
        this.toastText = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LiveFeedbackOption)) {
            return false;
        }
        LiveFeedbackOption liveFeedbackOption = (LiveFeedbackOption) obj;
        if (unknownFields().equals(liveFeedbackOption.unknownFields()) && Internal.equals(this.key, liveFeedbackOption.key) && Internal.equals(this.text, liveFeedbackOption.text) && Internal.equals(Long.valueOf(this.subQuestionId), Long.valueOf(liveFeedbackOption.subQuestionId)) && Internal.equals(Boolean.valueOf(this.negative), Boolean.valueOf(liveFeedbackOption.negative)) && Internal.equals(this.toastText, liveFeedbackOption.toastText)) {
            return true;
        }
        return false;
    }

    public LiveFeedbackOption(String str, String str2, Long l, Boolean bool, String str3) {
        this(str, str2, l, bool, str3, ByteString.EMPTY);
    }

    public LiveFeedbackOption(String str, String str2, Long l, Boolean bool, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.key = str;
        this.text = str2;
        this.subQuestionId = l.longValue();
        this.negative = bool.booleanValue();
        this.toastText = str3;
    }
}
