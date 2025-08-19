package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class SelectBillboardAuthorDetail extends Message<SelectBillboardAuthorDetail, Builder> {
    public static final ProtoAdapter<SelectBillboardAuthorDetail> ADAPTER = new ProtoAdapter_SelectBillboardAuthorDetail();
    public static final long serialVersionUID = 0;

    @SerializedName("author")
    @WireField(adapter = "com.ss.android.ugc.aweme.profile.model.User#ADAPTER", tag = 1)
    public User author;

    @SerializedName("aweme_list")
    @WireField(adapter = "com.ss.android.ugc.aweme.feed.model.Aweme#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<Aweme> awemeList;

    public static final class ProtoAdapter_SelectBillboardAuthorDetail extends ProtoAdapter<SelectBillboardAuthorDetail> {
        public ProtoAdapter_SelectBillboardAuthorDetail() {
            super(FieldEncoding.LENGTH_DELIMITED, SelectBillboardAuthorDetail.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SelectBillboardAuthorDetail selectBillboardAuthorDetail) {
            return User.ADAPTER.encodedSizeWithTag(1, selectBillboardAuthorDetail.author) + Aweme.ADAPTER.asRepeated().encodedSizeWithTag(2, selectBillboardAuthorDetail.awemeList) + selectBillboardAuthorDetail.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SelectBillboardAuthorDetail decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.aweme_list.add(Aweme.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.author(User.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SelectBillboardAuthorDetail selectBillboardAuthorDetail) {
            User.ADAPTER.encodeWithTag(protoWriter, 1, selectBillboardAuthorDetail.author);
            Aweme.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, selectBillboardAuthorDetail.awemeList);
            protoWriter.writeBytes(selectBillboardAuthorDetail.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SelectBillboardAuthorDetail, Builder> {
        public User author;
        public List<Aweme> aweme_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public SelectBillboardAuthorDetail build() {
            return new SelectBillboardAuthorDetail(this.author, this.aweme_list, buildUnknownFields());
        }

        public Builder author(User user) {
            this.author = user;
            return this;
        }

        public Builder aweme_list(List<Aweme> list) {
            Internal.checkElementsNotNull(list);
            this.aweme_list = list;
            return this;
        }
    }

    public SelectBillboardAuthorDetail() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.author = this.author;
        builder.aweme_list = Internal.copyOf("awemeList", this.awemeList);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.author, this.awemeList);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.author != null) {
            sb.append(", author=");
            sb.append(this.author);
        }
        List<Aweme> list = this.awemeList;
        if (list != null && !list.isEmpty()) {
            sb.append(", aweme_list=");
            sb.append(this.awemeList);
        }
        sb.replace(0, 2, "SelectBillboardAuthorDetail{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SelectBillboardAuthorDetail)) {
            return false;
        }
        SelectBillboardAuthorDetail selectBillboardAuthorDetail = (SelectBillboardAuthorDetail) obj;
        if (unknownFields().equals(selectBillboardAuthorDetail.unknownFields()) && Internal.equals(this.author, selectBillboardAuthorDetail.author) && Internal.equals(this.awemeList, selectBillboardAuthorDetail.awemeList)) {
            return true;
        }
        return false;
    }

    public SelectBillboardAuthorDetail(User user, List<Aweme> list) {
        this(user, list, ByteString.EMPTY);
    }

    public SelectBillboardAuthorDetail(User user, List<Aweme> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.author = user;
        this.awemeList = Internal.immutableCopyOf("awemeList", list);
    }
}
