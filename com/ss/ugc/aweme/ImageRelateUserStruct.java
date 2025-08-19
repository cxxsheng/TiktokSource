package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ImageRelateUserStruct extends Message<ImageRelateUserStruct, Builder> {
    public static final ProtoAdapter<ImageRelateUserStruct> ADAPTER = new ProtoAdapter_ImageRelateUserStruct();
    public static final long serialVersionUID = 0;

    @SerializedName("authorization_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long authorizationStatus;

    @SerializedName("avatar_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel avatarUrl;

    @SerializedName("follow_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long followStatus;

    @SerializedName("follower_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String followerCount;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String name;

    @SerializedName("related_user_item")
    @WireField(adapter = "com.ss.ugc.aweme.RelatedUserItemStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public List<RelatedUserItemStruct> relatedUserItem;

    @SerializedName("user_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long userId;

    public static final class ProtoAdapter_ImageRelateUserStruct extends ProtoAdapter<ImageRelateUserStruct> {
        public ProtoAdapter_ImageRelateUserStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ImageRelateUserStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImageRelateUserStruct imageRelateUserStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Long.valueOf(imageRelateUserStruct.userId));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, imageRelateUserStruct.name) + UrlModel.ADAPTER.encodedSizeWithTag(3, imageRelateUserStruct.avatarUrl) + protoAdapter.encodedSizeWithTag(4, Long.valueOf(imageRelateUserStruct.authorizationStatus)) + protoAdapter.encodedSizeWithTag(5, Long.valueOf(imageRelateUserStruct.followStatus)) + protoAdapter2.encodedSizeWithTag(6, imageRelateUserStruct.followerCount) + RelatedUserItemStruct.ADAPTER.asRepeated().encodedSizeWithTag(7, imageRelateUserStruct.relatedUserItem) + imageRelateUserStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImageRelateUserStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.avatar_url(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.authorization_status(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.follow_status(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.follower_count(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.related_user_item.add(RelatedUserItemStruct.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ImageRelateUserStruct imageRelateUserStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(imageRelateUserStruct.userId));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, imageRelateUserStruct.name);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, imageRelateUserStruct.avatarUrl);
            protoAdapter.encodeWithTag(protoWriter, 4, Long.valueOf(imageRelateUserStruct.authorizationStatus));
            protoAdapter.encodeWithTag(protoWriter, 5, Long.valueOf(imageRelateUserStruct.followStatus));
            protoAdapter2.encodeWithTag(protoWriter, 6, imageRelateUserStruct.followerCount);
            RelatedUserItemStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, imageRelateUserStruct.relatedUserItem);
            protoWriter.writeBytes(imageRelateUserStruct.unknownFields());
        }
    }

    public ImageRelateUserStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ImageRelateUserStruct, Builder> {
        public long authorization_status;
        public UrlModel avatar_url;
        public long follow_status;
        public String follower_count;
        public String name;
        public List<RelatedUserItemStruct> related_user_item = Internal.newMutableList();
        public long user_id;

        @Override // com.squareup.wire.Message.Builder
        public ImageRelateUserStruct build() {
            return new ImageRelateUserStruct(Long.valueOf(this.user_id), this.name, this.avatar_url, Long.valueOf(this.authorization_status), Long.valueOf(this.follow_status), this.follower_count, this.related_user_item, buildUnknownFields());
        }

        public Builder avatar_url(UrlModel urlModel) {
            this.avatar_url = urlModel;
            return this;
        }

        public Builder follower_count(String str) {
            this.follower_count = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder related_user_item(List<RelatedUserItemStruct> list) {
            Internal.checkElementsNotNull(list);
            this.related_user_item = list;
            return this;
        }

        public Builder authorization_status(Long l) {
            if (l == null) {
                return this;
            }
            this.authorization_status = l.longValue();
            return this;
        }

        public Builder follow_status(Long l) {
            if (l == null) {
                return this;
            }
            this.follow_status = l.longValue();
            return this;
        }

        public Builder user_id(Long l) {
            if (l == null) {
                return this;
            }
            this.user_id = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.userId;
        builder.name = this.name;
        builder.avatar_url = this.avatarUrl;
        builder.authorization_status = this.authorizationStatus;
        builder.follow_status = this.followStatus;
        builder.follower_count = this.followerCount;
        builder.related_user_item = Internal.copyOf("relatedUserItem", this.relatedUserItem);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.userId), this.name, this.avatarUrl, Long.valueOf(this.authorizationStatus), Long.valueOf(this.followStatus), this.followerCount, this.relatedUserItem);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", user_id=");
        sb.append(this.userId);
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.avatarUrl != null) {
            sb.append(", avatar_url=");
            sb.append(this.avatarUrl);
        }
        sb.append(", authorization_status=");
        sb.append(this.authorizationStatus);
        sb.append(", follow_status=");
        sb.append(this.followStatus);
        if (this.followerCount != null) {
            sb.append(", follower_count=");
            sb.append(this.followerCount);
        }
        List<RelatedUserItemStruct> list = this.relatedUserItem;
        if (list != null && !list.isEmpty()) {
            sb.append(", related_user_item=");
            sb.append(this.relatedUserItem);
        }
        sb.replace(0, 2, "ImageRelateUserStruct{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageRelateUserStruct)) {
            return false;
        }
        ImageRelateUserStruct imageRelateUserStruct = (ImageRelateUserStruct) obj;
        if (unknownFields().equals(imageRelateUserStruct.unknownFields()) && Internal.equals(Long.valueOf(this.userId), Long.valueOf(imageRelateUserStruct.userId)) && Internal.equals(this.name, imageRelateUserStruct.name) && Internal.equals(this.avatarUrl, imageRelateUserStruct.avatarUrl) && Internal.equals(Long.valueOf(this.authorizationStatus), Long.valueOf(imageRelateUserStruct.authorizationStatus)) && Internal.equals(Long.valueOf(this.followStatus), Long.valueOf(imageRelateUserStruct.followStatus)) && Internal.equals(this.followerCount, imageRelateUserStruct.followerCount) && Internal.equals(this.relatedUserItem, imageRelateUserStruct.relatedUserItem)) {
            return true;
        }
        return false;
    }

    public ImageRelateUserStruct(Long l, String str, UrlModel urlModel, Long l2, Long l3, String str2, List<RelatedUserItemStruct> list) {
        this(l, str, urlModel, l2, l3, str2, list, ByteString.EMPTY);
    }

    public ImageRelateUserStruct(Long l, String str, UrlModel urlModel, Long l2, Long l3, String str2, List<RelatedUserItemStruct> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.userId = l.longValue();
        this.name = str;
        this.avatarUrl = urlModel;
        this.authorizationStatus = l2.longValue();
        this.followStatus = l3.longValue();
        this.followerCount = str2;
        this.relatedUserItem = Internal.immutableCopyOf("relatedUserItem", list);
    }
}
