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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class YummeMixInfo extends Message<YummeMixInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("author")
    @WireField(adapter = "com.ss.android.ugc.aweme.profile.model.User#ADAPTER", tag = 7)
    public User author;

    @SerializedName("compilation_tag")
    @WireField(adapter = "com.ss.ugc.aweme.YummeMixCompilationTag#ADAPTER", tag = 12)
    public YummeMixCompilationTag compilationTag;

    @SerializedName("cover")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel cover;

    @SerializedName("create_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 10)
    public long createTime;

    @SerializedName("curr_item_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public long currItemId;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String desc;

    @SerializedName("mix_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String mixId;

    @SerializedName("mix_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String mixName;

    @SerializedName("stats")
    @WireField(adapter = "com.ss.ugc.aweme.YummeMixStats#ADAPTER", tag = 6)
    public YummeMixStats stats;

    @SerializedName("status")
    @WireField(adapter = "com.ss.ugc.aweme.YummeMixStatus#ADAPTER", tag = 5)
    public YummeMixStatus status;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public int type;
    public static final Parcelable.Creator<YummeMixInfo> CREATOR = new C445510HSg(YummeMixInfo.class);
    public static final ProtoAdapter<YummeMixInfo> ADAPTER = new ProtoAdapter_YummeMixInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.mixId);
        parcel.writeString(this.mixName);
        parcel.writeString(this.desc);
        parcel.writeParcelable(this.cover, i);
        parcel.writeParcelable(this.status, i);
        parcel.writeParcelable(this.stats, i);
        parcel.writeParcelable(this.author, i);
        parcel.writeInt(this.type);
        parcel.writeLong(this.createTime);
        parcel.writeLong(this.currItemId);
        parcel.writeParcelable(this.compilationTag, i);
    }

    public static final class ProtoAdapter_YummeMixInfo extends ProtoAdapter<YummeMixInfo> {
        public ProtoAdapter_YummeMixInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, YummeMixInfo.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public YummeMixInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.mix_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.mix_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.desc(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.cover(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.status(YummeMixStatus.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.stats(YummeMixStats.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.author(User.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                        case 9:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 10:
                            builder.create_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 11:
                            builder.curr_item_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 12:
                            builder.compilation_tag(YummeMixCompilationTag.ADAPTER.decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(YummeMixInfo yummeMixInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, yummeMixInfo.mixId) + protoAdapter.encodedSizeWithTag(2, yummeMixInfo.mixName) + protoAdapter.encodedSizeWithTag(3, yummeMixInfo.desc) + UrlModel.ADAPTER.encodedSizeWithTag(4, yummeMixInfo.cover) + YummeMixStatus.ADAPTER.encodedSizeWithTag(5, yummeMixInfo.status) + YummeMixStats.ADAPTER.encodedSizeWithTag(6, yummeMixInfo.stats) + User.ADAPTER.encodedSizeWithTag(7, yummeMixInfo.author) + ProtoAdapter.INT32.encodedSizeWithTag(9, Integer.valueOf(yummeMixInfo.type));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(10, Long.valueOf(yummeMixInfo.createTime)) + protoAdapter2.encodedSizeWithTag(11, Long.valueOf(yummeMixInfo.currItemId)) + YummeMixCompilationTag.ADAPTER.encodedSizeWithTag(12, yummeMixInfo.compilationTag) + yummeMixInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, YummeMixInfo yummeMixInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, yummeMixInfo.mixId);
            protoAdapter.encodeWithTag(protoWriter, 2, yummeMixInfo.mixName);
            protoAdapter.encodeWithTag(protoWriter, 3, yummeMixInfo.desc);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 4, yummeMixInfo.cover);
            YummeMixStatus.ADAPTER.encodeWithTag(protoWriter, 5, yummeMixInfo.status);
            YummeMixStats.ADAPTER.encodeWithTag(protoWriter, 6, yummeMixInfo.stats);
            User.ADAPTER.encodeWithTag(protoWriter, 7, yummeMixInfo.author);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 9, Integer.valueOf(yummeMixInfo.type));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 10, Long.valueOf(yummeMixInfo.createTime));
            protoAdapter2.encodeWithTag(protoWriter, 11, Long.valueOf(yummeMixInfo.currItemId));
            YummeMixCompilationTag.ADAPTER.encodeWithTag(protoWriter, 12, yummeMixInfo.compilationTag);
            protoWriter.writeBytes(yummeMixInfo.unknownFields());
        }
    }

    public YummeMixInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<YummeMixInfo, Builder> {
        public User author;
        public YummeMixCompilationTag compilation_tag;
        public UrlModel cover;
        public long create_time;
        public long curr_item_id;
        public String desc;
        public String mix_id;
        public String mix_name;
        public YummeMixStats stats;
        public YummeMixStatus status;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public YummeMixInfo build() {
            return new YummeMixInfo(this.mix_id, this.mix_name, this.desc, this.cover, this.status, this.stats, this.author, Integer.valueOf(this.type), Long.valueOf(this.create_time), Long.valueOf(this.curr_item_id), this.compilation_tag, buildUnknownFields());
        }

        public Builder author(User user) {
            this.author = user;
            return this;
        }

        public Builder compilation_tag(YummeMixCompilationTag yummeMixCompilationTag) {
            this.compilation_tag = yummeMixCompilationTag;
            return this;
        }

        public Builder cover(UrlModel urlModel) {
            this.cover = urlModel;
            return this;
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder mix_id(String str) {
            this.mix_id = str;
            return this;
        }

        public Builder mix_name(String str) {
            this.mix_name = str;
            return this;
        }

        public Builder stats(YummeMixStats yummeMixStats) {
            this.stats = yummeMixStats;
            return this;
        }

        public Builder status(YummeMixStatus yummeMixStatus) {
            this.status = yummeMixStatus;
            return this;
        }

        public Builder create_time(Long l) {
            if (l == null) {
                return this;
            }
            this.create_time = l.longValue();
            return this;
        }

        public Builder curr_item_id(Long l) {
            if (l == null) {
                return this;
            }
            this.curr_item_id = l.longValue();
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.mix_id = this.mixId;
        builder.mix_name = this.mixName;
        builder.desc = this.desc;
        builder.cover = this.cover;
        builder.status = this.status;
        builder.stats = this.stats;
        builder.author = this.author;
        builder.type = this.type;
        builder.create_time = this.createTime;
        builder.curr_item_id = this.currItemId;
        builder.compilation_tag = this.compilationTag;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.mixId, this.mixName, this.desc, this.cover, this.status, this.stats, this.author, Integer.valueOf(this.type), Long.valueOf(this.createTime), Long.valueOf(this.currItemId), this.compilationTag);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.mixId != null) {
            sb.append(", mix_id=");
            sb.append(this.mixId);
        }
        if (this.mixName != null) {
            sb.append(", mix_name=");
            sb.append(this.mixName);
        }
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.cover != null) {
            sb.append(", cover=");
            sb.append(this.cover);
        }
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.stats != null) {
            sb.append(", stats=");
            sb.append(this.stats);
        }
        if (this.author != null) {
            sb.append(", author=");
            sb.append(this.author);
        }
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", create_time=");
        sb.append(this.createTime);
        sb.append(", curr_item_id=");
        sb.append(this.currItemId);
        if (this.compilationTag != null) {
            sb.append(", compilation_tag=");
            sb.append(this.compilationTag);
        }
        sb.replace(0, 2, "YummeMixInfo{");
        sb.append('}');
        return sb.toString();
    }

    public YummeMixInfo(Parcel parcel) {
        super(parcel);
        this.mixId = parcel.readString();
        this.mixName = parcel.readString();
        this.desc = parcel.readString();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.status = (YummeMixStatus) parcel.readParcelable(YummeMixStatus.class.getClassLoader());
        this.stats = (YummeMixStats) parcel.readParcelable(YummeMixStats.class.getClassLoader());
        this.author = (User) parcel.readParcelable(User.class.getClassLoader());
        this.type = parcel.readInt();
        this.createTime = parcel.readLong();
        this.currItemId = parcel.readLong();
        this.compilationTag = (YummeMixCompilationTag) parcel.readParcelable(YummeMixCompilationTag.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof YummeMixInfo)) {
            return false;
        }
        YummeMixInfo yummeMixInfo = (YummeMixInfo) obj;
        if (unknownFields().equals(yummeMixInfo.unknownFields()) && Internal.equals(this.mixId, yummeMixInfo.mixId) && Internal.equals(this.mixName, yummeMixInfo.mixName) && Internal.equals(this.desc, yummeMixInfo.desc) && Internal.equals(this.cover, yummeMixInfo.cover) && Internal.equals(this.status, yummeMixInfo.status) && Internal.equals(this.stats, yummeMixInfo.stats) && Internal.equals(this.author, yummeMixInfo.author) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(yummeMixInfo.type)) && Internal.equals(Long.valueOf(this.createTime), Long.valueOf(yummeMixInfo.createTime)) && Internal.equals(Long.valueOf(this.currItemId), Long.valueOf(yummeMixInfo.currItemId)) && Internal.equals(this.compilationTag, yummeMixInfo.compilationTag)) {
            return true;
        }
        return false;
    }

    public YummeMixInfo(String str, String str2, String str3, UrlModel urlModel, YummeMixStatus yummeMixStatus, YummeMixStats yummeMixStats, User user, Integer num, Long l, Long l2, YummeMixCompilationTag yummeMixCompilationTag) {
        this(str, str2, str3, urlModel, yummeMixStatus, yummeMixStats, user, num, l, l2, yummeMixCompilationTag, ByteString.EMPTY);
    }

    public YummeMixInfo(String str, String str2, String str3, UrlModel urlModel, YummeMixStatus yummeMixStatus, YummeMixStats yummeMixStats, User user, Integer num, Long l, Long l2, YummeMixCompilationTag yummeMixCompilationTag, ByteString byteString) {
        super(ADAPTER, byteString);
        this.mixId = str;
        this.mixName = str2;
        this.desc = str3;
        this.cover = urlModel;
        this.status = yummeMixStatus;
        this.stats = yummeMixStats;
        this.author = user;
        this.type = num.intValue();
        this.createTime = l.longValue();
        this.currItemId = l2.longValue();
        this.compilationTag = yummeMixCompilationTag;
    }
}
