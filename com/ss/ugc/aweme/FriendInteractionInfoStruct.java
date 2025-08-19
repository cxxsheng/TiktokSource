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
public final class FriendInteractionInfoStruct extends Message<FriendInteractionInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("comment_cursor")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public boolean commentCursor;

    @SerializedName("comment_has_more")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean commentHasMore;

    @SerializedName("comment_list")
    @WireField(adapter = "com.ss.ugc.aweme.CommonCommentStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<CommonCommentStruct> commentList;

    @SerializedName("digg_list")
    @WireField(adapter = "com.ss.ugc.aweme.FriendInteractionDiggStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<FriendInteractionDiggStruct> diggList;

    @SerializedName("digg_preload_uid_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 6)
    public List<String> diggPreloadUidList;

    @SerializedName("interaction_panel_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long interactionPanelType;

    @SerializedName("view_panel_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public int viewPanelType;
    public static final Parcelable.Creator<FriendInteractionInfoStruct> CREATOR = new C445510HSg(FriendInteractionInfoStruct.class);
    public static final ProtoAdapter<FriendInteractionInfoStruct> ADAPTER = new ProtoAdapter_FriendInteractionInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.diggList);
        parcel.writeTypedList(this.commentList);
        parcel.writeByte(this.commentHasMore ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.commentCursor ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.interactionPanelType);
        parcel.writeStringList(this.diggPreloadUidList);
        parcel.writeInt(this.viewPanelType);
    }

    public static final class ProtoAdapter_FriendInteractionInfoStruct extends ProtoAdapter<FriendInteractionInfoStruct> {
        public ProtoAdapter_FriendInteractionInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, FriendInteractionInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FriendInteractionInfoStruct friendInteractionInfoStruct) {
            int iEncodedSizeWithTag = FriendInteractionDiggStruct.ADAPTER.asRepeated().encodedSizeWithTag(1, friendInteractionInfoStruct.diggList) + CommonCommentStruct.ADAPTER.asRepeated().encodedSizeWithTag(2, friendInteractionInfoStruct.commentList);
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, Boolean.valueOf(friendInteractionInfoStruct.commentHasMore)) + protoAdapter.encodedSizeWithTag(4, Boolean.valueOf(friendInteractionInfoStruct.commentCursor)) + ProtoAdapter.INT64.encodedSizeWithTag(5, Long.valueOf(friendInteractionInfoStruct.interactionPanelType)) + ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(6, friendInteractionInfoStruct.diggPreloadUidList) + ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(friendInteractionInfoStruct.viewPanelType)) + friendInteractionInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FriendInteractionInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.digg_list.add(FriendInteractionDiggStruct.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.comment_list.add(CommonCommentStruct.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.comment_has_more(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            builder.comment_cursor(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.interaction_panel_type(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.digg_preload_uid_list.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.view_panel_type(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FriendInteractionInfoStruct friendInteractionInfoStruct) {
            FriendInteractionDiggStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, friendInteractionInfoStruct.diggList);
            CommonCommentStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, friendInteractionInfoStruct.commentList);
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 3, Boolean.valueOf(friendInteractionInfoStruct.commentHasMore));
            protoAdapter.encodeWithTag(protoWriter, 4, Boolean.valueOf(friendInteractionInfoStruct.commentCursor));
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 5, Long.valueOf(friendInteractionInfoStruct.interactionPanelType));
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 6, friendInteractionInfoStruct.diggPreloadUidList);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(friendInteractionInfoStruct.viewPanelType));
            protoWriter.writeBytes(friendInteractionInfoStruct.unknownFields());
        }
    }

    public FriendInteractionInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FriendInteractionInfoStruct, Builder> {
        public boolean comment_cursor;
        public boolean comment_has_more;
        public long interaction_panel_type;
        public int view_panel_type;
        public List<FriendInteractionDiggStruct> digg_list = Internal.newMutableList();
        public List<CommonCommentStruct> comment_list = Internal.newMutableList();
        public List<String> digg_preload_uid_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public FriendInteractionInfoStruct build() {
            return new FriendInteractionInfoStruct(this.digg_list, this.comment_list, Boolean.valueOf(this.comment_has_more), Boolean.valueOf(this.comment_cursor), Long.valueOf(this.interaction_panel_type), this.digg_preload_uid_list, Integer.valueOf(this.view_panel_type), buildUnknownFields());
        }

        public Builder comment_list(List<CommonCommentStruct> list) {
            Internal.checkElementsNotNull(list);
            this.comment_list = list;
            return this;
        }

        public Builder digg_list(List<FriendInteractionDiggStruct> list) {
            Internal.checkElementsNotNull(list);
            this.digg_list = list;
            return this;
        }

        public Builder digg_preload_uid_list(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.digg_preload_uid_list = list;
            return this;
        }

        public Builder comment_cursor(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.comment_cursor = bool.booleanValue();
            return this;
        }

        public Builder comment_has_more(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.comment_has_more = bool.booleanValue();
            return this;
        }

        public Builder interaction_panel_type(Long l) {
            if (l == null) {
                return this;
            }
            this.interaction_panel_type = l.longValue();
            return this;
        }

        public Builder view_panel_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.view_panel_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.digg_list = Internal.copyOf("diggList", this.diggList);
        builder.comment_list = Internal.copyOf("commentList", this.commentList);
        builder.comment_has_more = this.commentHasMore;
        builder.comment_cursor = this.commentCursor;
        builder.interaction_panel_type = this.interactionPanelType;
        builder.digg_preload_uid_list = Internal.copyOf("diggPreloadUidList", this.diggPreloadUidList);
        builder.view_panel_type = this.viewPanelType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.diggList, this.commentList, Boolean.valueOf(this.commentHasMore), Boolean.valueOf(this.commentCursor), Long.valueOf(this.interactionPanelType), this.diggPreloadUidList, Integer.valueOf(this.viewPanelType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<FriendInteractionDiggStruct> list = this.diggList;
        if (list != null && !list.isEmpty()) {
            sb.append(", digg_list=");
            sb.append(this.diggList);
        }
        List<CommonCommentStruct> list2 = this.commentList;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", comment_list=");
            sb.append(this.commentList);
        }
        sb.append(", comment_has_more=");
        sb.append(this.commentHasMore);
        sb.append(", comment_cursor=");
        sb.append(this.commentCursor);
        sb.append(", interaction_panel_type=");
        sb.append(this.interactionPanelType);
        List<String> list3 = this.diggPreloadUidList;
        if (list3 != null && !list3.isEmpty()) {
            sb.append(", digg_preload_uid_list=");
            sb.append(this.diggPreloadUidList);
        }
        sb.append(", view_panel_type=");
        sb.append(this.viewPanelType);
        sb.replace(0, 2, "FriendInteractionInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public FriendInteractionInfoStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.diggList = parcel.createTypedArrayList(FriendInteractionDiggStruct.CREATOR);
        this.commentList = parcel.createTypedArrayList(CommonCommentStruct.CREATOR);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.commentHasMore = z;
        this.commentCursor = parcel.readByte() != 0;
        this.interactionPanelType = parcel.readLong();
        this.diggPreloadUidList = parcel.createStringArrayList();
        this.viewPanelType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FriendInteractionInfoStruct)) {
            return false;
        }
        FriendInteractionInfoStruct friendInteractionInfoStruct = (FriendInteractionInfoStruct) obj;
        if (unknownFields().equals(friendInteractionInfoStruct.unknownFields()) && Internal.equals(this.diggList, friendInteractionInfoStruct.diggList) && Internal.equals(this.commentList, friendInteractionInfoStruct.commentList) && Internal.equals(Boolean.valueOf(this.commentHasMore), Boolean.valueOf(friendInteractionInfoStruct.commentHasMore)) && Internal.equals(Boolean.valueOf(this.commentCursor), Boolean.valueOf(friendInteractionInfoStruct.commentCursor)) && Internal.equals(Long.valueOf(this.interactionPanelType), Long.valueOf(friendInteractionInfoStruct.interactionPanelType)) && Internal.equals(this.diggPreloadUidList, friendInteractionInfoStruct.diggPreloadUidList) && Internal.equals(Integer.valueOf(this.viewPanelType), Integer.valueOf(friendInteractionInfoStruct.viewPanelType))) {
            return true;
        }
        return false;
    }

    public FriendInteractionInfoStruct(List<FriendInteractionDiggStruct> list, List<CommonCommentStruct> list2, Boolean bool, Boolean bool2, Long l, List<String> list3, Integer num) {
        this(list, list2, bool, bool2, l, list3, num, ByteString.EMPTY);
    }

    public FriendInteractionInfoStruct(List<FriendInteractionDiggStruct> list, List<CommonCommentStruct> list2, Boolean bool, Boolean bool2, Long l, List<String> list3, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.diggList = Internal.immutableCopyOf("diggList", list);
        this.commentList = Internal.immutableCopyOf("commentList", list2);
        this.commentHasMore = bool.booleanValue();
        this.commentCursor = bool2.booleanValue();
        this.interactionPanelType = l.longValue();
        this.diggPreloadUidList = Internal.immutableCopyOf("diggPreloadUidList", list3);
        this.viewPanelType = num.intValue();
    }
}
