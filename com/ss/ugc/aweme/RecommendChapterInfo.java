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

/* loaded from: classes40.dex */
public final class RecommendChapterInfo extends Message<RecommendChapterInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("chapter_abstract")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String chapterAbstract;

    @SerializedName("chapter_bar_color")
    @WireField(adapter = "com.ss.ugc.aweme.ChapterBarColorInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public List<ChapterBarColorInfo> chapterBarColor;

    @SerializedName("chapter_recommend_source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int chapterRecommendSource;

    @SerializedName("chapter_recommend_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int chapterRecommendType;

    @SerializedName("generation_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int generationStatus;

    @SerializedName("push_scene")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 6)
    public List<Integer> pushScene;

    @SerializedName("recommend_chapter_list")
    @WireField(adapter = "com.ss.ugc.aweme.ChapterInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<ChapterInfo> recommendChapterList;
    public static final Parcelable.Creator<RecommendChapterInfo> CREATOR = new C445510HSg(RecommendChapterInfo.class);
    public static final ProtoAdapter<RecommendChapterInfo> ADAPTER = new ProtoAdapter_RecommendChapterInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.recommendChapterList);
        parcel.writeInt(this.chapterRecommendType);
        parcel.writeInt(this.generationStatus);
        parcel.writeString(this.chapterAbstract);
        parcel.writeInt(this.chapterRecommendSource);
        parcel.writeList(this.pushScene);
        parcel.writeTypedList(this.chapterBarColor);
    }

    public static final class ProtoAdapter_RecommendChapterInfo extends ProtoAdapter<RecommendChapterInfo> {
        public ProtoAdapter_RecommendChapterInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, RecommendChapterInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RecommendChapterInfo recommendChapterInfo) {
            int iEncodedSizeWithTag = ChapterInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, recommendChapterInfo.recommendChapterList);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(recommendChapterInfo.chapterRecommendType)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(recommendChapterInfo.generationStatus)) + ProtoAdapter.STRING.encodedSizeWithTag(4, recommendChapterInfo.chapterAbstract) + protoAdapter.encodedSizeWithTag(5, Integer.valueOf(recommendChapterInfo.chapterRecommendSource)) + protoAdapter.asRepeated().encodedSizeWithTag(6, recommendChapterInfo.pushScene) + ChapterBarColorInfo.ADAPTER.asRepeated().encodedSizeWithTag(7, recommendChapterInfo.chapterBarColor) + recommendChapterInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RecommendChapterInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.recommend_chapter_list.add(ChapterInfo.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.chapter_recommend_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.generation_status(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.chapter_abstract(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.chapter_recommend_source(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.push_scene.add(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.chapter_bar_color.add(ChapterBarColorInfo.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, RecommendChapterInfo recommendChapterInfo) {
            ChapterInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, recommendChapterInfo.recommendChapterList);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(recommendChapterInfo.chapterRecommendType));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(recommendChapterInfo.generationStatus));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, recommendChapterInfo.chapterAbstract);
            protoAdapter.encodeWithTag(protoWriter, 5, Integer.valueOf(recommendChapterInfo.chapterRecommendSource));
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, recommendChapterInfo.pushScene);
            ChapterBarColorInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, recommendChapterInfo.chapterBarColor);
            protoWriter.writeBytes(recommendChapterInfo.unknownFields());
        }
    }

    public RecommendChapterInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RecommendChapterInfo, Builder> {
        public String chapter_abstract;
        public int chapter_recommend_source;
        public int chapter_recommend_type;
        public int generation_status;
        public List<ChapterInfo> recommend_chapter_list = Internal.newMutableList();
        public List<Integer> push_scene = Internal.newMutableList();
        public List<ChapterBarColorInfo> chapter_bar_color = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public RecommendChapterInfo build() {
            return new RecommendChapterInfo(this.recommend_chapter_list, Integer.valueOf(this.chapter_recommend_type), Integer.valueOf(this.generation_status), this.chapter_abstract, Integer.valueOf(this.chapter_recommend_source), this.push_scene, this.chapter_bar_color, buildUnknownFields());
        }

        public Builder chapter_abstract(String str) {
            this.chapter_abstract = str;
            return this;
        }

        public Builder chapter_bar_color(List<ChapterBarColorInfo> list) {
            Internal.checkElementsNotNull(list);
            this.chapter_bar_color = list;
            return this;
        }

        public Builder push_scene(List<Integer> list) {
            Internal.checkElementsNotNull(list);
            this.push_scene = list;
            return this;
        }

        public Builder recommend_chapter_list(List<ChapterInfo> list) {
            Internal.checkElementsNotNull(list);
            this.recommend_chapter_list = list;
            return this;
        }

        public Builder chapter_recommend_source(Integer num) {
            if (num == null) {
                return this;
            }
            this.chapter_recommend_source = num.intValue();
            return this;
        }

        public Builder chapter_recommend_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.chapter_recommend_type = num.intValue();
            return this;
        }

        public Builder generation_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.generation_status = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.recommend_chapter_list = Internal.copyOf("recommendChapterList", this.recommendChapterList);
        builder.chapter_recommend_type = this.chapterRecommendType;
        builder.generation_status = this.generationStatus;
        builder.chapter_abstract = this.chapterAbstract;
        builder.chapter_recommend_source = this.chapterRecommendSource;
        builder.push_scene = Internal.copyOf("pushScene", this.pushScene);
        builder.chapter_bar_color = Internal.copyOf("chapterBarColor", this.chapterBarColor);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.recommendChapterList, Integer.valueOf(this.chapterRecommendType), Integer.valueOf(this.generationStatus), this.chapterAbstract, Integer.valueOf(this.chapterRecommendSource), this.pushScene, this.chapterBarColor);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<ChapterInfo> list = this.recommendChapterList;
        if (list != null && !list.isEmpty()) {
            sb.append(", recommend_chapter_list=");
            sb.append(this.recommendChapterList);
        }
        sb.append(", chapter_recommend_type=");
        sb.append(this.chapterRecommendType);
        sb.append(", generation_status=");
        sb.append(this.generationStatus);
        if (this.chapterAbstract != null) {
            sb.append(", chapter_abstract=");
            sb.append(this.chapterAbstract);
        }
        sb.append(", chapter_recommend_source=");
        sb.append(this.chapterRecommendSource);
        List<Integer> list2 = this.pushScene;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", push_scene=");
            sb.append(this.pushScene);
        }
        List<ChapterBarColorInfo> list3 = this.chapterBarColor;
        if (list3 != null && !list3.isEmpty()) {
            sb.append(", chapter_bar_color=");
            sb.append(this.chapterBarColor);
        }
        sb.replace(0, 2, "RecommendChapterInfo{");
        sb.append('}');
        return sb.toString();
    }

    public RecommendChapterInfo(Parcel parcel) {
        super(parcel);
        this.recommendChapterList = parcel.createTypedArrayList(ChapterInfo.CREATOR);
        this.chapterRecommendType = parcel.readInt();
        this.generationStatus = parcel.readInt();
        this.chapterAbstract = parcel.readString();
        this.chapterRecommendSource = parcel.readInt();
        this.pushScene = parcel.readArrayList(RecommendChapterInfo.class.getClassLoader());
        this.chapterBarColor = parcel.createTypedArrayList(ChapterBarColorInfo.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RecommendChapterInfo)) {
            return false;
        }
        RecommendChapterInfo recommendChapterInfo = (RecommendChapterInfo) obj;
        if (unknownFields().equals(recommendChapterInfo.unknownFields()) && Internal.equals(this.recommendChapterList, recommendChapterInfo.recommendChapterList) && Internal.equals(Integer.valueOf(this.chapterRecommendType), Integer.valueOf(recommendChapterInfo.chapterRecommendType)) && Internal.equals(Integer.valueOf(this.generationStatus), Integer.valueOf(recommendChapterInfo.generationStatus)) && Internal.equals(this.chapterAbstract, recommendChapterInfo.chapterAbstract) && Internal.equals(Integer.valueOf(this.chapterRecommendSource), Integer.valueOf(recommendChapterInfo.chapterRecommendSource)) && Internal.equals(this.pushScene, recommendChapterInfo.pushScene) && Internal.equals(this.chapterBarColor, recommendChapterInfo.chapterBarColor)) {
            return true;
        }
        return false;
    }

    public RecommendChapterInfo(List<ChapterInfo> list, Integer num, Integer num2, String str, Integer num3, List<Integer> list2, List<ChapterBarColorInfo> list3) {
        this(list, num, num2, str, num3, list2, list3, ByteString.EMPTY);
    }

    public RecommendChapterInfo(List<ChapterInfo> list, Integer num, Integer num2, String str, Integer num3, List<Integer> list2, List<ChapterBarColorInfo> list3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.recommendChapterList = Internal.immutableCopyOf("recommendChapterList", list);
        this.chapterRecommendType = num.intValue();
        this.generationStatus = num2.intValue();
        this.chapterAbstract = str;
        this.chapterRecommendSource = num3.intValue();
        this.pushScene = Internal.immutableCopyOf("pushScene", list2);
        this.chapterBarColor = Internal.immutableCopyOf("chapterBarColor", list3);
    }
}
