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
public final class QuestionStickerStruct extends Message<QuestionStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("asked_user_info")
    @WireField(adapter = "com.ss.ugc.aweme.QaUserInfo#ADAPTER", tag = 4)
    public QaUserInfo askedUserInfo;

    @SerializedName("is_reply")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public boolean isReply;

    @SerializedName("question_author_info")
    @WireField(adapter = "com.ss.ugc.aweme.QaUserInfo#ADAPTER", tag = 3)
    public QaUserInfo questionAuthorInfo;

    @SerializedName("question_comment")
    @WireField(adapter = "com.ss.ugc.aweme.QaCommentStruct#ADAPTER", tag = 11)
    public QaCommentStruct questionComment;

    @SerializedName("question_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String questionId;

    @SerializedName("question_review_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public int questionReviewStatus;

    @SerializedName("question_source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int questionSource;

    @SerializedName("question_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String questionText;

    @SerializedName("question_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int questionType;

    @SerializedName("reply_author_info_list")
    @WireField(adapter = "com.ss.ugc.aweme.ReplyAuthorInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public List<ReplyAuthorInfo> replyAuthorInfoList;

    @SerializedName("total_reply_cnt")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public int totalReplyCnt;
    public static final Parcelable.Creator<QuestionStickerStruct> CREATOR = new C445510HSg(QuestionStickerStruct.class);
    public static final ProtoAdapter<QuestionStickerStruct> ADAPTER = new ProtoAdapter_QuestionStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.questionId);
        parcel.writeInt(this.questionType);
        parcel.writeParcelable(this.questionAuthorInfo, i);
        parcel.writeParcelable(this.askedUserInfo, i);
        parcel.writeTypedList(this.replyAuthorInfoList);
        parcel.writeInt(this.questionSource);
        parcel.writeString(this.questionText);
        parcel.writeByte(this.isReply ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.totalReplyCnt);
        parcel.writeInt(this.questionReviewStatus);
        parcel.writeParcelable(this.questionComment, i);
    }

    public static final class ProtoAdapter_QuestionStickerStruct extends ProtoAdapter<QuestionStickerStruct> {
        public ProtoAdapter_QuestionStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, QuestionStickerStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public QuestionStickerStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.question_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.question_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.question_author_info(QaUserInfo.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.asked_user_info(QaUserInfo.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.reply_author_info_list.add(ReplyAuthorInfo.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.question_source(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.question_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.is_reply(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 9:
                            builder.total_reply_cnt(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 10:
                            builder.question_review_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 11:
                            builder.question_comment(QaCommentStruct.ADAPTER.decode(protoReader));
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
        public int encodedSize(QuestionStickerStruct questionStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, questionStickerStruct.questionId);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Integer.valueOf(questionStickerStruct.questionType));
            ProtoAdapter<QaUserInfo> protoAdapter3 = QaUserInfo.ADAPTER;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(3, questionStickerStruct.questionAuthorInfo) + protoAdapter3.encodedSizeWithTag(4, questionStickerStruct.askedUserInfo) + ReplyAuthorInfo.ADAPTER.asRepeated().encodedSizeWithTag(5, questionStickerStruct.replyAuthorInfoList) + protoAdapter2.encodedSizeWithTag(6, Integer.valueOf(questionStickerStruct.questionSource)) + protoAdapter.encodedSizeWithTag(7, questionStickerStruct.questionText) + ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(questionStickerStruct.isReply)) + protoAdapter2.encodedSizeWithTag(9, Integer.valueOf(questionStickerStruct.totalReplyCnt)) + protoAdapter2.encodedSizeWithTag(10, Integer.valueOf(questionStickerStruct.questionReviewStatus)) + QaCommentStruct.ADAPTER.encodedSizeWithTag(11, questionStickerStruct.questionComment) + questionStickerStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, QuestionStickerStruct questionStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, questionStickerStruct.questionId);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, Integer.valueOf(questionStickerStruct.questionType));
            ProtoAdapter<QaUserInfo> protoAdapter3 = QaUserInfo.ADAPTER;
            protoAdapter3.encodeWithTag(protoWriter, 3, questionStickerStruct.questionAuthorInfo);
            protoAdapter3.encodeWithTag(protoWriter, 4, questionStickerStruct.askedUserInfo);
            ReplyAuthorInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, questionStickerStruct.replyAuthorInfoList);
            protoAdapter2.encodeWithTag(protoWriter, 6, Integer.valueOf(questionStickerStruct.questionSource));
            protoAdapter.encodeWithTag(protoWriter, 7, questionStickerStruct.questionText);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(questionStickerStruct.isReply));
            protoAdapter2.encodeWithTag(protoWriter, 9, Integer.valueOf(questionStickerStruct.totalReplyCnt));
            protoAdapter2.encodeWithTag(protoWriter, 10, Integer.valueOf(questionStickerStruct.questionReviewStatus));
            QaCommentStruct.ADAPTER.encodeWithTag(protoWriter, 11, questionStickerStruct.questionComment);
            protoWriter.writeBytes(questionStickerStruct.unknownFields());
        }
    }

    public QuestionStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<QuestionStickerStruct, Builder> {
        public QaUserInfo asked_user_info;
        public boolean is_reply;
        public QaUserInfo question_author_info;
        public QaCommentStruct question_comment;
        public String question_id;
        public int question_review_status;
        public int question_source;
        public String question_text;
        public int question_type;
        public List<ReplyAuthorInfo> reply_author_info_list = Internal.newMutableList();
        public int total_reply_cnt;

        @Override // com.squareup.wire.Message.Builder
        public QuestionStickerStruct build() {
            return new QuestionStickerStruct(this.question_id, Integer.valueOf(this.question_type), this.question_author_info, this.asked_user_info, this.reply_author_info_list, Integer.valueOf(this.question_source), this.question_text, Boolean.valueOf(this.is_reply), Integer.valueOf(this.total_reply_cnt), Integer.valueOf(this.question_review_status), this.question_comment, buildUnknownFields());
        }

        public Builder asked_user_info(QaUserInfo qaUserInfo) {
            this.asked_user_info = qaUserInfo;
            return this;
        }

        public Builder question_author_info(QaUserInfo qaUserInfo) {
            this.question_author_info = qaUserInfo;
            return this;
        }

        public Builder question_comment(QaCommentStruct qaCommentStruct) {
            this.question_comment = qaCommentStruct;
            return this;
        }

        public Builder question_id(String str) {
            this.question_id = str;
            return this;
        }

        public Builder question_text(String str) {
            this.question_text = str;
            return this;
        }

        public Builder reply_author_info_list(List<ReplyAuthorInfo> list) {
            Internal.checkElementsNotNull(list);
            this.reply_author_info_list = list;
            return this;
        }

        public Builder is_reply(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_reply = bool.booleanValue();
            return this;
        }

        public Builder question_review_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.question_review_status = num.intValue();
            return this;
        }

        public Builder question_source(Integer num) {
            if (num == null) {
                return this;
            }
            this.question_source = num.intValue();
            return this;
        }

        public Builder question_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.question_type = num.intValue();
            return this;
        }

        public Builder total_reply_cnt(Integer num) {
            if (num == null) {
                return this;
            }
            this.total_reply_cnt = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.question_id = this.questionId;
        builder.question_type = this.questionType;
        builder.question_author_info = this.questionAuthorInfo;
        builder.asked_user_info = this.askedUserInfo;
        builder.reply_author_info_list = Internal.copyOf("replyAuthorInfoList", this.replyAuthorInfoList);
        builder.question_source = this.questionSource;
        builder.question_text = this.questionText;
        builder.is_reply = this.isReply;
        builder.total_reply_cnt = this.totalReplyCnt;
        builder.question_review_status = this.questionReviewStatus;
        builder.question_comment = this.questionComment;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.questionId, Integer.valueOf(this.questionType), this.questionAuthorInfo, this.askedUserInfo, this.replyAuthorInfoList, Integer.valueOf(this.questionSource), this.questionText, Boolean.valueOf(this.isReply), Integer.valueOf(this.totalReplyCnt), Integer.valueOf(this.questionReviewStatus), this.questionComment);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.questionId != null) {
            sb.append(", question_id=");
            sb.append(this.questionId);
        }
        sb.append(", question_type=");
        sb.append(this.questionType);
        if (this.questionAuthorInfo != null) {
            sb.append(", question_author_info=");
            sb.append(this.questionAuthorInfo);
        }
        if (this.askedUserInfo != null) {
            sb.append(", asked_user_info=");
            sb.append(this.askedUserInfo);
        }
        List<ReplyAuthorInfo> list = this.replyAuthorInfoList;
        if (list != null && !list.isEmpty()) {
            sb.append(", reply_author_info_list=");
            sb.append(this.replyAuthorInfoList);
        }
        sb.append(", question_source=");
        sb.append(this.questionSource);
        if (this.questionText != null) {
            sb.append(", question_text=");
            sb.append(this.questionText);
        }
        sb.append(", is_reply=");
        sb.append(this.isReply);
        sb.append(", total_reply_cnt=");
        sb.append(this.totalReplyCnt);
        sb.append(", question_review_status=");
        sb.append(this.questionReviewStatus);
        if (this.questionComment != null) {
            sb.append(", question_comment=");
            sb.append(this.questionComment);
        }
        sb.replace(0, 2, "QuestionStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public QuestionStickerStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.questionId = parcel.readString();
        this.questionType = parcel.readInt();
        this.questionAuthorInfo = (QaUserInfo) parcel.readParcelable(QaUserInfo.class.getClassLoader());
        this.askedUserInfo = (QaUserInfo) parcel.readParcelable(QaUserInfo.class.getClassLoader());
        this.replyAuthorInfoList = parcel.createTypedArrayList(ReplyAuthorInfo.CREATOR);
        this.questionSource = parcel.readInt();
        this.questionText = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isReply = z;
        this.totalReplyCnt = parcel.readInt();
        this.questionReviewStatus = parcel.readInt();
        this.questionComment = (QaCommentStruct) parcel.readParcelable(QaCommentStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof QuestionStickerStruct)) {
            return false;
        }
        QuestionStickerStruct questionStickerStruct = (QuestionStickerStruct) obj;
        if (unknownFields().equals(questionStickerStruct.unknownFields()) && Internal.equals(this.questionId, questionStickerStruct.questionId) && Internal.equals(Integer.valueOf(this.questionType), Integer.valueOf(questionStickerStruct.questionType)) && Internal.equals(this.questionAuthorInfo, questionStickerStruct.questionAuthorInfo) && Internal.equals(this.askedUserInfo, questionStickerStruct.askedUserInfo) && Internal.equals(this.replyAuthorInfoList, questionStickerStruct.replyAuthorInfoList) && Internal.equals(Integer.valueOf(this.questionSource), Integer.valueOf(questionStickerStruct.questionSource)) && Internal.equals(this.questionText, questionStickerStruct.questionText) && Internal.equals(Boolean.valueOf(this.isReply), Boolean.valueOf(questionStickerStruct.isReply)) && Internal.equals(Integer.valueOf(this.totalReplyCnt), Integer.valueOf(questionStickerStruct.totalReplyCnt)) && Internal.equals(Integer.valueOf(this.questionReviewStatus), Integer.valueOf(questionStickerStruct.questionReviewStatus)) && Internal.equals(this.questionComment, questionStickerStruct.questionComment)) {
            return true;
        }
        return false;
    }

    public QuestionStickerStruct(String str, Integer num, QaUserInfo qaUserInfo, QaUserInfo qaUserInfo2, List<ReplyAuthorInfo> list, Integer num2, String str2, Boolean bool, Integer num3, Integer num4, QaCommentStruct qaCommentStruct) {
        this(str, num, qaUserInfo, qaUserInfo2, list, num2, str2, bool, num3, num4, qaCommentStruct, ByteString.EMPTY);
    }

    public QuestionStickerStruct(String str, Integer num, QaUserInfo qaUserInfo, QaUserInfo qaUserInfo2, List<ReplyAuthorInfo> list, Integer num2, String str2, Boolean bool, Integer num3, Integer num4, QaCommentStruct qaCommentStruct, ByteString byteString) {
        super(ADAPTER, byteString);
        this.questionId = str;
        this.questionType = num.intValue();
        this.questionAuthorInfo = qaUserInfo;
        this.askedUserInfo = qaUserInfo2;
        this.replyAuthorInfoList = Internal.immutableCopyOf("replyAuthorInfoList", list);
        this.questionSource = num2.intValue();
        this.questionText = str2;
        this.isReply = bool.booleanValue();
        this.totalReplyCnt = num3.intValue();
        this.questionReviewStatus = num4.intValue();
        this.questionComment = qaCommentStruct;
    }
}
