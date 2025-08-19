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
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class LabelData extends Message<LabelData, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("comment_list")
    @WireField(adapter = "com.ss.ugc.aweme.CommentStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public List<CommentStruct> commentList;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 999)
    public String extra;

    @SerializedName("recommend_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String recommendReason;

    @SerializedName("related_comment")
    @WireField(adapter = "com.ss.ugc.aweme.LabelCommentStruct#ADAPTER", tag = 1)
    public LabelCommentStruct relatedComment;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String schema;

    @SerializedName("tab_guide_info")
    @WireField(adapter = "com.ss.ugc.aweme.TabGuideLabelInfo#ADAPTER", tag = 1000)
    public TabGuideLabelInfo tabGuideInfo;

    @SerializedName("user_list")
    @WireField(adapter = "com.ss.android.ugc.aweme.profile.model.User#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<User> userList;
    public static final Parcelable.Creator<LabelData> CREATOR = new C445510HSg(LabelData.class);
    public static final ProtoAdapter<LabelData> ADAPTER = new ProtoAdapter_LabelData();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.relatedComment, i);
        parcel.writeTypedList(this.userList);
        parcel.writeString(this.schema);
        parcel.writeTypedList(this.commentList);
        parcel.writeString(this.recommendReason);
        parcel.writeString(this.extra);
        parcel.writeParcelable(this.tabGuideInfo, i);
    }

    public static final class ProtoAdapter_LabelData extends ProtoAdapter<LabelData> {
        public ProtoAdapter_LabelData() {
            super(FieldEncoding.LENGTH_DELIMITED, LabelData.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LabelData labelData) {
            int iEncodedSizeWithTag = LabelCommentStruct.ADAPTER.encodedSizeWithTag(1, labelData.relatedComment) + User.ADAPTER.asRepeated().encodedSizeWithTag(2, labelData.userList);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, labelData.schema) + CommentStruct.ADAPTER.asRepeated().encodedSizeWithTag(4, labelData.commentList) + protoAdapter.encodedSizeWithTag(5, labelData.recommendReason) + protoAdapter.encodedSizeWithTag(999, labelData.extra) + TabGuideLabelInfo.ADAPTER.encodedSizeWithTag(1000, labelData.tabGuideInfo) + labelData.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LabelData decode(ProtoReader protoReader) {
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
                                        if (iNextTag != 999) {
                                            if (iNextTag != 1000) {
                                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                            } else {
                                                builder.tab_guide_info(TabGuideLabelInfo.ADAPTER.decode(protoReader));
                                            }
                                        } else {
                                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                                        }
                                    } else {
                                        builder.recommend_reason(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.comment_list.add(CommentStruct.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.user_list.add(User.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.related_comment(LabelCommentStruct.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LabelData labelData) {
            LabelCommentStruct.ADAPTER.encodeWithTag(protoWriter, 1, labelData.relatedComment);
            User.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, labelData.userList);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 3, labelData.schema);
            CommentStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, labelData.commentList);
            protoAdapter.encodeWithTag(protoWriter, 5, labelData.recommendReason);
            protoAdapter.encodeWithTag(protoWriter, 999, labelData.extra);
            TabGuideLabelInfo.ADAPTER.encodeWithTag(protoWriter, 1000, labelData.tabGuideInfo);
            protoWriter.writeBytes(labelData.unknownFields());
        }
    }

    public LabelData() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LabelData, Builder> {
        public String extra;
        public String recommend_reason;
        public LabelCommentStruct related_comment;
        public String schema;
        public TabGuideLabelInfo tab_guide_info;
        public List<User> user_list = Internal.newMutableList();
        public List<CommentStruct> comment_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public LabelData build() {
            return new LabelData(this.related_comment, this.user_list, this.schema, this.comment_list, this.recommend_reason, this.extra, this.tab_guide_info, buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder recommend_reason(String str) {
            this.recommend_reason = str;
            return this;
        }

        public Builder related_comment(LabelCommentStruct labelCommentStruct) {
            this.related_comment = labelCommentStruct;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder tab_guide_info(TabGuideLabelInfo tabGuideLabelInfo) {
            this.tab_guide_info = tabGuideLabelInfo;
            return this;
        }

        public Builder comment_list(List<CommentStruct> list) {
            Internal.checkElementsNotNull(list);
            this.comment_list = list;
            return this;
        }

        public Builder user_list(List<User> list) {
            Internal.checkElementsNotNull(list);
            this.user_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.relatedComment, this.userList, this.schema, this.commentList, this.recommendReason, this.extra, this.tabGuideInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.related_comment = this.relatedComment;
        builder.user_list = Internal.copyOf("userList", this.userList);
        builder.schema = this.schema;
        builder.comment_list = Internal.copyOf("commentList", this.commentList);
        builder.recommend_reason = this.recommendReason;
        builder.extra = this.extra;
        builder.tab_guide_info = this.tabGuideInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.relatedComment != null) {
            sb.append(", related_comment=");
            sb.append(this.relatedComment);
        }
        List<User> list = this.userList;
        if (list != null && !list.isEmpty()) {
            sb.append(", user_list=");
            sb.append(this.userList);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        List<CommentStruct> list2 = this.commentList;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", comment_list=");
            sb.append(this.commentList);
        }
        if (this.recommendReason != null) {
            sb.append(", recommend_reason=");
            sb.append(this.recommendReason);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (this.tabGuideInfo != null) {
            sb.append(", tab_guide_info=");
            sb.append(this.tabGuideInfo);
        }
        sb.replace(0, 2, "LabelData{");
        sb.append('}');
        return sb.toString();
    }

    public LabelData(Parcel parcel) {
        super(parcel);
        this.relatedComment = (LabelCommentStruct) parcel.readParcelable(LabelCommentStruct.class.getClassLoader());
        this.userList = parcel.createTypedArrayList(User.CREATOR);
        this.schema = parcel.readString();
        this.commentList = parcel.createTypedArrayList(CommentStruct.CREATOR);
        this.recommendReason = parcel.readString();
        this.extra = parcel.readString();
        this.tabGuideInfo = (TabGuideLabelInfo) parcel.readParcelable(TabGuideLabelInfo.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LabelData)) {
            return false;
        }
        LabelData labelData = (LabelData) obj;
        if (unknownFields().equals(labelData.unknownFields()) && Internal.equals(this.relatedComment, labelData.relatedComment) && Internal.equals(this.userList, labelData.userList) && Internal.equals(this.schema, labelData.schema) && Internal.equals(this.commentList, labelData.commentList) && Internal.equals(this.recommendReason, labelData.recommendReason) && Internal.equals(this.extra, labelData.extra) && Internal.equals(this.tabGuideInfo, labelData.tabGuideInfo)) {
            return true;
        }
        return false;
    }

    public LabelData(LabelCommentStruct labelCommentStruct, List<User> list, String str, List<CommentStruct> list2, String str2, String str3, TabGuideLabelInfo tabGuideLabelInfo) {
        this(labelCommentStruct, list, str, list2, str2, str3, tabGuideLabelInfo, ByteString.EMPTY);
    }

    public LabelData(LabelCommentStruct labelCommentStruct, List<User> list, String str, List<CommentStruct> list2, String str2, String str3, TabGuideLabelInfo tabGuideLabelInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.relatedComment = labelCommentStruct;
        this.userList = Internal.immutableCopyOf("userList", list);
        this.schema = str;
        this.commentList = Internal.immutableCopyOf("commentList", list2);
        this.recommendReason = str2;
        this.extra = str3;
        this.tabGuideInfo = tabGuideLabelInfo;
    }
}
